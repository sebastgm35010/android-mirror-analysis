package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class mo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mo f17618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17623f = 2;

    static {
        mo moVar = new mo();
        f17618a = moVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mo.class, moVar);
    }

    private mo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17623f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17618a, "\u0001\u0002\u0000\u0001\u0002\b\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\bဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new mo();
        }
        if (i8 == 4) {
            return new mn();
        }
        if (i8 == 5) {
            return f17618a;
        }
        if (i8 != 6) {
            this.f17623f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17619b;
        if (bcVar == null) {
            synchronized (mo.class) {
                try {
                    bcVar = f17619b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17618a);
                        f17619b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
