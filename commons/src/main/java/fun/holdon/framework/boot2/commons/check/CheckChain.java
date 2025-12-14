package fun.holdon.framework.boot2.commons.check;



import fun.holdon.framework.boot2.commons.error.BizCheckException;
import fun.holdon.framework.boot2.commons.error.BizError;
import org.apache.commons.collections4.CollectionUtils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class CheckChain<T, ID extends Serializable> {
    /**
     * 遇到错误后是否中断校验
     */
    private final boolean interrupt;
    private final List<CheckRule<T, ID>> rules;
    private final BizError error;
    private final List<Result<ID>> results = new ArrayList<>();

    public CheckChain(boolean interrupt, List<CheckRule<T, ID>> rules, BizError error) {
        this.interrupt = interrupt;
        this.rules = rules;
        this.error = error;
    }

    public void doCheck(T data) {
        for (CheckRule<T, ID> rule : rules) {
            Result<ID> result = rule.check(data);
            if (result != null) {
                results.add(result);
                if (interrupt) {
                    return;
                }
            }
        }
    }

    public void doCheck(List<T> dataList) {
        for (CheckRule<T, ID> rule : rules) {
            List<Result<ID>> check = rule.check(dataList);
            if (CollectionUtils.isNotEmpty(check)) {
                results.addAll(check);
                if (interrupt) {
                    return;
                }
            }
        }
    }

    public void reset() {
        results.clear();
    }

    public void assertNoError() {
        if (results.isEmpty()) {
            return;
        }
        Map<String, List<Result<ID>>> groupedBy = results.stream()
                .collect(Collectors.groupingBy(Result::code));
        List<CheckFailureResult> checkFailureResultList = groupedBy.entrySet().stream()
                .filter(entry -> CollectionUtils.isNotEmpty(entry.getValue()))
                .map(entry -> {
                    List<String> subject = entry.getValue().stream().map(Result::identify).map(Objects::toString).collect(Collectors.toList());
                    return new CheckFailureResult(entry.getKey(), subject, entry.getValue().get(0).message());
                })
                .collect(Collectors.toList());
        throw new BizCheckException(error, checkFailureResultList);
    }

    public List<Result<ID>> results() {
        return results;
    }


    public static <T, ID extends Serializable> Builder<T, ID> builder(boolean interrupt) {
        return new Builder<>(interrupt);
    }

    public static class Builder<T, ID extends Serializable> {
        private final boolean interrupt;
        private final List<CheckRule<T, ID>> rules = new ArrayList<>();
        private BizError error;

        public Builder(boolean interrupt) {
            this.interrupt = interrupt;
        }

        public Builder<T, ID> addRule(CheckRule<T, ID> rule) {
            rules.add(rule);
            return this;
        }

        public Builder<T, ID> checkError(BizError error) {
            this.error = error;
            return this;
        }

        public CheckChain<T, ID> build() {
            Objects.requireNonNull(error);
            return new CheckChain<>(interrupt, rules, error);
        }

    }

}
