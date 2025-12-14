package fun.holdon.framework.boot2.commons.inject;

import fun.holdon.framework.boot2.commons.AppCtxUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.context.ApplicationContext;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

@Slf4j
public abstract class InjectUtils {

    public static Object inject(Object target) {
        if (target == null) {
            return null;
        }
        if (target.getClass().getAnnotation(Inject.class) == null) {
            return target;
        }
        return inject(target, getProviders());
    }

    private static Object inject(Object target, Collection<InjectValueProvider> providers) {
        if (CollectionUtils.isEmpty(providers)) {
            return target;
        }

        if (target instanceof Collection) {
            handleCollection(target, providers);
        } else if (target instanceof Map) {
            handleMap(target, providers);
        } else {
            handleObject(target, providers);
        }
        return target;
    }

    private static void handleCollection(Object target, Collection<InjectValueProvider> providers) {
        Collection<Object> col = (Collection<Object>) target;
        for (Object o : col) {
            handleObject(o, providers);
        }
    }

    private static void handleMap(Object target, Collection<InjectValueProvider> providers) {
        Map<Object, Object> map = (Map<Object, Object>) target;
        // 只处理value，不处理key
        for (Object value : map.values()) {
            handleObject(value, providers);
        }
    }

    @SneakyThrows
    private static void handleObject(Object target, Collection<InjectValueProvider> providers) {
        for (Class<?> clazz = target.getClass(); clazz != Object.class; clazz = clazz.getSuperclass()) {
            for (Field field : clazz.getDeclaredFields()) {
                InjectValue injectValue = field.getAnnotation(InjectValue.class);
                if (injectValue == null) {
                    continue;
                }
                // 如果为指定type，则表明该字段需要嵌套注入
                if (injectValue.provider().equals(InjectValue.NestedInjectProvider.class)) {
                    Object fieldValue = getFieldValue(target, field);
                    fieldValue = inject(fieldValue);
                    field.set(target, fieldValue);
                } else {
                    for (InjectValueProvider provider : providers) {
                        if (injectValue.provider().equals(provider.getClass())) {
                            provider.inject(injectValue, field, target);
                            break;
                        }
                    }
                }
            }
        }
    }

    @SneakyThrows
    private static Object getFieldValue(Object target, Field field) {
        if (!Modifier.isPublic(field.getModifiers())) {
            field.setAccessible(true);
        }
        return field.get(target);
    }

    private static Collection<InjectValueProvider> getProviders() {
        try {
            ApplicationContext appCtx = AppCtxUtils.getApplicationContext();
            Map<String, InjectValueProvider> map =
                    appCtx.getBeansOfType(InjectValueProvider.class);
            return map.values();
        } catch (Exception ignore) {
            // 如果获取ApplicationContext则说明无法获取InjectValueProvider
        }
        return Collections.emptyList();
    }
}
