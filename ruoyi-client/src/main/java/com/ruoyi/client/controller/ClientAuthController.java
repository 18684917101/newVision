package com.ruoyi.client.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.dto.WxLoginRequest;
import com.ruoyi.common.core.domain.dto.WxLoginResponse;
import com.ruoyi.common.core.domain.dto.WxCode2SessionResponse;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.sign.Base64;
import com.ruoyi.client.service.WxMiniAppService;
import com.ruoyi.system.service.ICustomerAccountService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 微信小程序端认证接口
 * 
 * @author ruoyi
 */
@Api(tags = "小程序端认证")
@RestController
@RequestMapping("/c/auth")
public class ClientAuthController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(ClientAuthController.class);

    @Autowired
    private WxMiniAppService wxMiniAppService;

    @Autowired
    private ICustomerAccountService customerAccountService;

    /**
     * 微信小程序登录
     */
    @ApiOperation("微信小程序登录")
    @PostMapping("/wx-login")
    public AjaxResult wxLogin(@Validated @RequestBody WxLoginRequest request)
    {
        try
        {
            // 1. 通过code获取openid
            WxCode2SessionResponse wxResponse = wxMiniAppService.code2Session(request.getCode());
            String openid = wxResponse.getOpenid();

            // 2. 查找现有用户
            CustomerAccount existingUser = customerAccountService.selectCustomerAccountByWechatOpenid(openid);
            
            boolean isNewUser = false;
            CustomerAccount user;

            if (existingUser == null)
            {
                // 3. 创建新用户
                user = new CustomerAccount();
                user.setWechatOpenid(openid);
                
                // 处理昵称：如果没传username，生成随机昵称
                String nickname;
                if (StringUtils.isNotEmpty(request.getUsername()))
                {
                    nickname = request.getUsername();
                }
                else
                {
                    nickname = wxMiniAppService.generateRandomNickname();
                }
                user.setAccountName(nickname);
                
                // 设置手机号
                if (StringUtils.isNotEmpty(request.getPhone()))
                {
                    user.setPhoneNum(request.getPhone());
                }
                
                // 设置默认值
                user.setEnabled(1);
                user.setGender("U"); // 未知
                user.setCreateBy("wx_" + openid);
                user.setCreateTime(DateUtils.getNowDate());
                
                // 保存用户
                customerAccountService.insertCustomerAccount(user);
                isNewUser = true;
            }
            else
            {
                // 4. 更新现有用户信息
                user = existingUser;
                boolean needUpdate = false;
                
                // 如果传了昵称且与现有不同，更新昵称
                if (StringUtils.isNotEmpty(request.getUsername()) && 
                    !request.getUsername().equals(user.getAccountName()))
                {
                    user.setAccountName(request.getUsername());
                    needUpdate = true;
                }
                
                // 如果传了手机号且与现有不同，更新手机号
                if (StringUtils.isNotEmpty(request.getPhone()) && 
                    !request.getPhone().equals(user.getPhoneNum()))
                {
                    user.setPhoneNum(request.getPhone());
                    needUpdate = true;
                }
                
                if (needUpdate)
                {
                    user.setUpdateBy("wx_" + openid);
                    user.setUpdateTime(DateUtils.getNowDate());
                    customerAccountService.updateCustomerAccount(user);
                }
            }

            // 5. 生成JWT token（这里简化处理，实际应该集成JWT）
            String token = generateToken(openid, user.getId());

            // 6. 构建响应
            WxLoginResponse response = new WxLoginResponse();
            response.setToken(token);
            response.setUserId(user.getId());
            response.setOpenid(openid);
            response.setNickname(user.getAccountName());
            response.setPhone(user.getPhoneNum());
            response.setIsNewUser(isNewUser);

            return success(response);
        }
        catch (Exception e)
        {
            log.error("微信小程序登录失败，请求参数：{}", request, e);
            return error("登录失败: " + e.getMessage());
        }
    }

    /**
     * 生成简单的token（实际项目应该使用JWT）
     */
    private String generateToken(String openid, Long userId)
    {
        String payload = openid + ":" + userId + ":" + System.currentTimeMillis();
        return Base64.encode(payload.getBytes());
    }
}