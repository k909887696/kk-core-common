package com.kk.common.utils;

/**
 * 重试间隔计算工具类
 */
public class RetryTimeUtil {

    /**
     * 根据重试次数获取重试间隔
     *
     * @param retryCount 重试次数，不允许为null
     * @return 重试间隔（秒），未匹配的次数返回1200秒
     */
    public static int mqRetryTime(Integer retryCount) {
        int result = 10;
        switch (retryCount) {
            case 0:
                result = 1;
                break;
            default:
                result = 5;
                break;
        }
        return result;
    }
}
