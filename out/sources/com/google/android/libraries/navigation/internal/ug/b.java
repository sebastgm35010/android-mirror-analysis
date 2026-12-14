package com.google.android.libraries.navigation.internal.ug;

import android.content.Context;
import android.text.Spanned;
import com.google.android.libraries.navigation.internal.abd.ao;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adz.i;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.y;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.p003if.h;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.zp.l;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b implements com.google.android.libraries.navigation.internal.uh.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bn f37435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f37436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f37437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f37438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CharSequence f37439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ah f37440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ah f37441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f37442h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CharSequence f37444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CharSequence f37445k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ab f37447m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final h f37448n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f37443i = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f37446l = true;

    public b(Context context, bn bnVar, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, ah ahVar, ah ahVar2, List list, Runnable runnable, h hVar) {
        al alVarB;
        this.f37435a = bnVar;
        this.f37436b = str;
        this.f37437c = charSequence;
        this.f37438d = charSequence2;
        this.f37439e = charSequence3;
        this.f37440f = ahVar;
        this.f37441g = ahVar2;
        this.f37442h = list;
        this.f37448n = hVar;
        id idVar = bnVar.f21033a;
        if (idVar == null || (1 & idVar.f14137b) == 0) {
            alVarB = null;
        } else {
            alVarB = al.b(idVar.f14138c);
            if (alVarB == null) {
                alVarB = al.DRIVE;
            }
        }
        this.f37447m = o(alVarB == al.BICYCLE ? com.google.android.libraries.navigation.internal.adz.c.f15806b : i.f15895z, str);
        this.f37444j = charSequence;
        this.f37445k = charSequence3 != null ? context.getString(com.google.android.libraries.navigation.internal.ca.g.f21531t, charSequence3) : null;
    }

    public static b e(c cVar, com.google.android.libraries.navigation.internal.ch.c cVar2, Context context, bn bnVar, bd bdVar, com.google.android.libraries.navigation.internal.hw.c cVar3, bm.a aVar, com.google.android.libraries.navigation.internal.bq.d dVar, boolean z6, Runnable runnable, Integer num) {
        String strD = bnVar.H;
        if (strD == null) {
            int i7 = bnVar.f21044l;
            strD = i7 > 0 ? cVar3.d(i7, aVar, true, true) : null;
        }
        String str = strD;
        ah ahVarP = p(bnVar, dVar, false);
        ah ahVarP2 = p(bnVar, dVar, true);
        er<com.google.android.libraries.navigation.internal.cg.c> erVarD = com.google.android.libraries.navigation.internal.ch.b.d(cVar2, da.c(bnVar.f21058z).d(new aa() { // from class: com.google.android.libraries.navigation.internal.bc.g
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return h.b((ej) obj);
            }
        }).e(), new com.google.android.libraries.navigation.internal.cc.c());
        String str2 = bnVar.F;
        Spanned spanned = bnVar.f21048p;
        CharSequence charSequence = bnVar.f21051s;
        ((at) cVar.f37449a.a()).getClass();
        erVarD.getClass();
        ((com.google.android.libraries.navigation.internal.gk.d) cVar.f37450b.a()).getClass();
        h hVar = (h) cVar.f37451c.a();
        hVar.getClass();
        return new b(context, bnVar, str2, spanned, charSequence, str, ahVarP, ahVarP2, erVarD, null, hVar);
    }

    private static ab o(cf cfVar, String str) {
        y yVar = new y();
        yVar.f27003c = cfVar;
        yVar.d(str);
        return yVar.a();
    }

    private static ah p(bn bnVar, com.google.android.libraries.navigation.internal.bq.d dVar, boolean z6) {
        String str = bnVar.G;
        if (str != null) {
            ah ahVarB = dVar.b(str, com.google.android.libraries.navigation.internal.bq.a.TRANSIT_AUTO, z6, x.f26013c);
            return ahVarB == null ? ai.c() : ahVarB;
        }
        com.google.android.libraries.navigation.internal.bo.d.a aVarF = com.google.android.libraries.navigation.internal.bo.d.f(bnVar);
        return j.j(new com.google.android.libraries.navigation.internal.bo.a(new Object[]{aVarF}, aVarF), j.f(z6 ? com.google.android.libraries.navigation.internal.f.b.f24206h : com.google.android.libraries.navigation.internal.f.b.f24217s));
    }

    @Override // com.google.android.libraries.navigation.internal.am.a
    public cs.a a(com.google.android.libraries.navigation.internal.jp.e eVar) {
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.am.a
    public Boolean b() {
        return Boolean.FALSE;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.libraries.navigation.internal.ys.cf, java.lang.Object] */
    @Override // com.google.android.libraries.navigation.internal.uh.b
    public ab c(an<cf> anVar) {
        return anVar.g() ? o(anVar.c(), this.f37436b) : this.f37447m;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public ah d() {
        return new com.google.android.libraries.navigation.internal.aj.b(this.f37440f, this.f37441g);
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public Boolean f() {
        return Boolean.valueOf(this.f37435a.f21036d == l.DESTINATION);
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public CharSequence g() {
        return this.f37445k;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public CharSequence h() {
        return this.f37439e;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public CharSequence i() {
        return this.f37438d;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public CharSequence j() {
        return this.f37444j;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public CharSequence k() {
        return this.f37437c;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public List<com.google.android.libraries.navigation.internal.cg.c> l() {
        return this.f37442h;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public boolean m() {
        boolean z6 = ((ao) this.f37448n.b()).f9958b;
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.b
    public boolean n() {
        return true;
    }
}
