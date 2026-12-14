package com.carbit.carbox.CBCore.e0;

import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.e0.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class L11I {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f288O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Void> f289Ooo;

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO(IIntentReceiver.Stub.DESCRIPTOR);
        f288O8oO888 = iLilM100oO;
        Class cls = Integer.TYPE;
        Class cls2 = Boolean.TYPE;
        f289Ooo = iLilM100oO.m109Ooo("performReceive", Intent.class, cls, String.class, Bundle.class, cls2, cls2, cls);
    }
}
