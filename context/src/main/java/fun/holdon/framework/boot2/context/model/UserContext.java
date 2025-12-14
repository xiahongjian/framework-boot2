package fun.holdon.framework.boot2.context.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserContext {
    private Long userId;
    private String username;
    private String fullName;
}
