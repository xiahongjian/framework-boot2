package fun.holdon.framework.boot2.mybatisplus.injector.methods;

import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlSource;

public class SelectListByPredicates extends AbstractMethod {
    private static final String selectTpl = "select t.* from %s as t ";
    private static final String predicateTpl = "<if test=\"pd.joinPredicates != null and !pd.joinPredicates.isEmpty()\">\n" +
            "                <foreach collection=\"pd.joinPredicates\" index=\"joinTable\" item=\"joins\" separator=\",\">\n" +
            "                    ${joins[0].type.value} ${joinTable} as als_${joinTable} on t.${joins[0].leftTableCol} = als_${joinTable}.${joins[0].rightTableCol}\n" +
            "                </foreach>\n" +
            "            </if>\n" +
            "            <where>\n" +
            "                <if test=\"pd.colQueryPredicates != null and !pd.colQueryPredicates.isEmpty()\">\n" +
            "                    <foreach collection=\"pd.colQueryPredicates\" item=\"predicate\">\n" +
            "                        and <choose><when test=\"predicate.caseSensitive\">t.${predicate.queryCol}</when><otherwise>upper(t.${predicate.queryCol})</otherwise></choose>\n" +
            "                        <choose>\n" +
            "                            <when test=\"predicate.operator.name() == 'EQ'\"> = <choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose></when>\n" +
            "                            <when test=\"predicate.operator.name() == 'NE'\"> != <choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose></when>\n" +
            "                            <when test=\"predicate.operator.name() == 'GT'\"> &gt; <choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose></when>\n" +
            "                            <when test=\"predicate.operator.name() == 'GE'\"> &gt;= <choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose></when>\n" +
            "                            <when test=\"predicate.operator.name() == 'LT'\"> &lt; <choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose></when>\n" +
            "                            <when test=\"predicate.operator.name() == 'LE'\"> &lt;= <choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose></when>\n" +
            "                            <when test=\"predicate.operator.name() == 'IS_NULL'\"> is null</when>\n" +
            "                            <when test=\"predicate.operator.name() == 'NOT_NULL'\"> is not null</when>\n" +
            "                            <when test=\"predicate.operator.name() == 'STARTS_WITH'\"> like concat(<choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose>,'%')</when>\n" +
            "                            <when test=\"predicate.operator.name() == 'ENDS_WITH'\"> like concat('%',<choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose>)</when>\n" +
            "                            <when test=\"predicate.operator.name() == 'LIKE'\"> like concat('%', <choose><when test=\"predicate.caseSensitive\">#{predicate.queryValue}</when><otherwise>upper(#{predicate.queryValue})</otherwise></choose>,'%')</when>\n" +
            "                        </choose>\n" +
            "                    </foreach>\n" +
            "                </if>\n" +
            "                <if test=\"pd.joinPredicates != null and !pd.joinPredicates.isEmpty()\">\n" +
            "                    <foreach collection=\"pd.joinPredicates\" index=\"joinTable\" item=\"joins\">\n" +
            "                        <if test=\"joins != null and !joins.isEmpty()\">\n" +
            "                            <foreach collection=\"joins\" item=\"join\">\n" +
            "                                and <choose><when test=\"join.caseSensitive\">als_${joinTable}.${join.queryCol}</when><otherwise>upper(als_${joinTable}.${join.queryCol})</otherwise></choose>\n" +
            "                                <choose>\n" +
            "                                    <when test=\"join.operator.name() == 'EQ'\"> = <choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose></when>\n" +
            "                                    <when test=\"join.operator.name() == 'NE'\"> != <choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose></when>\n" +
            "                                    <when test=\"join.operator.name() == 'GT'\"> &gt; <choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose></when>\n" +
            "                                    <when test=\"join.operator.name() == 'GE'\"> &gt;= <choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose></when>\n" +
            "                                    <when test=\"join.operator.name() == 'LT'\"> &lt; <choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose></when>\n" +
            "                                    <when test=\"join.operator.name() == 'LE'\"> &lt;= <choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose></when>\n" +
            "                                    <when test=\"join.operator.name() == 'IS_NULL'\"> is null</when>\n" +
            "                                    <when test=\"join.operator.name() == 'NOT_NULL'\"> is not null</when>\n" +
            "                                    <when test=\"join.operator.name() == 'STARTS_WITH'\"> like concat(<choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose>,'%')</when>\n" +
            "                                    <when test=\"join.operator.name() == 'ENDS_WITH'\"> like concat('%',<choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose>)</when>\n" +
            "                                    <when test=\"join.operator.name() == 'LIKE'\"> like concat('%', <choose><when test=\"join.caseSensitive\">#{join.queryValue}</when><otherwise>upper(#{join.queryValue})</otherwise></choose>,'%')</when>\n" +
            "                                </choose>\n" +
            "                            </foreach>\n" +
            "                        </if>\n" +
            "                    </foreach>\n" +
            "                </if>\n" +
            "            </where>";

    public SelectListByPredicates() {
        super("selectListByPredicates");
    }

    @Override
    public MappedStatement injectMappedStatement(Class<?> mapperClass, Class<?> modelClass, TableInfo tableInfo) {
        String sql = String.format(selectTpl, tableInfo.getTableName()) + predicateTpl;
        SqlSource sqlSource = super.createSqlSource(configuration, "<script>" + sql + "</script>", modelClass);
        return this.addSelectMappedStatementForTable(mapperClass, methodName, sqlSource, tableInfo);
    }
}
