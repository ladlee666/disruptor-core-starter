package com.fusiontech.disruptor.event.handler;

import com.fusiontech.disruptor.config.DisruptorProperties;
import com.fusiontech.disruptor.event.MessageEvent;
import com.fusiontech.disruptor.spring.DisruptorTemplate;
import com.lmax.disruptor.ExceptionHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @author LENOVO
 * @date 2025/8/21 18:28
 */
public class TopicExceptionHandler implements ExceptionHandler<MessageEvent> {

    private final DisruptorProperties properties;
    private final DisruptorTemplate disruptorTemplate;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private final Logger LOG = LoggerFactory.getLogger(TopicExceptionHandler.class);

    public TopicExceptionHandler(DisruptorProperties properties, DisruptorTemplate disruptorTemplate) {
        this.properties = properties;
        this.disruptorTemplate = disruptorTemplate;
    }

    @Override
    public void handleEventException(Throwable ex, long l, MessageEvent event) {
        LOG.error("【{}】消息消费异常：{}", event.getTopic(), ex.getCause().getMessage());
        String RETRY_COUNT_KEY = "retryCount";
        if (event.getHeader(RETRY_COUNT_KEY) == null) {
            // 第一次失败重试
            event.addHeader(RETRY_COUNT_KEY, 1);
            scheduleRetry(event, properties.getRetryIntervalMillis());
        } else {
            int retryCount = (Integer) event.getHeader(RETRY_COUNT_KEY);
            event.addHeader(RETRY_COUNT_KEY, 1);
            if (retryCount < properties.getMaxRetryTimes()) {
                // 继续重试
                event.addHeader(RETRY_COUNT_KEY, retryCount + 1);
                scheduleRetry(event, properties.getRetryIntervalMillis());
            } else {
                moveToDeadLetterQueue(event, ex);
            }
        }
    }

    private void scheduleRetry(MessageEvent event, long delayMillis) {
        if (!properties.isRetry()) {
            return;
        }
        scheduler.schedule(() -> {
            LOG.info("【{}】{} 开始第 {} 次重试", event.getTopic(), event.getEventId(), event.getHeader("retryCount"));
            disruptorTemplate.publishEvent(event);
        }, delayMillis, TimeUnit.MILLISECONDS);
    }

    /**
     * 发到死信队列
     *
     * @param event
     * @param ex
     */
    private void moveToDeadLetterQueue(MessageEvent event, Throwable ex) {
        LOG.error("【{}】消息消费失败:{}", event.getTopic(), event, ex.getCause());
    }

    @Override
    public void handleOnStartException(Throwable throwable) {
        LOG.error("Disruptor启动异常", throwable);
    }

    @Override
    public void handleOnShutdownException(Throwable throwable) {
        LOG.error("Disruptor关闭异常", throwable);
    }
}
