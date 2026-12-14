package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class hc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hc f17064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zv.g f17070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.x f17071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.act.e f17072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ace.be f17073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acy.e f17074k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f17075l = 2;

    static {
        hc hcVar = new hc();
        f17064a = hcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hc.class, hcVar);
    }

    private hc() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17075l);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17064a, "\u0001\u0005\u0000\u0004\u0017°\u0005\u0000\u0000\u0003\u0017ᐉ,qဉG\u0086ᐉa\u008fဉ\u0011°ᐉn", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "g", "k"});
        }
        if (i8 == 3) {
            return new hc();
        }
        if (i8 == 4) {
            return new hb();
        }
        if (i8 == 5) {
            return f17064a;
        }
        if (i8 != 6) {
            this.f17075l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17065b;
        if (bcVar == null) {
            synchronized (hc.class) {
                try {
                    bcVar = f17065b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17064a);
                        f17065b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
