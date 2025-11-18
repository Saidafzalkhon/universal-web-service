package uz.java.dev.universalwebservice.exception;

public enum ErrorCode {

    OK(0, "Ok"),
    INVALID_CREDENTIALS(1, "Invalid username or password"),
    VALIDATION_ERROR(2, "Validation error"),
    NOT_FOUND(3, "Wallet not found"),
    LIMIT_EXCEEDED(4, "Amount exceeds limit"),
    INTERNAL_ERROR(5, "Internal error");

    private final int code;
    private final String defaultMessage;

    ErrorCode(int code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    public int getCode() {
        return code;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
}
