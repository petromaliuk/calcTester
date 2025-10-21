package com.basic;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SubTest {

  private Calculator calc;

  @BeforeEach
  void setup() {calc = new Calculator();}

  @ParameterizedTest(name = "Sum of {0} and {1} should be {2}")
  @CsvSource({
      "100, 50, 50",
      "0, 0, 0",
      "-100, 50, -150",
      "50, -50, 100",
  })
  void testSubLong(long a, long b, long expected) {
    assertEquals(expected, calc.sub(a, b));
  }

  @ParameterizedTest(name = "Sum of doubles {0} + {1} = {2}")
  @CsvSource({
      "100.5, 50.2, 50.3",
      "0.0, 0.0, 0.0",
      "-100.5, 50.2, -150.7",
      "50.5, -50.2, 100.7",
  })
  void testSubDouble(double a, double b, double expected) {
    assertEquals(expected, calc.sub(a, b), 0.0001);
  }
}