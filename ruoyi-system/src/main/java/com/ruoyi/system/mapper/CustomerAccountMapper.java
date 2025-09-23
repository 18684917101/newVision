package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.common.core.domain.entity.CustomerAccount;

/**
 * 就诊人表 数据层
 * 
 * @author ruoyi
 */
public interface CustomerAccountMapper
{
    /**
     * 根据条件分页查询就诊人列表
     * 
     * @param customerAccount 就诊人信息
     * @return 就诊人信息集合信息
     */
    public List<CustomerAccount> selectCustomerAccountList(CustomerAccount customerAccount);

    /**
     * 通过就诊人ID查询就诊人
     * 
     * @param id 就诊人ID
     * @return 就诊人对象信息
     */
    public CustomerAccount selectCustomerAccountById(Long id);

    /**
     * 通过手机号查询就诊人
     * 
     * @param phoneNum 手机号
     * @return 就诊人对象信息
     */
    public CustomerAccount selectCustomerAccountByPhoneNum(String phoneNum);

    /**
     * 通过微信OpenID查询就诊人
     * 
     * @param wechatOpenid 微信OpenID
     * @return 就诊人对象信息
     */
    public CustomerAccount selectCustomerAccountByWechatOpenid(String wechatOpenid);

    /**
     * 通过微信OpenID查询就诊人列表
     * 
     * @param wechatOpenid 微信OpenID
     * @return 就诊人信息集合信息
     */
    public List<CustomerAccount> selectCustomerAccountListByWechatOpenid(String wechatOpenid);

    /**
     * 通过就诊卡号查询就诊人
     * 
     * @param cardNo 就诊卡号
     * @return 就诊人对象信息
     */
    public CustomerAccount selectCustomerAccountByCardNo(String cardNo);

    /**
     * 新增就诊人信息
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    public int insertCustomerAccount(CustomerAccount customerAccount);

    /**
     * 修改就诊人信息
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    public int updateCustomerAccount(CustomerAccount customerAccount);

    /**
     * 通过就诊人ID删除就诊人
     * 
     * @param id 就诊人ID
     * @return 结果
     */
    public int deleteCustomerAccountById(Long id);

    /**
     * 批量删除就诊人信息
     * 
     * @param ids 需要删除的就诊人ID
     * @return 结果
     */
    public int deleteCustomerAccountByIds(Long[] ids);

    /**
     * 校验手机号是否唯一
     * 
     * @param phoneNum 手机号
     * @return 结果
     */
    public CustomerAccount checkPhoneNumUnique(String phoneNum);

    /**
     * 校验微信OpenID是否唯一
     * 
     * @param wechatOpenid 微信OpenID
     * @return 结果
     */
    public CustomerAccount checkWechatOpenidUnique(String wechatOpenid);

    /**
     * 校验证件号是否唯一
     * 
     * @param idType 证件类型
     * @param idNo 证件号
     * @return 结果
     */
    public CustomerAccount checkIdNoUnique(@Param("idType") String idType, @Param("idNo") String idNo);

    /**
     * 校验就诊卡号是否唯一
     * 
     * @param cardNo 就诊卡号
     * @return 结果
     */
    public CustomerAccount checkCardNoUnique(String cardNo);

}