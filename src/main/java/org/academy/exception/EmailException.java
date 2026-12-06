package org.academy.exception;

import lombok.Getter;
import lombok.Setter;
import org.academy.enums.ErrorCode;

public class EmailException extends RuntimeException {
    @Getter
    @Setter
    ErrorCode errorCode;

    public EmailException(String message) {
        super(message);
    }

    public EmailException(String message, ErrorCode errorCode) {
        super(message);
    }
}
