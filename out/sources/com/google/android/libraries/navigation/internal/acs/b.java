package com.google.android.libraries.navigation.internal.acs;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14729a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f14730c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14731b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14732d;

    static {
        b bVar = new b();
        f14729a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14729a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0000\u0005ဇ\u0004", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14729a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14730c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f14730c;
                    if (bcVar == null) {
                        bcVar = new bc(f14729a);
                        f14730c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
