package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ay extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ay f13215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f13218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f13219e = 2;

    static {
        ay ayVar = new ay();
        f13215a = ayVar;
        bi.E(ay.class, ayVar);
    }

    private ay() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13219e);
        }
        if (i8 == 2) {
            return new dk(f13215a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ay();
        }
        if (i8 == 4) {
            return new ax();
        }
        if (i8 == 5) {
            return f13215a;
        }
        if (i8 != 6) {
            this.f13219e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13216b;
        if (bcVar == null) {
            synchronized (ay.class) {
                try {
                    bcVar = f13216b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13215a);
                        f13216b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
