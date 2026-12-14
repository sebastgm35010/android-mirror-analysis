package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f11350a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f11351j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11352b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11354d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f11356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bz f11357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bz f11358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public av f11359i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11353c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11355e = "";

    static {
        r rVar = new r();
        f11350a = rVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(r.class, rVar);
    }

    private r() {
        dj djVar = dj.f15216a;
        this.f11357g = djVar;
        this.f11358h = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11350a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f11350a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11351j;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f11351j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11350a);
                        f11351j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
