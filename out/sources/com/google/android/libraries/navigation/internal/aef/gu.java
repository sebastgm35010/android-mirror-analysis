package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class gu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gu f17020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f17023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17025f = 2;

    static {
        gu guVar = new gu();
        f17020a = guVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gu.class, guVar);
    }

    private gu() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17025f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17020a, "\u0001\u0002\u0000\u0001\u0007\b\u0002\u0000\u0000\u0001\u0007ဉ\t\bᐉ\f", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new gu();
        }
        if (i8 == 4) {
            return new gt();
        }
        if (i8 == 5) {
            return f17020a;
        }
        if (i8 != 6) {
            this.f17025f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17021b;
        if (bcVar == null) {
            synchronized (gu.class) {
                try {
                    bcVar = f17021b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17020a);
                        f17021b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
