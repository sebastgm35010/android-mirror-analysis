package com.carbit.carbox.CBCore.b0;

import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.b0.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class llL1ii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f168O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Boolean> f169Ooo;

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.IActivityManager");
        f168O8oO888 = iLilM100oO;
        Class cls = Integer.TYPE;
        f169Ooo = iLilM100oO.m109Ooo("finishActivity", IBinder.class, cls, Intent.class, cls);
    }
}
