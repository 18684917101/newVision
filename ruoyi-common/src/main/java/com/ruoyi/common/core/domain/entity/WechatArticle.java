package com.ruoyi.common.core.domain.entity;

import java.util.Date;
import javax.validation.constraints.*;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.annotation.Excel.Type;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.xss.Xss;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 公众号文章对象 wechat_article
 * 
 * @author ruoyi
 */
public class WechatArticle extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文章ID */
    @Excel(name = "文章序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "文章编号")
    private Long articleId;

    /** 文章标题 */
    @Excel(name = "文章标题")
    private String title;

    /** 文章作者 */
    @Excel(name = "作者")
    private String author;

    /** 文章摘要 */
    @Excel(name = "摘要")
    private String summary;

    /** 文章内容 */
    private String content;

    /** 封面图片URL */
    private String coverImage;

    /** 原文链接 */
    @Excel(name = "原文链接")
    private String originalUrl;

    /** 发布时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发布时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date publishTime;

    /** 阅读数 */
    @Excel(name = "阅读数", cellType = ColumnType.NUMERIC)
    private Long readCount;

    /** 点赞数 */
    @Excel(name = "点赞数", cellType = ColumnType.NUMERIC)
    private Long likeCount;

    /** 文章分类 */
    @Excel(name = "分类", readConverterExp = "HEALTH=健康资讯,NOTICE=医院公告,SERVICE=服务介绍,OTHER=其他")
    private String category;

    /** 排序 */
    @Excel(name = "排序", cellType = ColumnType.NUMERIC)
    private Integer orderNum;

    /** 状态 */
    @Excel(name = "状态", readConverterExp = "1=已发布,0=草稿")
    private Integer status;

    public WechatArticle()
    {

    }

    public WechatArticle(Long articleId)
    {
        this.articleId = articleId;
    }

    public Long getArticleId()
    {
        return articleId;
    }

    public void setArticleId(Long articleId)
    {
        this.articleId = articleId;
    }

    @Xss(message = "文章标题不能包含脚本字符")
    @NotBlank(message = "文章标题不能为空")
    @Size(min = 0, max = 255, message = "文章标题长度不能超过255个字符")
    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    @Xss(message = "作者不能包含脚本字符")
    @Size(min = 0, max = 64, message = "作者长度不能超过64个字符")
    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    @Xss(message = "摘要不能包含脚本字符")
    @Size(min = 0, max = 500, message = "摘要长度不能超过500个字符")
    public String getSummary()
    {
        return summary;
    }

    public void setSummary(String summary)
    {
        this.summary = summary;
    }

    @Xss(message = "文章内容不能包含脚本字符")
    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    @Size(min = 0, max = 512, message = "封面图片URL长度不能超过512个字符")
    public String getCoverImage()
    {
        return coverImage;
    }

    public void setCoverImage(String coverImage)
    {
        this.coverImage = coverImage;
    }

    @Size(min = 0, max = 512, message = "原文链接长度不能超过512个字符")
    public String getOriginalUrl()
    {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl)
    {
        this.originalUrl = originalUrl;
    }

    public Date getPublishTime()
    {
        return publishTime;
    }

    public void setPublishTime(Date publishTime)
    {
        this.publishTime = publishTime;
    }

    @Min(value = 0, message = "阅读数不能小于0")
    public Long getReadCount()
    {
        return readCount;
    }

    public void setReadCount(Long readCount)
    {
        this.readCount = readCount;
    }

    @Min(value = 0, message = "点赞数不能小于0")
    public Long getLikeCount()
    {
        return likeCount;
    }

    public void setLikeCount(Long likeCount)
    {
        this.likeCount = likeCount;
    }

    public String getCategory()
    {
        return category;
    }

    public void setCategory(String category)
    {
        this.category = category;
    }

    @Min(value = 0, message = "排序不能小于0")
    public Integer getOrderNum()
    {
        return orderNum;
    }

    public void setOrderNum(Integer orderNum)
    {
        this.orderNum = orderNum;
    }

    @NotNull(message = "文章状态不能为空")
    public Integer getStatus()
    {
        return status;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("articleId", getArticleId())
            .append("title", getTitle())
            .append("author", getAuthor())
            .append("summary", getSummary())
            .append("content", getContent())
            .append("coverImage", getCoverImage())
            .append("originalUrl", getOriginalUrl())
            .append("publishTime", getPublishTime())
            .append("readCount", getReadCount())
            .append("likeCount", getLikeCount())
            .append("category", getCategory())
            .append("orderNum", getOrderNum())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}