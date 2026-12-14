package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f42632a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f42633d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f42634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f42635c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42636e;

    static {
        x xVar = new x();
        f42632a = xVar;
        bi.E(x.class, xVar);
    }

    private x() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42632a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001", new Object[]{"e", "b", bc.aL});
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f42632a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42633d;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f42633d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42632a);
                        f42633d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
