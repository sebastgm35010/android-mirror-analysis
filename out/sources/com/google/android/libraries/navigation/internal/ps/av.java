package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f32466a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f32467h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32473g;

    static {
        av avVar = new av();
        f32466a = avVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(av.class, avVar);
    }

    private av() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f32466a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004᠌\u0003\u0005င\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", com.google.android.libraries.navigation.internal.acg.am.f12606a, "g"});
        }
        if (i8 == 3) {
            return new av();
        }
        if (i8 == 4) {
            return new au();
        }
        if (i8 == 5) {
            return f32466a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f32467h;
        if (bcVar == null) {
            synchronized (av.class) {
                try {
                    bcVar = f32467h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f32466a);
                        f32467h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
