package fun.holdon.framework.boot2.context.model;

import java.io.Serializable;

public interface UserInfo extends Serializable {
    long getId();

    String getUsername();

    void setUsername(String username);

    String getFullName();
}