package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f13015a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f13016d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13018c;

    static {
        s sVar = new s();
        f13015a = sVar;
        bi.E(s.class, sVar);
    }

    private s() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13015a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002င\u0001", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new s();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f13015a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13016d;
        if (bcVar == null) {
            synchronized (s.class) {
                try {
                    bcVar = f13016d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13015a);
                        f13016d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
