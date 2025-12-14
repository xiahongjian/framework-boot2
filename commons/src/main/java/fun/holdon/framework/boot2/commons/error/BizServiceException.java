package fun.holdon.framework.boot2.commons.error;

import fun.holdon.framework.boot2.commons.AppCtxUtils;
import fun.holdon.framework.boot2.commons.WebUtils;
import fun.holdon.framework.boot2.models.ability.HasLocaleMessage;
import lombok.Getter;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.MessageSource;

import java.util.Objects;

@Getter
public class BizServiceException extends BizException implements HasLocaleMessage {
    private static final long serialVersionUID = -1124276831811409398L;
    private BizError bizError;

    public BizServiceException(BizError bizError) {
        this.bizError = Objects.requireNonNull(bizError);
    }

    public BizServiceException(Throwable throwable, BizError bizError) {
        super(throwable);
        this.bizError = Objects.requireNonNull(bizError);
    }

    public BizServiceException(String message) {
        bizError = Errors.of(Codes.SERVER_ERROR, message);
    }

    public BizServiceException(String message, Throwable cause) {
        super(message, cause);
        bizError = Errors.of(Codes.SERVER_ERROR, message);
    }

    public BizServiceException(Throwable cause) {
        super(cause);
    }

    @Override
    public String getMessage() {
        if (bizError == null) {
            return super.getMessage();
        }
        String msg = "Biz error[" + bizError.code() + "]: " + bizError.message();
        if (ArrayUtils.isNotEmpty(bizError.params())) {
            msg += ", [" + StringUtils.join(bizError.params(), ",") + "]";
        }
        return msg;
    }

    @Override
    public String getLocaleMessage() {
        if (bizError == null) {
            return getMessage();
        }
        return AppCtxUtils.getBean(MessageSource.class)
                .getMessage(bizError.message(), bizError.params(), bizError.message(), WebUtils.getLocale());
    }
}
