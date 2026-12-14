package com.google.android.libraries.navigation.internal.acc;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11382a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11383d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11385c;

    static {
        b bVar = new b();
        f11382a = bVar;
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
            return new dk(f11382a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f11382a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11383d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f11383d;
                    if (bcVar == null) {
                        bcVar = new bc(f11382a);
                        f11383d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
