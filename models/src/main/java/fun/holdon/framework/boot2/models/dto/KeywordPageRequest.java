package fun.holdon.framework.boot2.models.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KeywordPageRequest extends PageRequest {
    private String keyword;
}
