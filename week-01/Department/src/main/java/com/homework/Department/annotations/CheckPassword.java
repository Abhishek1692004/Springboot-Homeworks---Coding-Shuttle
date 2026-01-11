package com.homework.Department.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CheckPassword implements ConstraintValidator<PasswordValidator, String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if(s == null) return true;
        boolean containsLowercaseLetter = false;
        boolean containsUppercaseLetter = false;
        boolean containsSpecialCharacter = false;
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)>=97 && s.charAt(i)<=122) containsLowercaseLetter = true;
            else if(s.charAt(i)>=65 && s.charAt(i)<=90) containsUppercaseLetter = true;
            else containsSpecialCharacter = true;
        }
        return containsUppercaseLetter && containsLowercaseLetter && containsSpecialCharacter && s.length() >= 10;
    }
}
