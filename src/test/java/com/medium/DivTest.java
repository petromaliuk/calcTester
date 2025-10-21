package com.medium;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
class DivTest {

  Calculator calc;

  @BeforeEach
  void init() {
    calc = new Calculator();
  }

  @Test
  void testDivLong() {
    assertEquals(5, calc.div(10, 2));
  }

  @Test
  void testDivByZeroThrowsException() {
    assertThrows(NumberFormatException.class, () -> calc.div(10, 0));
  }

  @Test
  void testDivDouble() {
    assertEquals(2.5, calc.div(5.0, 2.0), 0.0001);
  }
}
