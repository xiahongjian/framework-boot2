package fun.holdon.framework.boot2.models.dto;

import lombok.Data;

/**
 * @author xiahongjian
 * @since  2021-01-16 12:33:54
 */
@Data
public class R<T> {
    public static final int OK = 0;
    public static final int FAIL = 50000;
    public static final String SERVER_UNKNOWN_ERROR = "未知错误";

    private int code;
    private String message;
    private T data;

    public R() {
        this.code = OK;
    }

    public R(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public boolean isSuccess() {
        return code == OK;
    }

    public static <T> R<T> fail() {
        return new R<>(FAIL, SERVER_UNKNOWN_ERROR, null);
    }

    public static <T> R<T> fail(String message) {
        return new R<>(FAIL, message, null);
    }

    public static <T> R<T> fail(int code, String message, T data) {
        return new R<>(code, message, data);
    }

    public static <T> R<T> fail(int code, String message) {
        return new R<>(code, message, null);
    }

    public static <T> R<T> ok(T data) {
        return new R<>(OK, null, data);
    }

    public static R<?> ok() {
        return new R<>(OK, null, null);
    }
}
