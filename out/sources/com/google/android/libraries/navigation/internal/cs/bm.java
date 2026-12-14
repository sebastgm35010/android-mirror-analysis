package com.google.android.libraries.navigation.internal.cs;

import android.content.res.Resources;
import android.graphics.BitmapFactory;
import androidx.annotation.GuardedBy;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ace.cf;
import com.google.android.libraries.navigation.internal.ace.ch;
import com.google.android.libraries.navigation.internal.ace.cq;
import com.google.android.libraries.navigation.internal.ace.cr;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er f22002a = er.t(com.google.android.libraries.navigation.internal.ace.b.BOTTOM_RIGHT, com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT, com.google.android.libraries.navigation.internal.ace.b.TOP_RIGHT, com.google.android.libraries.navigation.internal.ace.b.TOP_LEFT);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.au f22003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nt.l f22004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bl f22005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bi f22006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bi f22007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bl f22008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bl f22009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bl f22010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bl f22011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22015n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22016o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22017p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22018q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.an f22019r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @GuardedBy("this")
    public final Map f22020s = new LinkedHashMap();

    public bm(com.google.android.libraries.navigation.internal.nu.au auVar, Resources resources) {
        this.f22003b = auVar;
        this.f22004c = new com.google.android.libraries.navigation.internal.nt.j(auVar);
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar = (em) ehVar.f15117b;
        emVar.f11907b |= 1;
        emVar.f11908c = ViewCompat.MEASURED_STATE_MASK;
        cf cfVar = (cf) ch.f11671a.q();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = cfVar.f15117b;
        ch chVar = (ch) biVar;
        chVar.f11673b |= 4;
        chVar.f11676e = 100;
        if (!biVar.G()) {
            cfVar.x();
        }
        ch chVar2 = (ch) cfVar.f15117b;
        chVar2.f11673b |= 1;
        chVar2.f11674c = 14;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar2 = (em) ehVar.f15117b;
        ch chVar3 = (ch) cfVar.v();
        chVar3.getClass();
        emVar2.f11912g = chVar3;
        emVar2.f11907b |= 16;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar3 = (em) ehVar.v();
        emVar3.getClass();
        dbVar2.f11769e = emVar3;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        this.f22005d = new bl(this, (fy) fvVar.v());
        this.f22008g = h(bj.SELECTED_SUBTEXT_DAY);
        this.f22009h = h(bj.SELECTED_SUBTEXT_NIGHT);
        this.f22010i = h(bj.ALTERNATE_DAY_SUBTEXT);
        this.f22011j = h(bj.ALTERNATE_NIGHT_SUBTEXT);
        this.f22007f = new bi(this, BitmapFactory.decodeResource(resources, 2130837620));
        this.f22006e = new bi(this, BitmapFactory.decodeResource(resources, 2130837621));
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f22016o = aVar;
        this.f22017p = aVar;
        this.f22018q = aVar;
        this.f22019r = aVar;
        this.f22012k = aVar;
        this.f22013l = aVar;
        this.f22014m = aVar;
        this.f22015n = aVar;
    }

    public static Object e(com.google.android.libraries.navigation.internal.nt.l lVar, boolean z6) {
        return lVar.d(z6 ? ev.LEGEND_STYLE_CAR_ROUTE_CALLOUT_SELECTED_SUBTITLE : ev.LEGEND_STYLE_CAR_ROUTE_CALLOUT_SUBTITLE);
    }

    public static Object f(com.google.android.libraries.navigation.internal.nt.l lVar, boolean z6, boolean z7) {
        ev evVar;
        if (z7) {
            evVar = z6 ? ev.LEGEND_STYLE_CAR_ROUTE_CALLOUT_SELECTED_PRIMARY_GROUP : ev.LEGEND_STYLE_CAR_ROUTE_CALLOUT_PRIMARY_GROUP;
        } else {
            evVar = z6 ? ev.LEGEND_STYLE_ROUTE_CALLOUT_SELECTED_PRIMARY_GROUP : ev.LEGEND_STYLE_ROUTE_CALLOUT_PRIMARY_GROUP;
        }
        return lVar.d(evVar);
    }

    public static Object g(com.google.android.libraries.navigation.internal.nt.l lVar, boolean z6, boolean z7) {
        ev evVar;
        if (z7) {
            evVar = z6 ? ev.LEGEND_STYLE_CAR_ROUTE_CALLOUT_SELECTED_TITLE : ev.LEGEND_STYLE_CAR_ROUTE_CALLOUT_TITLE;
        } else {
            evVar = z6 ? ev.LEGEND_STYLE_ROUTE_CALLOUT_SELECTED_TITLE : ev.LEGEND_STYLE_ROUTE_CALLOUT_TITLE;
        }
        return lVar.d(evVar);
    }

    private final bl h(bj bjVar) {
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        bj bjVar2 = bj.SELECTED_SUBTEXT_DAY;
        int i7 = bjVar.f21997e;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = ehVar.f15117b;
        em emVar = (em) biVar;
        emVar.f11907b |= 1;
        emVar.f11908c = i7;
        if (!biVar.G()) {
            ehVar.x();
        }
        em emVar2 = (em) ehVar.f15117b;
        emVar2.f11907b |= 2;
        emVar2.f11909d = 0;
        cf cfVar = (cf) ch.f11671a.q();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = cfVar.f15117b;
        ch chVar = (ch) biVar2;
        chVar.f11673b |= 1;
        chVar.f11674c = 14;
        if (!biVar2.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = cfVar.f15117b;
        ch chVar2 = (ch) biVar3;
        chVar2.f11673b |= 32;
        chVar2.f11678g = 22;
        if (!biVar3.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar4 = cfVar.f15117b;
        ch chVar3 = (ch) biVar4;
        chVar3.f11673b |= 4;
        chVar3.f11676e = 90;
        if (!biVar4.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar5 = cfVar.f15117b;
        ch chVar4 = (ch) biVar5;
        chVar4.f11673b |= 8;
        chVar4.f11677f = 0;
        if (!biVar5.G()) {
            cfVar.x();
        }
        ch chVar5 = (ch) cfVar.f15117b;
        chVar5.f11673b |= 2;
        chVar5.f11675d = 0;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em emVar3 = (em) ehVar.f15117b;
        ch chVar6 = (ch) cfVar.v();
        chVar6.getClass();
        emVar3.f11912g = chVar6;
        emVar3.f11907b |= 16;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar2 = (db) daVar.f15117b;
        em emVar4 = (em) ehVar.v();
        emVar4.getClass();
        dbVar2.f11769e = emVar4;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        return new bl(this, (fy) fvVar.v());
    }

    private final bl i(Resources resources, String str, boolean z6) {
        bl blVar;
        synchronized (this) {
            try {
                String str2 = str + "&car=" + (true != z6 ? "0" : "1");
                if (!this.f22020s.containsKey(str2)) {
                    cq cqVar = (cq) cr.f11706a.q();
                    if (!cqVar.f15117b.G()) {
                        cqVar.x();
                    }
                    cr crVar = (cr) cqVar.f15117b;
                    str.getClass();
                    crVar.f11708b |= 1;
                    crVar.f11709c = str;
                    int i7 = true != z6 ? 4 : 3;
                    if (!cqVar.f15117b.G()) {
                        cqVar.x();
                    }
                    cr crVar2 = (cr) cqVar.f15117b;
                    crVar2.f11708b |= 8;
                    crVar2.f11712f = i7;
                    if (z6) {
                        int iCeil = (int) Math.ceil(resources.getDisplayMetrics().density * 24.0f);
                        if (!cqVar.f15117b.G()) {
                            cqVar.x();
                        }
                        cr crVar3 = (cr) cqVar.f15117b;
                        crVar3.f11708b |= 16;
                        crVar3.f11713g = iCeil;
                        int iCeil2 = (int) Math.ceil(resources.getDisplayMetrics().density * 24.0f);
                        if (!cqVar.f15117b.G()) {
                            cqVar.x();
                        }
                        cr crVar4 = (cr) cqVar.f15117b;
                        crVar4.f11708b |= 32;
                        crVar4.f11714h = iCeil2;
                    }
                    fv fvVar = (fv) fy.f12099a.q();
                    da daVar = (da) db.f11764a.q();
                    if (!daVar.f15117b.G()) {
                        daVar.x();
                    }
                    db dbVar = (db) daVar.f15117b;
                    dbVar.f11766b = 1 | dbVar.f11766b;
                    dbVar.f11767c = 0;
                    eh ehVar = (eh) em.f11905a.q();
                    ehVar.c(cqVar);
                    if (!daVar.f15117b.G()) {
                        daVar.x();
                    }
                    db dbVar2 = (db) daVar.f15117b;
                    em emVar = (em) ehVar.v();
                    emVar.getClass();
                    dbVar2.f11769e = emVar;
                    dbVar2.f11766b = 4 | dbVar2.f11766b;
                    fvVar.c(daVar);
                    this.f22020s.put(str2, new bl(this, (fy) fvVar.v()));
                }
                blVar = (bl) this.f22020s.get(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return blVar;
    }

    public final bl a(boolean z6, boolean z7) {
        if (z7) {
            return z6 ? this.f22009h : this.f22008g;
        }
        return z6 ? this.f22011j : this.f22010i;
    }

    public final com.google.android.libraries.navigation.internal.nu.an b(Resources resources, String str, boolean z6) {
        return i(resources, str, z6).a();
    }

    public final com.google.android.libraries.navigation.internal.nx.d c(boolean z6, boolean z7) {
        return (com.google.android.libraries.navigation.internal.nx.d) f(com.google.android.libraries.navigation.internal.nt.l.f29464a, z6, z7);
    }

    public final com.google.android.libraries.navigation.internal.nx.d d(Resources resources, String str, boolean z6) {
        return i(resources, str, z6).b();
    }
}
