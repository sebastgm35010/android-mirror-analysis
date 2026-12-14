package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bi f10978a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f10979h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f10981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f10982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f10983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f10984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10985g;

    static {
        bi biVar = new bi();
        f10978a = biVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bi.class, biVar);
    }

    private bi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10978a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001\u0003က\u0002\u0004က\u0003\u0005ဇ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new bi();
        }
        if (i8 == 4) {
            return new bh();
        }
        if (i8 == 5) {
            return f10978a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10979h;
        if (bcVar == null) {
            synchronized (bi.class) {
                try {
                    bcVar = f10979h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10978a);
                        f10979h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
