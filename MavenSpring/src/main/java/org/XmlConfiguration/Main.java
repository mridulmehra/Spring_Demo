package org.XmlConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//Component Scanning
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        GreetingService service = (GreetingService) context.getBean("greetingService");
        System.out.println(service.sayHello());
    }
}
