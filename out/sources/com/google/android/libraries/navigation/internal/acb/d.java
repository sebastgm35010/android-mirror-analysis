package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11316a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f11317i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public at f11319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f11320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f11321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f11322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bz f11323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11324h;

    static {
        d dVar = new d();
        f11316a = dVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(d.class, dVar);
    }

    private d() {
        dj djVar = dj.f15216a;
        this.f11320d = djVar;
        this.f11323g = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11316a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f11316a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11317i;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f11317i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11316a);
                        f11317i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
