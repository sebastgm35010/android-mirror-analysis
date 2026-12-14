package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public class bv {
    public static bu a(Class<? extends bu> cls, int i7) {
        try {
            return (bu) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i7));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
