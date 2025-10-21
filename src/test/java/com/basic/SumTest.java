package com.basic;


import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SumTest {

  private Calculator calc;

  @BeforeAll
  void setupAll() {
    System.out.println("=== Starting Sum tests ===");
  }

  @BeforeEach
  void setup() {
    calc = new Calculator();
  }

  @AfterEach
  void tearDown() {
    System.out.println("Test finished");
  }

  @AfterAll
  void done() {
    System.out.println("=== All Sum tests done ===");
  }

  @ParameterizedTest(name = "Sum of {0} and {1} should be {2}")
  @CsvSource({
      "1, 2, 3",
      "-5, 5, 0",
      "10, -3, 7"
  })
  void testSumLong(long a, long b, long expected) {
    assertEquals(expected, calc.sum(a, b));
  }

  @ParameterizedTest(name = "Sum of doubles {0} + {1} = {2}")
  @CsvSource({
      "1.5, 2.5, 4.0",
      "-1.1, 0.1, -1.0"
  })
  void testSumDouble(double a, double b, double expected) {
    assertEquals(expected, calc.sum(a, b), 0.0001);
  }
}
