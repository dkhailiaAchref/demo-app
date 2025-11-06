package com.example.demo.karate;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
public class KarateTestRunner {

    @Test
    void testAll() {
        Results results = Runner.path("classpath:com/example/demo/features")
                .tags("~@ignore") // ignore @ignore tagged features
                .parallel(1);
        assertEquals(0, results.getFailCount(), results.getErrorMessages());
    }
}
