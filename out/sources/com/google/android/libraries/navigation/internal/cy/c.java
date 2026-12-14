package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.zq.an;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f22286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.aa f22287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f22288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public cf f22291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f22293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public an f22294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acl.j f22295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f22298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ev f22299n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ev f22300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ev f22301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pt.af f22302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte f22303r;

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final p a(ev evVar) {
        Objects.requireNonNull(evVar);
        this.f22299n = evVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final p b(int i7) {
        this.f22296k = i7;
        this.f22303r = (byte) (this.f22303r | 1);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final aa c() {
        String str;
        ev evVar;
        ev evVar2;
        ev evVar3;
        com.google.android.libraries.navigation.internal.pt.af afVar;
        if (this.f22303r != 3 || (str = this.f22298m) == null || (evVar = this.f22299n) == null || (evVar2 = this.f22300o) == null || (evVar3 = this.f22301p) == null || (afVar = this.f22302q) == null) {
            throw new IllegalStateException();
        }
        return new d(this.f22296k, this.f22297l, str, evVar, evVar2, evVar3, this.f22286a, afVar, this.f22287b, this.f22288c, this.f22289d, this.f22290e, this.f22291f, this.f22292g, this.f22293h, this.f22294i, this.f22295j);
    }

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final void d(String str) {
        Objects.requireNonNull(str);
        this.f22298m = str;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final void e(ev evVar) {
        Objects.requireNonNull(evVar);
        this.f22300o = evVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final void f(int i7) {
        this.f22297l = i7;
        this.f22303r = (byte) (this.f22303r | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final void g(ev evVar) {
        Objects.requireNonNull(evVar);
        this.f22301p = evVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.p
    public final void h(com.google.android.libraries.navigation.internal.pt.af afVar) {
        Objects.requireNonNull(afVar);
        this.f22302q = afVar;
    }
}
