package com.ruoyi.client.service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.ServletUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.ip.AddressUtils;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * 小程序端token验证处理
 * 
 * @author ruoyi
 */
@Service
public class ClientTokenService
{
    private static final Logger log = LoggerFactory.getLogger(ClientTokenService.class);

    // 令牌自定义标识
    @Value("${token.header}")
    private String header;

    // 令牌秘钥
    @Value("${token.secret}")
    private String secret;

    // 令牌有效期（单位：分钟）
    @Value("${token.expireTime}")
    private int expireTime;

    protected static final long MILLIS_SECOND = 1000;

    protected static final long MILLIS_MINUTE = 60 * MILLIS_SECOND;

    // 当剩余时间少于7天时自动刷新token
    private static final Long MILLIS_SEVEN_DAYS = 7 * 24 * 60 * 60 * 1000L;

    @Autowired
    private RedisCache redisCache;

    /**
     * 获取小程序用户身份信息
     * 
     * @return 用户信息
     */
    public ClientLoginUser getClientLoginUser(HttpServletRequest request)
    {
        String token = getToken(request);
        if (StringUtils.isNotEmpty(token))
        {
            try
            {
                Claims claims = parseToken(token);
                String uuid = (String) claims.get(Constants.LOGIN_USER_KEY);
                String userKey = getClientTokenKey(uuid);
                ClientLoginUser user = redisCache.getCacheObject(userKey);
                return user;
            }
            catch (Exception e)
            {
                log.error("获取小程序用户信息异常'{}'", e.getMessage());
            }
        }
        return null;
    }

    /**
     * 设置小程序用户身份信息
     */
    public void setClientLoginUser(ClientLoginUser loginUser)
    {
        if (StringUtils.isNotNull(loginUser) && StringUtils.isNotEmpty(loginUser.getToken()))
        {
            refreshToken(loginUser);
        }
    }

    /**
     * 删除小程序用户身份信息
     */
    public void delClientLoginUser(String token)
    {
        if (StringUtils.isNotEmpty(token))
        {
            String userKey = getClientTokenKey(token);
            redisCache.deleteObject(userKey);
        }
    }

    /**
     * 创建小程序令牌
     * 
     * @param loginUser 用户信息
     * @return 令牌
     */
    public String createToken(ClientLoginUser loginUser)
    {
        String token = IdUtils.fastUUID();
        loginUser.setToken(token);
        setUserAgent(loginUser);
        refreshToken(loginUser);

        Map<String, Object> claims = new HashMap<>();
        claims.put(Constants.LOGIN_USER_KEY, token);
        claims.put(Constants.JWT_USERNAME, loginUser.getUsername());
        claims.put("openId", loginUser.getOpenId());
        claims.put("userId", loginUser.getUserId());
        return createToken(claims);
    }

    /**
     * 验证令牌有效期，相差不足7天，自动刷新缓存
     * 
     * @param loginUser 登录信息
     */
    public void verifyToken(ClientLoginUser loginUser)
    {
        long expireTime = loginUser.getExpireTime();
        long currentTime = System.currentTimeMillis();
        if (expireTime - currentTime <= MILLIS_SEVEN_DAYS)
        {
            refreshToken(loginUser);
        }
    }

    /**
     * 刷新令牌有效期
     * 
     * @param loginUser 登录信息
     */
    public void refreshToken(ClientLoginUser loginUser)
    {
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + expireTime * MILLIS_MINUTE);
        String userKey = getClientTokenKey(loginUser.getToken());
        redisCache.setCacheObject(userKey, loginUser, expireTime, TimeUnit.MINUTES);
    }

    /**
     * 设置用户代理信息
     * 
     * @param loginUser 登录信息
     */
    public void setUserAgent(ClientLoginUser loginUser)
    {
        HttpServletRequest request = ServletUtils.getRequest();
        if (request != null)
        {
            String userAgent = request.getHeader("User-Agent");
            String ip = IpUtils.getIpAddr();
            loginUser.setIpaddr(ip);
            loginUser.setLoginLocation(AddressUtils.getRealAddressByIP(ip));
            
            // 解析用户代理信息（简化处理）
            if (StringUtils.isNotEmpty(userAgent))
            {
                if (userAgent.contains("MicroMessenger"))
                {
                    loginUser.setBrowser("微信小程序");
                }
                else
                {
                    loginUser.setBrowser("Unknown");
                }
                
                if (userAgent.contains("iPhone"))
                {
                    loginUser.setOs("iOS");
                }
                else if (userAgent.contains("Android"))
                {
                    loginUser.setOs("Android");
                }
                else
                {
                    loginUser.setOs("Unknown");
                }
            }
        }
    }

    /**
     * 从数据声明生成令牌
     *
     * @param claims 数据声明
     * @return 令牌
     */
    private String createToken(Map<String, Object> claims)
    {
        String token = Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, secret).compact();
        return token;
    }

    /**
     * 从令牌中获取数据声明
     *
     * @param token 令牌
     * @return 数据声明
     */
    private Claims parseToken(String token)
    {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 从令牌中获取用户名
     *
     * @param token 令牌
     * @return 用户名
     */
    public String getUsernameFromToken(String token)
    {
        Claims claims = parseToken(token);
        return claims.getSubject();
    }

    /**
     * 获取请求token
     *
     * @param request
     * @return token
     */
    private String getToken(HttpServletRequest request)
    {
        String token = request.getHeader(header);
        if (StringUtils.isNotEmpty(token) && token.startsWith(Constants.TOKEN_PREFIX))
        {
            token = token.replace(Constants.TOKEN_PREFIX, "");
        }
        return token;
    }

    /**
     * 获取小程序端token缓存key
     */
    private String getClientTokenKey(String uuid)
    {
        return CacheConstants.LOGIN_TOKEN_KEY + "client:" + uuid;
    }
}