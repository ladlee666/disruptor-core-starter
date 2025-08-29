package com.fusiontech.disruptor;

import com.fusiontech.disruptor.config.DisruptorProperties;
import com.fusiontech.disruptor.event.MessageEvent;
import com.fusiontech.disruptor.event.factory.DisruptorMessageEventFactory;
import com.fusiontech.disruptor.event.handler.DefaultDisruptorEventDispatcher;
import com.fusiontech.disruptor.event.strategy.WaitStrategies;
import com.lmax.disruptor.BatchEventProcessor;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.SequenceBarrier;
import com.lmax.disruptor.dsl.Disruptor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static com.fusiontech.disruptor.config.DisruptorProperties.PREFIX;

/**
 * @author LENOVO
 * @date 2025/8/22 17:10
 */
@Configuration
@ConditionalOnClass({Disruptor.class})
@ConditionalOnProperty(prefix = PREFIX, value = "enable", havingValue = "true")
public class RingBufferAutoConfiguration {

    @Bean
    @ConditionalOnProperty(prefix = DisruptorProperties.PREFIX, value = "ring-buffer", havingValue = "true")
    public RingBuffer<MessageEvent> ringBuffer(DisruptorProperties properties,
                                               DefaultDisruptorEventDispatcher defaultDisruptorEventDispatcher) {

        ExecutorService executor = Executors.newFixedThreadPool(properties.getRingThreadNumbers());

        DisruptorMessageEventFactory eventFactory = new DisruptorMessageEventFactory();

        RingBuffer<MessageEvent> ringBuffer;
        if (properties.isMultiProducer()) {
            // RingBuffer.createMultiProducer创建一个多生产者的RingBuffer
            ringBuffer = RingBuffer.createMultiProducer(eventFactory, properties.getRingBufferSize(),
                    WaitStrategies.SLEEPING_WAIT);
        } else {
            // RingBuffer.createSingleProducer创建一个单生产者的RingBuffer
            ringBuffer = RingBuffer.createSingleProducer(eventFactory, properties.getRingBufferSize(),
                    WaitStrategies.SLEEPING_WAIT);
        }

        if (defaultDisruptorEventDispatcher != null) {
            // 创建SequenceBarrier
            SequenceBarrier sequenceBarrier = ringBuffer.newBarrier();
            // 创建消息处理器
            BatchEventProcessor<MessageEvent> transProcessor = new BatchEventProcessor<>(ringBuffer, sequenceBarrier,
                    defaultDisruptorEventDispatcher);
            // 这一部的目的是让RingBuffer根据消费者的状态 如果只有一个消费者的情况可以省略
            ringBuffer.addGatingSequences(transProcessor.getSequence());
            // 把消息处理器提交到线程池
            executor.submit(transProcessor);
        }

        return ringBuffer;
    }
}
