package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class lm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lm f17528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f17531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17533f = 2;

    static {
        lm lmVar = new lm();
        f17528a = lmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lm.class, lmVar);
    }

    private lm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17533f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17528a, "\u0001\u0002\u0000\u0001\u0003\u0006\u0002\u0000\u0000\u0001\u0003ဉ\u0004\u0006ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new lm();
        }
        if (i8 == 4) {
            return new ll();
        }
        if (i8 == 5) {
            return f17528a;
        }
        if (i8 != 6) {
            this.f17533f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17529b;
        if (bcVar == null) {
            synchronized (lm.class) {
                try {
                    bcVar = f17529b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17528a);
                        f17529b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
