package fun.holdon.framework.boot2.models.ability;

import java.io.Serializable;
import java.time.Instant;

/**
 * @Author xhj
 * @Date 2024/11/13 15:46
 */
public interface HasBaseInfo extends Serializable {
    Long getId();
    void setId(Long id);
    Instant getCreatedAt();
    void setCreatedAt(Instant createdAt);
}
