package com.ruoyi.client.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.service.ICustomerAccountService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * 微信小程序端就诊人接口
 * 
 * @author ruoyi
 */
@Api(tags = "小程序端就诊人管理")
@RestController
@RequestMapping("/c/customer")
public class ClientCustomerController extends BaseController
{
    @Autowired
    private ICustomerAccountService customerAccountService;

    /**
     * 获取当前用户绑定的就诊人列表
     */
    @ApiOperation("获取我的就诊人列表")
    @GetMapping("/my")
    public AjaxResult getMyCustomers()
    {
        // TODO: 根据当前登录用户的微信OpenID查询绑定的就诊人
        // 这里需要实现微信登录后获取用户OpenID的逻辑
        String currentOpenId = getCurrentUserOpenId();
        if (StringUtils.isEmpty(currentOpenId))
        {
            return error("请先进行微信授权登录");
        }
        
        // 查询该微信账号绑定的就诊人
        CustomerAccount queryParam = new CustomerAccount();
        queryParam.setWechatOpenid(currentOpenId);
        List<CustomerAccount> customerList = customerAccountService.selectCustomerAccountList(queryParam);
        
        // 脱敏处理
        for (CustomerAccount customer : customerList)
        {
            customer.setIdNo(customer.getMaskedIdNo());
            customer.setPhoneNum(customer.getMaskedPhoneNum());
        }
        
        return success(customerList);
    }

    /**
     * 获取就诊人详细信息
     */
    @ApiOperation("获取就诊人详情")
    @GetMapping("/{id}")
    public AjaxResult getCustomerInfo(@ApiParam("就诊人ID") @PathVariable Long id)
    {
        CustomerAccount customerAccount = customerAccountService.selectCustomerAccountById(id);
        if (customerAccount != null)
        {
            // 验证该就诊人是否属于当前用户
            String currentOpenId = getCurrentUserOpenId();
            if (!currentOpenId.equals(customerAccount.getWechatOpenid()))
            {
                return error("无权访问该就诊人信息");
            }
            
            // 脱敏处理
            customerAccount.setIdNo(customerAccount.getMaskedIdNo());
            customerAccount.setPhoneNum(customerAccount.getMaskedPhoneNum());
            
            return success(customerAccount);
        }
        return error("就诊人不存在");
    }

    /**
     * 新增就诊人
     */
    @ApiOperation("添加就诊人")
    @PostMapping
    public AjaxResult add(@Validated @RequestBody CustomerAccount customerAccount)
    {
        // 设置当前用户的微信OpenID
        String currentOpenId = getCurrentUserOpenId();
        if (StringUtils.isEmpty(currentOpenId))
        {
            return error("请先进行微信授权登录");
        }
        customerAccount.setWechatOpenid(currentOpenId);
        
        // 校验手机号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getPhoneNum()) && !customerAccountService.checkPhoneNumUnique(customerAccount))
        {
            return error("该手机号已被其他就诊人使用");
        }
        
        // 校验证件号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getIdNo()) && !customerAccountService.checkIdNoUnique(customerAccount))
        {
            return error("该证件号已被其他就诊人使用");
        }
        
        // 校验就诊卡号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getCardNo()) && !customerAccountService.checkCardNoUnique(customerAccount))
        {
            return error("该就诊卡号已被使用");
        }
        
        customerAccount.setCreateBy("小程序用户");
        int result = customerAccountService.insertCustomerAccount(customerAccount);
        
        if (result > 0)
        {
            return success("就诊人添加成功");
        }
        return error("就诊人添加失败");
    }

