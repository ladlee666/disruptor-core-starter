package com.fusiontech.disruptor.event.handler;

import com.fusiontech.disruptor.event.MessageEvent;
import com.fusiontech.disruptor.event.message.MessageTopicManager;
import com.fusiontech.disruptor.event.message.TopicHandler;
import com.lmax.disruptor.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * @author LENOVO
 * @date 2025/8/22 10:39
 */
public class DefaultDisruptorEventDispatcher implements EventHandler<MessageEvent> {

    private final Logger LOG = LoggerFactory.getLogger(DefaultDisruptorEventDispatcher.class);
    private final MessageTopicManager<MessageEvent> messageTopicManager;

    public DefaultDisruptorEventDispatcher(MessageTopicManager<MessageEvent> messageTopicManager) {
        this.messageTopicManager = messageTopicManager;
    }

    @Override
    public void onEvent(MessageEvent event, long sequence, boolean endOfBatch) throws Exception {
        List<TopicHandler<MessageEvent>> handlers = messageTopicManager.getHandlers(event);
        if (handlers == null || handlers.isEmpty()) {
            LOG.info("No TopicHandler was found.");
            return;
        }
        for (TopicHandler<MessageEvent> handler : handlers) {
            handler.handle(event);
        }
    }

}
