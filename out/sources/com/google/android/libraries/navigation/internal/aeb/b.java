package com.google.android.libraries.navigation.internal.aeb;

import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16020a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f16021d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f16023c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f16024e = 2;

    static {
        b bVar = new b();
        f16020a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16024e);
        }
        if (i8 == 2) {
            return new dk(f16020a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f16020a;
        }
        if (i8 != 6) {
            this.f16024e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16021d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f16021d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16020a);
                        f16021d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
