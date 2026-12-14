package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
final class aj implements ev {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ai f15057a;

    public aj(ai aiVar) {
        Charset charset = ca.f15142a;
        this.f15057a = aiVar;
        aiVar.f15056f = this;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void a(int i7, boolean z6) throws IOException {
        this.f15057a.ay(i7, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void b(int i7, x xVar) throws IOException {
        this.f15057a.az(i7, xVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void c(int i7, double d7) throws IOException {
        this.f15057a.ae(i7, d7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    @Deprecated
    public final void d(int i7) throws IOException {
        this.f15057a.u(i7, 4);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void e(int i7, int i8) throws IOException {
        this.f15057a.m(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void f(int i7, int i8) throws IOException {
        this.f15057a.i(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void g(int i7, long j7) throws IOException {
        this.f15057a.k(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void h(int i7, float f7) throws IOException {
        this.f15057a.ag(i7, f7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void i(int i7, Object obj, dr drVar) throws IOException {
        ai aiVar = this.f15057a;
        aiVar.u(i7, 3);
        drVar.j((cy) obj, aiVar.f15056f);
        aiVar.u(i7, 4);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void j(int i7, int i8) throws IOException {
        this.f15057a.m(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void k(int i7, long j7) throws IOException {
        this.f15057a.x(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void l(int i7, Object obj, dr drVar) throws IOException {
        this.f15057a.o(i7, (cy) obj, drVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void m(int i7, Object obj) throws IOException {
        if (obj instanceof x) {
            this.f15057a.r(i7, (x) obj);
        } else {
            this.f15057a.q(i7, (cy) obj);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void n(int i7, int i8) throws IOException {
        this.f15057a.i(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void o(int i7, long j7) throws IOException {
        this.f15057a.k(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void p(int i7, int i8) throws IOException {
        this.f15057a.aj(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void q(int i7, long j7) throws IOException {
        this.f15057a.al(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    @Deprecated
    public final void r(int i7) throws IOException {
        this.f15057a.u(i7, 3);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void s(int i7, String str) throws IOException {
        this.f15057a.s(i7, str);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void t(int i7, int i8) throws IOException {
        this.f15057a.v(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ev
    public final void u(int i7, long j7) throws IOException {
        this.f15057a.x(i7, j7);
    }
}
