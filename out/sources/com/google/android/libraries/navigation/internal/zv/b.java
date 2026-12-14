package com.google.android.libraries.navigation.internal.zv;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42710a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f42711c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42712b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42713d;

    static {
        b bVar = new b();
        f42710a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        x xVar = x.f15339b;
        this.f42712b = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42710a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0000\u0004ဈ\u0003", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42710a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42711c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42711c;
                    if (bcVar == null) {
                        bcVar = new bc(f42710a);
                        f42711c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
