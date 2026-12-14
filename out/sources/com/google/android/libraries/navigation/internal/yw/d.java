package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f42059a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42060e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f42062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f42063d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f42064f = 2;

    static {
        d dVar = new d();
        f42059a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42064f);
        }
        if (i8 == 2) {
            return new dk(f42059a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဂ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f42059a;
        }
        if (i8 != 6) {
            this.f42064f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42060e;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f42060e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42059a);
                        f42060e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
