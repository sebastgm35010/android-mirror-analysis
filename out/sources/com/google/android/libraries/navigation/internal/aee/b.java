package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16070a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f16071j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x f16076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f16079i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f16080k = 2;

    static {
        b bVar = new b();
        f16070a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        dj djVar = dj.f15216a;
        this.f16076f = x.f15339b;
        this.f16077g = 180000L;
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16080k);
        }
        if (i8 == 2) {
            return new dk(f16070a, "\u0001\u0007\u0000\u0001\u0001!\u0007\u0000\u0000\u0001\u0001ဂ\u0000\u0006ည\u000b\u000bင\u0005\u000fတ\u0011\u0011ဂ\u0001\u0019ဇ\u0017!ᐉ\u001b", new Object[]{"b", bc.aL, "f", "e", "g", "d", bc.aM, bc.aI});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f16070a;
        }
        if (i8 != 6) {
            this.f16080k = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16071j;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f16071j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16070a);
                        f16071j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
