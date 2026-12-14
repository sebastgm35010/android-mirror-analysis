package com.google.android.libraries.navigation.internal.bs;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.google.android.libraries.navigation.internal.aco.df;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.el;
import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public class bn {
    public static final /* synthetic */ int O = 0;
    private static final int P = com.google.android.libraries.navigation.internal.aco.bg.values().length;
    public final List A;
    public final List B;
    public final List C;
    public final com.google.android.libraries.navigation.internal.acn.h D;
    public final el E;
    public final String F;
    public final String G;
    public final String H;
    public final List I;
    public final boolean J;
    public final er K;
    public final String L;
    public bn M;
    public bn N;
    private final float Q;
    private final List R;
    private final List S;
    private final er T;
    private final boolean U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final id f21033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bp f21034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f21035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.zp.l f21036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hq f21037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hs f21038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f21042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f21043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f21045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f21046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f21047o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Spanned f21048p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f21049q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f21050r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CharSequence f21051s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f21052t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final bo f21053u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final bo f21054v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List f21055w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List f21056x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final List f21057y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final List f21058z;

    public bn(bm bmVar) {
        int i7;
        com.google.android.libraries.navigation.internal.zp.l lVar = bmVar.f21007a;
        com.google.android.libraries.navigation.internal.ya.ar.q(lVar);
        this.f21036d = lVar;
        hq hqVar = bmVar.f21008b;
        com.google.android.libraries.navigation.internal.ya.ar.q(hqVar);
        this.f21037e = hqVar;
        hs hsVar = bmVar.f21009c;
        com.google.android.libraries.navigation.internal.ya.ar.q(hsVar);
        this.f21038f = hsVar;
        this.f21039g = bmVar.f21010d;
        this.f21040h = bmVar.f21011e;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = bmVar.f21012f;
        com.google.android.libraries.navigation.internal.ya.ar.q(zVar);
        this.f21035c = zVar;
        this.f21041i = bmVar.f21013g;
        this.f21043k = bmVar.f21014h;
        String str = bmVar.f21015i;
        com.google.android.libraries.navigation.internal.ya.ar.q(str);
        this.f21042j = str;
        this.f21051s = bmVar.f21016j;
        this.f21052t = bmVar.f21017k;
        this.f21044l = bmVar.f21018l;
        this.f21045m = bmVar.f21019m;
        this.f21046n = bmVar.f21020n;
        this.f21047o = bmVar.f21021o;
        this.Q = bmVar.f21022p;
        List list = bmVar.f21023q;
        com.google.android.libraries.navigation.internal.ya.ar.q(list);
        this.R = list;
        List list2 = bmVar.f21024r;
        com.google.android.libraries.navigation.internal.ya.ar.q(list2);
        this.f21058z = list2;
        List list3 = bmVar.f21025s;
        com.google.android.libraries.navigation.internal.ya.ar.q(list3);
        this.A = list3;
        List list4 = bmVar.f21026t;
        com.google.android.libraries.navigation.internal.ya.ar.q(list4);
        this.B = list4;
        List list5 = bmVar.f21027u;
        com.google.android.libraries.navigation.internal.ya.ar.q(list5);
        this.C = list5;
        this.f21033a = bmVar.f21029w;
        this.f21034b = bmVar.f21030x;
        this.D = bmVar.f21031y;
        this.G = bmVar.A;
        this.H = bmVar.B;
        this.F = bmVar.f21032z;
        this.E = bmVar.f21028v;
        this.f21050r = bmVar.D;
        List list6 = bmVar.E;
        com.google.android.libraries.navigation.internal.ya.ar.q(list6);
        this.I = list6;
        er erVar = bmVar.F;
        com.google.android.libraries.navigation.internal.ya.ar.q(erVar);
        this.T = erVar;
        this.J = bmVar.G;
        this.K = bmVar.H;
        this.U = bmVar.I;
        this.L = bmVar.J;
        this.M = bmVar.K;
        Iterator it = list3.iterator();
        while (true) {
            boolean z6 = true;
            if (!it.hasNext()) {
                break;
            }
            bs bsVar = (bs) it.next();
            if (bsVar.f21080h != null) {
                z6 = false;
            }
            com.google.android.libraries.navigation.internal.ya.ar.l(z6, "Attempted to reassign Step for existing StepGuidance");
            bsVar.f21080h = this;
        }
        this.f21055w = new ArrayList();
        this.f21056x = new ArrayList();
        this.S = new ArrayList();
        this.f21057y = new ArrayList();
        List list7 = this.R;
        int i8 = P;
        bo[][] boVarArr = new bo[i8][];
        int[] iArr = new int[i8];
        int size = list7.size();
        for (int i9 = 0; i9 < size; i9++) {
            int i10 = ((bo) list7.get(i9)).b().f13448o;
            iArr[i10] = iArr[i10] + 1;
        }
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = iArr[i11];
            if (i12 > 0) {
                boVarArr[i11] = new bo[i12];
            }
        }
        for (bo boVar : ht.g(list7)) {
            int i13 = boVar.b().f13448o;
            bo[] boVarArr2 = boVarArr[i13];
            int i14 = iArr[i13] - 1;
            iArr[i13] = i14;
            boVarArr2[i14] = boVar;
        }
        for (int i15 = 0; i15 < i8; i15++) {
            com.google.android.libraries.navigation.internal.ya.ar.k(iArr[i15] == 0);
        }
        if (this.f21036d != com.google.android.libraries.navigation.internal.zp.l.UTURN) {
            g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TO_ROAD_NAME, this.f21055w);
        } else {
            g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_AT_ROAD_NAME, this.f21055w);
            g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TO_ROAD_NAME, this.f21056x);
        }
        g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TOWARD_NAME, this.f21056x);
        g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TOWARD_ROAD_NAME, this.f21056x);
        g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_FOLLOW_ROAD_NAME, this.S);
        g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_INTERSECTION, this.f21057y);
        if (this.f21036d == com.google.android.libraries.navigation.internal.zp.l.DESTINATION) {
            bo boVarF = f(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TITLE);
            if (boVarF != null) {
                this.f21055w.add(boVarF);
            }
            g(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_ADDRESS, this.f21056x);
        }
        this.f21053u = f(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_EXIT_NUMBER);
        this.f21054v = f(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_EXIT_NAME);
        f(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TRANSIT_SIGNPOST);
        f(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TRANSIT_ENTRANCE_NAME);
        f(boVarArr, com.google.android.libraries.navigation.internal.aco.bg.TYPE_TRANSIT_EXIT_NAME);
        String str2 = this.f21042j;
        List list8 = this.R;
        SpannableString spannableString = new SpannableString(str2);
        if (!Bidi.requiresBidi(str2.toCharArray(), 0, str2.length())) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list8);
            Collections.sort(arrayList, new Comparator() { // from class: com.google.android.libraries.navigation.internal.bs.bl
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int i16 = bn.O;
                    return ((bo) obj2).e().length() - ((bo) obj).e().length();
                }
            });
            int size2 = arrayList.size();
            for (int i16 = 0; i16 < size2; i16++) {
                bo boVar2 = (bo) arrayList.get(i16);
                String strE = boVar2.e();
                if (strE.length() != 0) {
                    int iIndexOf = -1;
                    do {
                        iIndexOf = str2.indexOf(strE, iIndexOf + 1);
                        if (iIndexOf < 0) {
                            break;
                        }
                    } while (spannableString.getSpans(iIndexOf, strE.length() + iIndexOf, Object.class).length != 0);
                    if (iIndexOf >= 0) {
                        spannableString.setSpan(boVar2, iIndexOf, strE.length() + iIndexOf, 33);
                    }
                }
            }
        }
        this.f21048p = spannableString;
        String string = bmVar.C;
        if (string == null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableString);
            for (Object obj : spannableStringBuilder.getSpans(0, spannableString.length(), bo.class)) {
                bo boVar3 = (bo) obj;
                int spanStart = spannableStringBuilder.getSpanStart(boVar3);
                int spanEnd = spannableStringBuilder.getSpanEnd(boVar3);
                com.google.android.libraries.navigation.internal.aco.bh bhVar = boVar3.f21059a;
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) ((bhVar.f13451b & 32) != 0 ? bhVar.f13454e : boVar3.e()));
            }
            string = spannableStringBuilder.toString();
        }
        this.f21049q = string;
    }

    private static bo f(bo[][] boVarArr, com.google.android.libraries.navigation.internal.aco.bg bgVar) {
        bo[] boVarArr2 = boVarArr[bgVar.f13448o];
        if (boVarArr2 == null || boVarArr2.length <= 0) {
            return null;
        }
        return boVarArr2[0];
    }

    private static void g(bo[][] boVarArr, com.google.android.libraries.navigation.internal.aco.bg bgVar, List list) {
        bo[] boVarArr2 = boVarArr[bgVar.f13448o];
        if (boVarArr2 != null) {
            for (bo boVar : boVarArr2) {
                com.google.android.libraries.navigation.internal.ya.ar.q(boVar);
                list.add(boVar);
            }
        }
    }

    public final bm a() {
        bm bmVar = new bm();
        bmVar.f21007a = this.f21036d;
        bmVar.f21008b = this.f21037e;
        bmVar.f21009c = this.f21038f;
        bmVar.f21010d = this.f21039g;
        bmVar.f21011e = this.f21040h;
        bmVar.f21012f = this.f21035c;
        bmVar.f21013g = this.f21041i;
        bmVar.f21014h = this.f21043k;
        bmVar.f21015i = this.f21042j;
        bmVar.f21016j = this.f21051s;
        bmVar.f21017k = this.f21052t;
        bmVar.f21018l = this.f21044l;
        bmVar.f21020n = this.f21046n;
        bmVar.f21021o = this.f21047o;
        bmVar.f21022p = this.Q;
        bmVar.f21023q = this.R;
        bmVar.f21024r = this.f21058z;
        bmVar.f21026t = this.B;
        bmVar.f21029w = this.f21033a;
        bmVar.f21030x = this.f21034b;
        bmVar.f21031y = this.D;
        bmVar.f21032z = this.F;
        bmVar.A = this.G;
        bmVar.B = this.H;
        bmVar.C = this.f21049q;
        bmVar.D = this.f21050r;
        bmVar.f21028v = this.E;
        bmVar.E = new ArrayList(this.I);
        bmVar.F = this.T;
        bmVar.G = this.J;
        bmVar.H = this.K;
        bmVar.I = this.U;
        bmVar.J = this.L;
        bmVar.K = this.M;
        em emVar = new em();
        for (bs bsVar : this.A) {
            br brVar = new br();
            brVar.f21064a = bsVar.f21073a;
            brVar.f21065b = bsVar.f21074b;
            brVar.f21066c = bsVar.f21075c;
            brVar.f21067d = bsVar.f21076d;
            brVar.f21068e = bsVar.f21077e;
            brVar.f21069f = bsVar.f21078f;
            brVar.f21070g = bsVar.f21079g;
            brVar.f21071h = bsVar.f21080h;
            Iterator it = bsVar.f21081i.iterator();
            while (it.hasNext()) {
                brVar.a((com.google.android.libraries.navigation.internal.ya.br) it.next());
            }
            brVar.f21071h = null;
            emVar.h(new bs(brVar));
        }
        bmVar.f21025s = emVar.g();
        return bmVar;
    }

    public final bo b() {
        Iterator it = (this.S.isEmpty() ? this.f21055w : this.S).iterator();
        if (it.hasNext()) {
            return (bo) it.next();
        }
        return null;
    }

    public final bs c() {
        for (bs bsVar : this.A) {
            if (bsVar.f21073a == df.ACT) {
                return bsVar;
            }
        }
        return null;
    }

    public final bs d() {
        for (bs bsVar : this.A) {
            if (bsVar.f21073a == df.PREPARE) {
                return bsVar;
            }
        }
        return null;
    }

    public final boolean e() {
        return this.f21053u != null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f21058z.iterator();
        while (it.hasNext()) {
            sb.append(((ej) it.next()).f13736h);
            sb.append(",");
        }
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.h();
        akVarB.g(EasyDriveProp.LOC, this.f21035c.E());
        akVarB.g("maneuverType", this.f21036d);
        akVarB.g("turnSide", this.f21037e);
        com.google.android.libraries.navigation.internal.ya.ak akVarB2 = akVarB.c("roundaboutTurnAngle", this.f21039g).c("stepNumber", this.f21041i).c("polylineVertexOffset", this.f21043k).c("distanceFromPrevStepMeters", this.f21044l).c("timeFromPrevStepSeconds", this.f21046n).b("incomingBearing", this.f21047o).b("outgoingBearing", this.Q);
        akVarB2.g("text", this.f21048p);
        akVarB2.g("secondaryText", this.f21051s);
        akVarB2.g("exitNumber", this.f21053u);
        akVarB2.g("exitName", this.f21054v);
        akVarB2.g("directCues", this.f21055w);
        akVarB2.g("indirectCues", this.f21056x.isEmpty() ? null : this.f21056x);
        akVarB2.g("followCues", this.S.isEmpty() ? null : this.S);
        akVarB2.g("intersectionCues", this.f21057y.isEmpty() ? null : this.f21057y);
        akVarB2.g("notices", this.f21058z.isEmpty() ? null : sb.toString());
        akVarB2.g("stepGuidances", this.A);
        akVarB2.g(HttpConstants.LEVEL, this.D);
        akVarB2.g("stepIconId", this.G);
        akVarB2.g("stepIconDescription", this.H);
        akVarB2.g("ved", this.F);
        akVarB2.g("laneGuidances", this.B.isEmpty() ? null : this.B);
        akVarB2.g("navigationPopups", this.C.isEmpty() ? null : this.C);
        String str = this.f21049q;
        akVarB2.g("spokenText", true != str.isEmpty() ? str : null);
        com.google.android.libraries.navigation.internal.ya.ak akVarE = akVarB2.e("namesValidForEntireStep", this.f21050r);
        akVarE.g("drivingSide", this.E);
        com.google.android.libraries.navigation.internal.ya.ak akVarE2 = akVarE.e("isSyntheticPolyline", this.J);
        akVarE2.g("stepId", this.L);
        akVarE2.g("speedLimitChanges", this.I);
        akVarE2.g("summary", this.f21033a);
        return akVarE2.toString();
    }
}
