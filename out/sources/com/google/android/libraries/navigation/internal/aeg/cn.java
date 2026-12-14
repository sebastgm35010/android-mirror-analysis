package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cn f17933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f17934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17935c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f17937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17938f = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17936d = "";

    static {
        cn cnVar = new cn();
        f17933a = cnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cn.class, cnVar);
    }

    private cn() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17938f);
        }
        if (i8 == 2) {
            return new dk(f17933a, "\u0004\u0002\u0000\u0001\u0001\u0007\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0007ᐉ\u000f", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new cn();
        }
        if (i8 == 4) {
            return new cm();
        }
        if (i8 == 5) {
            return f17933a;
        }
        if (i8 != 6) {
            this.f17938f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17934b;
        if (bcVar == null) {
            synchronized (cn.class) {
                try {
                    bcVar = f17934b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17933a);
                        f17934b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
