package com.google.android.libraries.navigation.internal.aab;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f6029a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f6030c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6031b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f6032d;

    static {
        h hVar = new h();
        f6029a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f6029a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f6029a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f6030c;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f6030c;
                    if (bcVar == null) {
                        bcVar = new bc(f6029a);
                        f6030c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
