package com.heima.types.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Responce <T> implements Serializable {
    private T data;
    private String code;
    private String info;
    public static <T> Responce<T> success() {
        Responce<T> result = new Responce<T>();
        result.code = "200";
        return result;
    }

    public static <T> Responce<T> success(T object) {
        Responce<T> result = new Responce<T>();
        result.data = object;
        result.code = "200";
        return result;
    }

    public static <T> Responce<T> error(String msg) {
        Responce result = new Responce();
        result.info = msg;
        result.code = "300";
        return result;
    }

}
