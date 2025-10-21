package com.medium;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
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
