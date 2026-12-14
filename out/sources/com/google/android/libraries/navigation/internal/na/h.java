package com.google.android.libraries.navigation.internal.na;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f29185a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f29186g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29189d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f29190e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f29191f = "";

    static {
        h hVar = new h();
        f29185a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f29185a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f29185a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f29186g;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f29186g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f29185a);
                        f29186g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
