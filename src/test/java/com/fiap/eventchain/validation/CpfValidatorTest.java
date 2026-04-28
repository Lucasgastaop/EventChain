package com.fiap.eventchain.validation;

import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class CpfValidatorTest {

    private CpfValidator validator;

    @BeforeEach
    void setUp() {
        validator = new CpfValidator();
    }

    @Test
    void cpfsConhecidosValidos() {
        ConstraintValidatorContext ctx = mock(ConstraintValidatorContext.class);
        assertTrue(validator.isValid("529.982.247-25", ctx));
        assertTrue(validator.isValid("11144477735", ctx));
        assertTrue(validator.isValid("39053344705", ctx));
    }

    @Test
    void cpfInvalidoOuFormatoErrado() {
        ConstraintValidatorContext ctx = mock(ConstraintValidatorContext.class);
        assertFalse(validator.isValid(null, ctx));
        assertFalse(validator.isValid("", ctx));
        assertFalse(validator.isValid("11111111111", ctx));
        assertFalse(validator.isValid("12345678901", ctx));
    }
}
