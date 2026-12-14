package com.google.android.libraries.navigation.internal.ch;

import android.app.Application;
import android.text.BidiFormatter;
import android.text.format.DateUtils;
import com.google.android.libraries.navigation.internal.abd.dj;
import com.google.android.libraries.navigation.internal.acn.aj;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fl;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.fq;
import com.google.android.libraries.navigation.internal.aco.fr;
import com.google.android.libraries.navigation.internal.acr.am;
import com.google.android.libraries.navigation.internal.acr.f;
import com.google.android.libraries.navigation.internal.acr.q;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.bq.d;
import com.google.android.libraries.navigation.internal.bu.l;
import com.google.android.libraries.navigation.internal.ca.g;
import com.google.android.libraries.navigation.internal.cf.e;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.p003if.h;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lk;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.zp.r;
import java.util.Arrays;
import java.util.Formatter;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class b implements com.google.android.libraries.navigation.internal.cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ej.a f21567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ah f21568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fn f21569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f21570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f21571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f21572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f21573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f21574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f21575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f21576j;

    /* JADX WARN: Code duplicated, block: B:119:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:132:0x0206  */
    /* JADX WARN: Code duplicated, block: B:135:0x0216  */
    /* JADX WARN: Code duplicated, block: B:143:0x0229  */
    /* JADX WARN: Code duplicated, block: B:144:0x022e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0236  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    public b(Application application, d dVar, h hVar, com.google.android.libraries.navigation.internal.ce.b bVar, com.google.android.libraries.navigation.internal.bc.h hVar2) {
        int i7;
        int i8;
        r rVar;
        aj ajVar;
        aj ajVar2;
        String str;
        fn fnVarB;
        fl flVar;
        r rVar2;
        BidiFormatter.getInstance();
        ej ejVarC = hVar2.c();
        this.f21573g = false;
        ej.a aVarB = ej.a.b(ejVarC.f13734f);
        aVarB = aVarB == null ? ej.a.INFORMATION : aVarB;
        this.f21567a = aVarB;
        lk lkVar = l.f21253a;
        ej.a aVarB2 = ej.a.b(hVar2.c().f13734f);
        int iOrdinal = (aVarB2 == null ? ej.a.INFORMATION : aVarB2).ordinal();
        if (iOrdinal != 1) {
            i7 = iOrdinal != 2 ? com.google.android.libraries.navigation.internal.qa.c.f33198n : com.google.android.libraries.navigation.internal.qa.c.f33199o;
        } else {
            i7 = com.google.android.libraries.navigation.internal.qa.c.f33200p;
        }
        this.f21568b = e.a(ejVarC, dVar, j.g(i7));
        ej.a aVarB3 = ej.a.b(hVar2.c().f13734f);
        int iOrdinal2 = (aVarB3 == null ? ej.a.INFORMATION : aVarB3).ordinal();
        if (iOrdinal2 != 1) {
            i8 = iOrdinal2 != 2 ? com.google.android.libraries.navigation.internal.qa.c.f33195k : com.google.android.libraries.navigation.internal.qa.c.f33196l;
        } else {
            i8 = com.google.android.libraries.navigation.internal.qa.c.f33197m;
        }
        e.a(ejVarC, dVar, j.g(i8));
        int iOrdinal3 = aVarB.ordinal();
        if (iOrdinal3 == 1) {
            application.getString(g.H);
        } else if (iOrdinal3 != 2) {
            application.getString(g.f21520i);
        } else {
            application.getString(g.B);
        }
        fn fnVarB2 = fn.b(ejVarC.f13735g);
        this.f21569c = fnVarB2 == null ? fn.UNKNOWN : fnVarB2;
        boolean z6 = ((dj) hVar.b()).f10198b;
        String strE = l.e(ejVarC);
        if (strE.isEmpty() && ejVarC.f13736h.isEmpty()) {
            strE = ejVarC.f13737i;
        } else {
            String str2 = ejVarC.f13736h;
            if (!str2.isEmpty()) {
                strE = str2;
            }
        }
        this.f21570d = strE;
        String str3 = ejVarC.f13737i;
        str3 = true == com.google.android.libraries.navigation.internal.ya.c.c(str3, strE) ? "" : str3;
        int i9 = com.google.android.libraries.navigation.internal.ca.e.f21503a;
        this.f21571e = "";
        String str4 = ejVarC.f13738j;
        l.f(ejVarC);
        if (str3.isEmpty()) {
            str3 = str4;
        } else if (!str4.isEmpty()) {
            str3 = str3 + " · " + str4;
        }
        this.f21572f = str3;
        if (ejVarC.f13731c == 25) {
            fl flVar2 = (fl) ejVarC.f13732d;
            bz bzVar = flVar2.f13850c;
            if (!bzVar.isEmpty()) {
                new com.google.android.libraries.navigation.internal.ci.a(er.o(bzVar), com.google.android.libraries.navigation.internal.bq.a.TRANSIT_AUTO);
            }
            this.f21574h = flVar2.f13851d;
            if ((flVar2.f13849b & 8) != 0 && flVar2.f13853f == null) {
                r rVar3 = r.f42611a;
            }
        } else {
            this.f21574h = null;
        }
        if ((ejVarC.f13730b & 524288) != 0) {
            fr frVar = ejVarC.f13753y;
            int iA = fq.a((frVar == null ? fr.f13888a : frVar).f13891c);
            if ((iA == 0 ? fq.f13884a : iA) == fq.f13886c) {
                fr frVar2 = ejVarC.f13753y;
                frVar2 = frVar2 == null ? fr.f13888a : frVar2;
                String str5 = frVar2.f13894f;
                q qVar = frVar2.f13892d;
                qVar = qVar == null ? q.f14674a : qVar;
                int i10 = qVar.f14676b;
                if ((i10 & 1) != 0) {
                    f fVar = qVar.f14677c;
                    String str6 = (fVar == null ? f.f14605a : fVar).f14609d;
                } else if ((i10 & 4) != 0) {
                    am amVar = qVar.f14678d;
                    aj ajVar3 = (amVar == null ? am.f14590a : amVar).f14592b;
                    String str7 = (ajVar3 == null ? aj.f13168a : ajVar3).f13172d;
                    aj ajVar4 = (amVar == null ? am.f14590a : amVar).f14592b;
                    String str8 = (ajVar4 == null ? aj.f13168a : ajVar4).f13171c;
                }
            }
        }
        int i11 = ejVarC.f13730b;
        if ((i11 & 512) == 0) {
            if ((i11 & 1024) != 0) {
                rVar = ejVarC.f13741m;
                if (rVar == null) {
                    rVar = r.f42611a;
                }
            }
            ajVar = ejVarC.f13739k;
            if (ajVar == null) {
                ajVar2 = aj.f13168a;
            } else {
                ajVar2 = ajVar;
            }
            str = ajVar2.f13173e;
            String str9 = (ajVar == null ? aj.f13168a : ajVar).f13172d;
            if (!str.isEmpty() || str9.isEmpty()) {
                this.f21575i = null;
                this.f21576j = null;
            } else {
                this.f21575i = str;
                this.f21576j = str9;
                aj ajVar5 = ejVarC.f13739k;
                String str10 = (ajVar5 == null ? aj.f13168a : ajVar5).f13171c;
            }
            fnVarB = fn.b(hVar2.c().f13735g);
            if ((fnVarB == null ? fn.UNKNOWN : fnVarB) == fn.CRISIS && this.f21575i == null) {
                application.getString(g.f21519h);
            }
            if (ejVarC.f13731c == 25) {
                flVar = (fl) ejVarC.f13732d;
            } else {
                flVar = fl.f13847a;
            }
            if ((flVar.f13849b & 16) != 0) {
                ((at) bVar.f21553a.a()).getClass();
                an anVar = (an) bVar.f21554b.a();
                anVar.getClass();
                new com.google.android.libraries.navigation.internal.ce.a(anVar, ejVarC);
            }
        }
        rVar = ejVarC.f13740l;
        if (rVar == null) {
            rVar = r.f42611a;
        }
        if ((i11 & 1024) != 0) {
            rVar2 = ejVarC.f13741m;
            if (rVar2 == null) {
                rVar2 = r.f42611a;
            }
        } else {
            rVar2 = ejVarC.f13740l;
            if (rVar2 == null) {
                rVar2 = r.f42611a;
            }
        }
        int i12 = g.C;
        Formatter formatter = new Formatter(new StringBuilder(50));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        application.getString(i12, DateUtils.formatDateRange(application, formatter, timeUnit.toMillis(rVar.f42614c), timeUnit.toMillis(rVar2.f42614c), 524288, rVar.f42615d));
        ajVar = ejVarC.f13739k;
        if (ajVar == null) {
            ajVar2 = aj.f13168a;
        } else {
            ajVar2 = ajVar;
        }
        str = ajVar2.f13173e;
        String str11 = (ajVar == null ? aj.f13168a : ajVar).f13172d;
        if (str.isEmpty()) {
            this.f21575i = null;
            this.f21576j = null;
        } else {
            this.f21575i = null;
            this.f21576j = null;
        }
        fnVarB = fn.b(hVar2.c().f13735g);
        if ((fnVarB == null ? fn.UNKNOWN : fnVarB) == fn.CRISIS) {
            application.getString(g.f21519h);
        }
        if (ejVarC.f13731c == 25) {
            flVar = (fl) ejVarC.f13732d;
        } else {
            flVar = fl.f13847a;
        }
        if ((flVar.f13849b & 16) != 0) {
            ((at) bVar.f21553a.a()).getClass();
            an anVar2 = (an) bVar.f21554b.a();
            anVar2.getClass();
            new com.google.android.libraries.navigation.internal.ce.a(anVar2, ejVarC);
        }
    }

    public static er<com.google.android.libraries.navigation.internal.cg.c> d(c cVar, List<com.google.android.libraries.navigation.internal.bc.h> list, cs.b<com.google.android.libraries.navigation.internal.cg.c> bVar) {
        return e(cVar, list, bVar, null);
    }

    public static er<com.google.android.libraries.navigation.internal.cg.c> e(c cVar, List<com.google.android.libraries.navigation.internal.bc.h> list, cs.b<com.google.android.libraries.navigation.internal.cg.c> bVar, ab abVar) {
        if (list == null || list.isEmpty()) {
            int i7 = er.f39868d;
            return lr.f40142a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (com.google.android.libraries.navigation.internal.bc.h hVar : list) {
            Application application = (Application) cVar.f21577a.a();
            application.getClass();
            d dVar = (d) cVar.f21578b.a();
            dVar.getClass();
            ((com.google.android.libraries.navigation.internal.hw.e) cVar.f21579c.a()).getClass();
            ((h) cVar.f21580d.a()).getClass();
            h hVar2 = (h) cVar.f21581e.a();
            hVar2.getClass();
            com.google.android.libraries.navigation.internal.ce.b bVar2 = (com.google.android.libraries.navigation.internal.ce.b) cVar.f21582f.a();
            bVar2.getClass();
            hVar.getClass();
            linkedHashSet.add(new b(application, dVar, hVar2, bVar2, hVar));
        }
        return er.o(linkedHashSet);
    }

    @Override // com.google.android.libraries.navigation.internal.cg.c
    public ah a() {
        return this.f21568b;
    }

    @Override // com.google.android.libraries.navigation.internal.cg.c
    public String b() {
        return this.f21572f;
    }

    @Override // com.google.android.libraries.navigation.internal.cg.c
    public String c() {
        return this.f21570d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f21567a, bVar.f21567a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f21569c, bVar.f21569c) && com.google.android.libraries.navigation.internal.ya.am.a(this.f21570d, bVar.f21570d) && com.google.android.libraries.navigation.internal.ya.am.a(this.f21571e, bVar.f21571e) && com.google.android.libraries.navigation.internal.ya.am.a(this.f21572f, bVar.f21572f) && com.google.android.libraries.navigation.internal.ya.am.a(this.f21574h, bVar.f21574h) && com.google.android.libraries.navigation.internal.ya.am.a(this.f21576j, bVar.f21576j);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21567a, this.f21569c, this.f21570d, Boolean.FALSE, this.f21571e, this.f21572f, this.f21574h, this.f21576j});
    }
}
