package com.fusiontech.disruptor.event.factory;

import com.fusiontech.disruptor.event.MessageEvent;
import com.lmax.disruptor.EventFactory;

/**
 * @author LENOVO
 * @date 2025/8/21 20:04
 */
public class DisruptorMessageEventFactory implements EventFactory<MessageEvent> {

    @Override
    public MessageEvent newInstance() {
        return new MessageEvent();
    }
    
}
