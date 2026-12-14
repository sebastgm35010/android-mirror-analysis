package com.google.android.libraries.navigation.internal.zj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f42477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f42480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f42481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f42482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f42483g = 2;

    static {
        f fVar = new f();
        f42477a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
        dj djVar = dj.f15216a;
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42483g);
        }
        if (i8 == 2) {
            return new dk(f42477a, "\u0001\u0003\u0000\u0001\u0007\u000f\u0003\u0000\u0000\u0003\u0007ᐉ\u0005\u000eᐉ\u0001\u000fᐉ\f", new Object[]{bc.aL, "e", "d", "f"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f42477a;
        }
        if (i8 != 6) {
            this.f42483g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42478b;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f42478b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42477a);
                        f42478b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
