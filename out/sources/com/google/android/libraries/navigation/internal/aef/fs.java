package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class fs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fs f16930a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16931d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16932b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nz f16935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f16936g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f16933c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        fs fsVar = new fs();
        f16930a = fsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fs.class, fsVar);
    }

    private fs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16936g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16930a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0001\u0002\u0001ᴌ\u0000\u0002Л\u0004ဉ\u0002", new Object[]{"e", "b", fq.f16924a, com.umeng.analytics.pro.bc.aL, fu.class, "f"});
        }
        if (i8 == 3) {
            return new fs();
        }
        if (i8 == 4) {
            return new fp();
        }
        if (i8 == 5) {
            return f16930a;
        }
        if (i8 != 6) {
            this.f16936g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16931d;
        if (bcVar == null) {
            synchronized (fs.class) {
                try {
                    bcVar = f16931d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16930a);
                        f16931d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
