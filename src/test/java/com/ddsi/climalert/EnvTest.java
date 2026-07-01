package com.ddsi.climalert;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EnvTest {
    @Value("${weather.api.key}")
    String key;
    @Test
    public void printKey() {
        System.out.println("====== LOADED KEY ======");
        System.out.println(key);
        System.out.println("========================");
    }
}
