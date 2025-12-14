package fun.holdon.framework.boot2.commons;


import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AppCtxUtils implements ApplicationContextAware {
    private static ApplicationContext ctx;
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        ctx = applicationContext;
    }

    public static ApplicationContext getApplicationContext() {
        if (ctx == null) {
            throw new IllegalStateException("ApplicationContext not initialized");
        }
        return ctx;
    }

    public static <T> T getBean(Class<T> clazz) {
        return Optional.ofNullable(ctx)
                .map(ctx -> ctx.getBean(clazz))
                .orElse(null);
    }
}
