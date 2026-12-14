package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f11223a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11224f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f11226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f11227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public an f11228e;

    static {
        ab abVar = new ab();
        f11223a = abVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ab.class, abVar);
    }

    private ab() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11223a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f11223a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11224f;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f11224f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11223a);
                        f11224f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
