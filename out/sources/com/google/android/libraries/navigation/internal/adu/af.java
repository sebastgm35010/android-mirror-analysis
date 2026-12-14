package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.abb.sd;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f15571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private sd f15574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15575e = 2;

    static {
        af afVar = new af();
        f15571a = afVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15575e);
        }
        if (i8 == 2) {
            return new dk(f15571a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f15571a;
        }
        if (i8 != 6) {
            this.f15575e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15572b;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f15572b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15571a);
                        f15572b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
