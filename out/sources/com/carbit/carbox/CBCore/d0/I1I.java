package com.carbit.carbox.CBCore.d0;

import android.os.IBinder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class I1I extends com.carbit.carbox.CBCore.a0.IL1Iii<I1I> {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<List<Object>> f219O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<IBinder> f220O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<List<Object>> f221Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.a0.ILil.C0029ILil<Object> f222o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f218oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.servertransaction.ClientTransaction");
    public static final I1I Oo0 = new I1I();

    public I1I() {
        com.carbit.carbox.CBCore.a0.ILil iLil = f218oO;
        this.f219O8oO888 = iLil.m103O8oO888("mActivityCallbacks");
        this.f221Ooo = iLil.m103O8oO888("mTransactionItems");
        this.f220O8 = iLil.m103O8oO888("mActivityToken");
        this.f222o0o0 = iLil.m103O8oO888("mLifecycleStateRequest");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static I1I m163O8oO888() {
        I1I i1i = Oo0;
        i1i.initSuper(f218oO, i1i);
        return i1i;
    }
}
