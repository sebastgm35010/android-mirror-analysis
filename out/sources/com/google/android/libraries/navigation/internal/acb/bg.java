package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bg f11298a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11299d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11300b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11301c = "";

    static {
        bg bgVar = new bg();
        f11298a = bgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bg.class, bgVar);
    }

    private bg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11298a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new bg();
        }
        if (i8 == 4) {
            return new bf();
        }
        if (i8 == 5) {
            return f11298a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11299d;
        if (bcVar == null) {
            synchronized (bg.class) {
                try {
                    bcVar = f11299d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11298a);
                        f11299d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
