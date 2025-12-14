package fun.holdon.framework.boot2.commons.check;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

@Accessors(fluent = true)
@Getter
@RequiredArgsConstructor
public class Result<ID> {
    private final String code;
    private final ID identify;
    private final String message;
}