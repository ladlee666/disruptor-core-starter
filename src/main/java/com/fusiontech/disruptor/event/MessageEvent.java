package com.fusiontech.disruptor.event;

import com.fusiontech.disruptor.event.message.TopicType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 事件消息
 *
 * @author LENOVO
 * @date 2025/8/21 17:37
 */
public class MessageEvent {

    private String eventId;

    private TopicType topicType;

    /**
     * 消息标识
     */
    private String topic;

    /**
     * 消息内容
     */
    private Object payload;

    /**
     * 时间戳
     */
    private long timestamp;

    /**
     * 额外信息
     */
    private Map<String, Object> headers;

    public MessageEvent() {
        this.eventId = UUID.randomUUID().toString();
        this.timestamp = System.currentTimeMillis();
        this.headers = new HashMap<>();
        this.topicType = TopicType.DEFAULT;
    }

    public MessageEvent(Object payload) {
        this.payload = payload;
        this.eventId = UUID.randomUUID().toString();
        this.topicType = TopicType.DEFAULT;
        this.timestamp = System.currentTimeMillis();
        this.headers = new HashMap<>();
    }

    public MessageEvent(String topic, Object payload) {
        this.topic = topic;
        this.payload = payload;
        this.eventId = UUID.randomUUID().toString();
        this.topicType = TopicType.DEFAULT;
        this.timestamp = System.currentTimeMillis();
        this.headers = new HashMap<>();
    }

    public MessageEvent(String topic, Object payload, TopicType topicType) {
        this.eventId = UUID.randomUUID().toString();
        this.topic = topic;
        this.payload = payload;
        this.topicType = topicType;
        this.timestamp = System.currentTimeMillis();
        this.headers = new HashMap<>();
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Object getPayload() {
        return payload;
    }

    public void setPayload(Object payload) {
        this.payload = payload;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void addHeader(String key, Object value) {
        this.headers.put(key, value);
    }

    public Object getHeader(String key) {
        return this.headers.get(key);
    }

    public TopicType getTopicType() {
        return topicType;
    }

    public void setTopicType(TopicType topicType) {
        this.topicType = topicType;
    }

    public Map<String, Object> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, Object> headers) {
        this.headers = headers;
    }

    public void bind(MessageEvent source) {
        this.eventId = source.getEventId();
        this.topic = source.getTopic();
        this.payload = source.getPayload();
        this.topicType = source.getTopicType();
        this.timestamp = source.getTimestamp();
        this.headers = source.getHeaders();
    }

    @Override
    public String toString() {
        return "MessageEvent{" +
                "eventId='" + eventId + '\'' +
                ", topicType=" + topicType +
                ", topic='" + topic + '\'' +
                ", payload=" + payload +
                ", timestamp=" + timestamp +
                ", headers=" + headers +
                '}';
    }
}
