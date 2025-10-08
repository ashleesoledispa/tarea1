package com.example.calcproxycache.service.proxy;

import com.example.calcproxycache.service.CalculatorService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CalculatorProxy implements CalculatorService {

    private final CalculatorService realService;

    public CalculatorProxy(@Qualifier("realCalculatorService") CalculatorService realService) {
        this.realService = realService;
    }

    @Override
    public BigDecimal add(BigDecimal a, BigDecimal b) {
        System.out.println("[Proxy] Llamando add()");
        return realService.add(a, b);
    }

    @Override
    public BigDecimal subtract(BigDecimal a, BigDecimal b) {
        System.out.println("[Proxy] Llamando subtract()");
        return realService.subtract(a, b);
    }

    @Override
    public BigDecimal multiply(BigDecimal a, BigDecimal b) {
        System.out.println("[Proxy] Llamando multiply()");
        return realService.multiply(a, b);
    }

    @Override
    public BigDecimal divide(BigDecimal a, BigDecimal b) {
        System.out.println("[Proxy] Llamando divide()");
        return realService.divide(a, b);
    }
}
