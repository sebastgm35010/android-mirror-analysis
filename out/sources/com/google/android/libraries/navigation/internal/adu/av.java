package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f15616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private an f15619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f15620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bh f15621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private at f15622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private bb f15623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f15624i = 2;

    static {
        av avVar = new av();
        f15616a = avVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(av.class, avVar);
    }

    private av() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15624i);
        }
        if (i8 == 2) {
            return new dk(f15616a, "\u0001\u0005\u0000\u0001\u0003Ϫ\u0005\u0000\u0000\u0005\u0003ᐉ\u0002\tᐉ\u0005/ᐉ\t1ᐉ\u0007Ϫᐉ\u000e", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "g", "f", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new av();
        }
        if (i8 == 4) {
            return new au();
        }
        if (i8 == 5) {
            return f15616a;
        }
        if (i8 != 6) {
            this.f15624i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15617b;
        if (bcVar == null) {
            synchronized (av.class) {
                try {
                    bcVar = f15617b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15616a);
                        f15617b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
