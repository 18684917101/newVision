# 微信小程序登录接口 - 前端开发文档

## 📝 接口概述

本接口实现微信小程序用户授权登录功能，支持新用户注册和老用户信息更新。

**登录流程：**
1. 前端调用微信授权获取code
2. 将code发送到后端接口
3. 后端通过code换取用户openid
4. 根据openid查找或创建用户
5. 返回登录token和用户信息

---

## 🔗 接口信息

| 项目 | 内容 |
|------|------|
| **接口地址** | `/c/auth/wx-login` |
| **请求方法** | `POST` |
| **Content-Type** | `application/json` |
| **认证方式** | 无需认证 |

---

## 📤 请求参数

### TypeScript 接口定义
```typescript
interface WxLoginRequest {
  code: string;        // 必填：微信授权码
  username?: string;   // 可选：用户昵称
  phone?: string;      // 可选：手机号
}
```

### 参数说明

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| `code` | string | ✅ | 微信授权码，通过`wx.login()`获取 |
| `username` | string | ❌ | 用户昵称，不传则自动生成随机昵称 |
| `phone` | string | ❌ | 用户手机号 |

### 请求示例
```json
{
  "code": "071A2Xb81234567890abcdef",
  "username": "张三",
  "phone": "13812345678"
}
```

---

## 📥 响应数据

### 成功响应

#### TypeScript 接口定义
```typescript
interface WxLoginResponse {
  token: string;       // 访问令牌
  userId: number;      // 用户ID
  openid: string;      // 微信openid
  nickname: string;    // 用户昵称
  phone?: string;      // 手机号（可能为空）
  isNewUser: boolean;  // 是否为新用户
}

interface SuccessResponse {
  code: number;        // 状态码，200为成功
  msg: string;         // 响应消息
  data: WxLoginResponse;
}
```

#### 响应示例
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userId": 1001,
    "openid": "ox_abcdefg1234567890",
    "nickname": "张三",
    "phone": "13812345678",
    "isNewUser": false
  }
}
```

### 失败响应

#### 响应示例
```json
{
  "code": 500,
  "msg": "登录失败: 微信授权码无效"
}
```

---

## 💻 前端调用示例

### 微信小程序端完整示例

```javascript
// 页面JS文件
Page({
  data: {
    userInfo: null,
    hasLogin: false
  },

  /**
   * 微信授权登录
   */
  async wxLogin() {
    try {
      // 1. 获取微信授权码
      const loginRes = await this.getWxCode();
      
      // 2. 获取用户信息（可选）
      const userInfo = await this.getUserProfile();
      
      // 3. 调用登录接口
      const response = await this.callLoginAPI({
        code: loginRes.code,
        username: userInfo?.nickName,
        phone: userInfo?.phoneNumber
      });

      if (response.code === 200) {
        // 4. 保存登录信息
        this.saveLoginInfo(response.data);
        
        // 5. 页面跳转或状态更新
        this.setData({
          hasLogin: true,
          userInfo: response.data
        });
        
        wx.showToast({
          title: response.data.isNewUser ? '注册成功' : '登录成功',
          icon: 'success'
        });
        
        // 跳转到首页
        wx.switchTab({
          url: '/pages/index/index'
        });
      } else {
        throw new Error(response.msg);
      }
    } catch (error) {
      console.error('登录失败:', error);
      wx.showToast({
        title: error.message || '登录失败',
        icon: 'error'
      });
    }
  },

  /**
   * 获取微信授权码
   */
  getWxCode() {
    return new Promise((resolve, reject) => {
      wx.login({
        success: resolve,
        fail: reject
      });
    });
  },

  /**
   * 获取用户信息
   */
  getUserProfile() {
    return new Promise((resolve, reject) => {
      wx.getUserProfile({
        desc: '用于完善用户资料',
        success: resolve,
        fail: (error) => {
          console.warn('用户拒绝授权:', error);
          resolve(null); // 用户拒绝时返回null
        }
      });
    });
  },

  /**
   * 调用登录API
   */
  callLoginAPI(params) {
    return new Promise((resolve, reject) => {
      wx.request({
        url: 'https://your-domain.com/c/auth/wx-login',
        method: 'POST',
        header: {
          'Content-Type': 'application/json'
        },
        data: params,
        success: (res) => {
          if (res.statusCode === 200) {
            resolve(res.data);
          } else {
            reject(new Error(`HTTP ${res.statusCode}`));
          }
        },
        fail: reject
      });
    });
  },

  /**
   * 保存登录信息到本地存储
   */
  saveLoginInfo(loginData) {
    // 保存token
    wx.setStorageSync('token', loginData.token);
    wx.setStorageSync('userId', loginData.userId);
    wx.setStorageSync('userInfo', {
      nickname: loginData.nickname,
      phone: loginData.phone,
      openid: loginData.openid
    });
  }
});
```

### TypeScript版本示例

```typescript
interface LoginData {
  code: string;
  username?: string;
  phone?: string;
}

interface UserInfo {
  nickName: string;
  phoneNumber?: string;
}

