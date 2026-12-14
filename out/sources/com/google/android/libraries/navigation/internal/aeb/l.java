package com.google.android.libraries.navigation.internal.aeb;

import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f16043a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f16044e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16045b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16047d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16048f = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f16046c = dj.f15216a;

    static {
        l lVar = new l();
        f16043a = lVar;
        bi.E(l.class, lVar);
    }

    private l() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16048f);
        }
        if (i8 == 2) {
            return new dk(f16043a, "\u0001\u0002\u0000\u0001\u0001\u0004\u0002\u0000\u0001\u0001\u0001Л\u0004ဇ\u0001", new Object[]{"b", bc.aL, j.class, "d"});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f16043a;
        }
        if (i8 != 6) {
            this.f16048f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16044e;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f16044e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16043a);
                        f16044e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
