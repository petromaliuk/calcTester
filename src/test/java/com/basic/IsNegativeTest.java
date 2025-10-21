package com.basic;

import com.CalculatorCreator;
import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(CalculatorCreator.class)
public class IsNegativeTest {

  @Test
  void testIsNegative(Calculator calc) {
    assertTrue(calc.isNegative(-10));
    assertFalse(calc.isNegative(0));
    assertFalse(calc.isNegative(7));
  }
}
