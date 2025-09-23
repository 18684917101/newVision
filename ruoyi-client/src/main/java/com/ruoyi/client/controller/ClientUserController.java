package com.ruoyi.client.controller;

import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.system.service.ISysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import java.util.List;

/**
 * 微信小程序端用户信息接口
 * 
 * @author ruoyi
 */
@Api(tags = "小程序端用户管理")
@RestController
@RequestMapping("/c/user")
public class ClientUserController extends BaseController
{
    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysDeptService deptService;

    /**
     * 获取用户个人信息
     */
    @ApiOperation("获取用户个人信息")
    @GetMapping("/profile")
    public AjaxResult profile()
    {
        Long userId = getUserId();
        if (userId != null)
        {
            SysUser user = userService.selectUserById(userId);
            if (user != null)
            {
                // 清除敏感信息
                user.setPassword(null);
                user.setDelFlag(null);
                return success(user);
            }
        }
        return error("获取用户信息失败");
    }

    /**
     * 根据用户ID获取用户信息
     */
    @ApiOperation("根据用户ID获取用户信息")
    @GetMapping("/info/{userId}")
    public AjaxResult getUserInfo(@PathVariable Long userId)
    {
        SysUser user = userService.selectUserById(userId);
        if (user != null)
        {
            // 只返回公开信息
            SysUser userInfo = new SysUser();
            userInfo.setUserId(user.getUserId());
            userInfo.setUserName(user.getUserName());
            userInfo.setNickName(user.getNickName());
            userInfo.setAvatar(user.getAvatar());
            userInfo.setCreateTime(user.getCreateTime());
            return success(userInfo);
        }
        return error("用户不存在");
    }

    /**
     * 更新用户个人信息
     */
    @ApiOperation("更新用户个人信息")
    @PostMapping("/update")
    public AjaxResult updateProfile(@RequestBody SysUser user)
    {
        // 只允许更新部分字段
        SysUser currentUser = userService.selectUserById(getUserId());
        if (currentUser == null)
        {
            return error("用户不存在");
        }

        // 只更新允许的字段
        currentUser.setNickName(user.getNickName());
        currentUser.setEmail(user.getEmail());
        currentUser.setPhonenumber(user.getPhonenumber());
        currentUser.setSex(user.getSex());
        currentUser.setUpdateBy(getUsername());

        return toAjax(userService.updateUserProfile(currentUser));
    }

    /**
     * 更新用户头像
     */
    @ApiOperation("更新用户头像")
    @PostMapping("/avatar")
    public AjaxResult updateAvatar(@RequestBody SysUser user)
    {
        Long userId = getUserId();
        if (userId != null && user.getAvatar() != null)
        {
            boolean result = userService.updateUserAvatar(userId, user.getAvatar());
            if (result)
            {
                return success("头像更新成功");
            }
        }
        return error("头像更新失败");
    }

    @ApiOperation("获取科室列表")
    @GetMapping("/list")
    public AjaxResult list(SysDept dept)
    {
        List<SysDept> depts = deptService.selectDeptList(dept);
        return success(depts);
    }
}