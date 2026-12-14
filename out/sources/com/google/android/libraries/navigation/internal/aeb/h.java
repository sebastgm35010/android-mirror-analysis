package com.google.android.libraries.navigation.internal.aeb;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f16034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f16035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f16036c = 2;

    static {
        h hVar = new h();
        f16034a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16036c);
        }
        if (i8 == 2) {
            return new dk(f16034a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f16034a;
        }
        if (i8 != 6) {
            this.f16036c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f16035b;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f16035b;
                    if (bcVar == null) {
                        bcVar = new bc(f16034a);
                        f16035b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
