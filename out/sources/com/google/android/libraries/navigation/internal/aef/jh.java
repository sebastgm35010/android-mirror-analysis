package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class jh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jh f17292a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17293c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17294b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private id f17298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private nx f17299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f17300i = 2;

    static {
        jh jhVar = new jh();
        f17292a = jhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jh.class, jhVar);
    }

    private jh() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17300i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17292a, "\u0001\u0004\u0000\u0002\u00036\u0004\u0000\u0000\u0002\u0003င\u0003\u0013ᐉ\u0017&ᐉ'6ဉ1", new Object[]{"d", "e", "b", "f", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new jh();
        }
        if (i8 == 4) {
            return new jg();
        }
        if (i8 == 5) {
            return f17292a;
        }
        if (i8 != 6) {
            this.f17300i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17293c;
        if (bcVar == null) {
            synchronized (jh.class) {
                try {
                    bcVar = f17293c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17292a);
                        f17293c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
