package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ls extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ls f17544a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17545f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17548d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17549e = 0.7f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17550g;

    static {
        ls lsVar = new ls();
        f17544a = lsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ls.class, lsVar);
    }

    private ls() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17544a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003င\u0002\u0004ခ\u0003", new Object[]{"g", "b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ls();
        }
        if (i8 == 4) {
            return new lr();
        }
        if (i8 == 5) {
            return f17544a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17545f;
        if (bcVar == null) {
            synchronized (ls.class) {
                try {
                    bcVar = f17545f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17544a);
                        f17545f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
