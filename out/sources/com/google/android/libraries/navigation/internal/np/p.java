package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f29444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f29445g;

    static {
        o oVarR = r();
        oVarR.f(new com.google.android.libraries.geo.mapcore.api.model.r(0.0d, 0.0d));
        f29444f = oVarR.g();
        f29445g = ev.LEGEND_STYLE_UNDEFINED.BP;
    }

    public static o r() {
        a aVar = new a();
        aVar.b(0L);
        aVar.d(Integer.MIN_VALUE);
        aVar.f29397g = 2;
        ev evVar = ev.LEGEND_STYLE_UNDEFINED;
        aVar.f29392b = Integer.valueOf(evVar.BP);
        aVar.f29393c = Integer.valueOf(evVar.BP);
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        if (erVar == null) {
            throw new NullPointerException("Null indoorLevelReferences");
        }
        aVar.f29394d = erVar;
        aVar.c(0);
        aVar.f29395e = Integer.valueOf(evVar.BP);
        aVar.f29396f = (byte) (aVar.f29396f | 24);
        aVar.e(s.NORMAL);
        aVar.f29391a = true;
        aVar.f29396f = (byte) (aVar.f29396f | 4);
        return aVar;
    }

    public abstract int a();

    public abstract int b();

    public abstract long c();

    public abstract s d();

    public abstract com.google.android.libraries.geo.mapcore.api.model.r e();

    public abstract an f();

    public abstract an g();

    public abstract er h();

    public abstract Integer i();

    public abstract Integer j();

    public abstract Integer k();

    public abstract boolean l();

    public abstract int m();

    public abstract void n();

    public abstract void o();

    public abstract void p();

    public abstract void q();
}
