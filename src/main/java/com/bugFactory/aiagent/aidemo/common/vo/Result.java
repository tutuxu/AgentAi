package com.bugFactory.aiagent.aidemo.common.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一响应结果
 *
 * @author xuyh
 * @date 2025.08.18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Result<T> {
    private Integer code; // 业务状态码 0：成功 1：失败
    private String message; // 提示信息
    private T data; // 响应数据

    /**
     * 返回操作成功的响应结果
     *
     * @param data 返回的响应数据
     * @param <E> 响应数据的类型
     * @return {@link Result} 包含成功状态和数据的响应对象
     *
     * @author xuyh
     * @date 2025.08.18
     */
    public static <E> Result<E> success(E data){
        return new Result<>(200,"success",data);
    }

    /**
     * 返回操作成功的响应结果(不携带响应数据)
     *
     * @return {@link Result} 包含成功状态的响应对象
     */
    public static Result<?> success(){
        return new Result<>(200,"success","null");
    }

    /**
     * 返回操作失败的响应结果（不携带响应数据）
     *
     * @param message 提示信息
     * @return {@link Result} 包含失败状态和提示信息的响应对象
     */
    public static Result<?> error(String message){
        return new Result<>(400,message,"null");
    }

    /**
     * 返回操作失败的响应结果（携带响应数据）
     *
     * @param message 提示信息
     * @param data 响应数据
     * @return {@link Result} 包含失败状态、提示信息和数据的响应对象
     */
    public static <E> Result<E> error(String message, E data){
        return new Result<>(400,message,data);
    }

    /**
     * 支持自定义的成功返回
     *
     * @param code 业务状态码
     * @param message 提示信息
     * @param data 响应数据
     * @return {@link Result} 包含自定义成功状态、提示信息和数据的响应对象
     */
    public static <E> Result<E> success(Integer code, String message, E data){
        return new Result<>(code,message,data);
    }

    /**
     * 支持自定义的失败返回
     *
     * @param code 业务状态码
     * @param message 提示信息
     * @param data 响应数据
     * @return {@link Result} 包含自定义失败状态、提示信息和数据的响应对象
     */
    public static <E> Result<E> error(Integer code, String message, E data){
        return new Result<>(code,message,data);
    }
}
