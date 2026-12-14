package com.google.android.libraries.navigation.internal.by;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f21440a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f21441g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public id f21442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ij f21443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f21444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21445e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f21448i = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21446f = "";

    static {
        d dVar = new d();
        f21440a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f21448i);
        }
        if (i8 == 2) {
            return new dk(f21440a, "\u0004\u0005\u0000\u0001\u0001\t\u0005\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001\u0005ဉ\u0004\u0007ဋ\u0006\tဈ\b", new Object[]{bc.aM, "b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f21440a;
        }
        if (i8 != 6) {
            this.f21448i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f21441g;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f21441g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f21440a);
                        f21441g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
