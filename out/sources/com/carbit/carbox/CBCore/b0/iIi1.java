package com.carbit.carbox.CBCore.b0;

import android.app.Application;
import android.app.Instrumentation;
import android.content.IIntentReceiver;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class iIi1 {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f98O8oO888;
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<ClassLoader> Oo0;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<ClassLoader> f99O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<ApplicationInfo> f100O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Application> f101Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Resources> f102o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Boolean> f103oO;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Application> f104o0O0O;

    public static class IL1Iii {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static final com.carbit.carbox.CBCore.a0.ILil f105O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<IIntentReceiver> f106Ooo;

        /* JADX INFO: renamed from: com.carbit.carbox.CBCore.b0.iIi1$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C0030IL1Iii {

            /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
            public static final com.carbit.carbox.CBCore.a0.ILil f107O8oO888;

            /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
            public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<WeakReference<?>> f108Ooo;

            static {
                com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.LoadedApk$ReceiverDispatcher$InnerReceiver");
                f107O8oO888 = iLilM100oO;
                f108Ooo = iLilM100oO.m110Ooo("mDispatcher");
            }
        }

        static {
            com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.LoadedApk$ReceiverDispatcher");
            f105O8oO888 = iLilM100oO;
            f106Ooo = iLilM100oO.m110Ooo("mIIntentReceiver");
        }
    }

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.LoadedApk");
        f98O8oO888 = iLilM100oO;
        f101Ooo = iLilM100oO.m110Ooo("mApplication");
        f100O8 = iLilM100oO.m110Ooo("mApplicationInfo");
        f102o0o0 = iLilM100oO.m110Ooo("mResources");
        f103oO = iLilM100oO.m110Ooo("mSecurityViolation");
        Oo0 = iLilM100oO.m109Ooo("getClassLoader", new Class[0]);
        f99O = iLilM100oO.m110Ooo("mClassLoader");
        f104o0O0O = iLilM100oO.m109Ooo("makeApplication", Boolean.TYPE, Instrumentation.class);
    }
}
