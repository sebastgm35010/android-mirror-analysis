package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cx f41661a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41662h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41664c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f41665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.ed f41667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public fd f41668g;

    static {
        cx cxVar = new cx();
        f41661a = cxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cx.class, cxVar);
    }

    private cx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41661a, "\u0001?\u0001\u0001\u0001@?\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဉ\u0001\u0004ဉ\u0002\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0017<\u0000\u0018<\u0000\u0019<\u0000\u001a<\u0000\u001b<\u0000\u001c<\u0000\u001d<\u0000\u001e<\u0000\u001f<\u0000 <\u0000!<\u0000\"<\u0000#<\u0000$<\u0000%<\u0000&<\u0000'<\u0000(<\u0000)<\u0000*<\u0000+<\u0000,<\u0000-<\u0000.<\u0000/<\u00000<\u00001<\u00002<\u00003<\u00004<\u00005<\u00006<\u00007<\u00008<\u00009<\u0000:<\u0000;<\u0000<<\u0000=<\u0000><\u0000?<\u0000@<\u0000", new Object[]{"d", com.umeng.analytics.pro.bc.aL, "b", "e", "f", "g", cj.class, bx.class, cb.class, ez.class, f.class, fh.class, l.class, j.class, n.class, eh.class, bl.class, eb.class, ad.class, bd.class, bv.class, br.class, en.class, ex.class, ff.class, bp.class, dr.class, bj.class, r.class, fn.class, ah.class, af.class, fj.class, cd.class, cp.class, b.class, fr.class, fl.class, dx.class, dt.class, aj.class, at.class, cr.class, fv.class, ft.class, de.class, dv.class, dp.class, dp.class, ab.class, z.class, x.class, v.class, al.class, an.class, el.class, cu.class, ap.class, ej.class, ed.class, bn.class, t.class, cf.class, av.class, bt.class, ch.class});
        }
        if (i8 == 3) {
            return new cx();
        }
        if (i8 == 4) {
            return new cv();
        }
        if (i8 == 5) {
            return f41661a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41662h;
        if (bcVar == null) {
            synchronized (cx.class) {
                try {
                    bcVar = f41662h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41661a);
                        f41662h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
