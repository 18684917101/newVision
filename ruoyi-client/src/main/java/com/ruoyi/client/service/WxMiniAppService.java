package com.ruoyi.client.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.StringUtils;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.core.domain.dto.WxCode2SessionResponse;
import com.ruoyi.common.exception.ServiceException;
import java.util.Arrays;

/**
 * 微信小程序API服务
 * 
 * @author ruoyi
 */
@Service

public class WxMiniAppService {

    private static final Logger log = LoggerFactory.getLogger(WxMiniAppService.class);

    @Value("${wx.miniapp.appid}")
    private String appid;

    @Value("${wx.miniapp.secret}")
    private String secret;

    @Value("${wx.miniapp.api-url:https://api.weixin.qq.com}")
    private String apiUrl;

    private final RestTemplate restTemplate;
    
    public WxMiniAppService() {
        this.restTemplate = new RestTemplate();
        
        // 配置JSON消息转换器支持text/plain类型
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
        converter.setSupportedMediaTypes(Arrays.asList(
            MediaType.APPLICATION_JSON,
            MediaType.TEXT_PLAIN,
            new MediaType("application", "*+json")
        ));
        
        restTemplate.getMessageConverters().add(0, converter);
    }

    /**
     * 通过code获取openid和session_key
     * 
     * @param code 微信授权码
     * @return 微信用户信息
     */
    public WxCode2SessionResponse code2Session(String code)
    {
        if (!StringUtils.hasText(code))
        {
            throw new ServiceException("微信授权码不能为空");
        }

        String url = String.format("%s/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
                apiUrl, appid, secret, code);

        try
        {
            WxCode2SessionResponse response = restTemplate.getForObject(url, WxCode2SessionResponse.class);
            
            if (response == null)
            {
                throw new ServiceException("微信API调用失败");
            }

            if (!response.isSuccess())
            {
                throw new ServiceException("微信授权失败: " + response.getErrmsg());
            }

            if (!StringUtils.hasText(response.getOpenid()))
            {
                throw new ServiceException("获取微信用户信息失败");
            }

            return response;
        }
        catch (Exception e)
        {
            log.error("微信API调用异常",e);
            throw new ServiceException("微信API调用异常: " + e.getMessage());
        }
    }

    /**
     * 生成随机昵称
     * 
     * @return 随机昵称
     */
    public String generateRandomNickname()
    {
        return "用户" + System.currentTimeMillis() % 10000;
    }
}