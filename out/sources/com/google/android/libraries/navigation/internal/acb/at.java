package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final at f11265a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f11266k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.am f11271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.am f11273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acc.b f11275j;

    static {
        at atVar = new at();
        f11265a = atVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(at.class, atVar);
    }

    private at() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11265a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new at();
        }
        if (i8 == 4) {
            return new as();
        }
        if (i8 == 5) {
            return f11265a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11266k;
        if (bcVar == null) {
            synchronized (at.class) {
                try {
                    bcVar = f11266k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11265a);
                        f11266k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
