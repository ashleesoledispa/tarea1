package com.example.calcproxycache.service.impl;

import com.example.calcproxycache.service.CalculatorService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service("realCalculatorService")
public class RealCalculatorService implements CalculatorService {

    // Simula una operación “costosa” para notar el efecto del caché
    private void simulateDelay() {
        try {
            Thread.sleep(800); // 0.8s
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    @Cacheable(cacheNames = "calc", key = "'add:' + #a + ':' + #b")
    public BigDecimal add(BigDecimal a, BigDecimal b) {
        simulateDelay();
        return a.add(b);
    }

    @Override
    @Cacheable(cacheNames = "calc", key = "'sub:' + #a + ':' + #b")
    public BigDecimal subtract(BigDecimal a, BigDecimal b) {
        simulateDelay();
        return a.subtract(b);
    }

    @Override
    @Cacheable(cacheNames = "calc", key = "'mul:' + #a + ':' + #b")
    public BigDecimal multiply(BigDecimal a, BigDecimal b) {
        simulateDelay();
        return a.multiply(b);
    }

    @Override
    @Cacheable(cacheNames = "calc", key = "'div:' + #a + ':' + #b")
    public BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        simulateDelay();
        // 8 decimales para el ejemplo
        return a.divide(b, 8, java.math.RoundingMode.HALF_UP);
    }
}
