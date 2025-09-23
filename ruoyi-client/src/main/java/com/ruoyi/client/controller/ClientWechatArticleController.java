package com.ruoyi.client.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.WechatArticle;
import com.ruoyi.system.service.IWechatArticleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 小程序端公众号文章Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/c/wechat/article")
public class ClientWechatArticleController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(ClientWechatArticleController.class);

    @Autowired
    private IWechatArticleService wechatArticleService;

    /**
     * 获取最新的3篇已发布文章
     * 小程序端公开接口，无需权限验证
     */
    @GetMapping("/latest")
    public AjaxResult getLatestArticles()
    {
        try {
            List<WechatArticle> articles = wechatArticleService.selectLatest3Articles();
            // 为小程序端精简返回数据，去掉content字段以减少传输量
            articles.forEach(article -> article.setContent(null));
            return success(articles);
        } catch (Exception e) {
            log.error("小程序端获取最新3篇文章失败", e);
            return error("获取最新文章失败，请稍后重试");
        }
    }

    /**
     * 获取最新的N篇已发布文章
     * 限制小程序端最多获取20篇，避免数据量过大
     */
    @GetMapping("/latest/{limit}")
    public AjaxResult getLatestArticlesByLimit(@PathVariable("limit") int limit)
    {
        try {
            if (limit <= 0 || limit > 20) {
                return error("文章数量限制应在1-20之间");
            }
            List<WechatArticle> articles = wechatArticleService.selectLatestPublishedArticles(limit);
            // 为小程序端精简返回数据
            articles.forEach(article -> article.setContent(null));
            return success(articles);
        } catch (Exception e) {
            log.error("小程序端获取最新{}篇文章失败", limit, e);
            return error("获取最新文章失败，请稍后重试");
        }
    }

    /**
     * 根据分类获取文章数量
     * 小程序端可用于统计显示
     */
    @GetMapping("/count/{category}")
    public AjaxResult getCountByCategory(@PathVariable("category") String category)
    {
        try {
            // 验证分类参数
            if (!"HEALTH".equals(category) && !"NOTICE".equals(category) && 
                !"SERVICE".equals(category) && !"OTHER".equals(category)) {
                return error("无效的文章分类");
            }
            
            int count = wechatArticleService.countByCategory(category);
            return success(count);
        } catch (Exception e) {
            log.error("小程序端根据分类统计文章数量失败，分类: {}", category, e);
            return error("获取文章数量失败，请稍后重试");
        }
    }

    /**
     * 获取文章详细信息
     * 小程序端查看文章详情
     */
    @GetMapping("/{articleId}")
    public AjaxResult getArticleDetail(@PathVariable("articleId") Long articleId)
    {
        try {
            if (articleId == null || articleId <= 0) {
                return error("无效的文章ID");
            }
            
            WechatArticle article = wechatArticleService.selectWechatArticleByArticleId(articleId);
            if (article == null) {
                return error("文章不存在");
            }
            
            // 只返回已发布的文章
            if (article.getStatus() != 1) {
                return error("文章暂未发布");
            }
            
            return success(article);
        } catch (Exception e) {
            log.error("小程序端获取文章详情失败，文章ID: {}", articleId, e);
            return error("获取文章详情失败，请稍后重试");
        }
    }

    /**
     * 根据分类获取文章列表
     * 小程序端按分类浏览文章
     */
    @GetMapping("/category/{category}")
    public AjaxResult getArticlesByCategory(@PathVariable("category") String category)
    {
        try {
            // 验证分类参数
            if (!"HEALTH".equals(category) && !"NOTICE".equals(category) && 
                !"SERVICE".equals(category) && !"OTHER".equals(category)) {
                return error("无效的文章分类");
            }
            
            WechatArticle queryParam = new WechatArticle();
            queryParam.setCategory(category);
            queryParam.setStatus(1); // 只查询已发布的文章
            
            List<WechatArticle> articles = wechatArticleService.selectWechatArticleList(queryParam);
            // 为小程序端精简返回数据
            articles.forEach(article -> article.setContent(null));
            
            return success(articles);
        } catch (Exception e) {
            log.error("小程序端根据分类获取文章列表失败，分类: {}", category, e);
            return error("获取文章列表失败，请稍后重试");
        }
    }

    /**
     * 获取所有文章分类统计
     * 小程序端首页展示各分类文章数量
     */
    @GetMapping("/category/stats")
    public AjaxResult getCategoryStats()
    {
        try {
            int healthCount = wechatArticleService.countByCategory("HEALTH");
            int noticeCount = wechatArticleService.countByCategory("NOTICE");
            int serviceCount = wechatArticleService.countByCategory("SERVICE");
            int otherCount = wechatArticleService.countByCategory("OTHER");
            
            // 构建统计结果
            java.util.Map<String, Object> stats = new java.util.HashMap<>();
            stats.put("HEALTH", healthCount);
            stats.put("NOTICE", noticeCount);
            stats.put("SERVICE", serviceCount);
            stats.put("OTHER", otherCount);
            stats.put("total", healthCount + noticeCount + serviceCount + otherCount);
            
            return success(stats);
        } catch (Exception e) {
            log.error("小程序端获取文章分类统计失败", e);
            return error("获取分类统计失败，请稍后重试");
        }
    }
}