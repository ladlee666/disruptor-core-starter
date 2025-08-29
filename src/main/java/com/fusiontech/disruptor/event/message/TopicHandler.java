package com.fusiontech.disruptor.event.message;

import com.fusiontech.disruptor.event.MessageEvent;

/**
 * @author LENOVO
 * @date 2025/8/21 17:10
 */
public interface TopicHandler<T extends MessageEvent> {

    boolean support(T event);

    void handle(T event) throws Exception;
}
