package com.wusuowei.ucenter.utils;

import com.wusuowei.auth.config.rabbitmq.RabbitmqConfig;
import com.wusuowei.common.model.po.SysLogininfor;
import com.wusuowei.common.model.dto.ClientMsg;
import com.wusuowei.common.model.po.ComUser;
import com.wusuowei.common.utils.IpUtil;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

/**
 * @description 记录登录操作日志工具类
 * @author LGY
 * @date 2023/05/11 12:38
 * @version 1.0.0
 */
public class LoginInfoUtil {

    public static SysLogininfor recordSuccessLoginInfo(ComUser comUser, HttpServletRequest request, String message) {
        RabbitTemplate rabbitTemplate = SpringContextUtils.getBean(RabbitTemplate.class);
        ClientMsg clientMsg = IpUtil.getClientMsg(request);
        SysLogininfor logininfor = new SysLogininfor();
        logininfor.setUserName(comUser.getUsername());
        logininfor.setIpaddr(clientMsg.getIp());
        logininfor.setLoginLocation(clientMsg.getAddress());
        logininfor.setBrowser(clientMsg.getBrowserType());
        logininfor.setOs(clientMsg.getSystemType());
        logininfor.setStatus("0");
        logininfor.setMsg(message); //登录信息
        logininfor.setLoginTime(LocalDateTime.now());

        rabbitTemplate.convertAndSend(RabbitmqConfig.EXCHANGE, RabbitmqConfig.ROUTINGKEY, logininfor);
        return logininfor;
    }

    public static SysLogininfor recordErrorLoginInfo(ComUser comUser, HttpServletRequest request, String message) {
        RabbitTemplate rabbitTemplate = SpringContextUtils.getBean(RabbitTemplate.class);
        ClientMsg clientMsg = IpUtil.getClientMsg(request);
        SysLogininfor logininfor = new SysLogininfor();
        logininfor.setUserName(comUser.getUsername());
        logininfor.setIpaddr(clientMsg.getIp());
        logininfor.setLoginLocation(clientMsg.getAddress());
        logininfor.setBrowser(clientMsg.getBrowserType());
        logininfor.setOs(clientMsg.getSystemType());
        logininfor.setStatus("1");
        logininfor.setMsg(message); //登录信息
        logininfor.setLoginTime(LocalDateTime.now());

        rabbitTemplate.convertAndSend(RabbitmqConfig.EXCHANGE, RabbitmqConfig.ROUTINGKEY, logininfor);
        return logininfor;
    }
}
