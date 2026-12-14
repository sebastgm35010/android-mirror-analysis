package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f11332a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11333d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bq f11334b = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11335c = "";

    static {
        h hVar = new h();
        f11332a = hVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11332a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f11332a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11333d;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f11333d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11332a);
                        f11333d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
