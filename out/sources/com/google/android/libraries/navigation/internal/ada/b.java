package com.google.android.libraries.navigation.internal.ada;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f14927c = 2;

    static {
        b bVar = new b();
        f14925a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14927c);
        }
        if (i8 == 2) {
            return new dk(f14925a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14925a;
        }
        if (i8 != 6) {
            this.f14927c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f14926b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f14926b;
                    if (bcVar == null) {
                        bcVar = new bc(f14925a);
                        f14926b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
