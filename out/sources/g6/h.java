package g6;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h extends b {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    final long f47745f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final org.joda.time.g f47746g0;

    private final class a extends c {
        private static final long serialVersionUID = -203813474600094134L;

        a(org.joda.time.h hVar) {
            super(hVar);
        }

        @Override // org.joda.time.g
        public long a(long j7, int i7) {
            return h.this.a(j7, i7);
        }

        @Override // org.joda.time.g
        public long b(long j7, long j8) {
            return h.this.C(j7, j8);
        }

        @Override // org.joda.time.g
        public long g() {
            return h.this.f47745f0;
        }

        @Override // org.joda.time.g
        public boolean k() {
            return false;
        }
    }

    public h(org.joda.time.d dVar, long j7) {
        super(dVar);
        this.f47745f0 = j7;
        this.f47746g0 = new a(dVar.J());
    }

    public abstract long C(long j7, long j8);

    @Override // g6.b, org.joda.time.c
    public abstract long a(long j7, int i7);

    @Override // g6.b, org.joda.time.c
    public final org.joda.time.g g() {
        return this.f47746g0;
    }
}
