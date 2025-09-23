package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.common.core.domain.entity.WechatArticle;
import org.apache.ibatis.annotations.Param;

/**
 * 公众号文章Mapper接口
 * 
 * @author ruoyi
 */
public interface WechatArticleMapper 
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
     * @param limit 限制数量
     * @return 公众号文章集合
     */
    List<WechatArticle> selectLatestPublishedArticles(@Param("limit") int limit);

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
     * 删除公众号文章
     * 
     * @param articleId 公众号文章主键
     * @return 结果
     */
    int deleteWechatArticleByArticleId(Long articleId);

    /**
     * 批量删除公众号文章
     * 
     * @param articleIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteWechatArticleByArticleIds(Long[] articleIds);

    /**
     * 检查标题是否唯一
     * 
     * @param title 文章标题
     * @return 公众号文章
     */
    WechatArticle checkTitleUnique(@Param("title") String title);

    /**
     * 根据分类查询文章数量
     * 
     * @param category 分类
     * @return 文章数量
     */
    int countByCategory(@Param("category") String category);
}