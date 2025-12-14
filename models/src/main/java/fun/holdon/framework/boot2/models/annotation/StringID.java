package fun.holdon.framework.boot2.models.annotation;

import java.lang.annotation.*;

/**
 * 标记字段为id字段，需要将long类型序列化时转成字符串
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface StringID {
}
