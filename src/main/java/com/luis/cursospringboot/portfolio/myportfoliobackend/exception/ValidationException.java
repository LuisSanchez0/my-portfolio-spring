package com.luis.cursospringboot.portfolio.myportfoliobackend.exception;

import lombok.Getter;
import org.springframework.validation.BindingResult;

@Getter
public class ValidationException extends RuntimeException {

    private final BindingResult bindingResult;

    public ValidationException(BindingResult bindingResult) {
        super("Error de valicación: Se encontraron " + bindingResult.getErrorCount());
        this.bindingResult = bindingResult;
    }
}
