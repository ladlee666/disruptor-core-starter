package com.fusiontech.disruptor;

import com.fusiontech.disruptor.config.DisruptorProperties;
import com.fusiontech.disruptor.event.MessageEvent;
import com.fusiontech.disruptor.event.factory.DisruptorMessageEventFactory;
import com.fusiontech.disruptor.event.factory.DisruptorEventThreadFactory;
import com.fusiontech.disruptor.event.handler.DefaultDisruptorEventDispatcher;
import com.fusiontech.disruptor.event.handler.TopicExceptionHandler;
import com.fusiontech.disruptor.event.message.DefaultMessageTopicManager;
import com.fusiontech.disruptor.event.message.DefaultTopicHandler;
import com.fusiontech.disruptor.event.message.MessageTopicManager;
import com.fusiontech.disruptor.event.message.TopicHandler;
import com.fusiontech.disruptor.event.strategy.WaitStrategies;
import com.fusiontech.disruptor.hooks.DisruptorShutdownHook;
import com.fusiontech.disruptor.spring.DisruptorEventOneArgTranslator;
import com.fusiontech.disruptor.spring.TopicHandlerBeanPostProcessor;
import com.fusiontech.disruptor.spring.DisruptorTemplate;
import com.lmax.disruptor.EventTranslatorOneArg;
import com.lmax.disruptor.dsl.Disruptor;
import com.lmax.disruptor.dsl.ProducerType;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import java.util.List;

import static com.fusiontech.disruptor.config.DisruptorProperties.PREFIX;

/**
 * @author LENOVO
 * @date 2025/8/21 16:47
 */
@Configuration
@ConditionalOnClass({Disruptor.class})
@ConditionalOnProperty(prefix = PREFIX, value = "enable", havingValue = "true")
@EnableConfigurationProperties({DisruptorProperties.class})
public class DisruptorAutoConfiguration {

    @Bean
    public TopicHandlerBeanPostProcessor topicHandlerBeanPostProcessor() {
        return new TopicHandlerBeanPostProcessor();
    }

    @Bean
    public TopicExceptionHandler topicExceptionHandler(DisruptorProperties properties,
                                                       @Lazy DisruptorTemplate disruptorTemplate) {
        return new TopicExceptionHandler(properties, disruptorTemplate);
    }

    @Bean
    public MessageTopicManager<MessageEvent> messageTopicManager(
            @Autowired ObjectProvider<List<TopicHandler<MessageEvent>>> handlers) {
        return new DefaultMessageTopicManager(handlers.getIfAvailable());
    }

    @Bean
    public DefaultDisruptorEventDispatcher defaultDisruptorEventDispatcher(
            MessageTopicManager<MessageEvent> messageTopicManager) {
        return new DefaultDisruptorEventDispatcher(messageTopicManager);
    }

    @Bean
    public DefaultTopicHandler defaultTopicHandler() {
        return new DefaultTopicHandler();
    }

    @Bean
    public Disruptor<MessageEvent> disruptor(DisruptorProperties properties,
                                             TopicExceptionHandler topicExceptionHandler,
                                             DefaultDisruptorEventDispatcher defaultDisruptorEventDispatcher) {
        Disruptor<MessageEvent> disruptor;

        DisruptorMessageEventFactory eventFactory = new DisruptorMessageEventFactory();

        DisruptorEventThreadFactory threadFactory = new DisruptorEventThreadFactory();

        if (properties.isMultiProducer()) {
            disruptor = new Disruptor<>(eventFactory, properties.getRingBufferSize(), threadFactory,
                    ProducerType.MULTI, WaitStrategies.SLEEPING_WAIT);
        } else {
            disruptor = new Disruptor<>(eventFactory, properties.getRingBufferSize(), threadFactory,
                    ProducerType.SINGLE, WaitStrategies.SLEEPING_WAIT);
        }
        disruptor.handleEventsWith(defaultDisruptorEventDispatcher);
        disruptor.setDefaultExceptionHandler(topicExceptionHandler);

        disruptor.start();

        Runtime.getRuntime().addShutdownHook(new DisruptorShutdownHook(disruptor));

        return disruptor;
    }

    @Bean
    public DisruptorTemplate disruptorTemplate(Disruptor<MessageEvent> disruptor,
                                               EventTranslatorOneArg<MessageEvent, MessageEvent> oneArgEventTranslator) {
        return new DisruptorTemplate(disruptor, oneArgEventTranslator);
    }

    @Bean
    @ConditionalOnMissingBean
    public EventTranslatorOneArg<MessageEvent, MessageEvent> oneArgEventTranslator() {
        return new DisruptorEventOneArgTranslator();
    }

}
