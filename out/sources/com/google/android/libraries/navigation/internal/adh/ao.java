package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ao f15065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15066b;

    static {
        ao aoVar = new ao();
        f15065a = aoVar;
        bi.E(ao.class, aoVar);
    }

    private ao() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15065a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ao();
        }
        if (i8 == 4) {
            return new an();
        }
        if (i8 == 5) {
            return f15065a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15066b;
        if (bcVar == null) {
            synchronized (ao.class) {
                try {
                    bcVar = f15066b;
                    if (bcVar == null) {
                        bcVar = new bc(f15065a);
                        f15066b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
