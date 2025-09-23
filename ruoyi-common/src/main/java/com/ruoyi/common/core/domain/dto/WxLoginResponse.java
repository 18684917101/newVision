package com.ruoyi.common.core.domain.dto;

/**
 * 微信小程序登录响应
 * 
 * @author ruoyi
 */
public class WxLoginResponse
{
    private String token;

    private Long userId;

    private String openid;

    private String nickname;

    private String phone;

    private Boolean isNewUser;

    public WxLoginResponse()
    {
    }

    public WxLoginResponse(String token, Long userId, String openid, String nickname, String phone, Boolean isNewUser)
    {
        this.token = token;
        this.userId = userId;
        this.openid = openid;
        this.nickname = nickname;
        this.phone = phone;
        this.isNewUser = isNewUser;
    }

    public String getToken()
    {
        return token;
    }

    public void setToken(String token)
    {
        this.token = token;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getOpenid()
    {
        return openid;
    }

    public void setOpenid(String openid)
    {
        this.openid = openid;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public Boolean getIsNewUser()
    {
        return isNewUser;
    }

    public void setIsNewUser(Boolean isNewUser)
    {
        this.isNewUser = isNewUser;
    }

    @Override
    public String toString()
    {
        return "WxLoginResponse{" +
                "token='" + token + '\'' +
                ", userId=" + userId +
                ", openid='" + openid + '\'' +
                ", nickname='" + nickname + '\'' +
                ", phone='" + phone + '\'' +
                ", isNewUser=" + isNewUser +
                '}';
    }
}