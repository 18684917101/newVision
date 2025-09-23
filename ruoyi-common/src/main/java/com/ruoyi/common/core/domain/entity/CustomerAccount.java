package com.ruoyi.common.core.domain.entity;

import java.util.Date;
import javax.validation.constraints.*;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.annotation.Excel.Type;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 就诊人对象 customer_account
 * 
 * @author ruoyi
 */
public class CustomerAccount extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 就诊人ID */
    @Excel(name = "就诊人序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "就诊人编号")
    private Long id;

    /** 姓名 */
    @Excel(name = "姓名")
    private String accountName;

    /** 性别 */
    @Excel(name = "性别", readConverterExp = "M=男,F=女,U=未知")
    private String gender;

    /** 生日 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生日", width = 30, dateFormat = "yyyy-MM-dd")
    private Date birthday;

    /** 就诊卡号 */
    @Excel(name = "就诊卡号")
    private String cardNo;

    /** 证件类型 */
    @Excel(name = "证件类型", readConverterExp = "ID_CARD=身份证,PASSPORT=护照,OTHER=其他")
    private String idType;

    /** 证件号 */
    @Excel(name = "证件号", cellType = ColumnType.TEXT)
    private String idNo;

    /** 手机号 */
    @Excel(name = "手机号", cellType = ColumnType.TEXT)
    private String phoneNum;

    /** 头像URL */
    private String avatar;

    /** 微信OpenID */
    private String wechatOpenid;

    /** 是否启用 */
    @Excel(name = "状态", readConverterExp = "1=启用,0=禁用")
    private Integer enabled;

    public CustomerAccount()
    {

    }

    public CustomerAccount(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    @Xss(message = "姓名不能包含脚本字符")
    @NotBlank(message = "姓名不能为空")
    @Size(min = 0, max = 64, message = "姓名长度不能超过64个字符")
    public String getAccountName()
    {
        return accountName;
    }

    public void setAccountName(String accountName)
    {
        this.accountName = accountName;
    }

    public String getGender()
    {
        return gender;
    }

    public void setGender(String gender)
    {
        this.gender = gender;
    }

    public Date getBirthday()
    {
        return birthday;
    }

    public void setBirthday(Date birthday)
    {
        this.birthday = birthday;
    }

    @Size(min = 0, max = 50, message = "就诊卡号长度不能超过50个字符")
    public String getCardNo()
    {
        return cardNo;
    }

    public void setCardNo(String cardNo)
    {
        this.cardNo = cardNo;
    }

    public String getIdType()
    {
        return idType;
    }

    public void setIdType(String idType)
    {
        this.idType = idType;
    }

    @Size(min = 0, max = 64, message = "证件号长度不能超过64个字符")
    public String getIdNo()
    {
        return idNo;
    }

    public void setIdNo(String idNo)
    {
        this.idNo = idNo;
    }

    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "手机号格式不正确")
    @Size(min = 0, max = 16, message = "手机号长度不能超过16个字符")
    public String getPhoneNum()
    {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum)
    {
        this.phoneNum = phoneNum;
    }

    @Size(min = 0, max = 512, message = "头像URL长度不能超过512个字符")
    public String getAvatar()
    {
        return avatar;
    }

    public void setAvatar(String avatar)
    {
        this.avatar = avatar;
    }

    @Size(min = 0, max = 64, message = "微信OpenID长度不能超过64个字符")
    public String getWechatOpenid()
    {
        return wechatOpenid;
    }

    public void setWechatOpenid(String wechatOpenid)
    {
        this.wechatOpenid = wechatOpenid;
    }

    @NotNull(message = "启用状态不能为空")
    public Integer getEnabled()
    {
        return enabled;
    }

    public void setEnabled(Integer enabled)
    {
        this.enabled = enabled;
    }

    /**
     * 是否启用
     */
    public boolean isEnabled()
    {
        return enabled != null && enabled == 1;
    }

    /**
     * 脱敏显示证件号
     */
    public String getMaskedIdNo()
    {
        if (idNo == null || idNo.length() <= 4)
        {
            return idNo;
        }
        return idNo.substring(0, 4) + "****" + idNo.substring(idNo.length() - 4);
    }

    /**
     * 脱敏显示手机号
     */
    public String getMaskedPhoneNum()
    {
        if (phoneNum == null || phoneNum.length() <= 7)
        {
            return phoneNum;
        }
        return phoneNum.substring(0, 3) + "****" + phoneNum.substring(phoneNum.length() - 4);
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("accountName", getAccountName())
            .append("gender", getGender())
            .append("birthday", getBirthday())
            .append("cardNo", getCardNo())
            .append("idType", getIdType())
            .append("idNo", getIdNo())
            .append("phoneNum", getPhoneNum())
            .append("avatar", getAvatar())
            .append("wechatOpenid", getWechatOpenid())
            .append("enabled", getEnabled())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}