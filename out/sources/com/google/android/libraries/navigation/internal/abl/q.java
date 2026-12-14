package com.google.android.libraries.navigation.internal.abl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f10742a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10743e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10746d;

    static {
        q qVar = new q();
        f10742a = qVar;
        bi.E(q.class, qVar);
    }

    private q() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10742a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new q();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f10742a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10743e;
        if (bcVar == null) {
            synchronized (q.class) {
                try {
                    bcVar = f10743e;
                    if (bcVar == null) {
                        bcVar = new bc(f10742a);
                        f10743e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
