package com.example.demo.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class RandomServiceTest {

    @Autowired
    private RandomService randomService;

    @Test
    public void testRangeBasic() {
        int[] ns = {0, 1, 3, 10, 50, 100, 1000};

        for (int n : ns) {
            for (int i = 0; i < 1000; i++) {
                int result = randomService.get_random(n);
                assertTrue(result >= 0 && result <= n,
                    "값이 0~" + n + " 범위에 있어야 합니다. (현재: " + result + ")");
            }
        }
    }

    @Test
    public void testDistributionRoughlyEven() {
        int n = 5;
        int trials = 100_000;
        int[] counts = new int[n + 1];

        for (int i = 0; i < trials; i++) {
            int val = randomService.get_random(n);
            counts[val]++;
        }

        for (int i = 0; i <= n; i++) {
            System.out.println("값 " + i + " 빈도: " + counts[i]);
            assertTrue(counts[i] > trials / (2 * (n + 1)),
                "값 " + i + "의 빈도가 너무 낮음: " + counts[i]);
        }
    }
}
