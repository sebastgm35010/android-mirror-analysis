package com.google.android.libraries.navigation.internal.acc;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f11406a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11407d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11408b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11409c = "";

    static {
        n nVar = new n();
        f11406a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11406a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f11406a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11407d;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f11407d;
                    if (bcVar == null) {
                        bcVar = new bc(f11406a);
                        f11407d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
