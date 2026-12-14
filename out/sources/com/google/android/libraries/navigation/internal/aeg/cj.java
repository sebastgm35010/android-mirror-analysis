package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cj f17905a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f17906g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17909d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f17912h = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17910e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17911f = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        cj cjVar = new cj();
        f17905a = cjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cj.class, cjVar);
    }

    private cj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17912h);
        }
        if (i8 == 2) {
            return new dk(f17905a, "\u0004\u0004\u0000\u0001\u0017\u001a\u0004\u0000\u0000\u0003\u0017ᔄ\u0000\u0018ᔄ\u0001\u0019ᔊ\u0003\u001a᠌\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "f", "e", bz.f17876a});
        }
        if (i8 == 3) {
            return new cj();
        }
        if (i8 == 4) {
            return new ci();
        }
        if (i8 == 5) {
            return f17905a;
        }
        if (i8 != 6) {
            this.f17912h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17906g;
        if (bcVar == null) {
            synchronized (cj.class) {
                try {
                    bcVar = f17906g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17905a);
                        f17906g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
