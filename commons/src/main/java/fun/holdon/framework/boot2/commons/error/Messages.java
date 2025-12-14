package fun.holdon.framework.boot2.commons.error;

public interface Messages {
    String NOT_EMPTY = "common.not.empty";

    String PARAM_CHECK_FAILED = "param.check.failed";

    String AUTH_UNAUTHENTICATED = "auth.unauthenticated";
    String AUTH_ACCOUNT_LOCKED = "auth.account.locked";
    String AUTH_ACCOUNT_CREDENTIAL_EXPIRED = "auth.account.credential.expired";
    String AUTH_ACCOUNT_EXPIRED = "auth.account.expired";
    String AUTH_ACCOUNT_DISABLED = "auth.account.disabled";
    String AUTH_ACCOUNT_BAD_CREDENTIALS = "auth.account.bad.credentials";
    String AUTH_ACCOUNT_BAD_TOKEN = "auth.account.bad.token";
    String AUTH_ACCOUNT_NO_PERMISSION = "auth.account.no.permission";
    String AUTH_USER_DOES_NOT_EXIST = "auth.user.does.not.exist";
    String AUTH_TOKEN_DID_NOT_PROVIDED = "auth.token.did.not.provided";

    String DATA_NOT_EXIST = "data.not.exist";
    String DATA_UPDATE_FAILED = "data.update.failed";
    String DATA_OPTIMISTIC_LOCKER_ERROR = "data.optimistic.locker.error";

    String SERVER_UNKNOWN_ERROR = "server.unknown.error";
}
