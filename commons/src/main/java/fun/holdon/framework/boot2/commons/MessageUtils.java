package fun.holdon.framework.boot2.commons;

import org.springframework.context.MessageSource;

import java.text.MessageFormat;
import java.util.Optional;

public class MessageUtils {
    public static String getLocaleMessage(String code, Object... params) {
        return Optional.ofNullable(AppCtxUtils.getBean(MessageSource.class))
                .map(messageSource -> messageSource.getMessage(code, params, code, WebUtils.getLocale()))
                .orElse(MessageFormat.format(code, params));
    }
}
