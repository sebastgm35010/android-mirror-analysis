package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f17713a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f17714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f17716d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17715b = dj.f15216a;

    static {
        aj ajVar = new aj();
        f17713a = ajVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17716d);
        }
        if (i8 == 2) {
            return new dk(f17713a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001б", new Object[]{"b", ai.class});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ag();
        }
        if (i8 == 5) {
            return f17713a;
        }
        if (i8 != 6) {
            this.f17716d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17714c;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f17714c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17713a);
                        f17714c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
