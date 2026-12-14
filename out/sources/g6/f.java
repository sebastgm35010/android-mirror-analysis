package g6;

/* JADX INFO: loaded from: classes8.dex */
public class f extends d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    final int f47740g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    final org.joda.time.g f47741h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    final org.joda.time.g f47742i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f47743j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final int f47744k0;

    public f(org.joda.time.c cVar, org.joda.time.d dVar, int i7) {
        this(cVar, cVar.m(), dVar, i7);
    }

    private int D(int i7) {
        if (i7 >= 0) {
            return i7 % this.f47740g0;
        }
        int i8 = this.f47740g0;
        return (i8 - 1) + ((i7 + 1) % i8);
    }

    @Override // g6.b, org.joda.time.c
    public long a(long j7, int i7) {
        return C().a(j7, i7 * this.f47740g0);
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public int b(long j7) {
        int iB = C().b(j7);
        return iB >= 0 ? iB / this.f47740g0 : ((iB + 1) / this.f47740g0) - 1;
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public org.joda.time.g g() {
        return this.f47741h0;
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f47744k0;
    }

    @Override // org.joda.time.c
    public int k() {
        return this.f47743j0;
    }

    @Override // g6.d, org.joda.time.c
    public org.joda.time.g m() {
        org.joda.time.g gVar = this.f47742i0;
        return gVar != null ? gVar : super.m();
    }

    @Override // g6.b, org.joda.time.c
    public long r(long j7) {
        return x(j7, b(C().r(j7)));
    }

    @Override // g6.b, org.joda.time.c
    public long t(long j7) {
        org.joda.time.c cVarC = C();
        return cVarC.t(cVarC.x(j7, b(j7) * this.f47740g0));
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g.h(this, i7, this.f47743j0, this.f47744k0);
        return C().x(j7, (i7 * this.f47740g0) + D(C().b(j7)));
    }

    public f(org.joda.time.c cVar, org.joda.time.g gVar, org.joda.time.d dVar, int i7) {
        super(cVar, dVar);
        if (i7 < 2) {
            throw new IllegalArgumentException("The divisor must be at least 2");
        }
        org.joda.time.g gVarG = cVar.g();
        if (gVarG == null) {
            this.f47741h0 = null;
        } else {
            this.f47741h0 = new o(gVarG, dVar.J(), i7);
        }
        this.f47742i0 = gVar;
        this.f47740g0 = i7;
        int iK = cVar.k();
        int i8 = iK >= 0 ? iK / i7 : ((iK + 1) / i7) - 1;
        int iJ = cVar.j();
        int i9 = iJ >= 0 ? iJ / i7 : ((iJ + 1) / i7) - 1;
        this.f47743j0 = i8;
        this.f47744k0 = i9;
    }
}
