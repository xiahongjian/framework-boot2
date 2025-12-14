package fun.holdon.framework.boot2.context;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;

import java.util.Objects;
import java.util.Optional;

/**
 * 线程内缓存
 */
public class RequestScopedCache {
    private static final ThreadLocal<Table<String, String, Object>> cacheThreadLocal = new ThreadLocal<>();

    public static void clean() {
        cacheThreadLocal.remove();
    }

    public static <T> void put(String type, String key, T value) {
        Table<String, String, Object> table = cacheThreadLocal.get();
        if (table == null) {
            table = HashBasedTable.create();
            cacheThreadLocal.set(table);
        }
        table.put(Objects.requireNonNull(type), Objects.requireNonNull(key), value);
    }

    public static <T> T get(String type, String key) {
        Table<String, String, Object> table = cacheThreadLocal.get();
        if (table == null || table.isEmpty()) {
            return null;
        }
        return (T) table.get(Objects.requireNonNull(type), Objects.requireNonNull(key));
    }
}
