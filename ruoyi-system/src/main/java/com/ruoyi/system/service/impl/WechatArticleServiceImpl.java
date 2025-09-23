package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.WechatArticleMapper;
import com.ruoyi.common.core.domain.entity.WechatArticle;
import com.ruoyi.system.service.IWechatArticleService;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 公众号文章Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class WechatArticleServiceImpl implements IWechatArticleService 
{
    private static final Logger log = LoggerFactory.getLogger(WechatArticleServiceImpl.class);

    @Autowired
    private WechatArticleMapper wechatArticleMapper;

    /**
     * 查询公众号文章
     * 
     * @param articleId 公众号文章主键
     * @return 公众号文章
     */
    @Override
    public WechatArticle selectWechatArticleByArticleId(Long articleId)
    {
        try {
            return wechatArticleMapper.selectWechatArticleByArticleId(articleId);
        } catch (Exception e) {
            log.error("查询公众号文章失败，文章ID: {}", articleId, e);
            throw e;
        }
    }

    /**
     * 查询公众号文章列表
     * 
     * @param wechatArticle 公众号文章
     * @return 公众号文章
     */
    @Override
    public List<WechatArticle> selectWechatArticleList(WechatArticle wechatArticle)
    {
        try {
            return wechatArticleMapper.selectWechatArticleList(wechatArticle);
        } catch (Exception e) {
            log.error("查询公众号文章列表失败", e);
            throw e;
        }
    }

    /**
     * 获取最新的N篇已发布文章
     * 
     * @param limit 限制数量
     * @return 公众号文章集合
     */
    @Override
    public List<WechatArticle> selectLatestPublishedArticles(int limit)
    {
        try {
            if (limit <= 0) {
                limit = 3; // 默认获取3篇
            }
            return wechatArticleMapper.selectLatestPublishedArticles(limit);
        } catch (Exception e) {
            log.error("获取最新{}篇文章失败", limit, e);
            throw e;
        }
    }

    /**
     * 获取最新的3篇已发布文章
     * 
     * @return 公众号文章集合
     */
    @Override
    public List<WechatArticle> selectLatest3Articles()
    {
        try {
            return selectLatestPublishedArticles(3);
        } catch (Exception e) {
            log.error("获取最新3篇文章失败", e);
            throw e;
        }
    }

    /**
     * 新增公众号文章
     * 
     * @param wechatArticle 公众号文章
     * @return 结果
     */
    @Override
    public int insertWechatArticle(WechatArticle wechatArticle)
    {
        try {
            return wechatArticleMapper.insertWechatArticle(wechatArticle);
        } catch (Exception e) {
            log.error("新增公众号文章失败，文章标题: {}", wechatArticle.getTitle(), e);
            throw e;
        }
    }

    /**
     * 修改公众号文章
     * 
     * @param wechatArticle 公众号文章
     * @return 结果
     */
    @Override
    public int updateWechatArticle(WechatArticle wechatArticle)
    {
        try {
            return wechatArticleMapper.updateWechatArticle(wechatArticle);
        } catch (Exception e) {
            log.error("修改公众号文章失败，文章ID: {}", wechatArticle.getArticleId(), e);
            throw e;
        }
    }

    /**
     * 批量删除公众号文章
     * 
     * @param articleIds 需要删除的公众号文章主键
     * @return 结果
     */
    @Override
    public int deleteWechatArticleByArticleIds(Long[] articleIds)
    {
        try {
            return wechatArticleMapper.deleteWechatArticleByArticleIds(articleIds);
        } catch (Exception e) {
            log.error("批量删除公众号文章失败，文章ID: {}", java.util.Arrays.toString(articleIds), e);
            throw e;
        }
    }

    /**
     * 删除公众号文章信息
     * 
     * @param articleId 公众号文章主键
     * @return 结果
     */
    @Override
    public int deleteWechatArticleByArticleId(Long articleId)
    {
        try {
            return wechatArticleMapper.deleteWechatArticleByArticleId(articleId);
        } catch (Exception e) {
            log.error("删除公众号文章失败，文章ID: {}", articleId, e);
            throw e;
        }
    }

    /**
     * 检查标题是否唯一
     * 
     * @param wechatArticle 公众号文章
     * @return 结果
     */
    @Override
    public boolean checkTitleUnique(WechatArticle wechatArticle)
    {
        try {
            Long articleId = StringUtils.isNull(wechatArticle.getArticleId()) ? -1L : wechatArticle.getArticleId();
            WechatArticle info = wechatArticleMapper.checkTitleUnique(wechatArticle.getTitle());
            if (StringUtils.isNotNull(info) && info.getArticleId().longValue() != articleId.longValue())
            {
                return false;
            }
            return true;
        } catch (Exception e) {
            log.error("检查文章标题唯一性失败，标题: {}", wechatArticle.getTitle(), e);
            throw e;
        }
    }

    /**
     * 根据分类获取文章数量
     * 
     * @param category 分类
     * @return 文章数量
     */
    @Override
    public int countByCategory(String category)
    {
        try {
            return wechatArticleMapper.countByCategory(category);
        } catch (Exception e) {
            log.error("根据分类统计文章数量失败，分类: {}", category, e);
            throw e;
        }
    }
}