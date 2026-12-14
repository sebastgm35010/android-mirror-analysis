package com.google.android.libraries.navigation.internal.acl;

import com.google.android.libraries.navigation.internal.acn.ah;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f13067a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f13068d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ah f13070c;

    static {
        j jVar = new j();
        f13067a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13067a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f13067a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13068d;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f13068d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13067a);
                        f13068d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
