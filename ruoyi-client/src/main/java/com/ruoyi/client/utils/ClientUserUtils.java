package com.ruoyi.client.utils;

import javax.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.ruoyi.client.service.ClientLoginUser;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import com.ruoyi.common.exception.ServiceException;

/**
 * 小程序端用户工具类
 * 提供便捷的用户信息获取方法
 * 
 * @author ruoyi
 */
public class ClientUserUtils
{
    private static final String CLIENT_LOGIN_USER_ATTR = "clientLoginUser";

    /**
     * 获取当前登录的小程序用户信息
     * 
     * @return ClientLoginUser 登录用户信息，如果未登录返回null
     */
    public static ClientLoginUser getCurrentLoginUser()
    {
        HttpServletRequest request = getRequest();
        if (request != null)
        {
            return (ClientLoginUser) request.getAttribute(CLIENT_LOGIN_USER_ATTR);
        }
        return null;
    }

    /**
     * 获取当前登录的小程序用户信息（强制）
     * 如果用户未登录，会抛出异常
     * 
     * @return ClientLoginUser 登录用户信息
     * @throws ServiceException 如果用户未登录
     */
    public static ClientLoginUser requireCurrentLoginUser()
    {
        ClientLoginUser loginUser = getCurrentLoginUser();
        if (loginUser == null)
        {
            throw new ServiceException("用户未登录或登录已过期");
        }
        return loginUser;
    }

    /**
     * 获取当前用户ID
     * 
     * @return Long 用户ID，未登录返回null
     */
    public static Long getCurrentUserId()
    {
        ClientLoginUser loginUser = getCurrentLoginUser();
        return loginUser != null ? loginUser.getUserId() : null;
    }

    /**
     * 获取当前用户ID（强制）
     * 如果用户未登录，会抛出异常
     * 
     * @return Long 用户ID
     * @throws ServiceException 如果用户未登录
     */
    public static Long requireCurrentUserId()
    {
        ClientLoginUser loginUser = requireCurrentLoginUser();
        return loginUser.getUserId();
    }

    /**
     * 获取当前用户的微信OpenID
     * 
     * @return String OpenID，未登录返回null
     */
    public static String getCurrentOpenId()
    {
        ClientLoginUser loginUser = getCurrentLoginUser();
        return loginUser != null ? loginUser.getOpenId() : null;
    }

    /**
     * 获取当前用户的微信OpenID（强制）
     * 如果用户未登录，会抛出异常
     * 
     * @return String OpenID
     * @throws ServiceException 如果用户未登录
     */
    public static String requireCurrentOpenId()
    {
        ClientLoginUser loginUser = requireCurrentLoginUser();
        return loginUser.getOpenId();
    }

    /**
     * 获取当前用户的客户账户信息
     * 
     * @return CustomerAccount 客户账户信息，未登录返回null
     */
    public static CustomerAccount getCurrentCustomerAccount()
    {
        ClientLoginUser loginUser = getCurrentLoginUser();
        return loginUser != null ? loginUser.getCustomerAccount() : null;
    }

    /**
     * 获取当前用户的客户账户信息（强制）
     * 如果用户未登录，会抛出异常
     * 
     * @return CustomerAccount 客户账户信息
     * @throws ServiceException 如果用户未登录
     */
    public static CustomerAccount requireCurrentCustomerAccount()
    {
        ClientLoginUser loginUser = requireCurrentLoginUser();
        return loginUser.getCustomerAccount();
    }

    /**
     * 获取当前用户的昵称
     * 
     * @return String 用户昵称，未登录返回null
     */
    public static String getCurrentUsername()
    {
        ClientLoginUser loginUser = getCurrentLoginUser();
        return loginUser != null ? loginUser.getUsername() : null;
    }

    /**
     * 获取当前用户的昵称（强制）
     * 如果用户未登录，会抛出异常
     * 
     * @return String 用户昵称
     * @throws ServiceException 如果用户未登录
     */
    public static String requireCurrentUsername()
    {
        ClientLoginUser loginUser = requireCurrentLoginUser();
        return loginUser.getUsername();
    }

    /**
     * 检查当前是否有用户登录
     * 
     * @return boolean true=已登录，false=未登录
     */
    public static boolean isUserLoggedIn()
    {
        return getCurrentLoginUser() != null;
    }

    /**
     * 检查当前用户是否是指定用户
     * 
     * @param userId 要检查的用户ID
     * @return boolean true=是指定用户，false=不是或未登录
     */
    public static boolean isCurrentUser(Long userId)
    {
        Long currentUserId = getCurrentUserId();
        return currentUserId != null && currentUserId.equals(userId);
    }

    /**
     * 检查当前用户是否是指定OpenID的用户
     * 
     * @param openId 要检查的OpenID
     * @return boolean true=是指定OpenID的用户，false=不是或未登录
     */
    public static boolean isCurrentOpenId(String openId)
    {
        String currentOpenId = getCurrentOpenId();
        return currentOpenId != null && currentOpenId.equals(openId);
    }

    /**
     * 获取当前HTTP请求对象
     * 
     * @return HttpServletRequest 当前请求对象
     */
    private static HttpServletRequest getRequest()
    {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }
}