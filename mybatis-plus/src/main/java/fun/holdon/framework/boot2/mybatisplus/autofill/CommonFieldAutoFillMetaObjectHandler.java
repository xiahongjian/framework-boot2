package fun.holdon.framework.boot2.mybatisplus.autofill;


import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import fun.holdon.framework.boot2.context.UserContextHolder;
import fun.holdon.framework.boot2.models.ability.CanModify;
import fun.holdon.framework.boot2.models.ability.HasBaseInfo;
import fun.holdon.framework.boot2.models.ability.HasCreator;
import org.apache.ibatis.reflection.MetaObject;

import java.time.Instant;

/**
 * @Author xhj
 * @Date 2024/11/13 17:29
 */
public class CommonFieldAutoFillMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        Object originalObject = metaObject.getOriginalObject();
        Instant now = Instant.now();
        if (originalObject instanceof HasBaseInfo) {
            strictInsertFill(metaObject, "createdAt", Instant.class, now);
        }
        if (originalObject instanceof HasCreator) {
            strictInsertFill(metaObject, "creator", Long.class, UserContextHolder.currentUserId());
        }
        if (originalObject instanceof CanModify) {
            strictInsertFill(metaObject, "modifier", Long.class, UserContextHolder.currentUserId());
            strictInsertFill(metaObject, "modifiedAt", Instant.class, now);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        Object originalObject = metaObject.getOriginalObject();
        if (originalObject instanceof CanModify) {
            setFieldValByName("modifier", UserContextHolder.currentUserId(), metaObject);
            setFieldValByName("modifiedAt", Instant.now(), metaObject);
        }
    }
}
