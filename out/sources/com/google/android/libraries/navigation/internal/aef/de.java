package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class de extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final de f16647a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16648g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16653f;

    static {
        de deVar = new de();
        f16647a = deVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(de.class, deVar);
    }

    private de() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16647a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004᠌\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, da.f16629a, "d", "e", "f", dc.f16636a});
        }
        if (i8 == 3) {
            return new de();
        }
        if (i8 == 4) {
            return new cz();
        }
        if (i8 == 5) {
            return f16647a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16648g;
        if (bcVar == null) {
            synchronized (de.class) {
                try {
                    bcVar = f16648g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16647a);
                        f16648g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
