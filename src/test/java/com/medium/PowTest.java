package com.medium;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


class PowTest {

  Calculator calc;

  @BeforeEach
  void init() {
    calc = new Calculator();
  }

  @Test
  void testPow() {
    assertEquals(8.0, calc.pow(2, 3), 0.0001);
    assertEquals(32.0, calc.pow(4, 2.5), 0.0001);
  }
}