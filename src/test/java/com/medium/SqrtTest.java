package com.medium;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


class SqrtTest {

  Calculator calc;

  @BeforeEach
  void init() {
    calc = new Calculator();
  }

  @Test
  void testSqrtOfPositive() {
    assertEquals(3.0, calc.sqrt(9.0), 0.0001);
  }

  @Test
  void testSqrtOfNegativeTakesAbs() {
    assertEquals(4.0, calc.sqrt(-16.0), 0.0001);
  }
}
