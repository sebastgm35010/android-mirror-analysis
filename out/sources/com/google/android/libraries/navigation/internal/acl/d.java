package com.google.android.libraries.navigation.internal.acl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f13056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.n f13059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f13060e = 2;

    static {
        d dVar = new d();
        f13056a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13060e);
        }
        if (i8 == 2) {
            return new dk(f13056a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f13056a;
        }
        if (i8 != 6) {
            this.f13060e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13057b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f13057b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13056a);
                        f13057b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
