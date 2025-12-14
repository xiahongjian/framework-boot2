package fun.holdon.framework.boot2.commons.check;


import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public interface CheckRule<T, ID> {
    Result<ID> check(T data);

    default List<Result<ID>> check(@NonNull List<T> data) {
        return data.stream()
                .map(this::check)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    Result<ID> buildResult(T data);
}
