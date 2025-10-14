package com.ruoyi.client.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import com.ruoyi.common.utils.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.core.domain.entity.AppointmentRecord;

/**
 * 企业微信机器人通知服务
 * 
 * @author ruoyi
 */
@Service
public class EnterpriseWeChatNotificationService
{
    private static final Logger log = LoggerFactory.getLogger(EnterpriseWeChatNotificationService.class);
    
    @Value("${enterprise.wechat.webhook.url:https://qyapi.weixin.qq.com/cgi-bin/webhook/send?key=c01f2316-8dd0-4122-b296-2313e39465c2}")
    private String webhookUrl;
    
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * 发送预约成功通知到企微机器人
     * 
     * @param appointmentRecord 预约记录
     */
    public void sendAppointmentNotification(AppointmentRecord appointmentRecord)
    {
        try
        {
            String message = buildAppointmentMessage(appointmentRecord);
            sendTextMessage(message);
            log.info("预约通知发送成功，预约单号: {}", appointmentRecord.getAppointmentNo());
        }
        catch (Exception e)
        {
            log.error("发送预约通知失败，预约单号: {}, 错误信息: {}", 
                appointmentRecord.getAppointmentNo(), e.getMessage(), e);
        }
    }
    
    /**
     * 构建预约消息内容
     * 
     * @param appointmentRecord 预约记录
     * @return 消息内容
     */
    private String buildAppointmentMessage(AppointmentRecord appointmentRecord)
    {
        StringBuilder message = new StringBuilder();
        message.append("📋 新视界医院预约通知\n");
        message.append("━━━━━━━━━━━━━━━━━━━━\n");
        message.append("预约单号: ").append(appointmentRecord.getAppointmentNo()).append("\n");
        message.append("就诊人: ").append(appointmentRecord.getCustomerAccountName()).append("\n");
        message.append("手机号: ").append(appointmentRecord.getPhoneNum()).append("\n");
        
        if (appointmentRecord.getDoctorName() != null)
        {
            message.append("医生: ").append(appointmentRecord.getDoctorName()).append("\n");
        }
        
        if (appointmentRecord.getDepartmentName() != null)
        {
            message.append("科室: ").append(appointmentRecord.getDepartmentName()).append("\n");
        }


        if (appointmentRecord.getAppointmentStartTime() != null)
        {
            message.append("预约时间: ").append(DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS,appointmentRecord.getAppointmentStartTime())).append("\n");
        }
        
        message.append("备注: ").append(appointmentRecord.getRemark()).append("\n");

        message.append("━━━━━━━━━━━━━━━━━━━━");
        
        return message.toString();
    }
    
    /**
     * 获取状态文本
     * 
     * @param status 状态码
     * @return 状态文本
     */
    private String getStatusText(String status)
    {
        switch (status)
        {
            case "0": return "待就诊";
            case "1": return "已完成";
            case "2": return "已取消";
            default: return "未知状态";
        }
    }
    
    /**
     * 发送文本消息到企微机器人
     * 
     * @param content 消息内容
     */
    private void sendTextMessage(String content)
    {
        try
        {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("msgtype", "text");
            
            Map<String, Object> textContent = new HashMap<>();
            textContent.put("content", content);
            requestBody.put("text", textContent);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            String jsonBody = objectMapper.writeValueAsString(requestBody);
            HttpEntity<String> entity = new HttpEntity<>(jsonBody, headers);
            
            String response = restTemplate.postForObject(webhookUrl, entity, String.class);
            log.debug("企微机器人响应: {}", response);
        }
        catch (Exception e)
        {
            log.error("发送企微消息失败: {}", e.getMessage(), e);
            throw new RuntimeException("发送企微通知失败", e);
        }
    }
}