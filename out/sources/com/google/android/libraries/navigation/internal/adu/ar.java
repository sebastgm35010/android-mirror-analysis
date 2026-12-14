package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f15603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f15606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15607e = 2;

    static {
        ar arVar = new ar();
        f15603a = arVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ar.class, arVar);
    }

    private ar() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15607e);
        }
        if (i8 == 2) {
            return new dk(f15603a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new aq();
        }
        if (i8 == 5) {
            return f15603a;
        }
        if (i8 != 6) {
            this.f15607e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15604b;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f15604b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15603a);
                        f15604b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
