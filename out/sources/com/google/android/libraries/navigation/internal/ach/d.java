package com.google.android.libraries.navigation.internal.ach;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f12901c = 2;

    static {
        d dVar = new d();
        f12899a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12901c);
        }
        if (i8 == 2) {
            return new dk(f12899a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f12899a;
        }
        if (i8 != 6) {
            this.f12901c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12900b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f12900b;
                    if (bcVar == null) {
                        bcVar = new bc(f12899a);
                        f12900b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
