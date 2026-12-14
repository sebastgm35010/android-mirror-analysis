package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f10541a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile dg f10542o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f10553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public as f10554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10555n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte f10556p = 2;

    static {
        am amVar = new am();
        f10541a = amVar;
        bi.E(am.class, amVar);
    }

    private am() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10556p);
        }
        if (i8 == 2) {
            return new dk(f10541a, "\u0004\n\u0000\u0001\u0001\u000b\n\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\u000bဉ\n", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aM, bc.aI, "j", "k", "l"});
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f10541a;
        }
        if (i8 != 6) {
            this.f10556p = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f10542o;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f10542o;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10541a);
                        f10542o = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
