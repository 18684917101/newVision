-- 公众号文章表
drop table if exists wechat_article;
create table wechat_article (
  article_id            bigint(20)      not null auto_increment    comment '文章ID',
  title                 varchar(255)    not null                   comment '文章标题',
  author                varchar(64)                                comment '文章作者',
  summary               varchar(500)                               comment '文章摘要',
  content               longtext                                   comment '文章内容',
  cover_image           varchar(512)                               comment '封面图片URL',
  original_url          varchar(512)                               comment '原文链接',
  publish_time          datetime                                   comment '发布时间',
  read_count            bigint(20)      default 0                  comment '阅读数',
  like_count            bigint(20)      default 0                  comment '点赞数',
  category              varchar(50)     default 'OTHER'            comment '文章分类（HEALTH健康资讯 NOTICE医院公告 SERVICE服务介绍 OTHER其他）',
  order_num             int(4)          default 0                  comment '显示顺序',
  status                tinyint(1)      default 1                  comment '状态（1已发布 0草稿）',
  remark                varchar(500)                               comment '备注',
  create_by             varchar(64)                                comment '创建者',
  create_time           datetime                                   comment '创建时间',
  update_by             varchar(64)                                comment '更新者',
  update_time           datetime                                   comment '更新时间',
  primary key (article_id)
) engine=innodb auto_increment=1 comment = '公众号文章表';

-- 创建索引
create index idx_wechat_article_title on wechat_article (title);
create index idx_wechat_article_author on wechat_article (author);
create index idx_wechat_article_category on wechat_article (category);
create index idx_wechat_article_status on wechat_article (status);
create index idx_wechat_article_publish_time on wechat_article (publish_time);
create index idx_wechat_article_order_num on wechat_article (order_num);



-- 插入第一篇文章：上海新视界东区眼科医院十周年庆典
INSERT INTO wechat_article (
    title,
    author,
    summary,
    content,
    original_url,
    category,
    status,
    create_time,
    update_time
) VALUES (
             '"十"光同行·共见未来|上海新视界东区眼科医院十周年庆典暨第二届眼科创新技术学术交流会圆满落幕',
             '上海新视界东区眼科医院',
             '2025年9月20日，上海新视界东区眼科医院举行十周年庆典暨第二届眼科创新技术学术交流会。活动采用"线上+线下"双模式，以公益义卖传递温暖，以学术交流共探前沿，全方位展现医院十年发展成果与责任担当。',
             '金秋九月，硕果盈枝。2025年9月20日，上海新视界东区眼科医院"十"光同行·共见未来十周年庆典暨第二届眼科创新技术学术交流会在医院五楼学术报告厅隆重举行。本次活动采用"线上+线下"双模式，以公益义卖传递温暖，以学术交流共探前沿，以庆典仪式回望初心，全方位展现医院十年发展成果与责任担当...',
             'https://mp.weixin.qq.com/s/-DAQDLr01H2329wn_d-2Og',
             'NOTICE',
             1,
             NOW(),
             NOW()
         );

-- 插入第二篇文章：儿童青少年近视防控指引
INSERT INTO wechat_article (
    title,
    author,
    summary,
    content,
    original_url,
    category,
    status,
    create_time,
    update_time
) VALUES (
             '如何防控儿童青少年近视发生发展，官方《指引》来了',
             '教育部政务新媒体',
             '全国综合防控儿童青少年近视宣讲团发布《儿童青少年近视发生发展不同阶段分类防控指引》，为学校师生和家长提供科学、权威、系统的近视防控指南。',
             '为有效减少儿童青少年近视发生发展，指导儿童青少年做好近视防控工作，全国综合防控儿童青少年近视宣讲团开展了儿童青少年近视发生发展不同阶段防控指引研究，形成了《儿童青少年近视发生发展不同阶段分类防控指引》...',
             'https://mp.weixin.qq.com/s/c_GYNw5Xk6EL1GPNIlaedA',
             'HEALTH',
             1,
             NOW(),
             NOW()
         );

