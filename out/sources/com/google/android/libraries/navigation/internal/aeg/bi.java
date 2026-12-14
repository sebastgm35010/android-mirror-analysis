package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bi f17812a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f17813f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17817e;

    static {
        bi biVar = new bi();
        f17812a = biVar;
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
            return new dk(f17812a, "\u0004\u0003\u0000\u0001\u00129\u0003\u0000\u0000\u0000\u0012ဇ\u00008ဇ\u00019ဇ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bi();
        }
        if (i8 == 4) {
            return new bh();
        }
        if (i8 == 5) {
            return f17812a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f17813f;
        if (bcVar == null) {
            synchronized (bi.class) {
                try {
                    bcVar = f17813f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17812a);
                        f17813f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
