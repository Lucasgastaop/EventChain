package com.fiap.eventchain.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CpfValidator implements ConstraintValidator<CpfValido, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return false;
        }
        String digits = value.replaceAll("\\D", "");
        if (digits.length() != 11) {
            return false;
        }
        if (digits.chars().distinct().count() == 1) {
            return false;
        }
        int d1 = primeiroDigitoVerificador(digits.substring(0, 9));
        int d2 = segundoDigitoVerificador(digits.substring(0, 9) + d1);
        return digits.equals(digits.substring(0, 9) + d1 + d2);
    }

    private static int primeiroDigitoVerificador(String noveDigitos) {
        int soma = 0;
        for (int i = 0; i < 9; i++) {
            soma += (noveDigitos.charAt(i) - '0') * (10 - i);
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    private static int segundoDigitoVerificador(String dezDigitos) {
        int soma = 0;
        for (int i = 0; i < 10; i++) {
            soma += (dezDigitos.charAt(i) - '0') * (11 - i);
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }
}
