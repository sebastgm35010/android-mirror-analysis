package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final at f15608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private al f15611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bl f15612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bd f15613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bb f15614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f15615h = 2;

    static {
        at atVar = new at();
        f15608a = atVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(at.class, atVar);
    }

    private at() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15615h);
        }
        if (i8 == 2) {
            return new dk(f15608a, "\u0001\u0004\u0000\u0001\u0012ϫ\u0004\u0000\u0000\u0004\u0012ᐉ\u0000\u001bᐉ\u00066ᐉ\rϫᐉ\u000e", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new at();
        }
        if (i8 == 4) {
            return new as();
        }
        if (i8 == 5) {
            return f15608a;
        }
        if (i8 != 6) {
            this.f15615h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15609b;
        if (bcVar == null) {
            synchronized (at.class) {
                try {
                    bcVar = f15609b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15608a);
                        f15609b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
