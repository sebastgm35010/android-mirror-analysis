package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f13106a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f13107d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f13108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f13109c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13110e;

    static {
        ab abVar = new ab();
        f13106a = abVar;
        bi.E(ab.class, abVar);
    }

    private ab() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13106a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f13106a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13107d;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f13107d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13106a);
                        f13107d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
