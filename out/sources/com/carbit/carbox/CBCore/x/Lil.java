package com.carbit.carbox.CBCore.x;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: loaded from: classes.dex */
public class Lil {

    public class IL1Iii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Application f859O8oO888;

        public IL1Iii(Application application) {
            this.f859O8oO888 = application;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            boolean z6 = false;
            boolean z7 = false;
            for (Field field : c0362a.f60282c.getClass().getDeclaredFields()) {
                if (field.getType() == String.class) {
                    field.setAccessible(true);
                    String str = (String) field.get(c0362a.f60282c);
                    LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ: field=" + field + " ,value=" + str);
                    if (TextUtils.equals(str, "FROM_PHONE_BIND_LOGIN")) {
                        z6 = true;
                    }
                } else if (field.getType() == Integer.TYPE) {
                    field.setAccessible(true);
                    int i7 = field.getInt(c0362a.f60282c);
                    LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ: field=" + field + " ,value=" + i7);
                    if (i7 == 2) {
                        z7 = true;
                    }
                }
            }
            if (z6 && z7) {
                Toast toastMakeText = Toast.makeText(this.f859O8oO888, "请安装QQ", 0);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.show();
                c0362a.d(null);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m684O8oO888(Application application) throws Throwable {
        Method method;
        Class<?> cls;
        LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ");
        Class clsF = c.f("com.tencent.qqmusic.business.user.LoginHelper", application.getClassLoader());
        Class<?>[] declaredClasses = clsF.getDeclaredClasses();
        LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ: loginHelper=" + clsF.getName() + " , loginHelperList.length=" + declaredClasses.length);
        int length = declaredClasses.length;
        int i7 = 0;
        while (true) {
            method = null;
            if (i7 >= length) {
                cls = null;
                break;
            }
            cls = declaredClasses[i7];
            if (m685O8oO888(cls)) {
                break;
            } else {
                i7++;
            }
        }
        LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ: targetClazz=" + cls);
        if (cls != null) {
            for (Method method2 : cls.getMethods()) {
                LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ: method=" + method2);
                Class<?>[] parameterTypes = method2.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Context.class) {
                    method = method2;
                    break;
                }
            }
            LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ: targetMethod=" + method);
            if (method != null) {
                c.d(cls, method.getName(), Context.class, new IL1Iii(application));
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m685O8oO888(Class<?> cls) {
        LlLLL.m693O8oO888("HookQQMusicUtil", "hookQQMusicBindQQ: clazz=" + cls.getName() + " ,getSuperclass=" + cls.getSuperclass() + " ,getInterfaces=" + cls.getInterfaces().length);
        return (cls.getSuperclass() == Object.class || cls.getSuperclass() == null) && cls.getInterfaces().length <= 0;
    }
}
