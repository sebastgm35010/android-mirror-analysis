package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final an f11248a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11249f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ap f11251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ap f11252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11253e;

    static {
        an anVar = new an();
        f11248a = anVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(an.class, anVar);
    }

    private an() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11248a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new an();
        }
        if (i8 == 4) {
            return new am();
        }
        if (i8 == 5) {
            return f11248a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11249f;
        if (bcVar == null) {
            synchronized (an.class) {
                try {
                    bcVar = f11249f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11248a);
                        f11249f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
