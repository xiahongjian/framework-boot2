package fun.holdon.framework.boot2.commons.inject;

import java.lang.annotation.*;

/**
 * 用于注入标记字段需要进行值注入
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface InjectValue {
    /**
     * 注入类型
     */
    Class<?> provider() default NestedInjectProvider.class;

    /**
     * 依赖字段
     */
    String dependOn() default "";

    /**
     * 根据注入类型获取到的注入对象中的字段，
     * 为空时则将这个对象直接注入
     */
    String targetField() default "";

    /**
     * 注入配置（有些注入可能需要额外的信息，使用这个传入）
     */
    InjectConfig[] configs() default {};

    @interface InjectConfig {
        String name() default "";
        String value() default "";
    }

    class NestedInjectProvider {}
}
