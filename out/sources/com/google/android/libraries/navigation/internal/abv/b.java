package com.google.android.libraries.navigation.internal.abv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11124a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f11125h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11126b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zw.d f11131g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f11132i = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11127c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f11128d = dj.f15216a;

    static {
        b bVar = new b();
        f11124a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11132i);
        }
        if (i8 == 2) {
            return new dk(f11124a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0002\u0001ဈ\u0000\u0002Л\u0003င\u0001\u0004ဇ\u0002\u0005ᐉ\u0003", new Object[]{"b", bc.aL, "d", f.class, "e", "f", "g"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f11124a;
        }
        if (i8 != 6) {
            this.f11132i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f11125h;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f11125h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11124a);
                        f11125h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
