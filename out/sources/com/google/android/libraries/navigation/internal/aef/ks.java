package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class ks extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ks f17463a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nz f17467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17468f = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17465b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        ks ksVar = new ks();
        f17463a = ksVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ks.class, ksVar);
    }

    private ks() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17468f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17463a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0001\u0001\u0004Л\u0005ဉ\u0001", new Object[]{"d", "b", ko.class, "e"});
        }
        if (i8 == 3) {
            return new ks();
        }
        if (i8 == 4) {
            return new kr();
        }
        if (i8 == 5) {
            return f17463a;
        }
        if (i8 != 6) {
            this.f17468f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17464c;
        if (bcVar == null) {
            synchronized (ks.class) {
                try {
                    bcVar = f17464c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17463a);
                        f17464c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
