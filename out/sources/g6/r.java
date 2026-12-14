package g6;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends d {
    public r(org.joda.time.c cVar, org.joda.time.d dVar) {
        super(cVar, dVar);
        if (cVar.k() != 0) {
            throw new IllegalArgumentException("Wrapped field's minumum value must be zero");
        }
    }

    @Override // g6.b, org.joda.time.c
    public long a(long j7, int i7) {
        return C().a(j7, i7);
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public int b(long j7) {
        int iB = C().b(j7);
        return iB == 0 ? j() : iB;
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g h() {
        return C().h();
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return C().j() + 1;
    }

    @Override // org.joda.time.c
    public int k() {
        return 1;
    }

    @Override // g6.b, org.joda.time.c
    public boolean o(long j7) {
        return C().o(j7);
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

    @Override // g6.b, org.joda.time.c
    public long u(long j7) {
        return C().u(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long v(long j7) {
        return C().v(j7);
    }

    @Override // g6.b, org.joda.time.c
    public long w(long j7) {
        return C().w(j7);
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        int iJ = j();
        g.h(this, i7, 1, iJ);
        if (i7 == iJ) {
            i7 = 0;
        }
        return C().x(j7, i7);
    }
}