-- 插入第三篇文章：治疗白内障的真正秘方
INSERT INTO wechat_article (
    title,
    author,
    summary,
    content,
    original_url,
    category,
    status,
    create_time,
    update_time
) VALUES (
             '治疗白内障的真正秘方',
             '心向光明',
             '目前没有科学依据证明存在能完全治愈白内障的"真正秘方"，手术是能有效治愈白内障的唯一方法。文章详细介绍了白内障的症状、治疗方法和预防措施。',
             '很多老年人痴迷于"偏方"、"秘方"，理由也很简单，因为宣传这些"方子"的人精准抓住了老年人对疾病治疗的心理需求：神奇、省钱，疗效好。但实际情况大多却是，足够神奇，毫无效果，饶了一大圈不但花了跟多的钱，而且疾病治疗也被耽搁了...',
             'https://mp.weixin.qq.com/s/vPh1sa_1Rp_KOmPzeQ4lZw',
             'HEALTH',
             1,
             NOW(),
             NOW()
         );

-- 插入测试数据
insert into wechat_article values(1, '新视界医院眼科专家团队介绍', '医院管理员', '我院拥有一支经验丰富的眼科专家团队，为患者提供专业的眼科诊疗服务。', '<p>新视界医院眼科中心汇聚了众多知名眼科专家...</p>', '/upload/2025/09/23/cover1.jpg', 'https://mp.weixin.qq.com/s/xxxxx', '2025-09-23 10:00:00', 1250, 45, 'SERVICE', 1, 1, '眼科专家介绍', 'admin', '2025-09-23 10:00:00', '', null);

insert into wechat_article values(2, '秋季护眼小贴士：如何保护您的眼睛健康', '眼科主任', '秋季天气干燥，容易引起眼部不适。本文为您介绍几个简单有效的护眼方法。', '<p>进入秋季，天气逐渐变得干燥，很多人开始出现眼部不适症状...</p>', '/upload/2025/09/22/cover2.jpg', 'https://mp.weixin.qq.com/s/yyyyy', '2025-09-22 14:30:00', 890, 32, 'HEALTH', 2, 1, '秋季护眼知识', 'admin', '2025-09-22 14:30:00', '', null);

insert into wechat_article values(3, '医院十一假期门诊安排通知', '院办公室', '根据国家假期安排，现将我院十一期间门诊时间安排通知如下。', '<p>各位患者朋友：<br/>根据国务院办公厅关于2025年部分节假日安排的通知...</p>', '/upload/2025/09/21/cover3.jpg', 'https://mp.weixin.qq.com/s/zzzzz', '2025-09-21 09:15:00', 2156, 78, 'NOTICE', 3, 1, '假期门诊安排', 'admin', '2025-09-21 09:15:00', '', null);

insert into wechat_article values(4, '白内障手术全流程介绍', '眼科专家', '详细介绍白内障手术的准备、过程和术后注意事项，帮助患者了解手术全流程。', '<p>白内障是常见的眼部疾病，随着医疗技术的发展...</p>', '/upload/2025/09/20/cover4.jpg', 'https://mp.weixin.qq.com/s/aaaaa', '2025-09-20 16:45:00', 1680, 56, 'SERVICE', 4, 1, '白内障手术介绍', 'admin', '2025-09-20 16:45:00', '', null);

insert into wechat_article values(5, '青少年近视预防指南', '儿科眼科医生', '随着电子设备使用增多，青少年近视率不断上升。本文提供实用的近视预防方法。', '<p>近年来，我国青少年近视率呈现快速上升趋势...</p>', '/upload/2025/09/19/cover5.jpg', 'https://mp.weixin.qq.com/s/bbbbb', '2025-09-19 11:20:00', 2340, 89, 'HEALTH', 5, 1, '青少年近视预防', 'admin', '2025-09-19 11:20:00', '', null);