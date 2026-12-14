package org.joda.time.chrono;

/* JADX INFO: loaded from: classes8.dex */
final class d extends g6.l {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final c f59538h0;

    d(c cVar, org.joda.time.g gVar) {
        super(org.joda.time.d.F(), gVar);
        this.f59538h0 = cVar;
    }

    @Override // g6.b
    public int B(long j7) {
        return this.f59538h0.j0(j7);
    }

    @Override // g6.l
    protected int C(long j7, int i7) {
        return this.f59538h0.k0(j7, i7);
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59538h0.c0(j7);
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f59538h0.i0();
    }

    @Override // g6.l, org.joda.time.c
    public int k() {
        return 1;
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return this.f59538h0.C();
    }

    @Override // g6.b, org.joda.time.c
    public boolean o(long j7) {
        return this.f59538h0.G0(j7);
    }
}
