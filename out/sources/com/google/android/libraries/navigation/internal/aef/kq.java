package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class kq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kq f17457a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17458c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bt f17459b = com.google.android.libraries.navigation.internal.adh.cm.f15173a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private nx f17462f;

    static {
        kq kqVar = new kq();
        f17457a = kqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kq.class, kqVar);
    }

    private kq() {
    }

    public static /* synthetic */ void e(kq kqVar) {
        kqVar.f17460d |= 1;
        kqVar.f17461e = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17457a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0017\u0002ဇ\u0000\u0003ဉ\u0001", new Object[]{"d", "b", "e", "f"});
        }
        if (i8 == 3) {
            return new kq();
        }
        if (i8 == 4) {
            return new kp();
        }
        if (i8 == 5) {
            return f17457a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17458c;
        if (bcVar == null) {
            synchronized (kq.class) {
                try {
                    bcVar = f17458c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17457a);
                        f17458c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
