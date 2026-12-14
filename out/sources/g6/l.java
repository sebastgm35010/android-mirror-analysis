package g6;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l extends b {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    final long f47754f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final org.joda.time.g f47755g0;

    public l(org.joda.time.d dVar, org.joda.time.g gVar) {
        super(dVar);
        if (!gVar.k()) {
            throw new IllegalArgumentException("Unit duration field must be precise");
        }
        long jG = gVar.g();
        this.f47754f0 = jG;
        if (jG < 1) {
            throw new IllegalArgumentException("The unit milliseconds must be at least 1");
        }
        this.f47755g0 = gVar;
    }

    protected int C(long j7, int i7) {
        return B(j7);
    }

    public final long D() {
        return this.f47754f0;
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g g() {
        return this.f47755g0;
    }

    @Override // org.joda.time.c
    public int k() {
        return 0;
    }

    @Override // org.joda.time.c
    public boolean p() {
        return false;
    }

    @Override // g6.b, org.joda.time.c
    public long r(long j7) {
        if (j7 >= 0) {
            return j7 % this.f47754f0;
        }
        long j8 = this.f47754f0;
        return (((j7 + 1) % j8) + j8) - 1;
    }

    @Override // g6.b, org.joda.time.c
    public long s(long j7) {
        if (j7 <= 0) {
            return j7 - (j7 % this.f47754f0);
        }
        long j8 = j7 - 1;
        long j9 = this.f47754f0;
        return (j8 - (j8 % j9)) + j9;
    }

    @Override // g6.b, org.joda.time.c
    public long t(long j7) {
        long j8;
        if (j7 >= 0) {
            j8 = j7 % this.f47754f0;
        } else {
            long j9 = j7 + 1;
            j8 = this.f47754f0;
            j7 = j9 - (j9 % j8);
        }
        return j7 - j8;
    }

    @Override // g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g.h(this, i7, k(), C(j7, i7));
        return j7 + (((long) (i7 - b(j7))) * this.f47754f0);
    }
}
