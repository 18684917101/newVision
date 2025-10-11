package com.ruoyi.client.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.client.utils.ClientUserUtils;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ICustomerAccountService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 小程序端用户个人信息管理
 * 演示如何使用 ClientUserUtils 工具类
 * 
 * @author ruoyi
 */
@Api(tags = "小程序端用户个人信息")
@RestController
@RequestMapping("/c/profile")
public class ClientProfileController extends BaseController
{
    @Autowired
    private ICustomerAccountService customerAccountService;

    /**
     * 获取个人信息
     */
    @ApiOperation("获取个人信息")
    @GetMapping
    public AjaxResult getProfile()
    {
        try
        {
            // 使用工具类获取当前用户信息
            CustomerAccount account = ClientUserUtils.requireCurrentCustomerAccount();
            
            return success("获取个人信息成功").put("data", account);
        }
        catch (Exception e)
        {
            return error("获取个人信息失败: " + e.getMessage());
        }
    }

    /**
     * 更新个人信息
     */
    @ApiOperation("更新个人信息")
    @PutMapping
    public AjaxResult updateProfile(@Validated @RequestBody CustomerAccount account)
    {
        try
        {
            // 使用工具类获取当前用户ID，确保只能更新自己的信息
            Long currentUserId = ClientUserUtils.requireCurrentUserId();
            String currentOpenId = ClientUserUtils.requireCurrentOpenId();
            
            // 安全检查：只能更新自己的信息
            if (!currentUserId.equals(account.getId()))
            {
                return error("只能更新自己的个人信息");
            }
            
            // 设置更新信息
            account.setUpdateBy("wx_" + currentOpenId);
            account.setUpdateTime(DateUtils.getNowDate());
            
            // 更新个人信息
            int result = customerAccountService.updateCustomerAccount(account);
            
            if (result > 0)
            {
                return success("更新个人信息成功");
            }
            else
            {
                return error("更新个人信息失败");
            }
        }
        catch (Exception e)
        {
            return error("更新个人信息失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户基本信息（简化版）
     */
    @ApiOperation("获取用户基本信息")
    @GetMapping("/basic")
    public AjaxResult getBasicInfo()
    {
        try
        {
            // 演示工具类的多种用法
            Long userId = ClientUserUtils.requireCurrentUserId();
            String username = ClientUserUtils.requireCurrentUsername();
            String openId = ClientUserUtils.getCurrentOpenId();
            
            return success("获取基本信息成功")
                    .put("userId", userId)
                    .put("username", username)
                    .put("openId", openId)
                    .put("isLoggedIn", ClientUserUtils.isUserLoggedIn());
        }
        catch (Exception e)
        {
            return error("获取基本信息失败: " + e.getMessage());
        }
    }

    /**
     * 检查是否是指定用户（演示用户身份验证）
     */
    @ApiOperation("检查用户身份")
    @GetMapping("/check/{userId}")
    public AjaxResult checkUser(@PathVariable Long userId)
    {
        try
        {
            boolean isCurrentUser = ClientUserUtils.isCurrentUser(userId);
            String currentUsername = ClientUserUtils.getCurrentUsername();
            
            return success("检查完成")
                    .put("isCurrentUser", isCurrentUser)
                    .put("currentUsername", currentUsername)
                    .put("checkUserId", userId);
        }
        catch (Exception e)
        {
            return error("检查失败: " + e.getMessage());
        }
    }
}