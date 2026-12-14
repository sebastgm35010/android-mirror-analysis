package org.joda.time.chrono;

/* JADX INFO: loaded from: classes8.dex */
class j extends g6.h {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected final c f59549h0;

    j(c cVar) {
        super(org.joda.time.d.Z(), cVar.a0());
        this.f59549h0 = cVar;
    }

    @Override // g6.h
    public long C(long j7, long j8) {
        return a(j7, g6.g.g(j8));
    }

    @Override // g6.h, g6.b, org.joda.time.c
    public long a(long j7, int i7) {
        return i7 == 0 ? j7 : x(j7, g6.g.b(b(j7), i7));
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59549h0.B0(j7);
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g h() {
        return this.f59549h0.m();
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f59549h0.q0();
    }

    @Override // org.joda.time.c
    public int k() {
        return this.f59549h0.s0();
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return null;
    }

    @Override // g6.b, org.joda.time.c
    public boolean o(long j7) {
        return this.f59549h0.H0(b(j7));
    }

    @Override // org.joda.time.c
    public boolean p() {
        return false;
    }

    @Override // g6.b, org.joda.time.c
    public long r(long j7) {
        return j7 - t(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long s(long j7) {
        int iB = b(j7);
        return j7 != this.f59549h0.D0(iB) ? this.f59549h0.D0(iB + 1) : j7;
    }

    @Override // g6.b, org.joda.time.c
    public long t(long j7) {
        return this.f59549h0.D0(b(j7));
    }

    @Override // g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g6.g.h(this, i7, this.f59549h0.s0(), this.f59549h0.q0());
        return this.f59549h0.I0(j7, i7);
    }

    @Override // org.joda.time.c
    public long z(long j7, int i7) {
        g6.g.h(this, i7, this.f59549h0.s0() - 1, this.f59549h0.q0() + 1);
        return this.f59549h0.I0(j7, i7);
    }
}
