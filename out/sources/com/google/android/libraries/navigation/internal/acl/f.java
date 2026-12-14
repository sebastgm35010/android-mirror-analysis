package com.google.android.libraries.navigation.internal.acl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f13061a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f13062c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.r f13063b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13064d;

    static {
        f fVar = new f();
        f13061a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13061a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f13061a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13062c;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f13062c;
                    if (bcVar == null) {
                        bcVar = new bc(f13061a);
                        f13062c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
