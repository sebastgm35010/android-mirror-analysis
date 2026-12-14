package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f10879a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile dg f10880m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bx f10890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public bg f10891l;

    static {
        aj ajVar = new aj();
        f10879a = ajVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10879a, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဍ\u0000\u0002ဍ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bဇ\u0007\tဉ\b\nဉ\t", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l"});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ai();
        }
        if (i8 == 5) {
            return f10879a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10880m;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f10880m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10879a);
                        f10880m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
