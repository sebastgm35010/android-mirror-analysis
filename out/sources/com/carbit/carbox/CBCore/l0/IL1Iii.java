package com.carbit.carbox.CBCore.l0;

import android.content.res.Resources;
import android.os.IInterface;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final ILil f459O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static ILil.C0433il<Object> f460O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static ILil.lLi1LL<IInterface> f461Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static ILil.IiL<Object> f462o0o0;

    static {
        ILil iLilM100oO = ILil.m100oO("android.hardware.display.DisplayManagerGlobal");
        f459O8oO888 = iLilM100oO;
        f461Ooo = iLilM100oO.m110Ooo("mDm");
        f460O8 = iLilM100oO.m107O8("getInstance", new Class[0]);
        f462o0o0 = iLilM100oO.m109Ooo("getCompatibleDisplay", Integer.TYPE, Resources.class);
    }
}
