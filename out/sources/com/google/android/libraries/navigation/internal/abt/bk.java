package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bk f10986a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f10987f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10991e = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10992g;

    static {
        bk bkVar = new bk();
        f10986a = bkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bk.class, bkVar);
    }

    private bk() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10986a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"g", "b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bk();
        }
        if (i8 == 4) {
            return new bj();
        }
        if (i8 == 5) {
            return f10986a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10987f;
        if (bcVar == null) {
            synchronized (bk.class) {
                try {
                    bcVar = f10987f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10986a);
                        f10987f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
