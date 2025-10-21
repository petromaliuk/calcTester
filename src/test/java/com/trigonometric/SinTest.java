package com.trigonometric;

import com.CalculatorCreator;
import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(CalculatorCreator.class)
@Execution(ExecutionMode.CONCURRENT)
class SinTest {

  @ParameterizedTest
  @CsvSource({
      "0.0, 0.0",
      "1.5708, 1.0",  // sin(π/2) ≈ 1.0
      "3.1416, 0.0",  // sin(π) ≈ 0.0
      "4.7124, -1.0"  // sin(3π/2) ≈ -1.0
  })
  void testSin(double angle, double expected, Calculator calc) {
    assertEquals(expected, calc.sin(angle), 0.0001);
  }
}
