package com.google.android.libraries.navigation.internal.aba;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8420a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f8421h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f8423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f8424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f8425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f8427g;

    static {
        b bVar = new b();
        f8420a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f8420a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ခ\u0003", new Object[]{"b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f8420a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f8421h;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f8421h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8420a);
                        f8421h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
