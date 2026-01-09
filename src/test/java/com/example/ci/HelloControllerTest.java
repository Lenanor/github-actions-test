package com.example.ci;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class HelloControllerTest {
    @Autowired
    private TestRestTemplate testRestTemplate;

    @Test
    void helloEndpointReturnsText() {
        String body = this.testRestTemplate.getForObject("/hello", String.class);
        assertThat(body).isEqualTo("Hello!");
    }
}
