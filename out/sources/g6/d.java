package g6;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends b {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final org.joda.time.c f47738f0;

    protected d(org.joda.time.c cVar, org.joda.time.d dVar) {
        super(dVar);
        if (cVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!cVar.q()) {
            throw new IllegalArgumentException("The field must be supported");
        }
        this.f47738f0 = cVar;
    }

    public final org.joda.time.c C() {
        return this.f47738f0;
    }

    @Override // g6.b, org.joda.time.c
    public int b(long j7) {
        return this.f47738f0.b(j7);
    }

    @Override // g6.b, org.joda.time.c
    public org.joda.time.g g() {
        return this.f47738f0.g();
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return this.f47738f0.m();
    }

    @Override // org.joda.time.c
    public boolean p() {
        return this.f47738f0.p();
    }

    @Override // g6.b, org.joda.time.c
    public long x(long j7, int i7) {
        return this.f47738f0.x(j7, i7);
    }
}
