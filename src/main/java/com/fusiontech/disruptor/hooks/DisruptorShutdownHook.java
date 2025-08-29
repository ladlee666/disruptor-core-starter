package com.fusiontech.disruptor.hooks;

import com.fusiontech.disruptor.event.MessageEvent;
import com.lmax.disruptor.dsl.Disruptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DisruptorShutdownHook extends Thread {

    private final Logger LOG = LoggerFactory.getLogger(DisruptorShutdownHook.class);

    private final Disruptor<MessageEvent> disruptor;

    public DisruptorShutdownHook(Disruptor<MessageEvent> disruptor) {
        this.disruptor = disruptor;
    }

    @Override
    public void run() {
        System.out.println("Disruptor shutdown");
        disruptor.shutdown();
    }

}
