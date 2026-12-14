package org.joda.time.chrono;

/* JADX INFO: loaded from: classes8.dex */
class q extends g6.d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static final org.joda.time.c f59571g0 = new q();

    private q() {
        super(p.L0().N(), org.joda.time.d.b0());
    }

    @Override // g6.b, org.joda.time.c
    public long a(long j7, int i7) {
        return C().a(j7, i7);
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public int b(long j7) {
        int iB = C().b(j7);
        return iB < 0 ? -iB : iB;
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return C().j();
    }

    @Override // org.joda.time.c
    public int k() {
        return 0;
    }

    @Override // g6.d, org.joda.time.c
    public org.joda.time.g m() {
        return p.L0().o();
    }

    @Override // g6.b, org.joda.time.c
    public long r(long j7) {
        return C().r(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long s(long j7) {
        return C().s(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long t(long j7) {
        return C().t(j7);
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g6.g.h(this, i7, 0, j());
        if (C().b(j7) < 0) {
            i7 = -i7;
        }
        return super.x(j7, i7);
    }
}
