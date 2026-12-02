package com.springbasic.springbasic.component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

//@Component  -> i commented as we are using @Bena for this class if you will uncomment that 2 bean object will be created
public class SearchClientHolder {
    @PostConstruct
    void validateAndWarmup(){
        System.out.println("Warming up...");
    }
    @PreDestroy
    void close(){
        System.out.println("Closing...");
    }

    public void init() {
        System.out.println("Bean initialization logic");
    }

    public void cleanup() {
        System.out.println("Bean cleanup logic");
    }

}
