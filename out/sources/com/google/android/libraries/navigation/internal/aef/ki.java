package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ki extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ki f17392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f17395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17397f = 2;

    static {
        ki kiVar = new ki();
        f17392a = kiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ki.class, kiVar);
    }

    private ki() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17397f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17392a, "\u0001\u0002\u0000\u0001\u0005\u0017\u0002\u0000\u0000\u0001\u0005ဉ\u0005\u0017ᐉ\u0012", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ki();
        }
        if (i8 == 4) {
            return new kh();
        }
        if (i8 == 5) {
            return f17392a;
        }
        if (i8 != 6) {
            this.f17397f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17393b;
        if (bcVar == null) {
            synchronized (ki.class) {
                try {
                    bcVar = f17393b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17392a);
                        f17393b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
