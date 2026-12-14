package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f13168a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f13169f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13171c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13172d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13173e = "";

    static {
        aj ajVar = new aj();
        f13168a = ajVar;
        bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13168a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဈ\u0001\u0002ဈ\u0003\u0004ဈ\u0000", new Object[]{"b", "d", "e", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ai();
        }
        if (i8 == 5) {
            return f13168a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13169f;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f13169f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13168a);
                        f13169f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
