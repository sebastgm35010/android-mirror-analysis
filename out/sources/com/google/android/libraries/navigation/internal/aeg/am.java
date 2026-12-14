package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f17717a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f17718i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17720c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17725h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f17726j = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17721d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17722e = -2130839438;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17723f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17724g = "";

    static {
        am amVar = new am();
        f17717a = amVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(am.class, amVar);
    }

    private am() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17726j);
        }
        if (i8 == 2) {
            return new dk(f17717a, "\u0004\u0006\u0000\u00015>\u0006\u0000\u0000\u00015င\u00006ᔈ\u00017င\u00028ဈ\u00039ဈ\u0004>᠌\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, bb.f17789a});
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f17717a;
        }
        if (i8 != 6) {
            this.f17726j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17718i;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f17718i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17717a);
                        f17718i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
