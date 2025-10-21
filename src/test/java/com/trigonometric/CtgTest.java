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
public class CtgTest {
  @ParameterizedTest
  @CsvSource({
      "0.7854, 1.0",    // cot(π/4) ≈ 1.0
      "2.3562, -1.0",   // cot(3π/4) ≈ -1.0
      "3.92699, 1.0",   // cot(5π/4) ≈ 1.0
      "5.49779, -1.0"   // cot(7π/4) ≈ -1.0
  })
  void testCtg(double angle, double expected, Calculator calc) {
    assertEquals(expected, calc.ctg(angle), 0.0001);
  }
}