package com.ruoyi.client.config;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import com.ruoyi.client.service.ClientLoginUser;
import com.ruoyi.client.service.ClientTokenService;

/**
 * 小程序端token验证拦截器
 *
 * @author ruoyi
 */
@Component
public class ClientTokenInterceptor implements HandlerInterceptor
{
    private static final Logger log = LoggerFactory.getLogger(ClientTokenInterceptor.class);

    @Autowired
    private ClientTokenService clientTokenService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
    {
        // 登录接口不需要验证token
        String uri = request.getRequestURI();

        // 获取用户信息
        ClientLoginUser loginUser = clientTokenService.getClientLoginUser(request);
//        if (StringUtils.isNull(loginUser))
//        {
//            log.warn("小程序端访问未授权接口: {}", uri);
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return false;
//        }
//
//        // 验证令牌有效期
//        clientTokenService.verifyToken(loginUser);

        // 将用户信息设置到请求属性中，供Controller使用
        request.setAttribute("clientLoginUser", loginUser);

        return true;
    }
}