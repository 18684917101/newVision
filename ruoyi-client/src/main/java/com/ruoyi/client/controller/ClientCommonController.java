package com.ruoyi.client.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 微信小程序端通用接口
 * 
 * @author ruoyi
 */
@Api(tags = "小程序端通用接口")
@RestController
@RequestMapping("/c/common")
public class ClientCommonController extends BaseController
{
    /**
     * 小程序端健康检查
     */
    @ApiOperation("健康检查")
    @GetMapping("/health")
    public AjaxResult health()
    {
        return success("小程序端服务正常");
    }

    /**
     * 获取系统信息
     */
    @ApiOperation("获取系统信息")
    @GetMapping("/info")
    public AjaxResult getSystemInfo()
    {
        AjaxResult result = AjaxResult.success();
        result.put("systemName", "新视界医院管理系统");
        result.put("version", "1.0.0");
        result.put("apiPrefix", "/c");
        result.put("description", "微信小程序端接口");
        return result;
    }
}