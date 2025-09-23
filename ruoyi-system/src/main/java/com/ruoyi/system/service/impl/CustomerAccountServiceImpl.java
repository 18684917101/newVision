package com.ruoyi.system.service.impl;

import java.util.List;
import javax.validation.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanValidators;
import com.ruoyi.system.mapper.CustomerAccountMapper;
import com.ruoyi.system.service.ICustomerAccountService;

/**
 * 就诊人 业务层处理
 * 
 * @author ruoyi
 */
@Service
public class CustomerAccountServiceImpl implements ICustomerAccountService
{
    private static final Logger log = LoggerFactory.getLogger(CustomerAccountServiceImpl.class);

    @Autowired
    private CustomerAccountMapper customerAccountMapper;

    @Autowired
    protected Validator validator;

    /**
     * 根据条件分页查询就诊人列表
     * 
     * @param customerAccount 就诊人信息
     * @return 就诊人信息集合信息
     */
    @Override
    public List<CustomerAccount> selectCustomerAccountList(CustomerAccount customerAccount)
    {
        return customerAccountMapper.selectCustomerAccountList(customerAccount);
    }

    /**
     * 通过就诊人ID查询就诊人
     * 
     * @param id 就诊人ID
     * @return 就诊人对象信息
     */
    @Override
    public CustomerAccount selectCustomerAccountById(Long id)
    {
        return customerAccountMapper.selectCustomerAccountById(id);
    }

    /**
     * 通过手机号查询就诊人
     * 
     * @param phoneNum 手机号
     * @return 就诊人对象信息
     */
    @Override
    public CustomerAccount selectCustomerAccountByPhoneNum(String phoneNum)
    {
        return customerAccountMapper.selectCustomerAccountByPhoneNum(phoneNum);
    }

    /**
     * 通过微信OpenID查询就诊人
     * 
     * @param wechatOpenid 微信OpenID
     * @return 就诊人对象信息
     */
    @Override
    public CustomerAccount selectCustomerAccountByWechatOpenid(String wechatOpenid)
    {
        return customerAccountMapper.selectCustomerAccountByWechatOpenid(wechatOpenid);
    }

    /**
     * 通过微信OpenID查询就诊人列表
     * 
     * @param wechatOpenid 微信OpenID
     * @return 就诊人信息集合信息
     */
    @Override
    public List<CustomerAccount> selectCustomerAccountListByWechatOpenid(String wechatOpenid)
    {
        return customerAccountMapper.selectCustomerAccountListByWechatOpenid(wechatOpenid);
    }

    /**
     * 通过就诊卡号查询就诊人
     * 
     * @param cardNo 就诊卡号
     * @return 就诊人对象信息
     */
    @Override
    public CustomerAccount selectCustomerAccountByCardNo(String cardNo)
    {
        return customerAccountMapper.selectCustomerAccountByCardNo(cardNo);
    }

    /**
     * 校验手机号是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    @Override
    public boolean checkPhoneNumUnique(CustomerAccount customerAccount)
    {
        Long id = StringUtils.isNull(customerAccount.getId()) ? -1L : customerAccount.getId();
        CustomerAccount info = customerAccountMapper.checkPhoneNumUnique(customerAccount.getPhoneNum());
        if (StringUtils.isNotNull(info) && info.getId().longValue() != id.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验微信OpenID是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    @Override
    public boolean checkWechatOpenidUnique(CustomerAccount customerAccount)
    {
        Long id = StringUtils.isNull(customerAccount.getId()) ? -1L : customerAccount.getId();
        CustomerAccount info = customerAccountMapper.checkWechatOpenidUnique(customerAccount.getWechatOpenid());
        if (StringUtils.isNotNull(info) && info.getId().longValue() != id.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验证件号是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    @Override
    public boolean checkIdNoUnique(CustomerAccount customerAccount)
    {
        Long id = StringUtils.isNull(customerAccount.getId()) ? -1L : customerAccount.getId();
        CustomerAccount info = customerAccountMapper.checkIdNoUnique(customerAccount.getIdType(), customerAccount.getIdNo());
        if (StringUtils.isNotNull(info) && info.getId().longValue() != id.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验就诊卡号是否唯一
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    @Override
    public boolean checkCardNoUnique(CustomerAccount customerAccount)
    {
        Long id = StringUtils.isNull(customerAccount.getId()) ? -1L : customerAccount.getId();
        CustomerAccount info = customerAccountMapper.checkCardNoUnique(customerAccount.getCardNo());
        if (StringUtils.isNotNull(info) && info.getId().longValue() != id.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 新增保存就诊人信息
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    @Override
    @Transactional
    public int insertCustomerAccount(CustomerAccount customerAccount)
    {
        // 设置默认值
        if (customerAccount.getEnabled() == null)
        {
            customerAccount.setEnabled(1);
        }
        if (StringUtils.isEmpty(customerAccount.getIdType()))
        {
            customerAccount.setIdType("ID_CARD");
        }
        
        return customerAccountMapper.insertCustomerAccount(customerAccount);
    }

    /**
     * 修改保存就诊人信息
     * 
     * @param customerAccount 就诊人信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateCustomerAccount(CustomerAccount customerAccount)
    {
        return customerAccountMapper.updateCustomerAccount(customerAccount);
    }

    /**
     * 通过就诊人ID删除就诊人
     * 
     * @param id 就诊人ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteCustomerAccountById(Long id)
    {
        return customerAccountMapper.deleteCustomerAccountById(id);
    }

    /**
     * 批量删除就诊人信息
     * 
     * @param ids 需要删除的就诊人ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteCustomerAccountByIds(Long[] ids)
    {
        return customerAccountMapper.deleteCustomerAccountByIds(ids);
    }

    /**
     * 导入就诊人数据
     * 
     * @param customerAccountList 就诊人数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    public String importCustomerAccount(List<CustomerAccount> customerAccountList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(customerAccountList) || customerAccountList.size() == 0)
        {
            throw new ServiceException("导入就诊人数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (CustomerAccount customerAccount : customerAccountList)
        {
            try
            {
                // 验证是否存在这个就诊人（根据手机号）
                CustomerAccount existAccount = null;
                if (StringUtils.isNotEmpty(customerAccount.getPhoneNum()))
                {
                    existAccount = customerAccountMapper.selectCustomerAccountByPhoneNum(customerAccount.getPhoneNum());
                }
                
                if (StringUtils.isNull(existAccount))
                {
                    BeanValidators.validateWithException(validator, customerAccount);
                    customerAccount.setCreateBy(operName);
                    customerAccount.setEnabled(1);
                    customerAccountMapper.insertCustomerAccount(customerAccount);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、就诊人 " + customerAccount.getAccountName() + " 导入成功");
                }
                else if (isUpdateSupport)
                {
                    BeanValidators.validateWithException(validator, customerAccount);
                    customerAccount.setId(existAccount.getId());
                    customerAccount.setUpdateBy(operName);
                    customerAccountMapper.updateCustomerAccount(customerAccount);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、就诊人 " + customerAccount.getAccountName() + " 更新成功");
                }
                else
                {
                    failureNum++;
                    failureMsg.append("<br/>" + failureNum + "、就诊人 " + customerAccount.getAccountName() + " 已存在");
                }
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、就诊人 " + customerAccount.getAccountName() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}