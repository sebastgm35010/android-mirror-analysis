package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class ij extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ij f17216a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17217h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public hp f17219c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public hz f17222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Cif f17223g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private nz f17224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f17225j = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17220d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        ij ijVar = new ij();
        f17216a = ijVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ij.class, ijVar);
    }

    private ij() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17225j);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17216a, "\u0001\u0006\u0000\u0001\u0001\u0017\u0006\u0000\u0001\u0001\u0001ᐉ\u0000\u0003\u001b\u0014᠌\u0001\u0015ဉ\u0002\u0016ဉ\u0003\u0017ဉ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", ha.class, "e", ih.f17211a, com.umeng.analytics.pro.bc.aI, "f", "g"});
        }
        if (i8 == 3) {
            return new ij();
        }
        if (i8 == 4) {
            return new ig();
        }
        if (i8 == 5) {
            return f17216a;
        }
        if (i8 != 6) {
            this.f17225j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17217h;
        if (bcVar == null) {
            synchronized (ij.class) {
                try {
                    bcVar = f17217h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17216a);
                        f17217h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
