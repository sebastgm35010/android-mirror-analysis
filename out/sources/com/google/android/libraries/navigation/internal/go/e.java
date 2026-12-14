package com.google.android.libraries.navigation.internal.go;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f25065a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f25066f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25068c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25070e;

    static {
        e eVar = new e();
        f25065a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f25065a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"b", bc.aL, "d", c.f25061a, "e"});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f25065a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f25066f;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f25066f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f25065a);
                        f25066f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
