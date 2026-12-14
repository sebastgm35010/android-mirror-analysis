package com.google.android.libraries.navigation.internal.cs;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ace.cf;
import com.google.android.libraries.navigation.internal.ace.ch;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.nu.au f21943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nt.l f21944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f21946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f21947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("this")
    private final List f21949g = new ArrayList();

    public ar(com.google.android.libraries.navigation.internal.nu.au auVar, Resources resources, boolean z6) {
        this.f21943a = auVar;
        com.google.android.libraries.navigation.internal.nt.j jVar = new com.google.android.libraries.navigation.internal.nt.j(auVar);
        this.f21944b = jVar;
        this.f21947e = resources;
        this.f21948f = z6;
        this.f21945c = jVar.c(i());
        this.f21946d = new com.google.android.libraries.navigation.internal.qm.c(i());
    }

    private static fy i() {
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
        chVar2.f11674c = 16;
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
        return (fy) fvVar.v();
    }

    public final aq a(com.google.android.libraries.navigation.internal.bs.bn bnVar, int i7) {
        Drawable drawableC;
        if (this.f21948f) {
            drawableC = com.google.android.libraries.navigation.internal.bo.d.b(com.google.android.libraries.navigation.internal.bo.d.f(bnVar), this.f21947e.getColor(i7));
        } else {
            drawableC = com.google.android.libraries.navigation.internal.bo.d.c(bnVar, this.f21947e.getColor(i7));
        }
        int iRound = Math.round(this.f21947e.getDisplayMetrics().density * 22.0f);
        aq aqVar = new aq(this, com.google.android.libraries.navigation.internal.hm.f.a(drawableC, iRound, iRound, Bitmap.Config.ARGB_8888));
        synchronized (this) {
            this.f21949g.add(aqVar);
        }
        return aqVar;
    }

    public abstract com.google.android.libraries.navigation.internal.nu.an b();

    public abstract com.google.android.libraries.navigation.internal.nu.an c(com.google.android.libraries.navigation.internal.bs.bn bnVar);

    public abstract com.google.android.libraries.navigation.internal.nu.an d();

    public abstract com.google.android.libraries.navigation.internal.nx.d e();

    public abstract com.google.android.libraries.navigation.internal.nx.d f(com.google.android.libraries.navigation.internal.bs.bn bnVar);

    public abstract com.google.android.libraries.navigation.internal.nx.d g();

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        er erVarO;
        this.f21943a.k(this.f21945c);
        synchronized (this) {
            erVarO = er.o(this.f21949g);
            this.f21949g.clear();
        }
        int size = erVarO.size();
        for (int i7 = 0; i7 < size; i7++) {
            aq aqVar = (aq) erVarO.get(i7);
            br brVar = (br) aqVar.f21940a.getAndSet(null);
            if (brVar != null) {
                aqVar.f21941b.f21943a.k((com.google.android.libraries.navigation.internal.nu.an) brVar.a());
            }
        }
    }
}
