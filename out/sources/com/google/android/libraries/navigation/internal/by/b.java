package com.google.android.libraries.navigation.internal.by;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f21436a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f21437c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21438b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21439d;

    static {
        b bVar = new b();
        f21436a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f21436a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဃ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f21436a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f21437c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f21437c;
                    if (bcVar == null) {
                        bcVar = new bc(f21436a);
                        f21437c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
