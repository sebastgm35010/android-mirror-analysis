package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ly extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ly f17556a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17557e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17560d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17561f;

    static {
        ly lyVar = new ly();
        f17556a = lyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ly.class, lyVar);
    }

    private ly() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17556a, "\u0001\u0003\u0000\u0001\u0007\u0011\u0003\u0000\u0000\u0000\u0007ဇ\u0006\u000fဇ\u000e\u0011ဇ\u0010", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ly();
        }
        if (i8 == 4) {
            return new lx();
        }
        if (i8 == 5) {
            return f17556a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17557e;
        if (bcVar == null) {
            synchronized (ly.class) {
                try {
                    bcVar = f17557e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17556a);
                        f17557e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
