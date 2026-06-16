package com.ecommerce.orderservice.exception;

import com.ecommerce.orderservice.dto.ApiResponseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Xử lý lỗi Không tìm thấy Order (404 Not Found)
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ApiResponseError> handleOrderNotFoundException(OrderNotFoundException ex) {
        ApiResponseError errorResponse = new ApiResponseError(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(), // "Not Found"
                ex.getMessage() // "Order với ID ... không tồn tại trên hệ thống!"
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    // 2. Xử lý lỗi Trùng lặp dữ liệu (409 Conflict)
    @ExceptionHandler(DuplicateOrderException.class)
    public ResponseEntity<ApiResponseError> handleDuplicateOrderException(DuplicateOrderException ex) {
        ApiResponseError errorResponse = new ApiResponseError(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(), // "Conflict"
                ex.getMessage() // Ví dụ: "Mã đơn hàng đã tồn tại!"
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    // 3. Xử lý lỗi Validation / Validate dữ liệu đầu vào (400 Bad Request)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseError> handleValidationException(MethodArgumentNotValidException ex) {
        // Gom các lỗi thực tế từ các field lại thành một chuỗi tin nhắn để nhét vào trường 'message'
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });

        ApiResponseError errorResponse = new ApiResponseError(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(), // "Bad Request"
                "Dữ liệu không hợp lệ: " + errors.toString() // Trả ra danh sách các trường bị lỗi dữ liệu
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    // 4. Xử lý tất cả các lỗi hệ thống/lỗi không xác định khác (500 Internal Server Error)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleGenericException(Exception ex) {
        ApiResponseError errorResponse = new ApiResponseError(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), // "Internal Server Error"
                "Hệ thống gặp sự cố ngoài ý muốn: " + ex.getMessage()
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

