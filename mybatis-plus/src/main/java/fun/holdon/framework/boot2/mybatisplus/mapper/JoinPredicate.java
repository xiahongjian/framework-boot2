package fun.holdon.framework.boot2.mybatisplus.mapper;

import fun.holdon.framework.boot2.mybatisplus.injector.methods.Operator;
import fun.holdon.framework.boot2.mybatisplus.injector.methods.Query;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class JoinPredicate {
    private String joinTable;
    private Query.JoinType type;
    private String queryCol;
    private Object queryValue;
    private Operator operator;
    @Builder.Default
    private boolean caseSensitive = true;
    private String leftTableCol;
    private String rightTableCol;
}
