package g6;

/* JADX INFO: loaded from: classes8.dex */
public class n extends d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    final int f47757g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    final org.joda.time.g f47758h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    final org.joda.time.g f47759i0;

    public n(org.joda.time.c cVar, org.joda.time.g gVar, org.joda.time.d dVar, int i7) {
        super(cVar, dVar);
        if (i7 < 2) {
            throw new IllegalArgumentException("The divisor must be at least 2");
        }
        this.f47759i0 = gVar;
        this.f47758h0 = cVar.g();
        this.f47757g0 = i7;
    }

    private int D(int i7) {
        return i7 >= 0 ? i7 / this.f47757g0 : ((i7 + 1) / this.f47757g0) - 1;
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public int b(long j7) {
        int iB = C().b(j7);
        if (iB >= 0) {
            return iB % this.f47757g0;
        }
        int i7 = this.f47757g0;
        return (i7 - 1) + ((iB + 1) % i7);
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public org.joda.time.g g() {
        return this.f47758h0;
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f47757g0 - 1;
    }

    @Override // org.joda.time.c
    public int k() {
        return 0;
    }

    @Override // g6.d, org.joda.time.c
    public org.joda.time.g m() {
        return this.f47759i0;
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
        g.h(this, i7, 0, this.f47757g0 - 1);
        return C().x(j7, (D(C().b(j7)) * this.f47757g0) + i7);
    }

    public n(f fVar) {
        this(fVar, fVar.n());
    }

    public n(f fVar, org.joda.time.d dVar) {
        this(fVar, fVar.C().g(), dVar);
    }

    public n(f fVar, org.joda.time.g gVar, org.joda.time.d dVar) {
        super(fVar.C(), dVar);
        this.f47757g0 = fVar.f47740g0;
        this.f47758h0 = gVar;
        this.f47759i0 = fVar.f47741h0;
    }
}
