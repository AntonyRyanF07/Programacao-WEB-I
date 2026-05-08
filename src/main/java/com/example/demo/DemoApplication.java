package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {
    public static void main(String[] args) {
      SpringApplication.run(DemoApplication.class, args);
    }
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
      return String.format("Hello %s!", name);
    }

    @GetMapping("/nome")
    public String nome() {
    return "Nome: Antony Ryan";
    }

    @GetMapping("/idade")
    public String idade() {
    return "Idade: 21";
    }

    @GetMapping("/datanascimento")
    public String dataNascimento() {
    return "Data de nascimento: 25/02/2005";
    }
}

