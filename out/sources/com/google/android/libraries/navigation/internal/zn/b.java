package com.google.android.libraries.navigation.internal.zn;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f42506c = 2;

    static {
        b bVar = new b();
        f42504a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42506c);
        }
        if (i8 == 2) {
            return new dk(f42504a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42504a;
        }
        if (i8 != 6) {
            this.f42506c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42505b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42505b;
                    if (bcVar == null) {
                        bcVar = new bc(f42504a);
                        f42505b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
