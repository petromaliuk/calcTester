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
public class CosTest {
  @ParameterizedTest
  @CsvSource({
      "0.0, 1.0",       // cos(0) = 1.0
      "1.5708, 0.0",    // cos(π/2) ≈ 0.0
      "3.1416, -1.0",   // cos(π) = -1.0
      "4.7124, 0.0"     // cos(3π/2) ≈ 0.0
  })
  void testCos(double angle, double expected, Calculator calc) {
    assertEquals(expected, calc.cos(angle), 0.0001);
  }
}
