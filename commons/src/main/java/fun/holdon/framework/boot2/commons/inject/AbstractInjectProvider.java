package fun.holdon.framework.boot2.commons.inject;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.*;

@Slf4j
public abstract class AbstractInjectProvider implements InjectValueProvider {
    @Override
    public void inject(InjectValue injectValueAnnotation, Field field, Object context) {
        if (context == null) {
            return;
        }
        String dependOn = injectValueAnnotation.dependOn();
        if (StringUtils.isEmpty(dependOn)) {
            log.warn("[{}]类的[{}]字段依赖注入的字段为空", context.getClass().getCanonicalName(), field.getName());
            return;
        }
        Object dependOnValue = getFieldValue(context, dependOn);
        String targetField = injectValueAnnotation.targetField();
        Object targetValue = null;
        // 考虑这里做一个线程级的缓存
        InjectCache cache = getCache();
        if (cache != null) {
            targetValue = cache.get(injectValueAnnotation, dependOnValue);
        }
        if (targetValue != null) {
            setFieldValue(field, context, targetValue);
            return;
        }
        targetValue = getTargetValue(injectValueAnnotation, dependOnValue);
        if (StringUtils.isNotEmpty(targetField)) {
            targetValue = getFieldValue(targetValue, targetField);
        }
        if (targetValue != null && cache != null) {
            cache.set(injectValueAnnotation, dependOnValue, targetValue);
        }
        // 只有不为null的时候才设置
        if (targetValue != null) {
            setFieldValue(field, context, targetValue);
        }
    }

    /**
     * 如果需要实现缓存，重新这个方法
     * @return
     */
    protected InjectCache getCache() {
        return null;
    }

    @SneakyThrows
    protected void setFieldValue(Field field, Object context, Object targetValue) {
        Method setterMethod = getSetterMethod(targetValue.getClass(), field);
        if (setterMethod != null) {
            setterMethod.invoke(context, targetValue);
            return;
        }
        if (!Modifier.isPublic(field.getModifiers())) {
            field.setAccessible(true);
        }
        field.set(context, targetValue);
    }

    protected abstract Object getTargetValue(InjectValue injectValueAnnotation, Object dependOnValue);


    @SneakyThrows
    protected Object getFieldValue(Object target, String fieldName) {
        Field field = target.getClass().getDeclaredField(fieldName);
        Method getterMethod = getGetterMethod(target.getClass(), field);
        if (getterMethod != null) {
            return getterMethod.invoke(target);
        }
        if (!Modifier.isPublic(field.getModifiers())) {
            field.setAccessible(true);
        }
        return field.get(field);
    }


    protected Method getGetterMethod(Class<?> clazz, Field field) {
        String methodName = getterName(field);
        for (Method method : ReflectionUtils.getDeclaredMethods(clazz)) {
            if (methodName.equals(method.getName())) {
                return method;
            }
        }
        return null;
    }

    protected Method getSetterMethod(Class<?> clazz, Field field) {
        String methodName = setterName(field);
        for (Method method : ReflectionUtils.getDeclaredMethods(clazz)) {
            if (methodName.equals(method.getName())) {
                return method;
            }
        }
        return null;
    }

    protected String getterName(Field field) {
        String name = field.getName();
        Class<?> type = field.getType();
        if (type == boolean.class) {
            return "is" + name.substring(0, 1).toUpperCase() + name.substring(1);
        } else {
            return "get" + name.substring(0, 1).toUpperCase() + name.substring(1);
        }
    }

    private String setterName(Field field) {
        String name = field.getName();
        return "set" + name.substring(0, 1).toUpperCase() + name.substring(1);
    }
}