    /**
     * 修改就诊人信息
     */
    @ApiOperation("修改就诊人信息")
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody CustomerAccount customerAccount)
    {
        // 验证该就诊人是否属于当前用户
        CustomerAccount existCustomer = customerAccountService.selectCustomerAccountById(customerAccount.getId());
        if (existCustomer == null)
        {
            return error("就诊人不存在");
        }
        
        String currentOpenId = getCurrentUserOpenId();
        if (!currentOpenId.equals(existCustomer.getWechatOpenid()))
        {
            return error("无权修改该就诊人信息");
        }
        
        // 校验唯一性
        if (StringUtils.isNotEmpty(customerAccount.getPhoneNum()) && !customerAccountService.checkPhoneNumUnique(customerAccount))
        {
            return error("该手机号已被其他就诊人使用");
        }
        
        if (StringUtils.isNotEmpty(customerAccount.getIdNo()) && !customerAccountService.checkIdNoUnique(customerAccount))
        {
            return error("该证件号已被其他就诊人使用");
        }
        
        if (StringUtils.isNotEmpty(customerAccount.getCardNo()) && !customerAccountService.checkCardNoUnique(customerAccount))
        {
            return error("该就诊卡号已被使用");
        }
        
        customerAccount.setUpdateBy("小程序用户");
        int result = customerAccountService.updateCustomerAccount(customerAccount);
        
        if (result > 0)
        {
            return success("就诊人信息修改成功");
        }
        return error("就诊人信息修改失败");
    }

    /**
     * 删除就诊人
     */
    @ApiOperation("删除就诊人")
    @DeleteMapping("/{id}")
    public AjaxResult remove(@ApiParam("就诊人ID") @PathVariable Long id)
    {
        // 验证该就诊人是否属于当前用户
        CustomerAccount existCustomer = customerAccountService.selectCustomerAccountById(id);
        if (existCustomer == null)
        {
            return error("就诊人不存在");
        }
        
        String currentOpenId = getCurrentUserOpenId();
        if (!currentOpenId.equals(existCustomer.getWechatOpenid()))
        {
            return error("无权删除该就诊人");
        }
        
        int result = customerAccountService.deleteCustomerAccountById(id);
        
        if (result > 0)
        {
            return success("就诊人删除成功");
        }
        return error("就诊人删除失败");
    }

    /**
     * 根据手机号查询就诊人（用于快速添加）
     */
    @ApiOperation("根据手机号查询就诊人")
    @GetMapping("/phone/{phoneNum}")
    public AjaxResult getByPhoneNum(@ApiParam("手机号") @PathVariable String phoneNum)
    {
        CustomerAccount customerAccount = customerAccountService.selectCustomerAccountByPhoneNum(phoneNum);
        if (customerAccount != null)
        {
            // 只返回基本信息，用于快速填充表单
            CustomerAccount result = new CustomerAccount();
            result.setAccountName(customerAccount.getAccountName());
            result.setGender(customerAccount.getGender());
            result.setBirthday(customerAccount.getBirthday());
            result.setPhoneNum(customerAccount.getMaskedPhoneNum());
            return success(result);
        }
        return error("未找到该手机号对应的就诊人");
    }

    /**
     * 根据就诊卡号查询就诊人（用于快速添加）
     */
    @ApiOperation("根据就诊卡号查询就诊人")
    @GetMapping("/card/{cardNo}")
    public AjaxResult getByCardNo(@ApiParam("就诊卡号") @PathVariable String cardNo)
    {
        CustomerAccount customerAccount = customerAccountService.selectCustomerAccountByCardNo(cardNo);
        if (customerAccount != null)
        {
            // 只返回基本信息，用于快速填充表单
            CustomerAccount result = new CustomerAccount();
            result.setAccountName(customerAccount.getAccountName());
            result.setGender(customerAccount.getGender());
            result.setBirthday(customerAccount.getBirthday());
            result.setCardNo(customerAccount.getCardNo());
            return success(result);
        }
        return error("未找到该就诊卡号对应的就诊人");
    }

    /**
     * 获取当前用户的微信OpenID
     * TODO: 实现微信登录逻辑，这里暂时返回模拟数据
     */
    private String getCurrentUserOpenId()
    {
        // 这里应该从SecurityContext或Session中获取当前登录用户的OpenID
        // 目前返回模拟数据，实际项目中需要实现微信登录
        return "temp_openid_123";
    }
}