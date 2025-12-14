package fun.holdon.framework.boot2.commons.error;

import fun.holdon.framework.boot2.commons.AppCtxUtils;
import fun.holdon.framework.boot2.commons.WebUtils;
import fun.holdon.framework.boot2.commons.check.CheckFailureResult;
import fun.holdon.framework.boot2.models.ability.HasLocaleMessage;
import lombok.Getter;
import org.springframework.context.MessageSource;

import java.util.List;
import java.util.Objects;

@Getter
public class BizCheckException extends BizException implements HasLocaleMessage {
    private static final long serialVersionUID = 1751109798115291461L;

    private final BizError bizError;
    private final List<CheckFailureResult> checkFailureResultList;

    public BizCheckException(Throwable throwable, BizError bizError, List<CheckFailureResult> checkFailureResultList) {
        super(throwable);
        this.bizError = bizError;
        this.checkFailureResultList = checkFailureResultList;
    }

    public BizCheckException(BizError bizError, List<CheckFailureResult> checkFailureResultList) {
        this.bizError = Objects.requireNonNull(bizError);
        this.checkFailureResultList = checkFailureResultList;
    }

    @Override
    public String getLocaleMessage() {
        return AppCtxUtils.getBean(MessageSource.class)
                .getMessage(bizError.message(), bizError.params(), bizError.message(), WebUtils.getLocale());
    }
}
