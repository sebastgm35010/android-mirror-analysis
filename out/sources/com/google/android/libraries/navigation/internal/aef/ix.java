package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ix extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ix f17255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17260f = 2;

    static {
        ix ixVar = new ix();
        f17255a = ixVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ix.class, ixVar);
    }

    private ix() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17260f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17255a, "\u0001\u0002\u0000\u0001\u0001\u0006\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0006ဉ\b", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ix();
        }
        if (i8 == 4) {
            return new iw();
        }
        if (i8 == 5) {
            return f17255a;
        }
        if (i8 != 6) {
            this.f17260f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17256b;
        if (bcVar == null) {
            synchronized (ix.class) {
                try {
                    bcVar = f17256b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17255a);
                        f17256b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
