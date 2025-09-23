package com.ruoyi.common.core.domain.dto;

import javax.validation.constraints.NotBlank;

/**
 * 微信小程序登录请求
 * 
 * @author ruoyi
 */
public class WxLoginRequest
{
    @NotBlank(message = "微信授权码不能为空")
    private String code;

    private String username;

    private String phone;

    public WxLoginRequest()
    {
    }

    public WxLoginRequest(String code, String username, String phone)
    {
        this.code = code;
        this.username = username;
        this.phone = phone;
    }

    public String getCode()
    {
        return code;
    }

    public void setCode(String code)
    {
        this.code = code;
    }

    public String getUsername()
    {
        return username;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    @Override
    public String toString()
    {
        return "WxLoginRequest{" +
                "code='" + code + '\'' +
                ", username='" + username + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}