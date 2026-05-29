package com.example.demo.exception;

import com.example.demo.model.dto.response.responseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400 - lỗi validation từ @Valid trên @RequestBody
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<responseDto<Object>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err ->
                errors.put(err.getField(), err.getDefaultMessage())
        );

        responseDto<Object> body = responseDto.builder()
                .success(false)
                .message("Dữ liệu không hợp lệ")
                .data(null)
                .errors(errors)
                .httpStatus(HttpStatus.BAD_REQUEST)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 400 - JSON sai cú pháp hoặc giá trị enum không hợp lệ
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<responseDto<Object>> handleNotReadable(HttpMessageNotReadableException ex) {
        responseDto<Object> body = responseDto.builder()
                .success(false)
                .message("Request body không đọc được hoặc sai định dạng")
                .data(null)
                .errors(ex.getMostSpecificCause().getMessage())
                .httpStatus(HttpStatus.BAD_REQUEST)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 400 - sai kiểu path variable, ví dụ /patients/abc khi cần Long
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<responseDto<Object>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String msg = "Tham số '" + ex.getName() + "' phải là kiểu "
                + (ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "hợp lệ");

        responseDto<Object> body = responseDto.builder()
                .success(false)
                .message(msg)
                .data(null)
                .errors(null)
                .httpStatus(HttpStatus.BAD_REQUEST)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 404 - không tìm thấy resource
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<responseDto<Object>> handleNotFound(ResourceNotFoundException ex) {
        responseDto<Object> body = responseDto.builder()
                .success(false)
                .message(ex.getMessage())
                .data(null)
                .errors(null)
                .httpStatus(HttpStatus.NOT_FOUND)
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}
