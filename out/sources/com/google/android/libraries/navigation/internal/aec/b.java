package com.google.android.libraries.navigation.internal.aec;

import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aeb.f;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16055a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f16056d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f16058c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f16059e = 2;

    static {
        b bVar = new b();
        f16055a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16059e);
        }
        if (i8 == 2) {
            return new dk(f16055a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f16055a;
        }
        if (i8 != 6) {
            this.f16059e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16056d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f16056d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16055a);
                        f16056d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
