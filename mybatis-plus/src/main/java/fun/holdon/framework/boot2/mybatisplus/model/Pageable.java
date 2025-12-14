package fun.holdon.framework.boot2.mybatisplus.model;


import fun.holdon.framework.boot2.mybatisplus.injector.methods.SortType;

public interface Pageable {
    int getPageNo();
    int getPageSize();

    String getOrderBy();
    SortType getSortType();
}
