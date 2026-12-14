package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16428f = 2;

    static {
        b bVar = new b();
        f16423a = bVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16428f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16423a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f16423a;
        }
        if (i8 != 6) {
            this.f16428f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16424b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f16424b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16423a);
                        f16424b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
