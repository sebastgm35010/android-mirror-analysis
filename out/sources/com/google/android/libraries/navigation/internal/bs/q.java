package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends cf {
    private er A;
    private com.google.android.libraries.navigation.internal.ht.b B;
    private com.google.android.libraries.navigation.internal.ht.b C;
    private boolean D;
    private Boolean E;
    private com.google.android.libraries.navigation.internal.ht.b F;
    private int G;
    private int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.j f21143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.r f21144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f21148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f21150i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private lh f21151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ht.b f21152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ht.b f21153m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ht.b f21154n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f21155o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21156p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pb.d f21158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f21159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.ar f21160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ht.b f21161u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ht.b f21162v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private er f21163w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f21164x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte[] f21165y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ht.b f21166z;

    public q() {
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void A(boolean z6) {
        this.f21159s = z6;
        this.f21150i = (byte) (this.f21150i | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void B(Boolean bool) {
        this.E = bool;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void C(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.f21153m = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void D(int i7) {
        this.H = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf a(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.B = bVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf b(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.f21166z = bVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf c(lh lhVar) {
        Objects.requireNonNull(lhVar);
        this.f21151k = lhVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf d(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.F = bVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf e(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.f21154n = bVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf f(er erVar) {
        Objects.requireNonNull(erVar);
        this.A = erVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf g(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.f21161u = bVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf h(com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        this.f21144c = rVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf i(er erVar) {
        Objects.requireNonNull(erVar);
        this.f21163w = erVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf j(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f21165y = bArr;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf k(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f21164x = bArr;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cf l(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.C = bVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final cg m() {
        if (this.f21150i != 127 || this.f21151k == null || this.f21160t == null || this.f21163w == null || this.f21164x == null || this.f21165y == null || this.A == null) {
            throw new IllegalStateException();
        }
        return new r(this.f21151k, this.f21142a, this.f21143b, this.f21144c, this.f21145d, this.f21152l, this.f21153m, this.f21154n, this.f21155o, this.f21156p, this.f21157q, this.f21158r, this.f21146e, this.f21159s, this.f21160t, this.f21161u, this.f21162v, this.f21163w, this.f21164x, this.f21165y, this.f21147f, this.f21166z, this.A, this.B, this.f21148g, this.f21149h, this.C, this.D, this.E, this.F, this.H, this.G);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void n(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.f21152l = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void o(com.google.android.libraries.geo.mapcore.api.model.j jVar) {
        this.f21143b = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void p(int i7) {
        this.G = i7;
        this.f21150i = (byte) (this.f21150i | SignedBytes.MAX_POWER_OF_TWO);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void q(boolean z6) {
        this.D = z6;
        this.f21150i = (byte) (this.f21150i | 32);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void r(com.google.android.libraries.navigation.internal.pb.d dVar) {
        this.f21158r = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void s(com.google.android.libraries.navigation.internal.ht.b bVar) {
        this.f21162v = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void t(com.google.android.libraries.navigation.internal.acn.ar arVar) {
        Objects.requireNonNull(arVar);
        this.f21160t = arVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void u(String str) {
        this.f21145d = str;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void v(boolean z6) {
        this.f21156p = z6;
        this.f21150i = (byte) (this.f21150i | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void w(int i7) {
        this.f21157q = i7;
        this.f21150i = (byte) (this.f21150i | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void x(String str) {
        this.f21142a = str;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void y() {
        this.f21155o = true;
        this.f21150i = (byte) (1 | this.f21150i);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cf
    public final void z(String str) {
        this.f21146e = str;
    }

    public q(cg cgVar) {
        r rVar = (r) cgVar;
        this.f21151k = rVar.f21167a;
        this.f21142a = rVar.f21168b;
        this.f21143b = rVar.f21169c;
        this.f21144c = rVar.f21170d;
        this.f21145d = rVar.f21171e;
        this.f21152l = rVar.f21172f;
        this.f21153m = rVar.f21173g;
        this.f21154n = rVar.f21174h;
        this.f21155o = rVar.f21175i;
        this.f21156p = rVar.f21176j;
        this.f21157q = rVar.f21177k;
        this.f21158r = rVar.f21178l;
        this.f21146e = rVar.f21179m;
        this.f21159s = rVar.f21180n;
        this.f21160t = rVar.f21181o;
        this.f21161u = rVar.f21182p;
        this.f21162v = rVar.f21183q;
        this.f21163w = rVar.f21184r;
        this.f21164x = rVar.f21185s;
        this.f21165y = rVar.f21186t;
        this.f21147f = rVar.f21187u;
        this.f21166z = rVar.f21188v;
        this.A = rVar.f21189w;
        this.B = rVar.f21190x;
        this.f21148g = rVar.f21191y;
        this.f21149h = rVar.f21192z;
        this.C = rVar.A;
        this.D = rVar.B;
        this.E = rVar.C;
        this.F = rVar.D;
        this.H = rVar.F;
        this.G = rVar.E;
        this.f21150i = Ascii.DEL;
    }
}
