package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.core.domain.entity.WechatArticle;
import com.ruoyi.system.service.IWechatArticleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.validation.annotation.Validated;
import com.ruoyi.common.exception.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 公众号文章Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/wechat/article")
public class WechatArticleController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(WechatArticleController.class);

    @Autowired
    private IWechatArticleService wechatArticleService;

    /**
     * 查询公众号文章列表
     */
    @PreAuthorize("@ss.hasPermi('system:wechat:list')")
    @GetMapping("/list")
    public TableDataInfo list(WechatArticle wechatArticle)
    {
        try {
            startPage();
            List<WechatArticle> list = wechatArticleService.selectWechatArticleList(wechatArticle);
            return getDataTable(list);
        } catch (Exception e) {
            log.error("查询公众号文章列表失败", e);
            throw new ServiceException("查询公众号文章列表失败");
        }
    }

    /**
     * 获取最新的3篇已发布文章（公开接口，无需权限）
     */
    @GetMapping("/latest")
    public AjaxResult getLatestArticles()
    {
        try {
            List<WechatArticle> articles = wechatArticleService.selectLatest3Articles();
            return success(articles);
        } catch (Exception e) {
            log.error("获取最新3篇文章失败", e);
            return error("获取最新文章失败");
        }
    }

    /**
     * 获取最新的N篇已发布文章
     */
    @GetMapping("/latest/{limit}")
    public AjaxResult getLatestArticlesByLimit(@PathVariable("limit") int limit)
    {
        try {
            if (limit <= 0 || limit > 50) {
                return error("文章数量限制应在1-50之间");
            }
            List<WechatArticle> articles = wechatArticleService.selectLatestPublishedArticles(limit);
            return success(articles);
        } catch (Exception e) {
            log.error("获取最新{}篇文章失败", limit, e);
            return error("获取最新文章失败");
        }
    }

    /**
     * 根据分类获取文章数量
     */
    @GetMapping("/count/{category}")
    public AjaxResult getCountByCategory(@PathVariable("category") String category)
    {
        try {
            int count = wechatArticleService.countByCategory(category);
            return success(count);
        } catch (Exception e) {
            log.error("根据分类统计文章数量失败，分类: {}", category, e);
            return error("获取文章数量失败");
        }
    }

    /**
     * 导出公众号文章列表
     */
    @PreAuthorize("@ss.hasPermi('system:wechat:export')")
    @Log(title = "公众号文章", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WechatArticle wechatArticle)
    {
        try {
            List<WechatArticle> list = wechatArticleService.selectWechatArticleList(wechatArticle);
            ExcelUtil<WechatArticle> util = new ExcelUtil<WechatArticle>(WechatArticle.class);
            util.exportExcel(response, list, "公众号文章数据");
        } catch (Exception e) {
            log.error("导出公众号文章列表失败", e);
            throw new ServiceException("导出公众号文章列表失败");
        }
    }

    /**
     * 获取公众号文章详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:wechat:query')")
    @GetMapping(value = "/{articleId}")
    public AjaxResult getInfo(@PathVariable("articleId") Long articleId)
    {
        try {
            return success(wechatArticleService.selectWechatArticleByArticleId(articleId));
        } catch (Exception e) {
            log.error("获取公众号文章详情失败，文章ID: {}", articleId, e);
            return error("获取文章详情失败");
        }
    }

    /**
     * 新增公众号文章
     */
    @PreAuthorize("@ss.hasPermi('system:wechat:add')")
    @Log(title = "公众号文章", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody WechatArticle wechatArticle)
    {
        try {
            if (!wechatArticleService.checkTitleUnique(wechatArticle))
            {
                return error("新增文章'" + wechatArticle.getTitle() + "'失败，文章标题已存在");
            }
            wechatArticle.setCreateBy(getUsername());
            return toAjax(wechatArticleService.insertWechatArticle(wechatArticle));
        } catch (Exception e) {
            log.error("新增公众号文章失败，文章标题: {}", wechatArticle.getTitle(), e);
            return error("新增文章失败");
        }
    }

    /**
     * 修改公众号文章
     */
    @PreAuthorize("@ss.hasPermi('system:wechat:edit')")
    @Log(title = "公众号文章", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody WechatArticle wechatArticle)
    {
        try {
            if (!wechatArticleService.checkTitleUnique(wechatArticle))
            {
                return error("修改文章'" + wechatArticle.getTitle() + "'失败，文章标题已存在");
            }
            wechatArticle.setUpdateBy(getUsername());
            return toAjax(wechatArticleService.updateWechatArticle(wechatArticle));
        } catch (Exception e) {
            log.error("修改公众号文章失败，文章ID: {}", wechatArticle.getArticleId(), e);
            return error("修改文章失败");
        }
    }

    /**
     * 删除公众号文章
     */
    @PreAuthorize("@ss.hasPermi('system:wechat:remove')")
    @Log(title = "公众号文章", businessType = BusinessType.DELETE)
    @DeleteMapping("/{articleIds}")
    public AjaxResult remove(@PathVariable Long[] articleIds)
    {
        try {
            return toAjax(wechatArticleService.deleteWechatArticleByArticleIds(articleIds));
        } catch (Exception e) {
            log.error("删除公众号文章失败，文章ID: {}", java.util.Arrays.toString(articleIds), e);
            return error("删除文章失败");
        }
    }
}