package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class RandomService {

    private final Random random = new Random();

    // 0 또는 1 반환
    public int get_1_or_0() {
        return random.nextBoolean() ? 1 : 0;
    }

    // get_1_or_0만 사용해서 0~n 사이 랜덤 정수 생성
    public int get_random(int n) {
        if (n == 0) return 0;

        int result;
        int bits = Integer.SIZE - Integer.numberOfLeadingZeros(n);
        do {
            result = 0;
            for (int i = 0; i < bits; i++) {
                result = (result << 1) | get_1_or_0();
            }
        } while (result > n);

        return result;
    }
}
