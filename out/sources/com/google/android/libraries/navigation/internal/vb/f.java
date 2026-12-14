package com.google.android.libraries.navigation.internal.vb;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f37899a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f37900g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f37905f;

    static {
        f fVar = new f();
        f37899a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f37899a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဂ\u0003", new Object[]{"b", bc.aL, d.f37891a, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f37899a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f37900g;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f37900g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f37899a);
                        f37900g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
