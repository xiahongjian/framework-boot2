package fun.holdon.framework.boot2.mybatisplus.injector.methods;

import lombok.Getter;

import java.lang.annotation.*;

/**
 * 查询字段标注注解
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Query {

    /**
     * 查询字段，未提供时使用字段名的下划线形式。如果是联表查询，则此字段为关联表中的字段
     */
    String column() default "";

    Operator operator() default Operator.EQ;

    /**
     * 查询时是否大小写敏感
     */
    boolean caseSensitive() default true;

    /**
     * 字段值转换方法
     */
    String castMethod() default "";

    /**
     * 联表查询
     */
    Join join() default @Join();

    @Getter
    enum JoinType {
        LEFT("left join"),
        RIGHT("right join"),
        INNER("inner join");
        private final String value;
        JoinType(String value) {
            this.value = value;
        }
    }


    @Target(ElementType.FIELD)
    @Retention(RetentionPolicy.RUNTIME)
    @interface Join {
        JoinType type() default JoinType.LEFT;

        /**
         * 连接的表
         */
        String joinTable() default "";

        String leftTableCol() default "id";

        String rightTableCol() default "id";

    }
}
