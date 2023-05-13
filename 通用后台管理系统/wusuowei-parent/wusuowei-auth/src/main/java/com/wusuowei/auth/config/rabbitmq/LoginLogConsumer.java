package com.wusuowei.auth.config.rabbitmq;

import com.rabbitmq.client.Channel;
import com.wusuowei.auth.mapper.SysLogininforMapper;
import com.wusuowei.common.config.WuSuoWeiConfig;
import com.wusuowei.common.model.po.SysLogininfor;
import com.wusuowei.ucenter.exception.ServiceException;
import com.wusuowei.ucenter.utils.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RabbitListener(queues = "${mq.login.queue}")
public class LoginLogConsumer {

    @Autowired
    private SysLogininforMapper sysLogininforMapper;

    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private WuSuoWeiConfig wuSuoWeiConfig;

    @RabbitHandler
    public void handler(SysLogininfor logininfor, Message message, Channel channel) throws Exception {
        try {
            //手动ack 第一个参数是消息的标记，第二个参数代表是false 代表仅仅确认当前消息，为true表示确认之前的所有消息
            //  int i = 1/0;
            sysLogininforMapper.insert(logininfor);//登录日志记录
            log.info("消息消费成功：{}",logininfor);
        } catch (Exception e) {
            throw new ServiceException(500,e.getMessage());
        }

      //  channel.basicAck(deliveryTag,false);
    }
}
