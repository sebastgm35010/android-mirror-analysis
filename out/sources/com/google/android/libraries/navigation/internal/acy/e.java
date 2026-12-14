package com.google.android.libraries.navigation.internal.acy;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f14910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f14912c = cs.f15184a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f14913d = 2;

    static {
        e eVar = new e();
        f14910a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14913d);
        }
        if (i8 == 2) {
            return new dk(f14910a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001в", new Object[]{bc.aL, d.f14909a});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f14910a;
        }
        if (i8 != 6) {
            this.f14913d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f14911b;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f14911b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14910a);
                        f14911b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
