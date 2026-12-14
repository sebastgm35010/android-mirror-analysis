package com.carbit.carbox.CBCore.b0;

import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.carbit.carbox.CBCore.y.IL;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes.dex */
public class Lil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f73O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Void> f74O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Integer> f75Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Integer> f76o0o0;

    public static class IL1Iii {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static final com.carbit.carbox.CBCore.a0.ILil f77O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<IInterface> f78O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<ProviderInfo> f79Ooo;

        static {
            Class<?> clsM86O8;
            if (IL.m763o0O0O()) {
                clsM86O8 = com.carbit.carbox.CBCore.a0.ILil.m86O8("android.app.ContentProviderHolder");
            } else {
                com.carbit.carbox.CBCore.a0.ILil.m86O8("android.app.IActivityManager$ContentProviderHolder");
                clsM86O8 = null;
            }
            if (clsM86O8 == null) {
                throw new RuntimeException("can not find class android.app.IActivityManager$ContentProviderHolder or android.app.ContentProviderHolder");
            }
            com.carbit.carbox.CBCore.a0.ILil iLil = new com.carbit.carbox.CBCore.a0.ILil(clsM86O8);
            f77O8oO888 = iLil;
            f79Ooo = iLil.m110Ooo("info");
            f78O8 = iLil.m110Ooo(f.M);
        }
    }

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.IActivityManager");
        f73O8oO888 = iLilM100oO;
        f75Ooo = iLilM100oO.m109Ooo("getTaskForActivity", IBinder.class, Boolean.TYPE);
        Class cls = Integer.TYPE;
        f74O8 = iLilM100oO.m109Ooo("setRequestedOrientation", IBinder.class, cls);
        f76o0o0 = iLilM100oO.m109Ooo("startActivity", com.carbit.carbox.CBCore.a0.ILil.m86O8("android.app.IApplicationThread"), String.class, Intent.class, String.class, IBinder.class, String.class, cls, cls, com.carbit.carbox.CBCore.a0.ILil.m86O8("android.app.ProfilerInfo"), Bundle.class);
    }
}
