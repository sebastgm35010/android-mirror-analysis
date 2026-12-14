package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class al extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final al f16363a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16364k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16366c = 500;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16373j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16375m;

    static {
        al alVar = new al();
        f16363a = alVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(al.class, alVar);
    }

    private al() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16363a, "\u0001\b\u0000\u0002)L\b\u0000\u0000\u0000)ဇ\u001f+ဇ!,ဇ\"-ဇ*.ဇ-@ဇ$Kင9Lင:", new Object[]{"l", "b", "d", "e", "m", "g", com.umeng.analytics.pro.bc.aM, "f", com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new al();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f16363a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16364k;
        if (bcVar == null) {
            synchronized (al.class) {
                try {
                    bcVar = f16364k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16363a);
                        f16364k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
