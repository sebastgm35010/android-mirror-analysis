package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f12640a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12641d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public aj f12642b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private aj f12645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private aj f12646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private aj f12647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private aj f12648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f12649j = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12643c = dj.f15216a;

    static {
        ar arVar = new ar();
        f12640a = arVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ar.class, arVar);
    }

    private ar() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12649j);
        }
        if (i8 == 2) {
            return new dk(f12640a, "\u0001\u0002\u0000\u0001\n\f\u0002\u0000\u0001\u0002\nᐉ\u0003\fЛ", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL, al.class});
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new aq();
        }
        if (i8 == 5) {
            return f12640a;
        }
        if (i8 != 6) {
            this.f12649j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12641d;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f12641d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12640a);
                        f12641d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
