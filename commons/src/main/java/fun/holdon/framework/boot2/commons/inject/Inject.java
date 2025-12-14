package fun.holdon.framework.boot2.commons.inject;

import java.lang.annotation.*;

/**
 * 用于标记这个类包含需要注入的字段
 */
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Inject {
}