class LoginService {
  /**
   * 微信登录主流程
   */
  async login(): Promise<WxLoginResponse> {
    try {
      const code = await this.getWxCode();
      const userInfo = await this.getUserProfile();
      
      const loginData: LoginData = {
        code,
        username: userInfo?.nickName,
        phone: userInfo?.phoneNumber
      };
      
      const response = await this.callLoginAPI(loginData);
      
      if (response.code === 200) {
        this.saveLoginInfo(response.data);
        return response.data;
      } else {
        throw new Error(response.msg);
      }
    } catch (error) {
      console.error('Login failed:', error);
      throw error;
    }
  }

  private getWxCode(): Promise<{ code: string }> {
    return new Promise((resolve, reject) => {
      wx.login({ success: resolve, fail: reject });
    });
  }

  private getUserProfile(): Promise<UserInfo | null> {
    return new Promise((resolve) => {
      wx.getUserProfile({
        desc: '用于完善用户资料',
        success: (res) => resolve(res.userInfo),
        fail: () => resolve(null)
      });
    });
  }

  private callLoginAPI(data: LoginData): Promise<SuccessResponse> {
    return new Promise((resolve, reject) => {
      wx.request({
        url: 'https://your-domain.com/c/auth/wx-login',
        method: 'POST',
        header: { 'Content-Type': 'application/json' },
        data,
        success: (res) => {
          res.statusCode === 200 ? resolve(res.data) : reject(new Error(`HTTP ${res.statusCode}`));
        },
        fail: reject
      });
    });
  }

  private saveLoginInfo(data: WxLoginResponse): void {
    wx.setStorageSync('token', data.token);
    wx.setStorageSync('userId', data.userId);
    wx.setStorageSync('userInfo', {
      nickname: data.nickname,
      phone: data.phone,
      openid: data.openid
    });
  }
}
```

---

## ⚠️ 错误处理

### 常见错误情况

| 错误码 | 错误信息 | 原因 | 解决方案 |
|--------|----------|------|----------|
| 400 | "微信授权码不能为空" | 请求参数缺少code | 检查wx.login()是否成功执行 |
| 500 | "微信授权失败: invalid code" | 授权码无效或过期 | 重新调用wx.login()获取新的code |
| 500 | "微信API调用异常" | 网络问题或微信服务异常 | 稍后重试，检查网络连接 |
| 500 | "登录失败: ..." | 其他业务逻辑错误 | 根据具体错误信息处理 |

### 错误处理最佳实践

```javascript
async function handleLogin() {
  try {
    const result = await wxLogin();
    // 处理成功逻辑
  } catch (error) {
    // 根据错误类型处理
    if (error.message.includes('invalid code')) {
      // 重新获取授权码
      return handleLogin();
    } else if (error.message.includes('网络')) {
      wx.showToast({
        title: '网络异常，请稍后重试',
        icon: 'error'
      });
    } else {
      wx.showToast({
        title: error.message || '登录失败',
        icon: 'error'
      });
    }
  }
}
```

---

## 📋 注意事项

### 1. **授权码有效期**
- 微信授权码`code`只能使用一次，有效期5分钟
- 如果登录失败，需要重新调用`wx.login()`获取新的code

### 2. **用户信息获取**
- `wx.getUserProfile()`需要用户主动触发（如点击按钮）
- 用户可以拒绝授权，此时username和phone为空
- 如果不传username，系统会自动生成随机昵称（格式：用户xxxx）

### 3. **Token使用**
- 登录成功后将token保存到本地存储
- 后续API调用需要在请求头中携带token
- Token格式：`Authorization: Bearer {token}`

### 4. **网络请求配置**
- 确保在微信小程序管理后台配置服务器域名
- 生产环境请使用HTTPS协议
- 建议添加请求超时和重试机制

### 5. **隐私保护**
- 不要在前端日志中输出敏感信息（如openid、token）
- 合理使用用户手机号等隐私信息

---

## 🔄 登录状态管理

### 检查登录状态
```javascript
function checkLoginStatus() {
  const token = wx.getStorageSync('token');
  const userId = wx.getStorageSync('userId');
  
  return !!(token && userId);
}

// 应用启动时检查登录状态
App({
  onLaunch() {
    if (!checkLoginStatus()) {
      // 跳转到登录页面
      wx.navigateTo({
        url: '/pages/login/login'
      });
    }
  }
});
```

### 登出处理
```javascript
function logout() {
  // 清除本地存储
  wx.removeStorageSync('token');
  wx.removeStorageSync('userId');
  wx.removeStorageSync('userInfo');
  
  // 跳转到登录页面
  wx.reLaunch({
    url: '/pages/login/login'
  });
}
```

---

## 📞 技术支持

如有问题，请联系后端开发团队或查看：
- 微信小程序官方文档：https://developers.weixin.qq.com/miniprogram/dev/
- 项目API文档：[内部文档地址]

---

**文档版本：** v1.0  
**最后更新：** 2025-09-19  
**维护人员：** 后端开发团队