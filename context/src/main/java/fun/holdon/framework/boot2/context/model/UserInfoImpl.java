package fun.holdon.framework.boot2.context.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class UserInfoImpl implements UserInfo {
    private long id;
    private String username;
    private String fullName;

    public static UserInfoImpl from(UserContext details) {
        UserInfoImpl info = new UserInfoImpl();
        info.setId(details.getUserId());
        info.setUsername(details.getUsername());
        info.setFullName(details.getFullName());
        return info;
    }
}
