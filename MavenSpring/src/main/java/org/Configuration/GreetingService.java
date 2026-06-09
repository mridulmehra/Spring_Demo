package org.Configuration;

import org.springframework.stereotype.Component;

@Component
public class GreetingService {
    public String sayHello() {
        return "Hello, Spring!";
    }
}