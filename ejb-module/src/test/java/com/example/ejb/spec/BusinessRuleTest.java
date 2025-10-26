package com.example.ejb.spec;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BusinessRuleTest {

    @Test
    void isValid_ShouldReturnTrueForValidInput() {
        BusinessRule<Integer> rule = i -> i > 0;
        assertTrue(rule.isValid(5));
    }

    @Test
    void isValid_ShouldReturnFalseForInvalidInput() {
        BusinessRule<Integer> rule = i -> i > 0;
        assertFalse(rule.isValid(-5));
    }

    @Test
    void validate_ShouldNotThrowExceptionForValidInput() {
        BusinessRule<Integer> rule = i -> i > 0;
        assertDoesNotThrow(() -> rule.validate(5, () -> new IllegalArgumentException("Value must be positive")));
    }

    @Test
    void validate_ShouldThrowExceptionForInvalidInput() {
        BusinessRule<Integer> rule = i -> i > 0;
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> rule.validate(-5, () -> new IllegalArgumentException("Value must be positive")));
        assertEquals("Value must be positive", exception.getMessage());
    }

    @Test
    void and_ShouldCombineRulesWithLogicalAnd() {
        BusinessRule<Integer> greaterThanZero = i -> i > 0;
        BusinessRule<Integer> lessThanTen = i -> i < 10;
        BusinessRule<Integer> combined = greaterThanZero.and(lessThanTen);
        
        assertTrue(combined.isValid(5));
        assertFalse(combined.isValid(0));
        assertFalse(combined.isValid(10));
    }

    @Test
    void or_ShouldCombineRulesWithLogicalOr() {
        BusinessRule<Integer> lessThanZero = i -> i < 0;
        BusinessRule<Integer> greaterThanTen = i -> i > 10;
        BusinessRule<Integer> combined = lessThanZero.or(greaterThanTen);
        
        assertTrue(combined.isValid(-5));
        assertTrue(combined.isValid(15));
        assertFalse(combined.isValid(5));
    }

    @Test
    void not_ShouldInvertRule() {
        BusinessRule<Integer> greaterThanZero = i -> i > 0;
        BusinessRule<Integer> notGreaterThanZero = greaterThanZero.not();
        
        assertTrue(notGreaterThanZero.isValid(0));
        assertTrue(notGreaterThanZero.isValid(-5));
        assertFalse(notGreaterThanZero.isValid(5));
    }

    @Test
    void complexCombination_ShouldWorkCorrectly() {
        BusinessRule<Integer> divisibleByTwo = i -> i % 2 == 0;
        BusinessRule<Integer> divisibleByThree = i -> i % 3 == 0;
        BusinessRule<Integer> greaterThanTen = i -> i > 10;
        
        BusinessRule<Integer> complexRule = divisibleByTwo
            .and(divisibleByThree.or(greaterThanTen));
            
        assertTrue(complexRule.isValid(12));
        assertTrue(complexRule.isValid(14));
        assertFalse(complexRule.isValid(9));
        assertFalse(complexRule.isValid(7));
    }
}
