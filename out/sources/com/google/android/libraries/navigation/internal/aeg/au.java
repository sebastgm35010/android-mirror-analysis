package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class au extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final au f17760a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f17761h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17762b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17765e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17763c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17764d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17766f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17767g = "";

    static {
        au auVar = new au();
        f17760a = auVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(au.class, auVar);
    }

    private au() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f17760a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ခ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new au();
        }
        if (i8 == 4) {
            return new at();
        }
        if (i8 == 5) {
            return f17760a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f17761h;
        if (bcVar == null) {
            synchronized (au.class) {
                try {
                    bcVar = f17761h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17760a);
                        f17761h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
