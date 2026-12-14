package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bh extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bh f12703a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f12704f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12708e;

    static {
        bh bhVar = new bh();
        f12703a = bhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bh.class, bhVar);
    }

    private bh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12703a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bh();
        }
        if (i8 == 4) {
            return new bg();
        }
        if (i8 == 5) {
            return f12703a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12704f;
        if (bcVar == null) {
            synchronized (bh.class) {
                try {
                    bcVar = f12704f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12703a);
                        f12704f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
