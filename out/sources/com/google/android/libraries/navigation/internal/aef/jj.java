package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class jj extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jj f17301a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acr.b f17306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ij f17307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acr.o f17308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private nz f17309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ace.be f17310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f17311k = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17303b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        jj jjVar = new jj();
        f17301a = jjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jj.class, jjVar);
    }

    private jj() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17311k);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17301a, "\u0001\u0006\u0000\u0002\u0001.\u0006\u0000\u0001\u0005\u0001Л\u0011ᐉ\b\u001cဉ\u001d'ᐉ\u0002(ᐉ&.ᐉ\f", new Object[]{"d", "e", "b", hc.class, "g", com.umeng.analytics.pro.bc.aI, "f", "j", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new jj();
        }
        if (i8 == 4) {
            return new ji();
        }
        if (i8 == 5) {
            return f17301a;
        }
        if (i8 != 6) {
            this.f17311k = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17302c;
        if (bcVar == null) {
            synchronized (jj.class) {
                try {
                    bcVar = f17302c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17301a);
                        f17302c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
