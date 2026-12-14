package com.google.android.libraries.navigation.internal.abn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.ado.h;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10801a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f10802j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10803b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f10806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f10807f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10810i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10804c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f10805d = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x f10808g = x.f15339b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10809h = "";

    static {
        b bVar = new b();
        f10801a = bVar;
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
            return new dk(f10801a, "\u0004\u0006\u0000\u0001\u0001\t\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005ဈ\u0006\u0006ဇ\u0007\tည\u0004", new Object[]{"b", bc.aL, "d", "e", bc.aM, bc.aI, "g"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f10801a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10802j;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f10802j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10801a);
                        f10802j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
