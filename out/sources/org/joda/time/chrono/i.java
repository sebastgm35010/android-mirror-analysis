package org.joda.time.chrono;

/* JADX INFO: loaded from: classes8.dex */
final class i extends g6.h {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final c f59548h0;

    i(c cVar) {
        super(org.joda.time.d.X(), cVar.a0());
        this.f59548h0 = cVar;
    }

    @Override // g6.h
    public long C(long j7, long j8) {
        return a(j7, g6.g.g(j8));
    }

    @Override // g6.h, g6.b, org.joda.time.c
    public long a(long j7, int i7) {
        return i7 == 0 ? j7 : x(j7, b(j7) + i7);
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59548h0.A0(j7);
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g h() {
        return this.f59548h0.H();
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f59548h0.q0();
    }

    @Override // org.joda.time.c
    public int k() {
        return this.f59548h0.s0();
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return null;
    }

    @Override // g6.b, org.joda.time.c
    public boolean o(long j7) {
        c cVar = this.f59548h0;
        return cVar.z0(cVar.A0(j7)) > 52;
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
    public long t(long j7) {
        long jT = this.f59548h0.G().t(j7);
        int iX0 = this.f59548h0.x0(jT);
        return iX0 > 1 ? jT - (((long) (iX0 - 1)) * 604800000) : jT;
    }

    @Override // g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g6.g.h(this, Math.abs(i7), this.f59548h0.s0(), this.f59548h0.q0());
        int iB = b(j7);
        if (iB == i7) {
            return j7;
        }
        int iF0 = this.f59548h0.f0(j7);
        int iZ0 = this.f59548h0.z0(iB);
        int iZ1 = this.f59548h0.z0(i7);
        if (iZ1 < iZ0) {
            iZ0 = iZ1;
        }
        int iX0 = this.f59548h0.x0(j7);
        if (iX0 <= iZ0) {
            iZ0 = iX0;
        }
        long jI0 = this.f59548h0.I0(j7, i7);
        int iB2 = b(jI0);
        if (iB2 < i7) {
            jI0 += 604800000;
        } else if (iB2 > i7) {
            jI0 -= 604800000;
        }
        return this.f59548h0.k().x(jI0 + (((long) (iZ0 - this.f59548h0.x0(jI0))) * 604800000), iF0);
    }
}
