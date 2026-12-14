package com.google.android.libraries.navigation.internal.tz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class y<T extends com.google.android.libraries.navigation.internal.sn.s> implements com.google.android.libraries.navigation.internal.ua.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f37199x = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.tz.y");
    private List A;
    private List B;
    private com.google.android.libraries.navigation.internal.mu.ah C;
    private final List D;
    private com.google.android.libraries.navigation.internal.ua.d.b E;
    private com.google.android.libraries.navigation.internal.ua.d.b F;
    private boolean G;
    private int H;
    private int I;
    private int J;
    private int K;
    private boolean L;
    private final com.google.android.libraries.navigation.internal.al.a.InterfaceC0110a M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.sn.s f37200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f37201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ir.e f37202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"ClientParametersUsage"})
    protected final com.google.android.libraries.navigation.internal.gk.d f37203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.rp.d f37204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.rr.h f37205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Resources f37206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.mb.b f37207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.jp.n f37208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.jp.h f37209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final Executor f37210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f37211l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f37212m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f37213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f37214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d f37215p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ju.ab f37216q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rp.a f37217r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ak.e f37218s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f37219u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f37220v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.rp.c f37221w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.cq.a f37222y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AccessibilityManager f37223z;

    protected y(com.google.android.libraries.navigation.internal.sn.s sVar, Context context, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.rp.d dVar2, com.google.android.libraries.navigation.internal.rr.h hVar, Resources resources, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, long j7, com.google.android.libraries.navigation.internal.cq.a aVar) {
        int i7 = er.f39868d;
        this.A = lr.f40142a;
        this.D = new ArrayList();
        this.K = -1;
        this.f37221w = new v(this);
        w wVar = new w(this);
        this.M = wVar;
        this.f37200a = sVar;
        this.f37201b = context;
        this.f37202c = eVar;
        this.f37203d = dVar;
        this.f37204e = dVar2;
        this.f37205f = hVar;
        this.f37206g = resources;
        this.f37207h = bVar;
        this.f37208i = nVar;
        this.f37209j = hVar2;
        this.f37210k = blVar;
        this.f37223z = (AccessibilityManager) context.getSystemService("accessibility");
        this.f37219u = j7;
        this.f37222y = aVar;
        this.f37218s = new com.google.android.libraries.navigation.internal.ak.e(wVar, blVar, executor);
    }

    protected static final List W(CharSequence... charSequenceArr) {
        em emVar = new em();
        for (CharSequence charSequence : charSequenceArr) {
            if (!TextUtils.isEmpty(charSequence)) {
                emVar.h(new com.google.android.libraries.navigation.internal.ak.f(charSequence));
            }
        }
        return emVar.g();
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public CharSequence A() {
        return this.f37213n;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Integer B() {
        return Integer.valueOf(this.J);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Integer C() {
        return Integer.valueOf(this.I);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Integer D() {
        return Integer.valueOf(this.H);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Integer E() {
        return Integer.valueOf(this.K);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public String F() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public List<com.google.android.libraries.navigation.internal.ua.d.b> G() {
        return this.D;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public List<com.google.android.libraries.navigation.internal.am.c> H() {
        List<com.google.android.libraries.navigation.internal.am.c> list = this.B;
        return (list == null || !com.google.android.libraries.navigation.internal.ni.a.a(this.f37201b)) ? this.A : list;
    }

    protected final void I(com.google.android.libraries.navigation.internal.ua.d.b bVar) {
        this.D.add(bVar);
        if (bVar instanceof com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) {
            ar.l(this.f37215p == null, "Only one button can have a timeout!");
            this.f37215p = (com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) bVar;
        }
        if (bVar.n().booleanValue()) {
            ar.l(this.E == null, "Only one button can show a confirmation dialog!");
            this.E = bVar;
        }
    }

    protected final void J(com.google.android.libraries.navigation.internal.ua.d.b bVar) {
        ar.l(this.F == null, "Only one button can be the dismiss button!");
        I(bVar);
        this.F = bVar;
    }

    public void K() {
        U();
        this.f37210k.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.tz.s
            @Override // java.lang.Runnable
            public final void run() {
                y yVar = this.f37192a;
                yVar.f37202c.a(new com.google.android.libraries.navigation.internal.rw.o(yVar.f37200a, false));
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public void L(int i7, int i8, int i9) {
        this.H = i7;
        this.I = i8;
        this.J = i9;
    }

    public final void M(com.google.android.libraries.navigation.internal.mu.ah ahVar) {
        this.C = ahVar;
        cy.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public void N() {
        this.G = true;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public void O(boolean z6) {
        this.L = true;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public void P(int i7) {
        this.K = i7;
    }

    protected final void Q(CharSequence... charSequenceArr) {
        this.A = W(charSequenceArr);
    }

    protected final void R(CharSequence... charSequenceArr) {
        this.B = W(charSequenceArr);
    }

    public final void S() {
        if (!this.f37200a.c()) {
            this.f37200a.e();
            com.google.android.libraries.navigation.internal.rs.d dVarA = a();
            if (dVarA != null) {
                ax.m(q(dVarA), new u(this), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                return;
            }
        }
        this.f37220v = true;
        this.f37218s.f(h(this.f37219u));
    }

    public final void T() {
        this.f37218s.e();
    }

    protected final void U() {
        com.google.android.libraries.navigation.internal.rp.a aVar = this.f37217r;
        if (aVar != null) {
            this.f37204e.j(aVar);
        }
    }

    public boolean V() {
        return this.G;
    }

    protected final m X() {
        m mVarM = m(true);
        mVarM.f37174c = l.f37153a;
        mVarM.f37176e = com.google.android.libraries.navigation.internal.ua.d.b.a.DISMISS;
        return mVarM;
    }

    protected com.google.android.libraries.navigation.internal.rs.d a() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public void b() {
        if (t().booleanValue()) {
            return;
        }
        S();
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public void c() {
        this.f37211l = true;
        this.f37218s.c();
    }

    protected void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.c f() {
        return com.google.android.libraries.navigation.internal.ua.d.c.DEFAULT;
    }

    public final long h(long j7) {
        AccessibilityManager accessibilityManager = this.f37223z;
        return (accessibilityManager == null || Build.VERSION.SDK_INT < 29) ? j7 : accessibilityManager.getRecommendedTimeoutMillis((int) j7, 6);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public View.AccessibilityDelegate i() {
        return new t(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ju.ab j() {
        return this.f37216q;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.mu.ah k() {
        return this.C;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public T l() {
        return (T) this.f37200a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    protected final m m(boolean z6) {
        m mVar = new m(this, this.f37208i);
        mVar.f37181j = z6;
        com.google.android.libraries.navigation.internal.ak.e eVar = null;
        if (z6) {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 29) {
                eVar = this.f37218s;
            } else if (i7 < 29) {
                com.google.android.libraries.navigation.internal.ys.d dVarA = com.google.android.libraries.navigation.internal.ma.a.a(this.f37201b);
                int iA = com.google.android.libraries.navigation.internal.ys.c.a(dVarA.f40818c);
                if (iA == 0) {
                    iA = com.google.android.libraries.navigation.internal.ys.c.f40792a;
                }
                int i8 = com.google.android.libraries.navigation.internal.ys.c.f40793b;
                if (iA != i8) {
                    int iA2 = com.google.android.libraries.navigation.internal.ys.c.a(dVarA.f40819d);
                    if (iA2 == 0) {
                        iA2 = com.google.android.libraries.navigation.internal.ys.c.f40792a;
                    }
                    if (iA2 != i8) {
                        int iA3 = com.google.android.libraries.navigation.internal.ys.c.a(dVarA.f40820e);
                        if (iA3 == 0) {
                            iA3 = com.google.android.libraries.navigation.internal.ys.c.f40792a;
                        }
                        if (iA3 != i8) {
                            int iA4 = com.google.android.libraries.navigation.internal.ys.c.a(dVarA.f40821f);
                            if (iA4 == 0) {
                                iA4 = com.google.android.libraries.navigation.internal.ys.c.f40792a;
                            }
                            if (iA4 != i8) {
                                eVar = this.f37218s;
                            }
                        }
                    }
                }
            }
        }
        mVar.f37182k = eVar;
        return mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.b n() {
        return this.E;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.b o() {
        return this.F;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d p() {
        return this.f37215p;
    }

    protected final bh q(com.google.android.libraries.navigation.internal.rs.d dVar) {
        return this.f37204e.i(dVar, com.google.android.libraries.navigation.internal.rp.g.f34673g, this.f37221w);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Boolean r() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    @SuppressLint({"ClientParametersUsage"})
    public Boolean s() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Boolean t() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Boolean u() {
        return Boolean.valueOf(this.L);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Boolean v() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public Boolean w() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public CharSequence x() {
        return this.f37212m;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public CharSequence y() {
        return this.f37214o;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d
    public CharSequence z() {
        return null;
    }
}
