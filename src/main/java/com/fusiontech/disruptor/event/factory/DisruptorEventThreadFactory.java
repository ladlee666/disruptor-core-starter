package com.fusiontech.disruptor.event.factory;

import java.util.concurrent.ThreadFactory;

/**
 * @author LENOVO
 * @date 2025/8/21 20:19
 */
public class DisruptorEventThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable r) {
        return new Thread(r);
    }
    
}
