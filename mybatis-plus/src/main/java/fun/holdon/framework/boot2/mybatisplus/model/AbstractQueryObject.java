package fun.holdon.framework.boot2.mybatisplus.model;

import fun.holdon.framework.boot2.mybatisplus.injector.methods.SortType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class AbstractQueryObject implements Pageable {
    private int pageNo;
    private int pageSize;

    /**
     * 默认按id排序
     */
    private String orderBy = "id";
    private SortType sortType = SortType.DESC;
}
