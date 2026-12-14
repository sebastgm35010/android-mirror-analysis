package com.google.android.libraries.navigation.internal.bw;

import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.np.s;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {
    private br A;
    private br B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bn f21333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f21334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f21335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public an f21339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private be f21341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private er f21342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21344m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private er f21345n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private er f21346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private er f21347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21348q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f21349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f21350s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private an f21351t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f21352u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f21353v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f21354w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f21355x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bq.f f21356y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f21357z;

    public a() {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f21351t = aVar;
        this.f21339h = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void A(boolean z6) {
        this.f21354w = z6;
        this.f21340i |= 512;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void B(boolean z6) {
        this.f21355x = z6;
        this.f21340i |= 1024;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void C(com.google.android.libraries.navigation.internal.bq.f fVar) {
        Objects.requireNonNull(fVar);
        this.f21356y = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final void D(er erVar) {
        Objects.requireNonNull(erVar);
        this.f21342k = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void E(boolean z6) {
        this.f21357z = z6;
        this.f21340i |= 32768;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void F() {
        this.f21340i |= 2097152;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final int a() {
        if ((this.f21340i & 8192) != 0) {
            return this.f21336e;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final be b() {
        be beVar = this.f21341j;
        if (beVar != null) {
            return beVar;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final e c() {
        e eVar = this.f21350s;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final h d() {
        if (this.f21340i != 4194303 || this.f21341j == null || this.f21342k == null || this.f21345n == null || this.f21346o == null || this.f21347p == null || this.f21334c == null || this.f21350s == null || this.f21335d == null || this.f21356y == null || this.A == null || this.B == null) {
            throw new IllegalStateException();
        }
        return new b(this.f21341j, this.f21342k, this.f21343l, this.f21332a, this.f21344m, this.f21333b, this.f21345n, this.f21346o, this.f21347p, this.f21334c, this.f21348q, this.f21349r, this.f21350s, this.f21351t, this.f21335d, this.f21352u, this.f21353v, this.f21354w, this.f21355x, this.f21336e, this.f21337f, this.f21356y, this.f21357z, this.A, this.B, this.f21338g, this.f21339h);
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final s e() {
        s sVar = this.f21334c;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final er f() {
        er erVar = this.f21345n;
        if (erVar != null) {
            return erVar;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final void g() {
        if ((this.f21340i & 2048) == 0) {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final void h() {
        if ((this.f21340i & 4096) == 0) {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final void i() {
        if (this.f21356y == null) {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void j() {
        this.f21340i |= 1;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void k(br brVar) {
        Objects.requireNonNull(brVar);
        this.A = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void l(br brVar) {
        Objects.requireNonNull(brVar);
        this.B = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void m(er erVar) {
        Objects.requireNonNull(erVar);
        this.f21345n = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void n() {
        this.f21340i |= 1048576;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final void o(er erVar) {
        Objects.requireNonNull(erVar);
        this.f21347p = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void p(boolean z6) {
        this.f21352u = z6;
        this.f21340i |= 128;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void q(boolean z6) {
        this.f21344m = z6;
        this.f21340i |= 16;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void r(an anVar) {
        Objects.requireNonNull(anVar);
        this.f21351t = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void s(e eVar) {
        Objects.requireNonNull(eVar);
        this.f21350s = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    protected final void t(er erVar) {
        Objects.requireNonNull(erVar);
        this.f21346o = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void u(be beVar) {
        Objects.requireNonNull(beVar);
        this.f21341j = beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void v(boolean z6) {
        this.f21348q = z6;
        this.f21340i |= 32;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void w() {
        this.f21340i |= 4;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void x(boolean z6) {
        this.f21343l = z6;
        this.f21340i |= 2;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void y(boolean z6) {
        this.f21349r = z6;
        this.f21340i |= 64;
    }

    @Override // com.google.android.libraries.navigation.internal.bw.d
    public final void z(boolean z6) {
        this.f21353v = z6;
        this.f21340i |= 256;
    }

    public a(h hVar) {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f21351t = aVar;
        this.f21339h = aVar;
        b bVar = (b) hVar;
        this.f21341j = bVar.f21358a;
        this.f21342k = bVar.f21359b;
        this.f21343l = bVar.f21360c;
        this.f21332a = bVar.f21361d;
        this.f21344m = bVar.f21362e;
        this.f21333b = bVar.f21363f;
        this.f21345n = bVar.f21364g;
        this.f21346o = bVar.f21365h;
        this.f21347p = bVar.f21366i;
        this.f21334c = bVar.f21367j;
        this.f21348q = bVar.f21368k;
        this.f21349r = bVar.f21369l;
        this.f21350s = bVar.f21370m;
        this.f21351t = bVar.f21371n;
        this.f21335d = bVar.f21372o;
        this.f21352u = bVar.f21373p;
        this.f21353v = bVar.f21374q;
        this.f21354w = bVar.f21375r;
        this.f21355x = bVar.f21376s;
        this.f21336e = bVar.f21377t;
        this.f21337f = bVar.f21378u;
        this.f21356y = bVar.f21379v;
        this.f21357z = bVar.f21380w;
        this.A = bVar.f21381x;
        this.B = bVar.f21382y;
        this.f21338g = bVar.f21383z;
        this.f21339h = bVar.A;
        this.f21340i = 4194303;
    }
}
