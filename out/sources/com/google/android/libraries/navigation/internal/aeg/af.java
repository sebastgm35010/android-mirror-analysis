package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f17697a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f17698f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17700c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17703g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17701d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17702e = "";

    static {
        af afVar = new af();
        f17697a = afVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17703g);
        }
        if (i8 == 2) {
            return new dk(f17697a, "\u0001\u0003\u0000\u0001\u0002\t\u0003\u0000\u0000\u0001\u0002စ\u0000\u0004ᔈ\u0001\tဈ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f17697a;
        }
        if (i8 != 6) {
            this.f17703g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17698f;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f17698f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17697a);
                        f17698f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
