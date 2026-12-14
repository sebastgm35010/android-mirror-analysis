package com.google.android.libraries.navigation.internal.aax;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bh f8400b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f8401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8403e;

    static {
        b bVar = new b();
        f8399a = bVar;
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
            return new dk(f8399a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f8399a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f8401c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f8401c;
                    if (bcVar == null) {
                        bcVar = new bc(f8399a);
                        f8401c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
