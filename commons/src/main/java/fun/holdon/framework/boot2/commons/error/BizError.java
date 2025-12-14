package fun.holdon.framework.boot2.commons.error;

import lombok.Getter;
import lombok.experimental.Accessors;

@Accessors(fluent = true)
@Getter
public class BizError {
    private final int code;
    private final String message;
    private final Object[] params;

    public BizError(int code, String message, Object... params) {
        this.code = code;
        this.message = message;
        this.params = params;
    }
}