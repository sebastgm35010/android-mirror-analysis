package com.google.android.libraries.navigation.internal.abl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f10689a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f10690l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10697h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w f10699j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10698i = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bz f10700k = dj.f15216a;

    static {
        ad adVar = new ad();
        f10689a = adVar;
        bi.E(ad.class, adVar);
    }

    private ad() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10689a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f10689a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10690l;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f10690l;
                    if (bcVar == null) {
                        bcVar = new bc(f10689a);
                        f10690l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
