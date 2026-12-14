package com.google.android.libraries.navigation.internal.yu;

import com.google.android.libraries.navigation.internal.aco.hp;
import com.google.android.libraries.navigation.internal.aco.hr;

/* JADX INFO: loaded from: classes4.dex */
public final class dn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dn f41261a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41262h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41266e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f41267f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41268g;

    static {
        dn dnVar = new dn();
        f41261a = dnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dn.class, dnVar);
    }

    private dn() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41261a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005ဇ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.zp.k.f42574a, "d", hr.f14071a, "e", hp.f14065a, "f", "g"});
        }
        if (i8 == 3) {
            return new dn();
        }
        if (i8 == 4) {
            return new dm();
        }
        if (i8 == 5) {
            return f41261a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41262h;
        if (bcVar == null) {
            synchronized (dn.class) {
                try {
                    bcVar = f41262h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41261a);
                        f41262h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
