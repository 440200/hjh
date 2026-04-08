/*
 * 这是返回结果封装类
 * 作用：如果所有接口都用这个格式返回数据，前端好处理
 */
package com.yami.shop.common.response;

import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.util.Objects;

/**
 * @author hjh
 * 统一响应实体类
 * 作用：给前端返回数据时，统一包装成固定格式
 */
@Slf4j  // 使用@Slf4j = 你这个类里，直接可以打印日志、排查错误，不用写任何创建代码
public class ServerResponseEntity<T> implements Serializable {

    /**
     * 响应状态码
     * 例如：1=成功，0=失败，500=服务器错误
     */
    private String code;

    /**
     * 响应提示信息
     * 例如：操作成功、分类不存在、参数错误
     */
    private String msg;

    /**
     * 真正返回的数据
     * T 代表泛型，可以是商品列表、订单详情、用户信息等任意数据
     */
    private T data;

    /**
     * 项目版本号
     * 用于区分接口版本，方便升级
     */
    private String version;

    /**
     * 响应时间戳
     * 返回当前系统时间，用于调试、验签
     */
    private Long timestamp;

    /**
     * 签名
     * 用于接口安全校验，防止数据被篡改
     */
    private String sign;

    // ———————— 以下是 get/set 方法 ————————
    // 作用：给上面的私有变量赋值 / 取值

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public ServerResponseEntity setData(T data) {
        this.data = data;
        return this;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * 判断当前响应是否成功
     * @return true=成功 false=失败
     */
    public boolean isSuccess() {
        return Objects.equals(ResponseEnum.OK.value(), this.code);
    }

    /**
     * 判断当前响应是否失败
     * @return true=失败 false=成功
     */
    public boolean isFail() {
        return !Objects.equals(ResponseEnum.OK.value(), this.code);
    }

    /**
     * 构造方法
     * 创建对象时自动设置版本号
     */
    public ServerResponseEntity() {
        // 项目版本号
        this.version = "mall4j.v230424";
    }

    // ———————— 成功响应的工具方法 ————————

    /**
     * 成功响应：只返回数据
     * @param data 要返回的数据
     */
    public static <T> ServerResponseEntity<T> success(T data) {
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setData(data);      // 放入数据
        serverResponseEntity.setCode(ResponseEnum.OK.value()); // 设置成功状态码
        return serverResponseEntity;
    }

    /**
     * 成功响应：只返回成功，不带数据
     */
    public static <T> ServerResponseEntity<T> success() {
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setCode(ResponseEnum.OK.value());
        serverResponseEntity.setMsg(ResponseEnum.OK.getMsg());
        return serverResponseEntity;
    }

    /**
     * 成功响应：自定义状态码 + 数据
     */
    public static <T> ServerResponseEntity<T> success(Integer code, T data) {
        return success(String.valueOf(code), data);
    }

    /**
     * 成功响应：自定义状态码 + 数据
     */
    public static <T> ServerResponseEntity<T> success(String code, T data) {
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setCode(code);
        serverResponseEntity.setData(data);
        return serverResponseEntity;
    }

    // ———————— 失败响应的工具方法 ————————

    /**
     * 失败响应：前端直接弹出错误提示
     * @param msg 错误提示文字
     */
    public static <T> ServerResponseEntity<T> showFailMsg(String msg) {
        log.error(msg); // 打印错误日志
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setMsg(msg);       // 设置错误提示
        serverResponseEntity.setCode(ResponseEnum.SHOW_FAIL.value()); // 设置失败码
        return serverResponseEntity;
    }

    /**
     * 失败响应：使用系统定义好的错误枚举
     * @param responseEnum 系统错误枚举
     */
    public static <T> ServerResponseEntity<T> fail(ResponseEnum responseEnum) {
        log.error(responseEnum.toString());
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setMsg(responseEnum.getMsg());
        serverResponseEntity.setCode(responseEnum.value());
        return serverResponseEntity;
    }

    /**
     * 失败响应：错误枚举 + 额外数据
     */
    public static <T> ServerResponseEntity<T> fail(ResponseEnum responseEnum, T data) {
        log.error(responseEnum.toString());
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setMsg(responseEnum.getMsg());
        serverResponseEntity.setCode(responseEnum.value());
        serverResponseEntity.setData(data);
        return serverResponseEntity;
    }

    /**
     * 失败响应：自定义状态码 + 提示 + 数据
     */
    public static <T> ServerResponseEntity<T> fail(String code, String msg, T data) {
        log.error(msg);
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setMsg(msg);
        serverResponseEntity.setCode(code);
        serverResponseEntity.setData(data);
        return serverResponseEntity;
    }

    /**
     * 失败响应：自定义状态码 + 提示
     */
    public static <T> ServerResponseEntity<T> fail(String code, String msg) {
        return fail(code, msg, null);
    }

    /**
     * 失败响应：数字状态码 + 数据
     */
    public static <T> ServerResponseEntity<T> fail(Integer code, T data) {
        ServerResponseEntity<T> serverResponseEntity = new ServerResponseEntity<>();
        serverResponseEntity.setCode(String.valueOf(code));
        serverResponseEntity.setData(data);
        return serverResponseEntity;
    }

    /**
     * 打印对象信息
     * 方便调试时查看返回内容
     */
    @Override
    public String toString() {
        return "ServerResponseEntity{" +
                "code='" + code + '\'' +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                ", version='" + version + '\'' +
                ", timestamp=" + timestamp +
                ", sign='" + sign + '\'' +
                '}';
    }
}