package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f5269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f5270b;

    static {
        av avVar = new av();
        f5269a = avVar;
        bi.E(av.class, avVar);
    }

    private av() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f5269a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new av();
        }
        if (i8 == 4) {
            return new au();
        }
        if (i8 == 5) {
            return f5269a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5270b;
        if (bcVar == null) {
            synchronized (av.class) {
                try {
                    bcVar = f5270b;
                    if (bcVar == null) {
                        bcVar = new bc(f5269a);
                        f5270b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
