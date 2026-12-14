package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class hl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hl f17090a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17091o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.ks f17100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public hi f17103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17104n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private hv f17105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f17106q = com.google.android.libraries.navigation.internal.adh.cs.f15184a;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte f17107r = 2;

    static {
        hl hlVar = new hl();
        f17090a = hlVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hl.class, hlVar);
    }

    private hl() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f17093c = djVar;
        this.f17094d = djVar;
        this.f17095e = djVar;
        this.f17098h = djVar;
        this.f17099i = djVar;
        this.f17101k = djVar;
        this.f17102l = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f17104n = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17107r);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17090a, "\u0001\r\u0000\u0001\u0001(\r\u0001\u0006\u0005\u0001\u001b\u0002Л\u0003င\u0001\u0004᠌\u0003\u0005ဉ\u0004\b\u001b\u0011ᐉ\t\u0013Л\u0018ည\f\u001aЛ\"ᐉ\u0010%\u001b(2", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.aco.ly.class, "d", com.google.android.libraries.navigation.internal.aco.kg.class, "f", "g", com.google.android.libraries.navigation.internal.aco.as.f13388a, "p", com.umeng.analytics.pro.bc.aI, he.class, "j", "k", com.google.android.libraries.navigation.internal.aco.bb.class, "l", com.umeng.analytics.pro.bc.aM, com.google.android.libraries.navigation.internal.aco.ej.class, "m", "n", hk.class, "q", hg.f17082a});
        }
        if (i8 == 3) {
            return new hl();
        }
        if (i8 == 4) {
            return new hf();
        }
        if (i8 == 5) {
            return f17090a;
        }
        if (i8 != 6) {
            this.f17107r = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17091o;
        if (bcVar == null) {
            synchronized (hl.class) {
                try {
                    bcVar = f17091o;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17090a);
                        f17091o = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void e() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f17094d;
        if (bzVar.c()) {
            return;
        }
        this.f17094d = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
