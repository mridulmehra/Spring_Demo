package org.example.springbootjpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootJpaApplication implements CommandLineRunner {
    @Autowired
    private UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootJpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        // CREATE
        System.out.println("--- CREATE ---");
        userService.saveUser(new User("Alice", "alice@example.com"));
        userService.saveUser(new User("Bob", "bob@example.com"));

        // READ ALL
        System.out.println("--- GET ALL ---");
        userService.getAllUsers().forEach(u ->
                System.out.println(u.getId() + " | " + u.getName() + " | " + u.getEmail())
        );

        // READ BY ID
        System.out.println("--- GET BY ID (1) ---");
        User user = userService.getUserById(1L);
        System.out.println(user.getName() + " | " + user.getEmail());

        // UPDATE
        System.out.println("--- UPDATE ---");
        user.setName("Alice Updated");
        userService.saveUser(user);
        System.out.println("Updated: " + userService.getUserById(1L).getName());

        // DELETE
        System.out.println("--- DELETE ---");
        userService.deleteUser(2L);
        System.out.println("After delete, total users: " + userService.getAllUsers().size());
    }
}
