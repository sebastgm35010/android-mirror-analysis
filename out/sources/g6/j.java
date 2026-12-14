package g6;

/* JADX INFO: loaded from: classes8.dex */
public class j extends d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f47749g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f47750h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f47751i0;

    public j(org.joda.time.c cVar, int i7) {
        this(cVar, cVar == null ? null : cVar.n(), i7, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Override // g6.b, org.joda.time.c
    public long a(long j7, int i7) {
        long jA = super.a(j7, i7);
        g.h(this, b(jA), this.f47750h0, this.f47751i0);
        return jA;
    }

    @Override // g6.d, g6.b, org.joda.time.c
    public int b(long j7) {
        return super.b(j7) + this.f47749g0;
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g h() {
        return C().h();
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f47751i0;
    }

    @Override // org.joda.time.c
    public int k() {
        return this.f47750h0;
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
        g.h(this, i7, this.f47750h0, this.f47751i0);
        return super.x(j7, i7 - this.f47749g0);
    }

    public j(org.joda.time.c cVar, org.joda.time.d dVar, int i7) {
        this(cVar, dVar, i7, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public j(org.joda.time.c cVar, org.joda.time.d dVar, int i7, int i8, int i9) {
        super(cVar, dVar);
        if (i7 != 0) {
            this.f47749g0 = i7;
            if (i8 < cVar.k() + i7) {
                this.f47750h0 = cVar.k() + i7;
            } else {
                this.f47750h0 = i8;
            }
            if (i9 > cVar.j() + i7) {
                this.f47751i0 = cVar.j() + i7;
                return;
            } else {
                this.f47751i0 = i9;
                return;
            }
        }
        throw new IllegalArgumentException("The offset cannot be zero");
    }
}
