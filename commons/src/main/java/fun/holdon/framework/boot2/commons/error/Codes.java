package fun.holdon.framework.boot2.commons.error;

/**
 * @author xiahongjian
 * @since  2020-05-30 04:01:57
 */
public interface Codes {
    /**
     * OK
     */
    int OK = 0;

    /**
     * 数据校验错误，一般用于数据校验异常
     */
    int CHECK_FAILED = 140000;

    /**
     * 参数校验失败
     */
    int PARAM_CHECK_FAILED = 140001;

    /**
     * 参数错误
     */
    int PARAM_ERROR = 10000;

    /**
     * 未登录
     */
    int UNAUTHENTICATED = 30000;
    /**
     * 账号已锁定
     */
    int ACCOUNT_LOCKED = 30001;
    /**
     * 凭证过期
     */
    int CREDENTIALS_EXPIRED = 30002;
    /**
     * 账号过期
     */
    int ACCOUNT_EXPIRED = 30003;
    /**
     * 账号已禁用
     */
    int ACCOUNT_DISABLED = 30004;
    /**
     * 凭证信息错误
     */
    int BAD_CREDENTIALS = 30005;
    /**
     * token格式不正确
     */
    int ERROR_TOKEN = 30006;
    /**
     * 无权限
     */
    int NO_PERMISSION = 30007;
    /**
     * 用户不存在
     */
    int USER_DOES_NOT_EXIST = 30008;
    /**
     * 未提供token
     */
    int TOKEN_DID_NOT_PROVIDED = 30009;

    /**
     * 数据不存在
     */
    int DATA_NOT_EXIST = 40000;
    /**
     * 重复数据
     */
    int DUPLICATE_DATA = 40001;
    /**
     * 数据更新失败
     */
    int DATA_UPDATE_FAILED = 40002;
    /**
     * 数据验证失败
     */
    int VALIDATE_FAILED = 40003;
    /**
     * 导入失败
     */
    int IMPORT_FAILED = 40004;
    /**
     * 转换错误
     */
    int CONVERT_FAILED = 40005;
    /**
     * 乐观锁错误
     */
    int OPTIMISTIC_LOCKER_ERROR = 40006;


    /**
     * 系统错误
     */
    int SERVER_ERROR = 50000;

}
