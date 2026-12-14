package g6;

/* JADX INFO: loaded from: classes8.dex */
public class k extends l {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f47752h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final org.joda.time.g f47753i0;

    public k(org.joda.time.d dVar, org.joda.time.g gVar, org.joda.time.g gVar2) {
        super(dVar, gVar);
        if (!gVar2.k()) {
            throw new IllegalArgumentException("Range duration field must be precise");
        }
        int iG = (int) (gVar2.g() / D());
        this.f47752h0 = iG;
        if (iG < 2) {
            throw new IllegalArgumentException("The effective range must be at least 2");
        }
        this.f47753i0 = gVar2;
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return j7 >= 0 ? (int) ((j7 / D()) % ((long) this.f47752h0)) : (this.f47752h0 - 1) + ((int) (((j7 + 1) / D()) % ((long) this.f47752h0)));
    }

    @Override // g6.b, org.joda.time.c
    public int j() {
        return this.f47752h0 - 1;
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return this.f47753i0;
    }

    @Override // g6.l, g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        g.h(this, i7, k(), j());
        return j7 + (((long) (i7 - b(j7))) * this.f47754f0);
    }
}
