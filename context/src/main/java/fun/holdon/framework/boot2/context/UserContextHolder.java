package fun.holdon.framework.boot2.context;

import com.alibaba.ttl.TransmittableThreadLocal;
import fun.holdon.framework.boot2.context.model.UserContext;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public class UserContextHolder {
    // 使用ttl却表线程之前传递不会丢失
    private static TransmittableThreadLocal<UserContext> userContextThreadLocal = new TransmittableThreadLocal<>();

    public static void setUserContext(UserContext userContext) {
        userContextThreadLocal.set(userContext);
    }

    public static UserContext currentUserContext() {
        UserContext userContext = userContextThreadLocal.get();
        if (userContext != null) {
            return userContext;
        }

        userContext = (UserContext) Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication())
                .map(Authentication::getPrincipal)
                .orElse(null);
        if (userContext != null) {
            setUserContext(userContext);
        }
        return userContext;
    }

    public static void removeUserContext() {
        userContextThreadLocal.remove();
    }

    public static Long currentUserId() {
        return Optional.ofNullable(currentUserContext())
                .map(UserContext::getUserId)
                .orElse(null);
    }
}
