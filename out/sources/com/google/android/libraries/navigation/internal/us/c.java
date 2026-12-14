package com.google.android.libraries.navigation.internal.us;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adz.i;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.jp.h;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.rc.k;
import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.sn.v;
import com.google.android.libraries.navigation.internal.sn.x;
import com.google.android.libraries.navigation.internal.to.q;
import com.google.android.libraries.navigation.internal.to.r;
import com.google.android.libraries.navigation.internal.to.t;
import com.google.android.libraries.navigation.internal.tx.j;
import com.google.android.libraries.navigation.internal.tx.o;
import com.google.android.libraries.navigation.internal.tz.ah;
import com.google.android.libraries.navigation.internal.tz.ai;
import com.google.android.libraries.navigation.internal.ug.g;
import com.google.android.libraries.navigation.internal.ui.m;
import com.google.android.libraries.navigation.internal.up.f;
import com.google.android.libraries.navigation.internal.up.l;
import com.google.android.libraries.navigation.internal.up.u;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class c extends q implements com.google.android.libraries.navigation.internal.ur.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ir.e f37756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f37757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.tq.d f37758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ug.d f37759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected CharSequence f37761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected CharSequence f37762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f37763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected CharSequence f37764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f37765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final h f37766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hw.c f37767l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o f37768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Executor f37769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ua.d f37770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f37771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f37772r;

    public c(r rVar, t tVar, Context context, h hVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hw.c cVar, com.google.android.libraries.navigation.internal.mb.b bVar, m mVar, com.google.android.libraries.navigation.internal.tq.d dVar, o oVar, Executor executor, k kVar, com.google.android.libraries.navigation.internal.ug.d dVar2) {
        super(rVar, tVar);
        this.f37760e = -1;
        this.f37772r = new ArrayList();
        this.f37757b = context;
        this.f37766k = hVar;
        this.f37767l = cVar;
        Pattern pattern = com.google.android.libraries.navigation.internal.hw.m.f26101a;
        context.getResources();
        this.f37756a = eVar;
        this.f37758c = dVar;
        dVar.k(new Runnable() { // from class: com.google.android.libraries.navigation.internal.us.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f37754a.n();
            }
        });
        this.f37768n = oVar;
        this.f37769o = executor;
        this.f37759d = dVar2;
    }

    private static CharSequence r(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null || !charSequence.toString().contentEquals(charSequence2)) {
            return charSequence2;
        }
        if ((charSequence instanceof Spanned) && (charSequence2 instanceof Spanned)) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), CharacterStyle.class);
            CharacterStyle[] characterStyleArr2 = (CharacterStyle[]) ((Spanned) charSequence2).getSpans(0, charSequence2.length(), CharacterStyle.class);
            if (characterStyleArr.length != characterStyleArr2.length) {
                return charSequence2;
            }
            for (int i7 = 0; i7 < characterStyleArr.length; i7++) {
                if ((characterStyleArr[i7].getUnderlying() instanceof ForegroundColorSpan) && (characterStyleArr2[i7].getUnderlying() instanceof ForegroundColorSpan) && ((ForegroundColorSpan) characterStyleArr[i7].getUnderlying()).getForegroundColor() != ((ForegroundColorSpan) characterStyleArr2[i7].getUnderlying()).getForegroundColor()) {
                    return charSequence2;
                }
            }
        }
        return charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.ur.a
    public com.google.android.libraries.navigation.internal.ua.d a() {
        return this.f37770p;
    }

    @Override // com.google.android.libraries.navigation.internal.to.s
    public void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SharedGuidedNavViewModelImpl.onNavigationUiStateChanged");
        try {
            com.google.android.libraries.navigation.internal.sn.h hVar = aVar.f36738h;
            if (hVar == null) {
                this.f37758c.h();
            } else {
                hVar.d();
                this.f37758c.l(aVar);
                this.f37759d.e(hVar, aVar.f36739i, this.f37758c.g(), this);
                g gVarC = this.f37759d.c();
                CharSequence charSequenceR = r(this.f37761f, gVarC.b());
                CharSequence charSequenceR2 = r(this.f37762g, gVarC.a());
                com.google.android.libraries.navigation.internal.rg.b bVarC = hVar.c();
                int iC = bVarC.c();
                this.f37760e = iC;
                int i7 = bVarC.f34061i;
                com.google.android.libraries.navigation.internal.ua.d bVar = null;
                if (iC == -1 || i7 == -1 || charSequenceR == null || charSequenceR2 == null) {
                    this.f37763h = null;
                    this.f37771q = null;
                    this.f37764i = null;
                } else {
                    String strD = this.f37767l.d(i7, bVarC.f34054b.M, true, true);
                    this.f37763h = strD;
                    this.f37771q = strD + "  •  " + charSequenceR2.toString();
                    String string = charSequenceR2.toString();
                    if (!string.substring(string.lastIndexOf(" ") + 1).isEmpty()) {
                        this.f37766k.c().b(ab.c(i.f15872c));
                    }
                    String str = this.f37771q;
                    if (str != null) {
                        this.f37764i = r(this.f37764i, TextUtils.concat(charSequenceR, "  •  ", str));
                    }
                    this.f37761f = charSequenceR;
                    this.f37762g = charSequenceR2;
                }
                CharSequence charSequenceD = this.f37759d.d();
                com.google.android.libraries.navigation.internal.hw.b bVar2 = new com.google.android.libraries.navigation.internal.hw.b(this.f37757b);
                bVar2.a(charSequenceD);
                bVar2.a(this.f37757b.getString(com.google.android.libraries.navigation.internal.f.h.f24281a));
                com.google.android.libraries.navigation.internal.hw.b bVar3 = new com.google.android.libraries.navigation.internal.hw.b(this.f37757b);
                bVar3.a(charSequenceD);
                bVar3.a(this.f37757b.getString(com.google.android.libraries.navigation.internal.f.h.f24282b));
                this.f37765j = bVar3.toString();
                s sVar = aVar.f23975b;
                com.google.android.libraries.navigation.internal.ua.d dVar = this.f37770p;
                if ((dVar == null ? null : dVar.l()) != sVar) {
                    if (sVar == null) {
                        this.f37770p = null;
                    } else {
                        o oVar = this.f37768n;
                        Context context = this.f37757b;
                        com.google.android.libraries.navigation.internal.ua.d dVarA = ((com.google.android.libraries.navigation.internal.tx.c) oVar).f36972b.a(context, sVar, new com.google.android.libraries.navigation.internal.ua.d.a() { // from class: com.google.android.libraries.navigation.internal.us.b
                            @Override // com.google.android.libraries.navigation.internal.ua.d.a
                            public final int a() {
                                return this.f37755a.f37760e;
                            }
                        }, false);
                        if (dVarA != null) {
                            bVar = dVarA;
                        } else {
                            j jVar = ((com.google.android.libraries.navigation.internal.tx.c) oVar).f36971a;
                            if (sVar instanceof x) {
                                x xVar = (x) sVar;
                                if (xVar.f35925d) {
                                    bVar = ((u) jVar.f36989d).a(context, xVar);
                                } else {
                                    ai aiVar = jVar.f36988c;
                                    context.getClass();
                                    com.google.android.libraries.navigation.internal.ir.e eVar = (com.google.android.libraries.navigation.internal.ir.e) aiVar.f37057a.a();
                                    eVar.getClass();
                                    com.google.android.libraries.navigation.internal.rp.d dVar2 = (com.google.android.libraries.navigation.internal.rp.d) aiVar.f37058b.a();
                                    dVar2.getClass();
                                    com.google.android.libraries.navigation.internal.rr.h hVar2 = (com.google.android.libraries.navigation.internal.rr.h) aiVar.f37059c.a();
                                    hVar2.getClass();
                                    com.google.android.libraries.navigation.internal.mb.b bVar4 = (com.google.android.libraries.navigation.internal.mb.b) aiVar.f37060d.a();
                                    bVar4.getClass();
                                    n nVar = (n) aiVar.f37061e.a();
                                    nVar.getClass();
                                    h hVar3 = (h) aiVar.f37062f.a();
                                    hVar3.getClass();
                                    bl blVar = (bl) aiVar.f37063g.a();
                                    blVar.getClass();
                                    Executor executor = (Executor) aiVar.f37064h.a();
                                    executor.getClass();
                                    com.google.android.libraries.navigation.internal.tx.m mVar = (com.google.android.libraries.navigation.internal.tx.m) aiVar.f37065i.a();
                                    mVar.getClass();
                                    com.google.android.libraries.navigation.internal.qh.h hVar4 = (com.google.android.libraries.navigation.internal.qh.h) aiVar.f37066j.a();
                                    hVar4.getClass();
                                    com.google.android.libraries.navigation.internal.hw.c cVar = (com.google.android.libraries.navigation.internal.hw.c) aiVar.f37067k.a();
                                    cVar.getClass();
                                    at atVar = (at) aiVar.f37068l.a();
                                    atVar.getClass();
                                    com.google.android.libraries.navigation.internal.gk.d dVar3 = (com.google.android.libraries.navigation.internal.gk.d) aiVar.f37069m.a();
                                    dVar3.getClass();
                                    com.google.android.libraries.navigation.internal.cq.a aVar3 = (com.google.android.libraries.navigation.internal.cq.a) aiVar.f37070n.a();
                                    aVar3.getClass();
                                    com.google.android.libraries.navigation.internal.rc.n nVar2 = (com.google.android.libraries.navigation.internal.rc.n) aiVar.f37071o.a();
                                    nVar2.getClass();
                                    com.google.android.libraries.navigation.internal.eg.h hVar5 = (com.google.android.libraries.navigation.internal.eg.h) aiVar.f37072p.a();
                                    hVar5.getClass();
                                    bVar = new ah(context, eVar, dVar2, hVar2, bVar4, nVar, hVar3, blVar, executor, mVar, hVar4, cVar, atVar, dVar3, xVar, aVar3, nVar2, hVar5);
                                }
                            } else if (sVar instanceof v) {
                                v vVar = (v) sVar;
                                com.google.android.libraries.navigation.internal.uk.g gVar = jVar.f36987b;
                                context.getClass();
                                com.google.android.libraries.navigation.internal.eh.b.a aVar4 = (com.google.android.libraries.navigation.internal.eh.b.a) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37696a.a();
                                aVar4.getClass();
                                com.google.android.libraries.navigation.internal.aei.a aVar5 = (com.google.android.libraries.navigation.internal.aei.a) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37697b.a();
                                aVar5.getClass();
                                com.google.android.libraries.navigation.internal.ir.e eVar2 = (com.google.android.libraries.navigation.internal.ir.e) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37698c.a();
                                eVar2.getClass();
                                com.google.android.libraries.navigation.internal.hi.d dVar4 = (com.google.android.libraries.navigation.internal.hi.d) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37699d.a();
                                dVar4.getClass();
                                com.google.android.libraries.navigation.internal.rp.d dVar5 = (com.google.android.libraries.navigation.internal.rp.d) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37700e.a();
                                dVar5.getClass();
                                com.google.android.libraries.navigation.internal.rr.h hVar6 = (com.google.android.libraries.navigation.internal.rr.h) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37701f.a();
                                hVar6.getClass();
                                com.google.android.libraries.navigation.internal.mb.b bVar5 = (com.google.android.libraries.navigation.internal.mb.b) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37702g.a();
                                bVar5.getClass();
                                n nVar3 = (n) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37703h.a();
                                nVar3.getClass();
                                h hVar7 = (h) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37704i.a();
                                hVar7.getClass();
                                bl blVar2 = (bl) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37705j.a();
                                blVar2.getClass();
                                Executor executor2 = (Executor) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37706k.a();
                                executor2.getClass();
                                com.google.android.libraries.navigation.internal.tx.m mVar2 = (com.google.android.libraries.navigation.internal.tx.m) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37707l.a();
                                mVar2.getClass();
                                f.a aVar6 = (f.a) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37708m.a();
                                aVar6.getClass();
                                com.google.android.libraries.navigation.internal.gk.d dVar6 = (com.google.android.libraries.navigation.internal.gk.d) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37709n.a();
                                dVar6.getClass();
                                com.google.android.libraries.navigation.internal.rt.a aVar7 = (com.google.android.libraries.navigation.internal.rt.a) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37710o.a();
                                aVar7.getClass();
                                com.google.android.libraries.navigation.internal.cq.a aVar8 = (com.google.android.libraries.navigation.internal.cq.a) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37711p.a();
                                aVar8.getClass();
                                com.google.android.libraries.navigation.internal.eg.k kVar = (com.google.android.libraries.navigation.internal.eg.k) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37712q.a();
                                kVar.getClass();
                                com.google.android.libraries.navigation.internal.eg.h hVar8 = (com.google.android.libraries.navigation.internal.eg.h) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37713r.a();
                                hVar8.getClass();
                                at atVar2 = (at) ((com.google.android.libraries.navigation.internal.up.m) gVar).f37714s.a();
                                atVar2.getClass();
                                bVar = new l(context, vVar, aVar4, aVar5, eVar2, dVar4, dVar5, hVar6, bVar5, nVar3, hVar7, blVar2, executor2, mVar2, aVar6, dVar6, aVar7, aVar8, kVar, hVar8, atVar2);
                            } else if (sVar instanceof com.google.android.libraries.navigation.internal.sn.j) {
                                com.google.android.libraries.navigation.internal.up.c cVar2 = jVar.f36986a;
                                context.getClass();
                                com.google.android.libraries.navigation.internal.bq.d dVar7 = (com.google.android.libraries.navigation.internal.bq.d) cVar2.f37653a.a();
                                dVar7.getClass();
                                com.google.android.libraries.navigation.internal.ir.e eVar3 = (com.google.android.libraries.navigation.internal.ir.e) cVar2.f37654b.a();
                                eVar3.getClass();
                                com.google.android.libraries.navigation.internal.gk.d dVar8 = (com.google.android.libraries.navigation.internal.gk.d) cVar2.f37655c.a();
                                dVar8.getClass();
                                com.google.android.libraries.navigation.internal.rp.d dVar9 = (com.google.android.libraries.navigation.internal.rp.d) cVar2.f37656d.a();
                                dVar9.getClass();
                                com.google.android.libraries.navigation.internal.rr.h hVar9 = (com.google.android.libraries.navigation.internal.rr.h) cVar2.f37657e.a();
                                hVar9.getClass();
                                com.google.android.libraries.navigation.internal.mb.b bVar6 = (com.google.android.libraries.navigation.internal.mb.b) cVar2.f37658f.a();
                                bVar6.getClass();
                                n nVar4 = (n) cVar2.f37659g.a();
                                nVar4.getClass();
                                h hVar10 = (h) cVar2.f37660h.a();
                                hVar10.getClass();
                                bl blVar3 = (bl) cVar2.f37661i.a();
                                blVar3.getClass();
                                Executor executor3 = (Executor) cVar2.f37662j.a();
                                executor3.getClass();
                                com.google.android.libraries.navigation.internal.tx.m mVar3 = (com.google.android.libraries.navigation.internal.tx.m) cVar2.f37663k.a();
                                mVar3.getClass();
                                at atVar3 = (at) cVar2.f37664l.a();
                                atVar3.getClass();
                                com.google.android.libraries.navigation.internal.cq.a aVar9 = (com.google.android.libraries.navigation.internal.cq.a) cVar2.f37665m.a();
                                aVar9.getClass();
                                bVar = new com.google.android.libraries.navigation.internal.up.b(context, dVar7, eVar3, dVar8, dVar9, hVar9, bVar6, nVar4, hVar10, blVar3, executor3, mVar3, atVar3, aVar9, (com.google.android.libraries.navigation.internal.sn.j) sVar);
                            }
                        }
                        this.f37770p = bVar;
                    }
                    ay().b();
                }
                n();
            }
            if (dVarB != null) {
                Trace.endSection();
            }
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

    @Override // com.google.android.libraries.navigation.internal.to.q, com.google.android.libraries.navigation.internal.to.c
    public void ax(Configuration configuration) {
        n();
    }

    @Override // com.google.android.libraries.navigation.internal.to.q, com.google.android.libraries.navigation.internal.to.c
    public void d(Bundle bundle) {
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.fy.a.class, new d(com.google.android.libraries.navigation.internal.fy.a.class, this, ap.UI_THREAD));
        this.f37756a.c(this, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.to.q, com.google.android.libraries.navigation.internal.to.c
    public void e() {
        this.f37756a.e(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ur.b
    public CharSequence f() {
        return this.f37764i;
    }

    @Override // com.google.android.libraries.navigation.internal.ur.b
    public CharSequence g() {
        return this.f37761f;
    }

    @Override // com.google.android.libraries.navigation.internal.ur.b
    public String h() {
        return this.f37771q;
    }

    public com.google.android.libraries.navigation.internal.tr.b j() {
        return this.f37758c;
    }

    public Boolean k() {
        return Boolean.valueOf(this.f37770p != null);
    }

    @Override // com.google.android.libraries.navigation.internal.ur.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String b() {
        return this.f37765j;
    }

    public synchronized void m(Runnable runnable) {
        this.f37772r.add(runnable);
    }

    public synchronized void n() {
        Iterator it = this.f37772r.iterator();
        while (it.hasNext()) {
            this.f37769o.execute((Runnable) it.next());
        }
    }

    public void o(com.google.android.libraries.navigation.internal.fy.a aVar) {
        p();
    }

    public void p() {
        this.f37758c.j();
    }

    public synchronized void q(Runnable runnable) {
        this.f37772r.remove(runnable);
    }
}
