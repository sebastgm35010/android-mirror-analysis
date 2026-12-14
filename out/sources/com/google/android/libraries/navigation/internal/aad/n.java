package com.google.android.libraries.navigation.internal.aad;

import android.os.Build;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f6114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Exception f6115b;

    public static boolean a() throws Exception {
        Boolean bool = f6114a;
        if (bool != null) {
            return bool.booleanValue();
        }
        Exception exc = f6115b;
        if (exc != null) {
            throw exc;
        }
        try {
            boolean z6 = true;
            if (Integer.parseInt(Build.VERSION.SDK) < 8) {
                String str = Build.PRODUCT;
                if (!com.umeng.ccg.a.f46637u.equals(str) && !"google_sdk".equals(str)) {
                    z6 = false;
                }
                f6114a = Boolean.valueOf(z6);
            } else {
                Class<?> cls = Class.forName("android.os.Build");
                Field field = cls.getField("HARDWARE");
                field.setAccessible(true);
                f6114a = Boolean.valueOf("goldfish".equals((String) field.get(cls)));
            }
            return f6114a.booleanValue();
        } catch (ClassNotFoundException e7) {
            e = e7;
            f6115b = e;
            throw e;
        } catch (IllegalAccessException e8) {
            e = e8;
            f6115b = e;
            throw e;
        } catch (NoSuchFieldException e9) {
            e = e9;
            f6115b = e;
            throw e;
        } catch (RuntimeException e10) {
            e = e10;
            f6115b = e;
            throw e;
        }
    }
}
