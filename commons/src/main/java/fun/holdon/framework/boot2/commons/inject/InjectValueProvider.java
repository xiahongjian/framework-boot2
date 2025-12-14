package fun.holdon.framework.boot2.commons.inject;


import java.lang.reflect.Field;

public interface InjectValueProvider {
    void inject(InjectValue injectValueAnnotation, Field field, Object context);
}
