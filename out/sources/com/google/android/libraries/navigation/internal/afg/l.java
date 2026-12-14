package com.google.android.libraries.navigation.internal.afg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f20180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f20181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f20183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f20184e = 2;

    static {
        l lVar = new l();
        f20180a = lVar;
        bi.E(l.class, lVar);
    }

    private l() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f20184e);
        }
        if (i8 == 2) {
            return new dk(f20180a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f20180a;
        }
        if (i8 != 6) {
            this.f20184e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f20181b;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f20181b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f20180a);
                        f20181b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
