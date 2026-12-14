package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f13031a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile dg f13032p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13034c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f13039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f13042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13046o;

    static {
        x xVar = new x();
        f13031a = xVar;
        bi.E(x.class, xVar);
    }

    private x() {
    }

    public static /* synthetic */ void c(x xVar) {
        xVar.f13033b |= 32;
        xVar.f13040i = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13031a, "\u0001\u0019\u0001\u0001\u0001&\u0019\u0000\u0000\u0000\u0001:\u0000\u0002<\u0000\u0004<\u0000\u0005<\u0000\u0006ဇ\u0000\u0007ဇ\u0001\tဇ\u0003\n:\u0000\u000bဉ\u0004\fဇ\u0005\u000eဇ\u0007\u000fဇ\b\u0010:\u0000\u0011:\u0000\u0012:\u0000\u0013:\u0000\u0014ဇ\t\u0015:\u0000\u0016:\u0000\u0017ဇ\n\u0018ဇ\u000b\u001cဇ\u0010#<\u0000%6\u0000&:\u0000", new Object[]{"d", bc.aL, "b", aj.class, m.class, af.class, "e", "f", "g", bc.aM, bc.aI, "j", "k", "l", "m", "n", "o", aw.class});
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new v();
        }
        if (i8 == 5) {
            return f13031a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13032p;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f13032p;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13031a);
                        f13032p = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
