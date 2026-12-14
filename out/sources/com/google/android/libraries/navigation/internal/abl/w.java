package com.google.android.libraries.navigation.internal.abl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f10758a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f10759c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bq f10760b = bj.f15127a;

    static {
        w wVar = new w();
        f10758a = wVar;
        bi.E(w.class, wVar);
    }

    private w() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10758a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new w();
        }
        if (i8 == 4) {
            return new t();
        }
        if (i8 == 5) {
            return f10758a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10759c;
        if (bcVar == null) {
            synchronized (w.class) {
                try {
                    bcVar = f10759c;
                    if (bcVar == null) {
                        bcVar = new bc(f10758a);
                        f10759c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
