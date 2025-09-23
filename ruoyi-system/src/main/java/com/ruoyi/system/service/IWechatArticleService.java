package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.common.core.domain.entity.WechatArticle;

/**
 * 公众号文章Service接口
 * 
 * @author ruoyi
 */
public interface IWechatArticleService 
{
    /**
     * 查询公众号文章
     * 
     * @param articleId 公众号文章主键
     * @return 公众号文章
     */
    WechatArticle selectWechatArticleByArticleId(Long articleId);

    /**
     * 查询公众号文章列表
     * 
     * @param wechatArticle 公众号文章
     * @return 公众号文章集合
     */
    List<WechatArticle> selectWechatArticleList(WechatArticle wechatArticle);

    /**
     * 获取最新的N篇已发布文章
     * 
     * @param limit 限制数量，默认为3
     * @return 公众号文章集合
     */
    List<WechatArticle> selectLatestPublishedArticles(int limit);

    /**
     * 获取最新的3篇已发布文章
     * 
     * @return 公众号文章集合
     */
    List<WechatArticle> selectLatest3Articles();

    /**
     * 新增公众号文章
     * 
     * @param wechatArticle 公众号文章
     * @return 结果
     */
    int insertWechatArticle(WechatArticle wechatArticle);

    /**
     * 修改公众号文章
     * 
     * @param wechatArticle 公众号文章
     * @return 结果
     */
    int updateWechatArticle(WechatArticle wechatArticle);

    /**
     * 批量删除公众号文章
     * 
     * @param articleIds 需要删除的公众号文章主键集合
     * @return 结果
     */
    int deleteWechatArticleByArticleIds(Long[] articleIds);

    /**
     * 删除公众号文章信息
     * 
     * @param articleId 公众号文章主键
     * @return 结果
     */
    int deleteWechatArticleByArticleId(Long articleId);

    /**
     * 检查标题是否唯一
     * 
     * @param wechatArticle 公众号文章
     * @return 结果
     */
    boolean checkTitleUnique(WechatArticle wechatArticle);

    /**
     * 根据分类获取文章数量
     * 
     * @param category 分类
     * @return 文章数量
     */
    int countByCategory(String category);
}