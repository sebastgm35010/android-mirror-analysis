package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;
import com.google.android.libraries.navigation.internal.abb.ph;
import com.google.android.libraries.navigation.internal.abb.pr;

/* JADX INFO: loaded from: classes4.dex */
public final class ax extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ax f16405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private jh f16408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private id f16409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private pr f16410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.abb.ft f16411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.abb.hf f16412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ph f16413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private cs f16414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gs f16415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.abb.hj f16416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.abb.hj f16417m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private nx f16418n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte f16419o = 2;

    static {
        ax axVar = new ax();
        f16405a = axVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ax.class, axVar);
    }

    private ax() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16419o);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16405a, "\u0001\u000b\u0000\u0001\u0003\u0010\u000b\u0000\u0000\n\u0003ᐉ\u0001\u0004ᐉ\u0002\u0005ᐉ\u0003\u0006ᐉ\u0006\tᐉ\b\nᐉ\t\fဉ\f\rᐉ\n\u000eᐉ\u000b\u000fᐉ\u0004\u0010ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", com.umeng.analytics.pro.bc.aI, "j", "k", "n", "l", "m", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new ax();
        }
        if (i8 == 4) {
            return new aw();
        }
        if (i8 == 5) {
            return f16405a;
        }
        if (i8 != 6) {
            this.f16419o = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16406b;
        if (bcVar == null) {
            synchronized (ax.class) {
                try {
                    bcVar = f16406b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16405a);
                        f16406b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
