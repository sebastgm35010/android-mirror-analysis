package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f11360a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f11361g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public aj f11364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bz f11365e = dj.f15216a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public al f11366f;

    static {
        t tVar = new t();
        f11360a = tVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(t.class, tVar);
    }

    private t() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11360a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f11360a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11361g;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f11361g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11360a);
                        f11361g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
