package com.umeng.ccg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f46643a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f46644b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f46645c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f46646d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f46647e = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Map<String, Boolean> f46649g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Object f46648f = new Object();

    public static boolean a() {
        boolean z6;
        synchronized (f46648f) {
            z6 = f46643a;
        }
        return z6;
    }

    public static boolean b() {
        boolean z6;
        synchronized (f46648f) {
            z6 = f46644b;
        }
        return z6;
    }

    public static boolean c() {
        boolean z6;
        synchronized (f46648f) {
            z6 = f46645c;
        }
        return z6;
    }

    public static boolean d() {
        boolean z6;
        synchronized (f46648f) {
            z6 = f46646d;
        }
        return z6;
    }

    public static void a(boolean z6) {
        synchronized (f46648f) {
            f46646d = z6;
            f46649g.put(a.f46621e, Boolean.valueOf(z6));
        }
    }

    public static void b(boolean z6) {
        synchronized (f46648f) {
            f46647e = z6;
            f46649g.put(a.f46625i, Boolean.valueOf(z6));
        }
    }

    public static boolean a(String str) {
        boolean zBooleanValue;
        synchronized (f46648f) {
            try {
                zBooleanValue = f46649g.containsKey(str) ? f46649g.get(str).booleanValue() : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }
}
