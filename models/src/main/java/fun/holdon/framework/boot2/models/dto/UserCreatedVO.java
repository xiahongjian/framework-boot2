package fun.holdon.framework.boot2.models.dto;

import fun.holdon.framework.boot2.models.annotation.StringID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreatedVO extends BaseVO {
    @StringID
    private Long creator;
}
