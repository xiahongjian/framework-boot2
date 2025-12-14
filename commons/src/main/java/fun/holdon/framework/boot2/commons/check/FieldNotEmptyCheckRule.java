package fun.holdon.framework.boot2.commons.check;

import org.apache.commons.lang3.StringUtils;

import java.util.function.Function;

public class FieldNotEmptyCheckRule<T, ID> extends FieldCheckRule<T, ID, String> {

    public FieldNotEmptyCheckRule(Function<T, String> filedGetter, Function<T, Result<ID>> resultProducer) {
        super(filedGetter, resultProducer);
    }

    @Override
    public boolean doCheckValue(String value) {
        return StringUtils.isNotEmpty(value);
    }
}
