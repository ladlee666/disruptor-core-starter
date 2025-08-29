package com.fusiontech.disruptor.spring;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * @author LENOVO
 * @date 2025/8/21 18:07
 */
public class HandlerMethod {

    private final Object targetBean;
    private final Method targetMethod;

    public HandlerMethod(Object targetBean, Method targetMethod) {
        this.targetBean = targetBean;
        this.targetMethod = targetMethod;
    }

    public void invoke(Object data) throws InvocationTargetException, IllegalAccessException {
        targetMethod.invoke(targetBean, data);
    }

}
