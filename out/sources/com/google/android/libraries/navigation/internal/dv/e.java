package com.google.android.libraries.navigation.internal.dv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f23170a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f23171g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23172b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23176f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23177h;

    static {
        e eVar = new e();
        f23170a = eVar;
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
            return new dk(f23170a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{bc.aM, "b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f23170a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f23171g;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f23171g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f23170a);
                        f23171g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
