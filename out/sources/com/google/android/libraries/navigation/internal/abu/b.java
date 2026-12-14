package com.google.android.libraries.navigation.internal.abu;

import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;
import com.google.android.libraries.navigation.internal.adh.x;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bh f11122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11123c;

    static {
        b bVar = new b();
        f11121a = bVar;
        bi.E(b.class, bVar);
        f11122b = bi.t(ed.f11866a, bVar, bVar, null, 259960600, es.f15293k, b.class);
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
            return new dk(f11121a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f11121a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11123c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f11123c;
                    if (bcVar == null) {
                        bcVar = new bc(f11121a);
                        f11123c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
