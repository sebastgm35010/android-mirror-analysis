package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class gs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gs f17013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adu.av f17016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nx f17018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17019g = 2;

    static {
        gs gsVar = new gs();
        f17013a = gsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gs.class, gsVar);
    }

    private gs() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17019g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17013a, "\u0004\u0003\u0000\u0001\u0002\u0011\u0003\u0000\u0000\u0002\u0002ᐉ\n\u0005ᐉ\u0000\u0011ဉ\r", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d", "f"});
        }
        if (i8 == 3) {
            return new gs();
        }
        if (i8 == 4) {
            return new gr();
        }
        if (i8 == 5) {
            return f17013a;
        }
        if (i8 != 6) {
            this.f17019g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17014b;
        if (bcVar == null) {
            synchronized (gs.class) {
                try {
                    bcVar = f17014b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17013a);
                        f17014b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
