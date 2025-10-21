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
public class TgTest {
  @ParameterizedTest
  @CsvSource({
      "0.0, 0.0",       // tan(0) = 0.0
      "0.7854, 1.0",    // tan(π/4) ≈ 1.0
      "3.1416, 0.0",    // tan(π) = 0.0
      "2.3562, -1.0"    // tan(3π/4) ≈ -1.0
  })
  void testTg(double angle, double expected, Calculator calc) {
    assertEquals(expected, calc.tg(angle), 0.0001);
  }
}
