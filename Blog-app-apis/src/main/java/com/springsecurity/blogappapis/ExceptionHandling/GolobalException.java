package com.springsecurity.blogappapis.ExceptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GolobalException {

    @ExceptionHandler(ResourcenNotFound.class)
    public ResponseEntity<Map<String,String>> resourceNotFound(ResourcenNotFound EX){
         String message= EX.getMessage();
         Map<String,String> map = new HashMap<>();
         map.put("message",message);
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> HandlerMethodArgument(MethodArgumentNotValidException EX){

        Map<String,String> map = new HashMap<>();

        EX.getBindingResult().getAllErrors().forEach((error)->{
        String FieldName=((FieldError)error).getField();
            String message= error.getDefaultMessage();
            map.put(FieldName,message);
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<Map<String,String>> resourceNameNotFound(UsernameNotFoundException EX){
        String message= EX.getMessage();
        Map<String,String> map = new HashMap<>();
        map.put("message",message);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }
}
