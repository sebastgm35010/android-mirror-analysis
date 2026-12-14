package com.google.android.libraries.navigation.internal.adm;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.zz.h;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15394a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f15395f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15397c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f15398d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f15399e;

    static {
        b bVar = new b();
        f15394a = bVar;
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
            return new dk(f15394a, "\u0004\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0006ဉ\u0004", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15394a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15395f;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15395f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15394a);
                        f15395f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
