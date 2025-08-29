package com.fusiontech.disruptor.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import static com.fusiontech.disruptor.config.DisruptorProperties.PREFIX;

/**
 * @author LENOVO
 * @date 2025/8/21 16:50
 */
@ConfigurationProperties(prefix = PREFIX)
public class DisruptorProperties {

    public static final String PREFIX = "spring.disruptor";

    private boolean enable = false;

    /**
     * 是否创建ring-buffer对象
     */
    private boolean ringBuffer = false;

    /**
     * ring-buffer缓冲区大小
     */
    private int ringBufferSize = 1024;

    /**
     * 消息消费线程池大小
     */
    private int ringThreadNumbers = 4;

    /**
     * 是否多生产者
     * true: RingBuffer.createMultiProducer创建一个多生产者的RingBuffer
     * false: RingBuffer.createSingleProducer创建一个单生产者的RingBuffer
     */
    private boolean multiProducer;

    /**
     * 失败重试
     */
    private boolean retry;

    /**
     * 消息发送异常的最大重试次数
     */
    private int maxRetryTimes = 3;

    /**
     * 重试间隔时间
     */
    private long retryIntervalMillis = 3000L;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public boolean isRingBuffer() {
        return ringBuffer;
    }

    public void setRingBuffer(boolean ringBuffer) {
        this.ringBuffer = ringBuffer;
    }

    public int getRingBufferSize() {
        return ringBufferSize;
    }

    public void setRingBufferSize(int ringBufferSize) {
        this.ringBufferSize = ringBufferSize;
    }

    public int getRingThreadNumbers() {
        return ringThreadNumbers;
    }

    public void setRingThreadNumbers(int ringThreadNumbers) {
        this.ringThreadNumbers = ringThreadNumbers;
    }

    public boolean isMultiProducer() {
        return multiProducer;
    }

    public void setMultiProducer(boolean multiProducer) {
        this.multiProducer = multiProducer;
    }

    public boolean isRetry() {
        return retry;
    }

    public void setRetry(boolean retry) {
        this.retry = retry;
    }

    public int getMaxRetryTimes() {
        return maxRetryTimes;
    }

    public void setMaxRetryTimes(int maxRetryTimes) {
        this.maxRetryTimes = maxRetryTimes;
    }

    public long getRetryIntervalMillis() {
        return retryIntervalMillis;
    }

    public void setRetryIntervalMillis(long retryIntervalMillis) {
        this.retryIntervalMillis = retryIntervalMillis;
    }
}
