package fun.holdon.framework.boot2.commons.check;

import org.springframework.lang.NonNull;

import java.util.Set;
import java.util.function.Function;

public class FieldCheckInCheckRule<T, ID, V> extends FieldCheckRule<T, ID, V> {
    private final Set<V> expectValues;

    public FieldCheckInCheckRule(@NonNull Function<T, V> fieldGetter,
                                 @NonNull Set<V> expectValues,
                                 @NonNull Function<T, Result<ID>> resultProducer) {
        super(fieldGetter, resultProducer);
        this.expectValues = expectValues;
    }

    @Override
    public boolean doCheckValue(V value) {
        return expectValues.contains(value);
    }
}
