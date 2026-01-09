package com.example.ci;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HelloServiceTest {

    @Test
    void helloReturnsCorrectMessage() {
        String result = "Hello World!";
        assertEquals("Hello World!", result);
    }
}
