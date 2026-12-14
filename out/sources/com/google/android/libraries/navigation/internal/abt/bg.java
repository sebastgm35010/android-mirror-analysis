package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cm;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bg f10973a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10974e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public cs f10977d = cs.f15184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bt f10975b = cm.f15173a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10976c = dj.f15216a;

    static {
        bg bgVar = new bg();
        f10973a = bgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bg.class, bgVar);
    }

    private bg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10973a, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0002\u0000\u0001.\u0002\u001b\u00032", new Object[]{"b", com.umeng.analytics.pro.bc.aL, bd.class, "d", bf.f10972a});
        }
        if (i8 == 3) {
            return new bg();
        }
        if (i8 == 4) {
            return new be();
        }
        if (i8 == 5) {
            return f10973a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10974e;
        if (bcVar == null) {
            synchronized (bg.class) {
                try {
                    bcVar = f10974e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10973a);
                        f10974e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
