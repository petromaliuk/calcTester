package com.basic;

import com.CalculatorCreator;
import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(CalculatorCreator.class)
public class IsPositiveTest {

  @Test
  void testIsPositive(Calculator calc) {
    assertTrue(calc.isPositive(5));
    assertFalse(calc.isPositive(-1));
    assertFalse(calc.isPositive(0));
  }
}
