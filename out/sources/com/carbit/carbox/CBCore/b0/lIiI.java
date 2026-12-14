package com.carbit.carbox.CBCore.b0;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.IBinder;
import android.view.Display;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.b0.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lIiI {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final com.carbit.carbox.CBCore.a0.ILil f152O8oO888;

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Object> f153OO8;
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Object> Oo0;

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.C0433il<Object> f154O80Oo0O;

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Object> f155oo0OOO8;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Display> f15600oOOo;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Object> f157O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Object> f158O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<String> f159Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.lLi1LL<PackageManager> f160o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Void> f161oO;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Context> f162o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static com.carbit.carbox.CBCore.a0.ILil.IiL<Display> f163;

    static {
        com.carbit.carbox.CBCore.a0.ILil iLilM100oO = com.carbit.carbox.CBCore.a0.ILil.m100oO("android.app.ContextImpl");
        f152O8oO888 = iLilM100oO;
        f159Ooo = iLilM100oO.m110Ooo("mBasePackageName");
        f158O8 = iLilM100oO.m110Ooo("mPackageInfo");
        f160o0o0 = iLilM100oO.m110Ooo("mPackageManager");
        f161oO = iLilM100oO.m109Ooo("setOuterContext", Context.class);
        Oo0 = iLilM100oO.m109Ooo("getAttributionSource", new Class[0]);
        Class cls = Integer.TYPE;
        f157O = iLilM100oO.m109Ooo("getDisplayAdjustments", cls);
        f162o0O0O = iLilM100oO.m109Ooo("getReceiverRestrictedContext", new Class[0]);
        f163 = iLilM100oO.m109Ooo("getDisplay", new Class[0]);
        f15600oOOo = iLilM100oO.m109Ooo("getDisplayNoVerify", new Class[0]);
        f153OO8 = iLilM100oO.m109Ooo("createDisplayContext", Display.class);
        f155oo0OOO8 = iLilM100oO.m109Ooo("createConfigurationContext", Configuration.class);
        f154O80Oo0O = iLilM100oO.m107O8("createActivityContext", iILLL1.f111O8oO888.m104O8oO888(), iIi1.f98O8oO888.m104O8oO888(), ActivityInfo.class, IBinder.class, cls, Configuration.class);
    }
}
