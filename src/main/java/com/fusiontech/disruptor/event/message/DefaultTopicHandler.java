package com.fusiontech.disruptor.event.message;

import com.fusiontech.disruptor.event.MessageEvent;
import com.fusiontech.disruptor.spring.HandlerMethod;
import com.fusiontech.disruptor.spring.TopicHandlerMethodRegister;
import org.springframework.core.annotation.Order;

/**
 * @author LENOVO
 * @date 2025/8/22 10:08
 */
@Order(1)
public class DefaultTopicHandler implements TopicHandler<MessageEvent> {

    @Override
    public void handle(MessageEvent event) throws Exception {
        HandlerMethod handlerMethod = TopicHandlerMethodRegister.get(event.getTopic());
        handlerMethod.invoke(event);
    }

    @Override
    public boolean support(MessageEvent event) {
        return event.getTopicType() == TopicType.DEFAULT && TopicHandlerMethodRegister.hasTopic(event.getTopic());
    }
}
