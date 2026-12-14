package com.google.android.libraries.navigation.internal.adp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f15519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f15520f = 2;

    static {
        b bVar = new b();
        f15515a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15520f);
        }
        if (i8 == 2) {
            return new dk(f15515a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔅ\u0000\u0002ᔅ\u0001", new Object[]{bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15515a;
        }
        if (i8 != 6) {
            this.f15520f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15516b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15516b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15515a);
                        f15516b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
