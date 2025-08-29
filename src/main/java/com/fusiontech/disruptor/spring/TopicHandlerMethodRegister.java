package com.fusiontech.disruptor.spring;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author LENOVO
 * @date 2025/8/21 18:07
 */
public class TopicHandlerMethodRegister {

    /**
     * 存储topic到处理方法的映射
     */
    private static final Map<String, HandlerMethod> TOPIC_HANDLERS = new ConcurrentHashMap<>();

    public static void set(String topic, HandlerMethod handlerMethod) {
        TOPIC_HANDLERS.put(topic, handlerMethod);
    }

    public static HandlerMethod get(String topic) {
        return TOPIC_HANDLERS.get(topic);
    }

    public static boolean hasTopic(String topic) {
        return TOPIC_HANDLERS.containsKey(topic);
    }
}
