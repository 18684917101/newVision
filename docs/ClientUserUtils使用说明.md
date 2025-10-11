# ClientUserUtils 使用说明

## 概述

`ClientUserUtils` 是小程序端用户信息工具类，提供了便捷的方法来获取当前登录用户的信息。该工具类依赖于 `ClientTokenInterceptor` 拦截器设置的用户信息。

## 主要功能

### 1. 获取用户信息

```java
// 获取当前登录用户（可能为null）
ClientLoginUser loginUser = ClientUserUtils.getCurrentLoginUser();

// 获取当前登录用户（强制，未登录会抛异常）
ClientLoginUser loginUser = ClientUserUtils.requireCurrentLoginUser();
```

### 2. 获取用户基本信息

```java
// 获取用户ID
Long userId = ClientUserUtils.getCurrentUserId();          // 可能为null
Long userId = ClientUserUtils.requireCurrentUserId();     // 强制，未登录抛异常

// 获取微信OpenID
String openId = ClientUserUtils.getCurrentOpenId();       // 可能为null
String openId = ClientUserUtils.requireCurrentOpenId();   // 强制，未登录抛异常

// 获取用户昵称
String username = ClientUserUtils.getCurrentUsername();   // 可能为null
String username = ClientUserUtils.requireCurrentUsername(); // 强制，未登录抛异常

// 获取客户账户信息
CustomerAccount account = ClientUserUtils.getCurrentCustomerAccount();    // 可能为null
CustomerAccount account = ClientUserUtils.requireCurrentCustomerAccount(); // 强制，未登录抛异常
```

### 3. 登录状态检查

```java
// 检查是否已登录
boolean isLoggedIn = ClientUserUtils.isUserLoggedIn();

// 检查是否是指定用户
boolean isCurrentUser = ClientUserUtils.isCurrentUser(userId);

// 检查是否是指定OpenID的用户
boolean isCurrentOpenId = ClientUserUtils.isCurrentOpenId(openId);
```

## 使用示例

### Controller中的典型使用

```java
@RestController
@RequestMapping("/c/example")
public class ExampleController extends BaseController
{
    @GetMapping("/profile")
    public AjaxResult getProfile()
    {
        try
        {
            // 获取当前用户信息（如果未登录会抛异常）
            CustomerAccount account = ClientUserUtils.requireCurrentCustomerAccount();
            return success("获取个人信息成功").put("data", account);
        }
        catch (Exception e)
        {
            return error("获取个人信息失败: " + e.getMessage());
        }
    }

    @PutMapping("/update")
    public AjaxResult updateSomething(@RequestBody SomeEntity entity)
    {
        // 获取当前用户ID，用于权限检查
        Long currentUserId = ClientUserUtils.requireCurrentUserId();
        
        // 确保只能操作自己的数据
        if (!currentUserId.equals(entity.getUserId()))
        {
            return error("无权限操作");
        }
        
        // ... 业务逻辑
        return success("操作成功");
    }

    @GetMapping("/optional-feature")
    public AjaxResult optionalFeature()
    {
        // 检查登录状态，未登录也能访问但功能受限
        if (ClientUserUtils.isUserLoggedIn())
        {
            String username = ClientUserUtils.getCurrentUsername();
            return success("已登录用户").put("username", username);
        }
        else
        {
            return success("匿名用户，功能受限");
        }
    }
}
```

### Service中的使用

```java
@Service
public class ExampleService
{
    public void doSomething()
    {
        // 在Service层也可以使用
        if (ClientUserUtils.isUserLoggedIn())
        {
            Long userId = ClientUserUtils.getCurrentUserId();
            // ... 基于用户的业务逻辑
        }
    }
}
```

## 方法说明

### 基础方法

| 方法名 | 返回类型 | 描述 | 异常处理 |
|--------|----------|------|----------|
| `getCurrentLoginUser()` | `ClientLoginUser` | 获取当前登录用户 | 未登录返回null |
| `requireCurrentLoginUser()` | `ClientLoginUser` | 获取当前登录用户（强制） | 未登录抛ServiceException |

### 便捷方法

| 方法名 | 返回类型 | 描述 | 异常处理 |
|--------|----------|------|----------|
| `getCurrentUserId()` | `Long` | 获取用户ID | 未登录返回null |
| `requireCurrentUserId()` | `Long` | 获取用户ID（强制） | 未登录抛ServiceException |
| `getCurrentOpenId()` | `String` | 获取微信OpenID | 未登录返回null |
| `requireCurrentOpenId()` | `String` | 获取微信OpenID（强制） | 未登录抛ServiceException |
| `getCurrentUsername()` | `String` | 获取用户昵称 | 未登录返回null |
| `requireCurrentUsername()` | `String` | 获取用户昵称（强制） | 未登录抛ServiceException |
| `getCurrentCustomerAccount()` | `CustomerAccount` | 获取客户账户信息 | 未登录返回null |
| `requireCurrentCustomerAccount()` | `CustomerAccount` | 获取客户账户信息（强制） | 未登录抛ServiceException |

### 检查方法

| 方法名 | 返回类型 | 描述 |
|--------|----------|------|
| `isUserLoggedIn()` | `boolean` | 检查是否已登录 |
| `isCurrentUser(Long userId)` | `boolean` | 检查是否是指定用户 |
| `isCurrentOpenId(String openId)` | `boolean` | 检查是否是指定OpenID的用户 |

## 注意事项

1. **线程安全**: 该工具类基于Spring的RequestContextHolder，是线程安全的。

2. **使用场景**: 只能在Web请求的上下文中使用，不能在定时任务、消息队列处理等非Web环境中使用。

3. **异常处理**: `require*` 系列方法在用户未登录时会抛出 `ServiceException`，需要适当的异常处理。

4. **拦截器依赖**: 该工具类依赖于 `ClientTokenInterceptor` 拦截器设置的用户信息，确保拦截器配置正确。

5. **null检查**: `get*` 系列方法可能返回null，使用前需要进行null检查。

## 最佳实践

1. **推荐使用require*方法**: 在需要用户登录的接口中，推荐使用 `require*` 系列方法，这样可以统一处理未登录的情况。

2. **异常处理**: 在Controller中使用try-catch块处理ServiceException，返回友好的错误信息。

3. **权限检查**: 在操作用户数据前，使用 `isCurrentUser()` 等方法进行权限检查。

4. **可选功能**: 对于可选的登录功能，使用 `isUserLoggedIn()` 检查后再获取用户信息。