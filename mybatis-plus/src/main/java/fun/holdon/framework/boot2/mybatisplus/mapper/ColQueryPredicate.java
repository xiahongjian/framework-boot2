package fun.holdon.framework.boot2.mybatisplus.mapper;

import fun.holdon.framework.boot2.mybatisplus.injector.methods.Operator;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class ColQueryPredicate {
    private String queryCol;
    private Object queryValue;
    private Operator operator;
    @Builder.Default
    private boolean caseSensitive = true;
}
