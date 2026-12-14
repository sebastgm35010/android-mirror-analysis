package com.google.android.libraries.navigation.internal.ads;

import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f15551a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f15552e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zw.b f15554c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f15556f = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f15555d = "";

    static {
        f fVar = new f();
        f15551a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15556f);
        }
        if (i8 == 2) {
            return new dk(f15551a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဈ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f15551a;
        }
        if (i8 != 6) {
            this.f15556f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15552e;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f15552e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15551a);
                        f15552e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
