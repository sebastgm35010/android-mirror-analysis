package com.google.android.libraries.navigation.internal.go;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f25103a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f25104c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25105b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25106d;

    static {
        o oVar = new o();
        f25103a = oVar;
        bi.E(o.class, oVar);
    }

    private o() {
    }

    public static /* synthetic */ void b(o oVar) {
        oVar.f25106d |= 1;
        oVar.f25105b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f25103a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f25103a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f25104c;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f25104c;
                    if (bcVar == null) {
                        bcVar = new bc(f25103a);
                        f25104c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
