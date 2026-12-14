package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f11325a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f11326g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11328c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.am f11331f;

    static {
        f fVar = new f();
        f11325a = fVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11325a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f11325a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11326g;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f11326g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11325a);
                        f11326g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
