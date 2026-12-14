package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final an f17727a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f17728f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17729b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17733g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17730c = 450000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17731d = 500000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17732e = dj.f15216a;

    static {
        an anVar = new an();
        f17727a = anVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(an.class, anVar);
    }

    private an() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17733g);
        }
        if (i8 == 2) {
            return new dk(f17727a, "\u0004\u0003\u0000\u000124\u0003\u0000\u0001\u00012င\u00003င\u00014б", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", am.class});
        }
        if (i8 == 3) {
            return new an();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f17727a;
        }
        if (i8 != 6) {
            this.f17733g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17728f;
        if (bcVar == null) {
            synchronized (an.class) {
                try {
                    bcVar = f17728f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17727a);
                        f17728f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
