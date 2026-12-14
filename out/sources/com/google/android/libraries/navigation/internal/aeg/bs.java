package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bs f17836a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f17837f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17841e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17842g = 2;

    static {
        bs bsVar = new bs();
        f17836a = bsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bs.class, bsVar);
    }

    private bs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17842g);
        }
        if (i8 == 2) {
            return new dk(f17836a, "\u0004\u0003\u0000\u00016>\u0003\u0000\u0000\u00026ᔄ\u00007ᔄ\u0001>᠌\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", bq.f17830a});
        }
        if (i8 == 3) {
            return new bs();
        }
        if (i8 == 4) {
            return new bp();
        }
        if (i8 == 5) {
            return f17836a;
        }
        if (i8 != 6) {
            this.f17842g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17837f;
        if (bcVar == null) {
            synchronized (bs.class) {
                try {
                    bcVar = f17837f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17836a);
                        f17837f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
