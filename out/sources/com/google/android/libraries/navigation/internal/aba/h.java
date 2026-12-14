package com.google.android.libraries.navigation.internal.aba;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f8439a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f8440e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8443d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f8444f;

    static {
        h hVar = new h();
        f8439a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    public static /* synthetic */ void b(h hVar) {
        hVar.f8441b |= 4;
        hVar.f8444f = 0.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f8439a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002", new Object[]{"b", bc.aL, "d", "f"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f8439a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f8440e;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f8440e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8439a);
                        f8440e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
