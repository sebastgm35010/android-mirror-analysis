package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bi f11302a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11303e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11304b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11306d;

    static {
        bi biVar = new bi();
        f11302a = biVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bi.class, biVar);
    }

    private bi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11302a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new bi();
        }
        if (i8 == 4) {
            return new bh();
        }
        if (i8 == 5) {
            return f11302a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11303e;
        if (bcVar == null) {
            synchronized (bi.class) {
                try {
                    bcVar = f11303e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11302a);
                        f11303e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
