package com.fusiontech.disruptor.spring;

import com.fusiontech.disruptor.event.MessageEvent;
import com.lmax.disruptor.EventTranslatorOneArg;
import com.lmax.disruptor.dsl.Disruptor;
import org.springframework.util.StringUtils;


/**
 * @author LENOVO
 * @date 2025/8/21 17:45
 */
public class DisruptorTemplate {

    private final Disruptor<MessageEvent> disruptor;
    private final EventTranslatorOneArg<MessageEvent, MessageEvent> oneArgEventTranslator;

    public DisruptorTemplate(Disruptor<MessageEvent> disruptor,
                             EventTranslatorOneArg<MessageEvent, MessageEvent> oneArgEventTranslator) {
        this.disruptor = disruptor;
        this.oneArgEventTranslator = oneArgEventTranslator;
    }

    /**
     * 发布消息
     *
     * @param topic 消息事件
     * @param data  消息内容
     */
    public void publishEvent(String topic, Object data) {
        checkTopic(topic);
        MessageEvent event = new MessageEvent(topic, data);
        disruptor.publishEvent(oneArgEventTranslator, event);
    }

    public void publishEvent(MessageEvent event) {
        checkTopic(event.getTopic());
        disruptor.publishEvent(oneArgEventTranslator, event);
    }

    public void checkTopic(String topic) {
        if (!StringUtils.hasText(topic)) {
            throw new IllegalArgumentException("Topic is necessary!");
        }
    }
}
