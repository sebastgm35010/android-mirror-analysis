package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bf extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bf f12697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bb f12700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bb f12701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f12702f = 2;

    static {
        bf bfVar = new bf();
        f12697a = bfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bf.class, bfVar);
    }

    private bf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12702f);
        }
        if (i8 == 2) {
            return new dk(f12697a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bf();
        }
        if (i8 == 4) {
            return new be();
        }
        if (i8 == 5) {
            return f12697a;
        }
        if (i8 != 6) {
            this.f12702f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12698b;
        if (bcVar == null) {
            synchronized (bf.class) {
                try {
                    bcVar = f12698b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12697a);
                        f12698b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
