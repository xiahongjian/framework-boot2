package fun.holdon.framework.boot2.mybatisplus.mapper;

import com.baomidou.mybatisplus.annotation.IEnum;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import fun.holdon.framework.boot2.mybatisplus.injector.methods.Operator;
import fun.holdon.framework.boot2.mybatisplus.injector.methods.Query;
import org.apache.ibatis.annotations.Param;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface XBaseMapper<T> extends BaseMapper<T> {

    List<T> selectListByPredicates(@Param("pd") Predicates predicate);

    List<T> selectListByPredicates(IPage<T> page, @Param("pd") Predicates predicate);

    default List<T> selectListByObject(Object object) {
        return selectListByPredicates(buildPredicates(object));
    }

    default <P extends IPage<T>> P selectPageByObject(P page, Object object) {
        page.setRecords(selectListByPredicates(page, buildPredicates(object)));
        return page;
    }

    default Predicates buildPredicates(Object object) {
        if (object == null) {
            return null;
        }
        Predicates predicates = new Predicates();
        Map<String, List<JoinPredicate>> joinPredicates = new HashMap<>();
        List<ColQueryPredicate> colQueryPredicates = new ArrayList<>();
        predicates.setJoinPredicates(joinPredicates);
        predicates.setColQueryPredicates(colQueryPredicates);

        for (Class<?> clazz = object.getClass(); clazz != Object.class; clazz = clazz.getSuperclass()) {
            for (Field field : clazz.getDeclaredFields()) {
                if (!field.isAnnotationPresent(Query.class)) {
                    continue;
                }
                Query query = field.getAnnotation(Query.class);
                // 获取查询字段名称
                String colName = query.column();
                if (StringUtils.isEmpty(colName)) {
                    colName = StringUtils.camelToUnderline(field.getName());
                }
                Operator operator = query.operator();
                Object value = null;
                // 如果不是is null或not null查询，需要获取字段值
                if (operator != Operator.IS_NULL && operator != Operator.NOT_NULL) {
                    String castMethod = query.castMethod();
                    if (StringUtils.isEmpty(castMethod)) {
                        field.setAccessible(true);
                        try {
                            value = field.get(object);
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        try {
                            Method method = clazz.getDeclaredMethod(castMethod);
                            value = method.invoke(object);
                        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    // 如果查询字段值为null且操作符不为IS_NULL和NOT_NULL，则忽略此条件
                    if (value == null) {
                        continue;
                    }
                }
                // 如果是枚举，获取其存储的值
                if (value instanceof IEnum<?>) {
                    IEnum<?> e = (IEnum<?>) value;
                    value = e.getValue();
                }
                Query.Join join = query.join();
                // 非联表查询
                if (StringUtils.isEmpty(join.joinTable())) {
                    colQueryPredicates.add(ColQueryPredicate.builder()
                            .queryCol(colName)
                            .queryValue(value)
                            .operator(operator)
                            .caseSensitive(query.caseSensitive())
                            .build());
                    continue;
                }

                // 联表查询
                JoinPredicate joinPredicate = JoinPredicate.builder()
                        .queryCol(colName)
                        .queryValue(value)
                        .operator(operator)
                        .caseSensitive(query.caseSensitive())
                        .leftTableCol(join.leftTableCol())
                        .rightTableCol(join.rightTableCol())
                        .joinTable(join.joinTable())
                        .type(join.type())
                        .build();
                makeSureJoinTableNoConflict(joinPredicates, joinPredicate);
            }
        }
        return predicates;
    }

    default void makeSureJoinTableNoConflict(Map<String, List<JoinPredicate>> joinPredicates,
                                             JoinPredicate joinPredicate) {
        List<JoinPredicate> list = joinPredicates.getOrDefault(joinPredicate.getJoinTable(), new ArrayList<>());
        if (list.stream().anyMatch(p -> p.getType() != joinPredicate.getType())) {
            throw new IllegalArgumentException("同一个张表不能出现不同的连接方式");
        }
        list.add(joinPredicate);
        joinPredicates.put(joinPredicate.getJoinTable(), list);
    }
}
