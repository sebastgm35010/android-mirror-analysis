package org.joda.time.chrono;

/* JADX INFO: loaded from: classes8.dex */
abstract class g extends g6.h {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final c f59544h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f59545i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f59546j0;

    g(c cVar, int i7) {
        super(org.joda.time.d.T(), cVar.Z());
        this.f59544h0 = cVar;
        this.f59545i0 = cVar.p0();
        this.f59546j0 = i7;
    }

    @Override // g6.h
    public long C(long j7, long j8) {
        long j9;
        long j10;
        int i7 = (int) j8;
        if (i7 == j8) {
            return a(j7, i7);
        }
        long jR0 = this.f59544h0.r0(j7);
        int iB0 = this.f59544h0.B0(j7);
        int iV0 = this.f59544h0.v0(j7, iB0);
        long j11 = ((long) (iV0 - 1)) + j8;
        if (j11 >= 0) {
            int i8 = this.f59545i0;
            j9 = ((long) iB0) + (j11 / ((long) i8));
            j10 = (j11 % ((long) i8)) + 1;
        } else {
            j9 = ((long) iB0) + (j11 / ((long) this.f59545i0));
            long j12 = j9 - 1;
            long jAbs = Math.abs(j11);
            int i9 = this.f59545i0;
            int i10 = (int) (jAbs % ((long) i9));
            if (i10 == 0) {
                i10 = i9;
            }
            j10 = (i9 - i10) + 1;
            if (j10 != 1) {
                j9 = j12;
            }
        }
        if (j9 < this.f59544h0.s0() || j9 > this.f59544h0.q0()) {
            throw new IllegalArgumentException("Magnitude of add amount is too large: " + j8);
        }
        int i11 = (int) j9;
        int i12 = (int) j10;
        int iE0 = this.f59544h0.e0(j7, iB0, iV0);
        int iN0 = this.f59544h0.n0(i11, i12);
        if (iE0 > iN0) {
            iE0 = iN0;
        }
        return this.f59544h0.E0(i11, i12, iE0) + jR0;
    }

    @Override // g6.h, g6.b, org.joda.time.c
    public long a(long j7, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        if (i7 == 0) {
            return j7;
        }
        long jR0 = this.f59544h0.r0(j7);
        int iB0 = this.f59544h0.B0(j7);
        int iV0 = this.f59544h0.v0(j7, iB0);
        int i13 = iV0 - 1;
        int i14 = i13 + i7;
        if (iV0 <= 0 || i14 >= 0) {
            i8 = iB0;
        } else {
            if (Math.signum(this.f59545i0 + i7) == Math.signum(i7)) {
                i11 = iB0 - 1;
                i12 = i7 + this.f59545i0;
            } else {
                i11 = iB0 + 1;
                i12 = i7 - this.f59545i0;
            }
            int i15 = i11;
            i14 = i12 + i13;
            i8 = i15;
        }
        if (i14 >= 0) {
            int i16 = this.f59545i0;
            i9 = i8 + (i14 / i16);
            i10 = (i14 % i16) + 1;
        } else {
            i9 = i8 + (i14 / this.f59545i0);
            int i17 = i9 - 1;
            int iAbs = Math.abs(i14);
            int i18 = this.f59545i0;
            int i19 = iAbs % i18;
            if (i19 == 0) {
                i19 = i18;
            }
            i10 = (i18 - i19) + 1;
            if (i10 != 1) {
                i9 = i17;
            }
        }
        int iE0 = this.f59544h0.e0(j7, iB0, iV0);
        int iN0 = this.f59544h0.n0(i9, i10);
        if (iE0 > iN0) {
            iE0 = iN0;
        }
        return this.f59544h0.E0(i9, i10, iE0) + jR0;
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f59544h0.u0(j7);
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g h() {
        return this.f59544h0.m();
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f59545i0;
    }

    @Override // org.joda.time.c
    public int k() {
        return 1;
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return this.f59544h0.Q();
    }

    @Override // g6.b, org.joda.time.c
    public boolean o(long j7) {
        int iB0 = this.f59544h0.B0(j7);
        return this.f59544h0.H0(iB0) && this.f59544h0.v0(j7, iB0) == this.f59546j0;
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
        int iB0 = this.f59544h0.B0(j7);
        return this.f59544h0.F0(iB0, this.f59544h0.v0(j7, iB0));
    }

    @Override // g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g6.g.h(this, i7, 1, this.f59545i0);
        int iB0 = this.f59544h0.B0(j7);
        int iD0 = this.f59544h0.d0(j7, iB0);
        int iN0 = this.f59544h0.n0(iB0, i7);
        if (iD0 > iN0) {
            iD0 = iN0;
        }
        return this.f59544h0.E0(iB0, i7, iD0) + ((long) this.f59544h0.r0(j7));
    }
}
