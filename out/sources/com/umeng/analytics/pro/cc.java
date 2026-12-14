package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class cc implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<Class<? extends bq>, Map<? extends bx, cc>> f46175d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f46177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cd f46178c;

    public cc(String str, byte b7, cd cdVar) {
        this.f46176a = str;
        this.f46177b = b7;
        this.f46178c = cdVar;
    }

    public static void a(Class<? extends bq> cls, Map<? extends bx, cc> map) {
        f46175d.put(cls, map);
    }

    public static Map<? extends bx, cc> a(Class<? extends bq> cls) {
        if (!f46175d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e7) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e7.getMessage());
            } catch (InstantiationException e8) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e8.getMessage());
            }
        }
        return f46175d.get(cls);
    }
}
