package org.pancakelab.cafe.api;

import org.pancakelab.cafe.exception.Error;

import java.io.Serializable;
import java.util.Map;

public class ApiResponse<T> implements Serializable {
    private boolean success;
    private T body;
    private Integer errorCode;
    private String errorMessage;
    private Map<String, String> errorFields;

    public boolean isSuccess() {
        return success;
    }

    public ApiResponse<T> success(boolean success){
        this.success = success;
        return this;
    }

    public T getBody() {
        return body;
    }

    public ApiResponse<T> body(T body){
        this.body = body;
        return this;
    }

    public Integer getErrorCode() {
        return errorCode;
    }

    public ApiResponse<T> errorCode(Integer errorCode) {
        this.errorCode = errorCode;
        return this;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public ApiResponse<T> errorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public Map<String, String> getErrorFields() {
        return errorFields;
    }

    public ApiResponse<T> errorFields(Map<String, String> errorFields) {
        this.errorFields = errorFields;
        return this;
    }

    public static <T> ApiResponse<T> success(){
        return new ApiResponse<T>().success(true);
    }

    public static <T> ApiResponse<T> of(T body){
        return new ApiResponse<T>().success(true).body(body);
    }

    public static <T> ApiResponse<T> ofErrorFields(Map<String, String> errorFields){
        return new ApiResponse<T>()
                .success(false)
                .errorCode(Error.VALIDATION.getErrorCode())
                .errorMessage(Error.VALIDATION.getErrorMessage())
                .errorFields(errorFields);
    }

    public static <T> ApiResponse<T> ofError(Error error){
        return new ApiResponse<T>()
                .success(false)
                .errorCode(error.getErrorCode())
                .errorMessage(error.getErrorMessage());
    }
}
