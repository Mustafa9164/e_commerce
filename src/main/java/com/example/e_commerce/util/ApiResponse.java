package com.example.e_commerce.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

    private Boolean status;
    private String message;
    private T data;
    private String error;

    public static <T> ApiResponse<T> sucess(String message, T data) {
        return ApiResponse.<T>builder()
                .status(true)
                .message(message)
                .data(data)
                .build();
    }

    public  static <T> ApiResponse<T> error(String message, String error) {
        return ApiResponse.<T>builder()
                .status(false)
                .message(message)
                .error(error)
                .build();
    }
}
