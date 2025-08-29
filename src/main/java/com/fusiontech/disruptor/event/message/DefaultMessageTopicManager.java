package com.fusiontech.disruptor.event.message;

import com.fusiontech.disruptor.event.MessageEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * @author LENOVO
 * @date 2025/8/22 10:55
 */
public class DefaultMessageTopicManager implements MessageTopicManager<MessageEvent> {

    private final List<TopicHandler<MessageEvent>> handlers;

    public DefaultMessageTopicManager(List<TopicHandler<MessageEvent>> handlers) {
        this.handlers = handlers;
    }

    @Override
    public List<TopicHandler<MessageEvent>> getHandlers(MessageEvent event) {
        if (handlers.isEmpty()) {
            throw new IllegalArgumentException("No handler for Topic.");
        }
        List<TopicHandler<MessageEvent>> targetHandlers = new ArrayList<>();
        for (TopicHandler<MessageEvent> handler : handlers) {
            if (handler.support(event)) {
                targetHandlers.add(handler);
            }
        }
        return targetHandlers;
    }

}
