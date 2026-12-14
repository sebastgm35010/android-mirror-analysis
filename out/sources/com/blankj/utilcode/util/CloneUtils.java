package com.blankj.utilcode.util;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class CloneUtils {
    private CloneUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static <T> T deepClone(T t6, Type type) {
        try {
            return (T) UtilsBridge.fromJson(UtilsBridge.toJson(t6), type);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
