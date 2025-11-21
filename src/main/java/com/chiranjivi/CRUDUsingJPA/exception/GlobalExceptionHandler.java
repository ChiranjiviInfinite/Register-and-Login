package com.chiranjivi.CRUDUsingJPA.exception;
import com.chiranjivi.CRUDUsingJPA.response.CustomResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    //  Wrong password
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<CustomResponse> handleBadCredentials(BadCredentialsException ex,
                                                               HttpServletRequest request) {
        CustomResponse response = new CustomResponse(
                400,
                "Bad Credentials",
                "Invalid email or password.",
                request.getRequestURI()
        );
        return ResponseEntity.status(400).body(response);
    }
}
