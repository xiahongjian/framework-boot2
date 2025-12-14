package fun.holdon.framework.boot2.mybatisplus.utils;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import fun.holdon.framework.boot2.mybatisplus.injector.methods.SortType;
import fun.holdon.framework.boot2.mybatisplus.model.Pageable;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class PageUtils {

    public static <T, E> Page<T> transform(Page<E> page, Function<E, T> transformer) {
        List<T> records = page.getRecords().stream().map(transformer).collect(Collectors.toList());
        Page<T> result = new Page<>();
        result.setRecords(records);
        result.setTotal(page.getTotal());
        result.setSize(page.getSize());
        result.setCurrent(page.getCurrent());
        return result;
    }

    public static <T> IPage<T> toPage(Object object) {
        if (object instanceof Pageable) {
            Pageable pageable = (Pageable) object;
            Page<T> page = Page.of(pageable.getPageNo(), pageable.getPageSize());
            page.addOrder(pageable.getSortType() == SortType.ASC
                    ? OrderItem.asc(pageable.getOrderBy())
                    : OrderItem.desc(pageable.getOrderBy()));
            return page;
        }
        return null;
    }
}
