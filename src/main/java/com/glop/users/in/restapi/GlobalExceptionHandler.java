package com.glop.users.in.restapi;

import com.glop.users.exception.catalogue.CatalogueNotFoundException;
import com.glop.users.exception.credential.AlreadyRegisterException;
import com.glop.users.exception.credential.InvalidCredentialsException;
import com.glop.users.exception.credential.ShopAlreadyExistsException;
import com.glop.users.exception.catalogue.CatalogueException;
import com.glop.users.exception.UnknownReferenceException;
import com.glop.users.exception.UserNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

/** Traduit les exceptions métier en réponses HTTP (format RFC 9457 ProblemDetail). */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({AlreadyRegisterException.class, ShopAlreadyExistsException.class})
    public ProblemDetail handleConflict(RuntimeException exception) {
        logError(exception);
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(UnknownReferenceException.class)
    public ProblemDetail handleUnknownReference(UnknownReferenceException exception) {
        logError(exception);
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(CatalogueException.class)
    public ProblemDetail handleCatalogue(CatalogueException exception) {
        logError(exception);
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_GATEWAY, exception.getMessage());
    }

    @ExceptionHandler(CatalogueNotFoundException.class)
    public ProblemDetail handleCatalogueNotFound(CatalogueNotFoundException exception) {
        logError(exception);
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ProblemDetail handleNotFound(UserNotFoundException exception) {
        logError(exception);
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ProblemDetail handleInvalidCredentials(InvalidCredentialsException exception) {
        logError(exception);
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException exception) {
        logError(exception);
        Map<String, String> errors = exception.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        error -> error.getField(),
                        error -> String.valueOf(error.getDefaultMessage()),
                        (first, second) -> first));

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Requête invalide.");
        problem.setProperty("errors", errors);
        return problem;
    }

    private void logError(Exception e){
        log.error(e.getMessage());
        for (StackTraceElement ste : e.getStackTrace()){
            log.error(ste.getFileName());
        }
    }

}
