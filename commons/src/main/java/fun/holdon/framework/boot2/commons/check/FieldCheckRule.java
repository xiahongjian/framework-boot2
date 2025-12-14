package fun.holdon.framework.boot2.commons.check;

import org.springframework.lang.NonNull;

import java.util.Objects;
import java.util.function.Function;

public abstract class FieldCheckRule<T, ID, V> implements CheckRule<T, ID>{
    private final Function<T, V> filedGetter;
    private final Function<T, Result<ID>> resultProducer;

    public FieldCheckRule(@NonNull Function<T, V> filedGetter, Function<T, Result<ID>> resultProducer) {
        this.filedGetter = filedGetter;
        this.resultProducer = resultProducer;
    }

    @Override
    public Result<ID> check(T data) {
        V value = filedGetter.apply(data);
        return doCheckValue(value) ? null : buildResult(data);
    }

    @Override
    public Result<ID> buildResult(T data) {
        return Objects.requireNonNull(resultProducer.apply(data));
    }

    public abstract boolean doCheckValue(V value);
}
