package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class dj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dj f10196a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10197c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10198b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10199d;

    static {
        dj djVar = new dj();
        f10196a = djVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dj.class, djVar);
    }

    private dj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10196a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဇ\u0001", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new dj();
        }
        if (i8 == 4) {
            return new di();
        }
        if (i8 == 5) {
            return f10196a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10197c;
        if (bcVar == null) {
            synchronized (dj.class) {
                try {
                    bcVar = f10197c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10196a);
                        f10197c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
