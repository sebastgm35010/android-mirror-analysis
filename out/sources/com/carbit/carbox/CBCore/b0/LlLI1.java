package com.carbit.carbox.CBCore.b0;

import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class LlLI1 {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f80O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Boolean> f81Ooo;

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.IActivityManager");
        f80O8oO888 = iLilM100oO;
        f81Ooo = iLilM100oO.m109Ooo("finishActivity", IBinder.class, Integer.TYPE, Intent.class, Boolean.TYPE);
    }
}
