package org.joda.time.chrono;

/* JADX INFO: loaded from: classes8.dex */
final class h extends g6.l {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final c f59547h0;

    h(c cVar, org.joda.time.g gVar) {
        super(org.joda.time.d.W(), gVar);
        this.f59547h0 = cVar;
    }

    @Override // g6.b
    public int B(long j7) {
        return this.f59547h0.z0(this.f59547h0.A0(j7));
    }

    @Override // g6.l
    protected int C(long j7, int i7) {
        if (i7 > 52) {
            return B(j7);
        }
        return 52;
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59547h0.x0(j7);
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return 53;
    }

    @Override // g6.l, org.joda.time.c
    public int k() {
        return 1;
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return this.f59547h0.K();
    }

    @Override // g6.l, g6.b, org.joda.time.c
    public long r(long j7) {
        return super.r(j7 + 259200000);
    }

    @Override // g6.l, g6.b, org.joda.time.c
    public long s(long j7) {
        return super.s(j7 + 259200000) - 259200000;
    }

    @Override // g6.l, g6.b, org.joda.time.c
    public long t(long j7) {
        return super.t(j7 + 259200000) - 259200000;
    }
}
