package com.ruoyi.common.core.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 微信code2session接口响应
 * 
 * @author ruoyi
 */
public class WxCode2SessionResponse
{
    private String openid;
    
    @JsonProperty("session_key")
    private String sessionKey;
    
    private String unionid;
    
    private Integer errcode;
    
    private String errmsg;

    public WxCode2SessionResponse()
    {
    }

    public String getOpenid()
    {
        return openid;
    }

    public void setOpenid(String openid)
    {
        this.openid = openid;
    }

    public String getSessionKey()
    {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey)
    {
        this.sessionKey = sessionKey;
    }

    public String getUnionid()
    {
        return unionid;
    }

    public void setUnionid(String unionid)
    {
        this.unionid = unionid;
    }

    public Integer getErrcode()
    {
        return errcode;
    }

    public void setErrcode(Integer errcode)
    {
        this.errcode = errcode;
    }

    public String getErrmsg()
    {
        return errmsg;
    }

    public void setErrmsg(String errmsg)
    {
        this.errmsg = errmsg;
    }

    public boolean isSuccess()
    {
        return errcode == null || errcode == 0;
    }

    @Override
    public String toString()
    {
        return "WxCode2SessionResponse{" +
                "openid='" + openid + '\'' +
                ", sessionKey='" + sessionKey + '\'' +
                ", unionid='" + unionid + '\'' +
                ", errcode=" + errcode +
                ", errmsg='" + errmsg + '\'' +
                '}';
    }
}