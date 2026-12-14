package org.joda.time.chrono;

/* JADX INFO: loaded from: classes8.dex */
final class e extends g6.l {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final c f59539h0;

    e(c cVar, org.joda.time.g gVar) {
        super(org.joda.time.d.H(), gVar);
        this.f59539h0 = cVar;
    }

    @Override // g6.b
    public int B(long j7) {
        return this.f59539h0.l0(this.f59539h0.B0(j7));
    }

    @Override // g6.l
    protected int C(long j7, int i7) {
        int iM0 = this.f59539h0.m0() - 1;
        return (i7 > iM0 || i7 < 1) ? B(j7) : iM0;
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59539h0.g0(j7);
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f59539h0.m0();
    }

    @Override // g6.l, org.joda.time.c
    public int k() {
        return 1;
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return this.f59539h0.Q();
    }

    @Override // g6.b, org.joda.time.c
    public boolean o(long j7) {
        return this.f59539h0.G0(j7);
    }
}
