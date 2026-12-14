package com.google.android.libraries.navigation.internal.adw;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bf;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends be implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f15778c = 2;

    static {
        b bVar = new b();
        f15776a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15778c);
        }
        if (i8 == 2) {
            return new dk(f15776a, "\u0003\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15776a;
        }
        if (i8 != 6) {
            this.f15778c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15777b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15777b;
                    if (bcVar == null) {
                        bcVar = new bc(f15776a);
                        f15777b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
