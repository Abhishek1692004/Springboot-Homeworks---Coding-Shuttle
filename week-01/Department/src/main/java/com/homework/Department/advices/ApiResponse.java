package com.homework.Department.advices;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ApiResponse<T> {
    private LocalDateTime timeStamp;
    private T data;
    private List<String> error;

    public ApiResponse() {
        this.timeStamp = LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this();
        this.data = data;
    }

    public ApiResponse(List<String> error) {
        this();
        this.error = error;
    }
}
