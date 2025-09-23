package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.common.core.domain.entity.CustomerAccount;

/**
 * 就诊人 业务层
 * 
 * @author ruoyi
 */
public interface ICustomerAccountService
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
     * 校验手机号是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    public boolean checkPhoneNumUnique(CustomerAccount customerAccount);

    /**
     * 校验微信OpenID是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    public boolean checkWechatOpenidUnique(CustomerAccount customerAccount);

    /**
     * 校验证件号是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    public boolean checkIdNoUnique(CustomerAccount customerAccount);

    /**
     * 校验就诊卡号是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    public boolean checkCardNoUnique(CustomerAccount customerAccount);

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
     * 导入就诊人数据
     * 
     * @param customerAccountList 就诊人数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importCustomerAccount(List<CustomerAccount> customerAccountList, Boolean isUpdateSupport, String operName);

}