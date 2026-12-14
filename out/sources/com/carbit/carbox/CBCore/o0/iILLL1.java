package com.carbit.carbox.CBCore.o0;

import android.os.IBinder;
import java.util.Map;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.o0.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f527O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.C0433il<IBinder> f528O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Map<String, IBinder>> f529Ooo;

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.os.ServiceManager");
        f527O8oO888 = iLilM100oO;
        f529Ooo = iLilM100oO.m110Ooo("sCache");
        f528O8 = iLilM100oO.m107O8("getService", String.class);
    }
}
