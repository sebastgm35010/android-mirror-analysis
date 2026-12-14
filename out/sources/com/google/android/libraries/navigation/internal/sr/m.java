package com.google.android.libraries.navigation.internal.sr;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import androidx.tracing.Trace;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.apps.gmm.personalplaces.resources.R;
import com.google.android.libraries.navigation.internal.aco.ar;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.gh;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bo;
import com.google.android.libraries.navigation.internal.bs.bw;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.hw.r;
import com.google.android.libraries.navigation.internal.hw.t;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import j$.util.DesugarTimeZone;
import java.util.Collection;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f36126a = com.google.android.libraries.navigation.internal.mu.a.g(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f36127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f36129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hw.m f36130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hw.m.a f36131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tw.g f36132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36133h;

    public m(Application application, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.tw.g gVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f36127b = application;
        this.f36128c = aVar;
        this.f36132g = gVar;
        this.f36129d = bVar;
        this.f36130e = new com.google.android.libraries.navigation.internal.hw.m(application.getResources());
        com.google.android.libraries.navigation.internal.hw.m.a aVar2 = new com.google.android.libraries.navigation.internal.hw.m.a();
        aVar2.c();
        this.f36131f = aVar2;
        this.f36133h = application.getResources().getColor(com.google.android.libraries.navigation.internal.ef.a.f23738a);
    }

    private final er d(com.google.android.libraries.navigation.internal.tw.g gVar, Collection collection, int i7, int i8) {
        com.google.android.libraries.navigation.internal.tw.a aVar = new com.google.android.libraries.navigation.internal.tw.a(this.f36127b, collection.size(), 1, Integer.MAX_VALUE, true, null, true, i8, 1.0f, 1.0f, 1.0f, 0, null, null);
        gVar.e(collection, i7, false, null, aVar);
        return aVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02db  */
    public final p a(com.google.android.libraries.navigation.internal.sn.h hVar) {
        Spannable spannableB;
        String string;
        String str;
        TimeZone timeZone;
        String str2;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationSummarizer.generateSummary");
        try {
            o oVarA = p.a();
            bn bnVar = hVar.c().f34055c;
            bd bdVar = hVar.c().f34054b;
            int iC = hVar.c().c();
            int i7 = hVar.c().f34061i;
            int i8 = 1;
            boolean z6 = iC != -1;
            boolean z7 = i7 != -1;
            if (z6) {
                long epochMilli = ((long) iC) + (this.f36129d.g().toEpochMilli() / 1000);
                Context context = this.f36127b;
                if (bdVar.f20977e.f21096a.f14347h.size() <= 0) {
                    timeZone = TimeZone.getDefault();
                } else {
                    ar arVar = ((gh) bdVar.f20977e.f21096a.f14347h.get(0)).f13944f;
                    if (arVar == null) {
                        arVar = ar.f13380a;
                    }
                    String str3 = arVar.f13383c;
                    timeZone = aq.c(str3) ? TimeZone.getDefault() : DesugarTimeZone.getTimeZone(str3);
                }
                if (bdVar.f20977e.f21096a.f14347h.size() > 0) {
                    ar arVar2 = ((gh) bdVar.f20977e.f21096a.f14347h.get(0)).f13944f;
                    if (arVar2 == null) {
                        arVar2 = ar.f13380a;
                    }
                    str2 = arVar2.f13384d;
                    if (aq.c(str2)) {
                        str2 = "";
                    }
                } else {
                    str2 = "";
                }
                String string2 = r.a(context, epochMilli, timeZone, str2).f26116a.toString();
                com.google.android.libraries.navigation.internal.hw.k kVarE = this.f36130e.e(com.google.android.libraries.navigation.internal.hx.a.f26122a);
                kVarE.a(string2);
                oVarA.j(kVarE.b());
                com.google.android.libraries.navigation.internal.hw.k kVarE2 = this.f36130e.e(com.google.android.libraries.navigation.internal.f.h.f24285e);
                kVarE2.a(string2);
                oVarA.i(kVarE2.b());
            }
            if (z7) {
                oVarA.d(((com.google.android.libraries.navigation.internal.hw.c) this.f36128c.a()).g(i7, bdVar.M, this.f36131f, null));
            }
            p pVarA = oVarA.a();
            if (z6 && z7) {
                Spanned spannedC = t.c(this.f36127b.getResources(), iC, 2);
                oVarA.h(spannedC);
                com.google.android.libraries.navigation.internal.hw.k kVarE3 = this.f36130e.e(com.google.android.libraries.navigation.internal.ef.h.R);
                kVarE3.a(spannedC, ((b) pVarA).f36072c);
                oVarA.f(kVarE3.b());
                if (bdVar.y() != null) {
                    com.google.android.libraries.navigation.internal.hw.k kVarE4 = this.f36130e.e(com.google.android.libraries.navigation.internal.ef.h.S);
                    kVarE4.a(spannedC, ((b) pVarA).f36072c, bdVar.y().T());
                    oVarA.g(kVarE4.b());
                }
            }
            if (hVar.f35872h) {
                String strT = bdVar.y() != null ? bdVar.y().T() : this.f36127b.getString(com.google.android.libraries.navigation.internal.ef.h.f23848c);
                oVarA.k(strT);
                oVarA.b(strT);
            } else if (com.google.android.libraries.navigation.internal.tw.b.b(hVar)) {
                String string3 = this.f36127b.getString(com.google.android.libraries.navigation.internal.tw.b.a(hVar));
                oVarA.k(string3);
                oVarA.b(string3);
            } else if (bnVar == null) {
                String string4 = this.f36127b.getString(com.google.android.libraries.navigation.internal.ef.h.f23857l);
                oVarA.k(string4);
                oVarA.b(string4);
            } else {
                bm.a aVar = bdVar.M;
                int i9 = hVar.c().f34058f;
                boolean zE = hVar.e();
                com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
                o oVarA2 = p.a();
                Context context2 = this.f36127b;
                com.google.android.libraries.navigation.internal.hw.c cVar = (com.google.android.libraries.navigation.internal.hw.c) this.f36128c.a();
                Spanned spanned = bnVar.f21048p;
                if (i9 <= 0) {
                    spannableB = com.google.android.libraries.navigation.internal.tw.a.o(context2, bnVar);
                } else {
                    CharSequence charSequenceB = com.google.android.libraries.navigation.internal.tw.a.b(cVar, i9, aVar);
                    com.google.android.libraries.navigation.internal.hw.k kVarE5 = new com.google.android.libraries.navigation.internal.hw.m(context2.getResources()).e(com.google.android.libraries.navigation.internal.ef.h.f23855j);
                    kVarE5.a(charSequenceB, spanned);
                    spannableB = kVarE5.b();
                    Object[] spans = spannableB.getSpans(0, spannableB.length(), bo.class);
                    int length = spans.length;
                    int i10 = 0;
                    while (i10 < length) {
                        bo boVar = (bo) spans[i10];
                        spannableB.setSpan(new StyleSpan(i8), spannableB.getSpanStart(boVar), spannableB.getSpanEnd(boVar), 33);
                        spannableB.removeSpan(boVar);
                        i10++;
                        spans = spans;
                        length = length;
                        i8 = 1;
                    }
                }
                oVarA2.k(spannableB);
                ((a) oVarA2).f36058a = com.google.android.libraries.navigation.internal.tw.a.o(this.f36127b, bnVar);
                oVarA2.e(com.google.android.libraries.navigation.internal.tw.a.b((com.google.android.libraries.navigation.internal.hw.c) this.f36128c.a(), i9, aVar));
                oVarA2.b(c(bnVar, false, zE));
                oVarA2.l(b(bnVar, true));
                p pVarA2 = oVarA2.a();
                oVarA.k(((b) pVarA2).f36071b);
                ((a) oVarA).f36058a = ((b) pVarA2).f36078i;
                oVarA.e(((b) pVarA2).f36079j);
                oVarA.b(((b) pVarA2).f36080k);
                oVarA.l(((b) pVarA2).f36081l);
            }
            cg cgVarY = bdVar.y();
            Resources resources = this.f36127b.getResources();
            int iOrdinal = cgVarY.s().ordinal();
            if (iOrdinal == 1) {
                string = resources.getString(R.string.HOME_LOCATION);
            } else if (iOrdinal != 2) {
                string = (iOrdinal == 5 && !aq.c(cgVarY.y())) ? cgVarY.y() : null;
            } else {
                string = resources.getString(R.string.WORK_LOCATION);
            }
            if (string == null) {
                com.google.android.libraries.navigation.internal.ht.b bVarD = cgVarY.d();
                com.google.android.libraries.navigation.internal.aco.b bVar = com.google.android.libraries.navigation.internal.aco.b.f13411a;
                com.google.android.libraries.navigation.internal.aco.b bVar2 = (com.google.android.libraries.navigation.internal.aco.b) com.google.android.libraries.navigation.internal.ht.b.e(bVarD, (dg) bVar.H(7), bVar);
                if (bVar2 != null) {
                    int i11 = bVar2.f13413b;
                    if ((i11 & 1) != 0) {
                        str = bVar2.f13415d;
                    } else if ((i11 & 4) != 0) {
                        str = bVar2.f13416e;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                string = str == null ? cgVarY.Y() : str;
            }
            oVarA.c(string);
            p pVarA3 = oVarA.a();
            if (dVarB != null) {
                Trace.endSection();
            }
            return pVarA3;
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final CharSequence b(bn bnVar, boolean z6) {
        return c(bnVar, z6, false);
    }

    public final CharSequence c(bn bnVar, boolean z6, boolean z7) {
        bo boVarC = bw.c(bnVar);
        if (z7 && boVarC != null) {
            com.google.android.libraries.navigation.internal.tw.a aVar = new com.google.android.libraries.navigation.internal.tw.a(this.f36127b, 1, 1, -1, true, null, false, this.f36133h, 1.0f, 1.0f, 1.0f, 0, null, null);
            this.f36132g.g(boVarC, aVar);
            return (CharSequence) aVar.a().get(0);
        }
        com.google.android.libraries.navigation.internal.tw.e eVarF = com.google.android.libraries.navigation.internal.tw.g.f(this.f36127b, bnVar, 2);
        if (eVarF.f36944a.isEmpty()) {
            return bnVar.f21048p;
        }
        CharSequence charSequence = (CharSequence) go.c(d(this.f36132g, eVarF.f36944a, eVarF.f36946c, this.f36133h), "");
        if (z6) {
            return charSequence;
        }
        CharSequence charSequence2 = (CharSequence) go.c(d(this.f36132g, eVarF.f36945b, eVarF.f36947d, this.f36133h), "");
        return !TextUtils.isEmpty(charSequence2) ? TextUtils.concat(charSequence, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, charSequence2) : charSequence;
    }
}
