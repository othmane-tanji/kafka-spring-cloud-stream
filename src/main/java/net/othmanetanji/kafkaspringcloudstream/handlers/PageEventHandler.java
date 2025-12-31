package net.othmanetanji.kafkaspringcloudstream.handlers;

import net.othmanetanji.kafkaspringcloudstream.events.PageEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Component
public class PageEventHandler  {
    @Bean
    public Consumer<PageEvent> pageEventConsumer(){
        return (input)->{
            System.out.println("***********************");
            System.out.println(input.date());
            System.out.println("************************");

        };
    }
    @Bean
    public Supplier<PageEvent> pageEventSupplier(){
        return ()->{
            return new PageEvent(
                    Math.random()>0.5?"P1":"P2",
                    new Date(),
                    Math.random()>0.5?"U1":"U2"
            );
        };
    }
}
