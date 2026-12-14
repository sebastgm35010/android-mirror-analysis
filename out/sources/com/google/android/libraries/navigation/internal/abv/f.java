package com.google.android.libraries.navigation.internal.abv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f11135a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f11136j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11137b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zw.f f11144i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f11145k = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11138c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f11139d = dj.f15216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11140e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11141f = "";

    static {
        f fVar = new f();
        f11135a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11145k);
        }
        if (i8 == 2) {
            return new dk(f11135a, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0001\u0001\u0001ဈ\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဏ\u0003\u0007ᐉ\u0005\bဏ\u0004", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aI, bc.aM});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f11135a;
        }
        if (i8 != 6) {
            this.f11145k = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f11136j;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f11136j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11135a);
                        f11136j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
