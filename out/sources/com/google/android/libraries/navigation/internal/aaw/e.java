package com.google.android.libraries.navigation.internal.aaw;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f8395a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f8396c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f8397b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8398d;

    static {
        e eVar = new e();
        f8395a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f8395a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f8395a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f8396c;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f8396c;
                    if (bcVar == null) {
                        bcVar = new bc(f8395a);
                        f8396c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
