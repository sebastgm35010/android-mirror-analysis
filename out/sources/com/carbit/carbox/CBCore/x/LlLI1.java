package com.carbit.carbox.CBCore.x;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: loaded from: classes.dex */
public class LlLI1 {

    public class IL1Iii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ ClassLoader f860O8oO888;

        public IL1Iii(ClassLoader classLoader) {
            this.f860O8oO888 = classLoader;
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            Class clsF = c.f("androidx.appcompat.app.g0", this.f860O8oO888);
            Field declaredField = clsF.getDeclaredField("f");
            Object obj = declaredField.get(c0362a.f60282c);
            Object obj2 = clsF.getDeclaredField("d").get(c0362a.f60282c);
            Object obj3 = clsF.getDeclaredField("e").get(c0362a.f60282c);
            Object objInvoke = Window.class.getMethod("getCallback", new Class[0]).invoke(obj3, new Object[0]);
            LlLLL.m693O8oO888("HookWechatUtil", "AppCompatDelegateImpl end: \n ,mOriginalWindowCallback=" + obj + " ,getClass()=" + obj.getClass().getName() + " ,getTypeName()=" + obj.getClass().getTypeName() + " ,getSuperclass()=" + obj.getClass().getSuperclass() + " ,isActivity=" + (obj instanceof Activity) + "\n ,mContext=" + obj2 + " ,getClass()=" + obj2.getClass().getName() + " ,getTypeName()=" + obj2.getClass().getTypeName() + " ,getSuperclass()=" + obj2.getClass().getSuperclass() + " ,isActivity=" + (obj2 instanceof Activity) + "\n ,mWindow=" + obj3 + " ,getClass()=" + obj3.getClass().getName() + " ,getTypeName()=" + obj3.getClass().getTypeName() + " ,getSuperclass()=" + obj3.getClass().getSuperclass() + " ,isActivity=" + (obj3 instanceof Activity) + "\n ,mWindow.getCallback()=" + objInvoke + " ,getClass()=" + objInvoke.getClass().getName() + " ,getTypeName()=" + objInvoke.getClass().getTypeName() + " ,getSuperclass()=" + objInvoke.getClass().getSuperclass() + " ,isActivity=" + (objInvoke instanceof Activity));
            if (Proxy.isProxyClass(obj.getClass())) {
                LlLLL.m693O8oO888("HookWechatUtil", "AppCompatDelegateImpl end: mOriginalWindowCallback isProxyClass。change to mContext");
                declaredField.setAccessible(true);
                declaredField.set(c0362a.f60282c, obj2);
                Object obj4 = declaredField.get(c0362a.f60282c);
                LlLLL.m693O8oO888("HookWechatUtil", "AppCompatDelegateImpl end: \n ,mOriginalWindowCallback=" + obj4 + " ,getClass()=" + obj4.getClass().getName() + " ,getTypeName()=" + obj4.getClass().getTypeName() + " ,getSuperclass()=" + obj4.getClass().getSuperclass() + " ,isActivity=" + (obj4 instanceof Activity));
            }
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookWechatUtil", "AppCompatDelegateImpl start: ");
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m686O8oO888(Application application) throws Throwable {
        LlLLL.m697Ooo("HookWechatUtil", "hookLog:");
        ClassLoader classLoader = application.getClassLoader();
        c.c("androidx.appcompat.app.g0", classLoader, Context.class, Window.class, "androidx.appcompat.app.n", new IL1Iii(classLoader));
    }
}
