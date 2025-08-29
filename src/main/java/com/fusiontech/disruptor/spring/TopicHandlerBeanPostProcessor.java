package com.fusiontech.disruptor.spring;

import com.fusiontech.disruptor.annotation.EventHandler;
import com.fusiontech.disruptor.annotation.EventListener;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

import java.lang.reflect.Method;

/**
 * @author LENOVO
 * @date 2025/8/21 18:00
 */
public class TopicHandlerBeanPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Class<?> beanClass = bean.getClass();
        EventListener eventListener = beanClass.getAnnotation(EventListener.class);
        if (eventListener == null) {
            return bean;
        }

        for (Method method : beanClass.getMethods()) {
            EventHandler eventHandler = method.getAnnotation(EventHandler.class);
            if (eventHandler == null) {
                continue;
            }
            registerHandlerMethod(eventHandler.topic(), bean, method);
        }

        return bean;
    }

    private void registerHandlerMethod(String topic, Object bean, Method method) {
        if (method.getParameterCount() == 0) {
            throw new IllegalArgumentException(
                    "Method " + method.getName() + " in " + bean.getClass().getName() +
                            " must have one parameter at least when annotated with @EventHandler");
        }

        if (TopicHandlerMethodRegister.hasTopic(topic)) {
            throw new IllegalStateException(
                    "Duplicate @EventHandler found for topic: " + topic);
        }
        HandlerMethod handlerMethod = new HandlerMethod(bean, method);
        TopicHandlerMethodRegister.set(topic, handlerMethod);
    }


}
