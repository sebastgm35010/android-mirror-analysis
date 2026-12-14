package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f13256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f13259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f13260e = 2;

    static {
        k kVar = new k();
        f13256a = kVar;
        bi.E(k.class, kVar);
    }

    private k() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13260e);
        }
        if (i8 == 2) {
            return new dk(f13256a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new k();
        }
        if (i8 == 4) {
            return new j();
        }
        if (i8 == 5) {
            return f13256a;
        }
        if (i8 != 6) {
            this.f13260e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13257b;
        if (bcVar == null) {
            synchronized (k.class) {
                try {
                    bcVar = f13257b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13256a);
                        f13257b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
