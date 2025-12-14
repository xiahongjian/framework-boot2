package fun.holdon.framework.boot2.models.ability;

import java.io.Serializable;

/**
 * @Author xhj
 * @Date 2024/11/13 15:47
 */
public interface HasCreator extends Serializable {
    Long getCreator();
    void setCreator(Long creator);
}
