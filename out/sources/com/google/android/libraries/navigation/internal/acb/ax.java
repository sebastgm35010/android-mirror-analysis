package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ax extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ax f11279a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f11280i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11282c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public aj f11284e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public al f11286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acc.b f11287h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11283d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bz f11285f = dj.f15216a;

    static {
        ax axVar = new ax();
        f11279a = axVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ax.class, axVar);
    }

    private ax() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11279a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ax();
        }
        if (i8 == 4) {
            return new aw();
        }
        if (i8 == 5) {
            return f11279a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11280i;
        if (bcVar == null) {
            synchronized (ax.class) {
                try {
                    bcVar = f11280i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11279a);
                        f11280i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
