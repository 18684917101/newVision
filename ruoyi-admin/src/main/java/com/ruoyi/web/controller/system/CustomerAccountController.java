package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.CustomerAccount;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ICustomerAccountService;

/**
 * 就诊人信息
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/customer")
public class CustomerAccountController extends BaseController
{
    @Autowired
    private ICustomerAccountService customerAccountService;

    /**
     * 获取就诊人列表
     */
    @PreAuthorize("@ss.hasPermi('system:customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(CustomerAccount customerAccount)
    {
        startPage();
        List<CustomerAccount> list = customerAccountService.selectCustomerAccountList(customerAccount);
        return getDataTable(list);
    }

    @Log(title = "就诊人管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('system:customer:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, CustomerAccount customerAccount)
    {
        List<CustomerAccount> list = customerAccountService.selectCustomerAccountList(customerAccount);
        ExcelUtil<CustomerAccount> util = new ExcelUtil<CustomerAccount>(CustomerAccount.class);
        util.exportExcel(response, list, "就诊人数据");
    }

    @Log(title = "就诊人管理", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('system:customer:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<CustomerAccount> util = new ExcelUtil<CustomerAccount>(CustomerAccount.class);
        List<CustomerAccount> customerAccountList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = customerAccountService.importCustomerAccount(customerAccountList, updateSupport, operName);
        return success(message);
    }

    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<CustomerAccount> util = new ExcelUtil<CustomerAccount>(CustomerAccount.class);
        util.importTemplateExcel(response, "就诊人数据");
    }

    /**
     * 根据就诊人编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:customer:query')")
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        AjaxResult ajax = AjaxResult.success();
        if (StringUtils.isNotNull(id))
        {
            CustomerAccount customerAccount = customerAccountService.selectCustomerAccountById(id);
            ajax.put(AjaxResult.DATA_TAG, customerAccount);
        }
        return ajax;
    }

    /**
     * 新增就诊人
     */
    @PreAuthorize("@ss.hasPermi('system:customer:add')")
    @Log(title = "就诊人管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody CustomerAccount customerAccount)
    {
        // 校验手机号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getPhoneNum()) && !customerAccountService.checkPhoneNumUnique(customerAccount))
        {
            return error("新增就诊人'" + customerAccount.getAccountName() + "'失败，手机号已存在");
        }
        
        // 校验微信OpenID唯一性
        if (StringUtils.isNotEmpty(customerAccount.getWechatOpenid()) && !customerAccountService.checkWechatOpenidUnique(customerAccount))
        {
            return error("新增就诊人'" + customerAccount.getAccountName() + "'失败，微信账号已绑定");
        }
        
        // 校验证件号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getIdNo()) && !customerAccountService.checkIdNoUnique(customerAccount))
        {
            return error("新增就诊人'" + customerAccount.getAccountName() + "'失败，证件号已存在");
        }
        
        // 校验就诊卡号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getCardNo()) && !customerAccountService.checkCardNoUnique(customerAccount))
        {
            return error("新增就诊人'" + customerAccount.getAccountName() + "'失败，就诊卡号已存在");
        }
        
        customerAccount.setCreateBy(getUsername());
        return toAjax(customerAccountService.insertCustomerAccount(customerAccount));
    }

    /**
     * 修改就诊人
     */
    @PreAuthorize("@ss.hasPermi('system:customer:edit')")
    @Log(title = "就诊人管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody CustomerAccount customerAccount)
    {
        // 校验手机号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getPhoneNum()) && !customerAccountService.checkPhoneNumUnique(customerAccount))
        {
            return error("修改就诊人'" + customerAccount.getAccountName() + "'失败，手机号已存在");
        }
        
        // 校验微信OpenID唯一性
        if (StringUtils.isNotEmpty(customerAccount.getWechatOpenid()) && !customerAccountService.checkWechatOpenidUnique(customerAccount))
        {
            return error("修改就诊人'" + customerAccount.getAccountName() + "'失败，微信账号已绑定");
        }
        
        // 校验证件号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getIdNo()) && !customerAccountService.checkIdNoUnique(customerAccount))
        {
            return error("修改就诊人'" + customerAccount.getAccountName() + "'失败，证件号已存在");
        }
        
        // 校验就诊卡号唯一性
        if (StringUtils.isNotEmpty(customerAccount.getCardNo()) && !customerAccountService.checkCardNoUnique(customerAccount))
        {
            return error("修改就诊人'" + customerAccount.getAccountName() + "'失败，就诊卡号已存在");
        }
        
        customerAccount.setUpdateBy(getUsername());
        return toAjax(customerAccountService.updateCustomerAccount(customerAccount));
    }

    /**
     * 删除就诊人
     */
    @PreAuthorize("@ss.hasPermi('system:customer:remove')")
    @Log(title = "就诊人管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(customerAccountService.deleteCustomerAccountByIds(ids));
    }

    /**
     * 根据手机号查询就诊人
     */
    @PreAuthorize("@ss.hasPermi('system:customer:query')")
    @GetMapping("/phone/{phoneNum}")
    public AjaxResult getByPhoneNum(@PathVariable String phoneNum)
    {
        CustomerAccount customerAccount = customerAccountService.selectCustomerAccountByPhoneNum(phoneNum);
        if (customerAccount != null)
        {
            return success(customerAccount);
        }
        return error("未找到该手机号对应的就诊人");
    }

    /**
     * 根据就诊卡号查询就诊人
     */
    @PreAuthorize("@ss.hasPermi('system:customer:query')")
    @GetMapping("/card/{cardNo}")
    public AjaxResult getByCardNo(@PathVariable String cardNo)
    {
        CustomerAccount customerAccount = customerAccountService.selectCustomerAccountByCardNo(cardNo);
        if (customerAccount != null)
        {
            return success(customerAccount);
        }
        return error("未找到该就诊卡号对应的就诊人");
    }
}