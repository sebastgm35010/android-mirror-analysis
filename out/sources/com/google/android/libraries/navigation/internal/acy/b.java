package com.google.android.libraries.navigation.internal.acy;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14905a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f14906c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zv.b f14907b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14908d;

    static {
        b bVar = new b();
        f14905a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        x xVar = x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14905a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14905a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14906c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f14906c;
                    if (bcVar == null) {
                        bcVar = new bc(f14905a);
                        f14906c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
