package com.ruoyi.client.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.client.service.ClientLoginUser;
import com.ruoyi.client.utils.ClientUserUtils;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 小程序端测试接口
 * 
 * @author ruoyi
 */
@Api(tags = "小程序端测试")
@RestController
@RequestMapping("/c/test")
public class ClientTestController extends BaseController
{

    /**
     * 测试token验证
     */
    @ApiOperation("测试token验证")
    @GetMapping("/token-verify")
    public AjaxResult testTokenVerify()
    {
        ClientLoginUser loginUser = ClientUserUtils.getCurrentLoginUser();
        if (loginUser != null)
        {
            return success("Token验证成功").put("data", loginUser);
        }
        else
        {
            return error("Token验证失败");
        }
    }

    /**
     * 测试获取当前用户信息
     */
    @ApiOperation("获取当前用户信息")
    @GetMapping("/current-user")
    public AjaxResult getCurrentUser()
    {
        try
        {
            ClientLoginUser loginUser = ClientUserUtils.requireCurrentLoginUser();
            return success("获取用户信息成功").put("data", loginUser);
        }
        catch (Exception e)
        {
            return error("未找到用户信息: " + e.getMessage());
        }
    }

    /**
     * 测试获取当前用户基本信息
     */
    @ApiOperation("获取当前用户基本信息")
    @GetMapping("/user-info")
    public AjaxResult getUserInfo()
    {
        try
        {
            Long userId = ClientUserUtils.requireCurrentUserId();
            String openId = ClientUserUtils.requireCurrentOpenId();
            String username = ClientUserUtils.requireCurrentUsername();
            CustomerAccount account = ClientUserUtils.requireCurrentCustomerAccount();
            
            return success("获取用户基本信息成功")
                    .put("userId", userId)
                    .put("openId", openId)
                    .put("username", username)
                    .put("account", account);
        }
        catch (Exception e)
        {
            return error("获取用户基本信息失败: " + e.getMessage());
        }
    }

    /**
     * 测试检查登录状态
     */
    @ApiOperation("检查登录状态")
    @GetMapping("/login-status")
    public AjaxResult checkLoginStatus()
    {
        boolean isLoggedIn = ClientUserUtils.isUserLoggedIn();
        if (isLoggedIn)
        {
            String username = ClientUserUtils.getCurrentUsername();
            return success("已登录").put("username", username);
        }
        else
        {
            return success("未登录");
        }
    }
}