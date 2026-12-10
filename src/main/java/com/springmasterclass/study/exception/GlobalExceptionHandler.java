package com.springmasterclass.study.exception;

import com.springmasterclass.study.common.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestControllerAdvice
public class GlobalExceptionHandler {


//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String,String>> handlerValidationException(MethodArgumentNotValidException ex){
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error -> {
//            String fieldName = error.getField();
//            String errorMessage = error.getDefaultMessage();
//            errors.put(fieldName, errorMessage);
//        });
//        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//    }

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ApiResponse<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error -> {
//            String fieldName = error.getField();
//            String errorMessage = error.getDefaultMessage();
//            errors.put(fieldName, errorMessage);
//        });
//
//        return ApiResponse.errorListDataMessages(999, "Lỗi số lượng ", errors);
//    }
@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<ApiResponse<Object>> handleValidationException(
        MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();

    ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
    );

    ApiResponse<Object> response =
            new ApiResponse<>(
                    400,
                    "Dữ liệu không hợp lệ",
                    errors
            );

    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(response);
}

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Objects>> handleRuntimeException(RuntimeException ex) {
        ApiResponse<Objects> response = ApiResponse.error(9999, ex.getMessage());

        return ResponseEntity.badRequest().body(response);
    }
}
