package org.academy.validation;

import org.academy.entity.Person;
import org.academy.enums.ErrorCode;
import org.academy.exception.EmailException;

public final class PersonValidation {
    public static void validate(Person person){
        if(person.getEmail().length()>50){
            String message = "Почта не валидна"+person.getEmail();
            throw new EmailException(message+ ErrorCode.FORBIDDEN);
        }
    };
}
