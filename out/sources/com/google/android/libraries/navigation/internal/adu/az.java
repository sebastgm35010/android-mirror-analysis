package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final az f15630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.b f15633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.ap f15634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f15635f = 2;

    static {
        az azVar = new az();
        f15630a = azVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(az.class, azVar);
    }

    private az() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15635f);
        }
        if (i8 == 2) {
            return new dk(f15630a, "\u0001\u0002\u0000\u0001\u0002\u0004\u0002\u0000\u0000\u0002\u0002ᐉ\u0003\u0004ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new az();
        }
        if (i8 == 4) {
            return new ay();
        }
        if (i8 == 5) {
            return f15630a;
        }
        if (i8 != 6) {
            this.f15635f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15631b;
        if (bcVar == null) {
            synchronized (az.class) {
                try {
                    bcVar = f15631b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15630a);
                        f15631b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
