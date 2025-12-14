package fun.holdon.framework.boot2.commons.check;

import org.apache.commons.lang3.math.NumberUtils;

import java.util.function.Function;

public class NumberFieldCheckRule<T, ID> extends FieldCheckRule<T, ID, String> {


    public NumberFieldCheckRule(Function<T, String> filedGetter, Function<T, Result<ID>> resultProducer) {
        super(filedGetter, resultProducer);
    }

    @Override
    public boolean doCheckValue(String value) {
        return NumberUtils.isParsable(value);
    }
}
