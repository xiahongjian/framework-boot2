package fun.holdon.framework.boot2.mybatisplus.mapper;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
public class Predicates {
    private Map<String, List<JoinPredicate>> joinPredicates;
    private List<ColQueryPredicate> colQueryPredicates;
}
