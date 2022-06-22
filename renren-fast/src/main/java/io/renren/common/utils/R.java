/**
 * Copyright (c) 2016-2019 人人开源 All rights reserved.
 * <p>
 * https://www.renren.io
 * <p>
 * 版权所有，侵权必究！
 */

package io.renren.common.utils;

import com.alibaba.druid.sql.visitor.functions.Char;
import lombok.SneakyThrows;
import org.apache.http.HttpStatus;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import java.util.HashMap;

import java.util.Map;

/**
 * 返回数据
 *
 * @author Mark sunlightcs@gmail.com
 */
public class R extends HashMap<String, Object> {
    private static final long serialVersionUID = 1L;

    public R() {
        put("code", 0);
        put("msg", "success");
    }

    public static R error() {
        return error(HttpStatus.SC_INTERNAL_SERVER_ERROR, "未知异常，请联系管理员");
    }

    public static R error(String msg) {
        return error(HttpStatus.SC_INTERNAL_SERVER_ERROR, msg);
    }

    public static R error(int code, String msg) {
        R r = new R();
        r.put("code", code);
        r.put("msg", msg);
        return r;
    }

    public static R ok(String msg) {
        R r = new R();
        r.put("msg", msg);
        return r;
    }

    public static R ok(Map<String, Object> map) {
        R r = new R();
        r.putAll(map);
        return r;
    }

    public static R ok() {
        return new R();
    }

    /*复杂Object转成map*/
    public static Map<String, Object> toObjectMap(Object object) {
        Map<String, Object> map = new HashMap<String, Object>();
        toMap(object.getClass(), object, map);
        return map;
    }

    private static void toMap(Class<?> clazz, Object object, Map<String, Object> map) {
        Method[] methods = clazz.getDeclaredMethods();
        if ( methods.length > 0) {
            for (Method method : methods) {
                String mname = method.getName();
                if (mname.startsWith("get") && method.getParameterTypes().length == 0) {
                    try {
                        String fieldName = mname.substring(3, 4).toLowerCase() + mname.substring(4);
                        if ("serialVersionUID".equals(fieldName)) {
                            continue;
                        } else if ("class".equals(fieldName)) {
                            continue;
                        }
                        Object fieldValue = method.invoke(object, null);
                        if (fieldValue != null) {
                            map.put(fieldName, fieldValue);
                        }
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        System.out.println(e.getMessage() + e);

                    }
                }
            }
        }
        if (clazz.getSuperclass() != null) {
            toMap(clazz.getSuperclass(), object, map);
        }
    }

    public R put(String key, Object value) {
        Map<String, Object> data = new HashMap<>();
        if (key.equals("code") || key.equals("msg")){
            super.put(key, value);
            return this;
        }
        if (this.get("data") != null) {
            data.putAll((Map<String, Object>) super.get("data"));
        }
        data.put(key, value);
        super.put("data", data);
//		super.put(key, value);
        return this;
    }
}
