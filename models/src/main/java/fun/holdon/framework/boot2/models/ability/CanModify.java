package fun.holdon.framework.boot2.models.ability;

import java.io.Serializable;
import java.time.Instant;

/**
 * @Author xhj
 * @Date 2024/11/13 15:48
 */
public interface CanModify extends Serializable {
    Long getModifier();
    void setModifier(Long modifier);

    Instant getModifiedAt();
    void setModifiedAt(Instant modifiedAt);

    int getVersion();
    void setVersion(int version);
}
