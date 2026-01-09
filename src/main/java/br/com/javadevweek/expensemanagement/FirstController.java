package br.com.javadevweek.expensemanagement;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/javadevweek")
@RestController
public class FirstController {
    
    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World! First lesson of Java Dev Week 2024.";
    }
}
