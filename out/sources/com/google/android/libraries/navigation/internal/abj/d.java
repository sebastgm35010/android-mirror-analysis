package com.google.android.libraries.navigation.internal.abj;

import com.google.android.libraries.navigation.internal.abb.nx;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private al f10662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f10663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f10664f = 2;

    static {
        d dVar = new d();
        f10659a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10664f);
        }
        if (i8 == 2) {
            return new dk(f10659a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0003\u0003ဉ\u0004", new Object[]{bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f10659a;
        }
        if (i8 != 6) {
            this.f10664f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f10660b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f10660b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10659a);
                        f10660b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
