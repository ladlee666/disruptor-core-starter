package com.fusiontech.disruptor.event.message;

import com.fusiontech.disruptor.event.MessageEvent;

import java.util.List;

/**
 * @author LENOVO
 * @date 2025/8/22 11:07
 */
public interface MessageTopicManager<T extends MessageEvent> {

    List<TopicHandler<T>> getHandlers(MessageEvent event);
}
