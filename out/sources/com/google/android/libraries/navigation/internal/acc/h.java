package com.google.android.libraries.navigation.internal.acc;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f11395a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11396d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f11397b = dj.f15216a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11398c;

    static {
        h hVar = new h();
        f11395a = hVar;
        bi.E(h.class, hVar);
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
            return new dk(f11395a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f11395a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11396d;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f11396d;
                    if (bcVar == null) {
                        bcVar = new bc(f11395a);
                        f11396d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
