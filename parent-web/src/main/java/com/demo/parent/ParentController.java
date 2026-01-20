package com.demo.parent;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ParentController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/parent/child1")
    public String child1() {
        return restTemplate.getForObject("http://localhost:8081/child1/hello", String.class);
    }

    @GetMapping("/parent/child2")
    public String child2() {
        return restTemplate.getForObject("http://localhost:8082/child2/hello", String.class);
    }
}
