package com.zzm.taskmanagersystem.result;

public class ServiceResult {
    public static final int SUCCESS = 1;
    public static final int SYSTEM_ERROR = 0;
    public static final int USER_ERROR = -1;

    private final int code;
    private final String message;
    private final Throwable cause;

    private ServiceResult(int code, String message, Throwable cause) {
        this.code = code;
        this.message = message;
        this.cause = cause;
    }

    public static ServiceResult success(String message) {
        return new ServiceResult(SUCCESS, message, null);
    }

    public static ServiceResult userError(String message) {
        return new ServiceResult(USER_ERROR, message, null);
    }

    public static ServiceResult systemError(String message, Throwable cause) {
        return new ServiceResult(SYSTEM_ERROR, message, cause);
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public Throwable getCause() {
        return cause;
    }

    public boolean isSuccess() {
        return code == SUCCESS;
    }

    public boolean isUserError() {
        return code == USER_ERROR;
    }

    public boolean isSystemError() {
        return code == SYSTEM_ERROR;
    }
}
