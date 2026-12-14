package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ce extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ce f17893a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f17894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f17897e = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17895b = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        ce ceVar = new ce();
        f17893a = ceVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ce.class, ceVar);
    }

    private ce() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17897e);
        }
        if (i8 == 2) {
            return new dk(f17893a, "\u0004\u0001\u0000\u0001\u001c\u001c\u0001\u0000\u0000\u0001\u001cᔊ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new ce();
        }
        if (i8 == 4) {
            return new cd();
        }
        if (i8 == 5) {
            return f17893a;
        }
        if (i8 != 6) {
            this.f17897e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17894c;
        if (bcVar == null) {
            synchronized (ce.class) {
                try {
                    bcVar = f17894c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17893a);
                        f17894c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
