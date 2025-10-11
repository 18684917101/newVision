package com.ruoyi.client.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 小程序端Web配置
 *
 * @author ruoyi
 */
@Configuration
public class ClientWebConfig implements WebMvcConfigurer
{
    @Autowired
    private ClientTokenInterceptor clientTokenInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry)
    {
        // 添加小程序端token验证拦截器
        registry.addInterceptor(clientTokenInterceptor)
                .addPathPatterns("/c/**")
                .excludePathPatterns("/c/auth/wx-login");
    }
}