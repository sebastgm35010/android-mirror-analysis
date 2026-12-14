package com.carbit.carbox.CBCore.b0;

import android.app.IServiceConnection;
import android.content.ComponentName;
import android.os.IBinder;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.b0.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lIlii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f164O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Void> f165Ooo;

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO(IServiceConnection.Stub.DESCRIPTOR);
        f164O8oO888 = iLilM100oO;
        f165Ooo = iLilM100oO.m109Ooo("connected", ComponentName.class, IBinder.class, Boolean.TYPE);
    }
}
