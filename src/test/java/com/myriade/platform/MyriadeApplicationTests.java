package com.myriade.platform;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Disabled ("Necessite PostgresSQL accessible - test desactiver pour le build")
class MyriadeApplicationTests {

    @Test
    void contextLoads() {
    }

}
