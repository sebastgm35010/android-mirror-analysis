package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ap extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f15595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f15598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private az f15599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f15600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ar f15601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f15602h = 2;

    static {
        ap apVar = new ap();
        f15595a = apVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ap.class, apVar);
    }

    private ap() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15602h);
        }
        if (i8 == 2) {
            return new dk(f15595a, "\u0001\u0004\u0000\u0001\u0004\u0016\u0004\u0000\u0000\u0004\u0004ᐉ\b\u000fᐉ\u0012\u0010ᐉ\t\u0016ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "g", "f", "d"});
        }
        if (i8 == 3) {
            return new ap();
        }
        if (i8 == 4) {
            return new ao();
        }
        if (i8 == 5) {
            return f15595a;
        }
        if (i8 != 6) {
            this.f15602h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15596b;
        if (bcVar == null) {
            synchronized (ap.class) {
                try {
                    bcVar = f15596b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15595a);
                        f15596b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
