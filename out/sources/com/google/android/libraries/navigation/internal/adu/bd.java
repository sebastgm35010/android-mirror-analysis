package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bd f15664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ax f15667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15668e = 2;

    static {
        bd bdVar = new bd();
        f15664a = bdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bd.class, bdVar);
    }

    private bd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15668e);
        }
        if (i8 == 2) {
            return new dk(f15664a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bd();
        }
        if (i8 == 4) {
            return new bc();
        }
        if (i8 == 5) {
            return f15664a;
        }
        if (i8 != 6) {
            this.f15668e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15665b;
        if (bcVar == null) {
            synchronized (bd.class) {
                try {
                    bcVar = f15665b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15664a);
                        f15665b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
