package co.com.api.validators;

import lombok.Getter;

public class ValidationResult<T> {

    @Getter
    private final boolean valid;
    @Getter
    private final T data;
    @Getter
    private final Object error;

    private ValidationResult(boolean valid, T data, Object error) {
        this.valid = valid;
        this.data = data;
        this.error = error;
    }

    public static <T> ValidationResult<T> valid(T data) {
        return new ValidationResult<>(true, data, null);
    }

    public static <T> ValidationResult<T> invalid(Object error) {
        return new ValidationResult<>(false, null, error);
    }
}
