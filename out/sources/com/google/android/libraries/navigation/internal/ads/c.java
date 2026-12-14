package com.google.android.libraries.navigation.internal.ads;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f15543a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f15544e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15546c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f15547d = "";

    static {
        c cVar = new c();
        f15543a = cVar;
        bi.E(c.class, cVar);
    }

    private c() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15543a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f15543a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15544e;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f15544e;
                    if (bcVar == null) {
                        bcVar = new bc(f15543a);
                        f15544e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
