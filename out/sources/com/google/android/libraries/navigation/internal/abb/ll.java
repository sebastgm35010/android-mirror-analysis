package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ll extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ll f9329a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9330g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9335f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9336h;

    static {
        ll llVar = new ll();
        f9329a = llVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ll.class, llVar);
    }

    private ll() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f9331b = "";
        this.f9332c = "";
        this.f9333d = 10;
        this.f9335f = 5120;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9329a, "\u0001\u0005\u0000\u0001\u00161\u0005\u0000\u0000\u0000\u0016ဇ\f\u001aဈ\b$ဈ\t&င\n1င\u0012", new Object[]{com.umeng.analytics.pro.bc.aM, "e", "b", com.umeng.analytics.pro.bc.aL, "d", "f"});
        }
        if (i8 == 3) {
            return new ll();
        }
        if (i8 == 4) {
            return new lk();
        }
        if (i8 == 5) {
            return f9329a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9330g;
        if (bcVar == null) {
            synchronized (ll.class) {
                try {
                    bcVar = f9330g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9329a);
                        f9330g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
