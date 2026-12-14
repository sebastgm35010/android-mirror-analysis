package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ge extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ge f16971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f16974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16976f = 2;

    static {
        ge geVar = new ge();
        f16971a = geVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ge.class, geVar);
    }

    private ge() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16976f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16971a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ဉ\u0002\u0004ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ge();
        }
        if (i8 == 4) {
            return new gd();
        }
        if (i8 == 5) {
            return f16971a;
        }
        if (i8 != 6) {
            this.f16976f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16972b;
        if (bcVar == null) {
            synchronized (ge.class) {
                try {
                    bcVar = f16972b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16971a);
                        f16972b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
