package com.medium;

import com.CalculatorCreator;
import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static com.epam.tat.module4.Timeout.*;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(CalculatorCreator.class)
@Execution(ExecutionMode.CONCURRENT)
class MultTest {

  @ParameterizedTest
  @CsvSource({
      "2, 3, 6",
      "-2, 3, -6",
      "0, 10, 0"
  })
  void testMultLong(long a, long b, long expected, Calculator calc) {
    assertEquals(expected, calc.mult(a, b));
    sleep(1);
  }

  @ParameterizedTest
  @CsvSource({
      "2.5, 2.0, 5.0",
      "1.2, 3.4, 4.08"
  })
  void testMultDouble(double a, double b, double expected, Calculator calc) {
    assertEquals(expected, calc.mult(a, b), 0.0001);
    sleep(1);
  }
}
