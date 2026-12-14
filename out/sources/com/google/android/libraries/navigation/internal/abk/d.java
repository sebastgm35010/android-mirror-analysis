package com.google.android.libraries.navigation.internal.abk;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10670a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f10671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f10673d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f10672b = dj.f15216a;

    static {
        d dVar = new d();
        f10670a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10673d);
        }
        if (i8 == 2) {
            return new dk(f10670a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", c.class});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f10670a;
        }
        if (i8 != 6) {
            this.f10673d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f10671c;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f10671c;
                    if (bcVar == null) {
                        bcVar = new bc(f10670a);
                        f10671c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
