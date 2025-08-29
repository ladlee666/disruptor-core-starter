package com.fusiontech.disruptor.spring;

import com.fusiontech.disruptor.event.MessageEvent;
import com.lmax.disruptor.EventTranslatorOneArg;

/**
 * @author LENOVO
 * @date 2025/8/22 11:40
 */
public class DisruptorEventOneArgTranslator implements EventTranslatorOneArg<MessageEvent, MessageEvent> {

    @Override
    public void translateTo(MessageEvent event, long sequence, MessageEvent source) {
        event.bind(source);
    }
}
