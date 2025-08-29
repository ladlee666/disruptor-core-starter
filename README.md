# disruptor-core-starter
Message subscription and sending system based on the Disruptor framework

# Integrate in the project

```
<dependency>
    <groupId>com.fusiontech.disruptor</groupId>
    <artifactId>disruptor-core-starter</artifactId>
    <version>1.1.3</version>
</dependency>

------------------------------------------------------------------

spring:
    disruptor:
        enable: true
        multi-producer: true
        ring-buffer: true
        retry: true
        retry-interval-millis: 5000

------------------------------------------------------------------

@Autowired
private DisruptorTemplate disruptorTemplate;

disruptorTemplate.publishEvent("your topic", business-data);

------------------------------------------------------------------

@EventListener
@Component
public class BussinessListener {

    @EventHandler(topic = "your topic")
    public void handle(MessageEvent event) {
        ...
    }

}

```

