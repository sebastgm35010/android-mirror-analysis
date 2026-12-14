package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aa f10506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10507b;

    static {
        aa aaVar = new aa();
        f10506a = aaVar;
        bi.E(aa.class, aaVar);
    }

    private aa() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10506a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new aa();
        }
        if (i8 == 4) {
            return new z();
        }
        if (i8 == 5) {
            return f10506a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10507b;
        if (bcVar == null) {
            synchronized (aa.class) {
                try {
                    bcVar = f10507b;
                    if (bcVar == null) {
                        bcVar = new bc(f10506a);
                        f10507b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
