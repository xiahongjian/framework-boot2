package fun.holdon.framework.boot2.models.dto;

import fun.holdon.framework.boot2.models.annotation.StringID;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class BaseVO {
    @StringID
    private Long id;
    private Instant createdAt;
}
