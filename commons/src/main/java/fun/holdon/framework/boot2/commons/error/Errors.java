package fun.holdon.framework.boot2.commons.error;

public class Errors {
    /**
     * 参数校验失败
     */
    public static final BizError PARAM_CHECK_FAILED = new BizError(Codes.PARAM_CHECK_FAILED, Messages.PARAM_CHECK_FAILED);

    /**
     * 未认证
     */
    public static final BizError UNAUTHENTICATED = new BizError(Codes.UNAUTHENTICATED, Messages.AUTH_UNAUTHENTICATED);
    /**
     * 账号已锁定
     */
    public static final BizError ACCOUNT_LOCKED = new BizError(Codes.ACCOUNT_LOCKED, Messages.AUTH_ACCOUNT_LOCKED);
    /**
     * 凭证已过期
     */
    public static final BizError CREDENTIAL_EXPIRED = new BizError(Codes.CREDENTIALS_EXPIRED, Messages.AUTH_ACCOUNT_CREDENTIAL_EXPIRED);
    /**
     * 账号已过期
     */
    public static final BizError ACCOUNT_EXPIRED = new BizError(Codes.ACCOUNT_EXPIRED, Messages.AUTH_ACCOUNT_EXPIRED);
    /**
     * 账号已禁用
     */
    public static final BizError ACCOUNT_DISABLED = new BizError(Codes.ACCOUNT_DISABLED, Messages.AUTH_ACCOUNT_DISABLED);
    /**
     * 凭证不正确
     */
    public static final BizError BAD_CREDENTIALS = new BizError(Codes.BAD_CREDENTIALS, Messages.AUTH_ACCOUNT_BAD_CREDENTIALS);
    /**
     * token格式不正确
     */
    public static final BizError BAD_TOKEN = new BizError(Codes.ERROR_TOKEN, Messages.AUTH_ACCOUNT_BAD_TOKEN);
    /**
     * 无权限
     */
    public static final BizError NO_PERMISSION = new BizError(Codes.NO_PERMISSION, Messages.AUTH_ACCOUNT_NO_PERMISSION);


    /**
     * 数据不存在
     */
    public static final BizError DATA_NOT_EXIST = new BizError(Codes.DATA_NOT_EXIST, Messages.DATA_NOT_EXIST);
    /**
     * 数据更新失败
     */
    public static final BizError DATA_UPDATE_FAILED = new BizError(Codes.DATA_UPDATE_FAILED, Messages.DATA_UPDATE_FAILED);

    /**
     * 服务端未知异常
     */
    public static final BizError SERVER_ERROR = new BizError(Codes.SERVER_ERROR, Messages.SERVER_UNKNOWN_ERROR);


    public static BizError of(int code, String msg, Object... params) {
        return new BizError(code, msg, params);
    }

    /**
     * 构造数据检查错误
     * @param msg
     * @param params
     * @return
     */
    public static BizError newCheckError(String msg, Object... params) {
        return new BizError(Codes.CHECK_FAILED, msg, params);
    }

    public static BizError newServerError(String msg, Object... params) {
        return new BizError(Codes.SERVER_ERROR, msg, params);
    }

    public static BizError newParamError(String msg, Object... params) {
        return new BizError(Codes.PARAM_ERROR, msg, params);
    }
}
