package fun.holdon.framework.boot2.commons.inject;

public interface InjectCache {
    Object get(InjectValue injectValueAnno, Object dependOnValue);

    void set(InjectValue injectValueAnno, Object dependOnValue, Object value);
}
