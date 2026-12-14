package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bd f12687a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f12688g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adc.d f12690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f12691d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adc.b f12694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private bf f12695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f12696j = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12692e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12693f = true;

    static {
        bd bdVar = new bd();
        f12687a = bdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bd.class, bdVar);
    }

    private bd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12696j);
        }
        if (i8 == 2) {
            return new dk(f12687a, "\u0001\u0006\u0000\u0001\u0001\u001a\u0006\u0000\u0000\u0004\u0001ᐉ\u0000\u0003ᐉ\u0003\u0004ᐉ\u0004\bᐉ\u0002\u0019ဈ\u0006\u001aဇ\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.umeng.analytics.pro.bc.aI, "d", com.umeng.analytics.pro.bc.aM, "e", "f"});
        }
        if (i8 == 3) {
            return new bd();
        }
        if (i8 == 4) {
            return new bc();
        }
        if (i8 == 5) {
            return f12687a;
        }
        if (i8 != 6) {
            this.f12696j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12688g;
        if (bcVar == null) {
            synchronized (bd.class) {
                try {
                    bcVar = f12688g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12687a);
                        f12688g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
