package g6;

/* JADX INFO: loaded from: classes8.dex */
public class o extends e {
    private static final long serialVersionUID = -3205227092378684157L;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f47760g0;

    public o(org.joda.time.g gVar, org.joda.time.h hVar, int i7) {
        super(gVar, hVar);
        if (i7 == 0 || i7 == 1) {
            throw new IllegalArgumentException("The scalar must not be 0 or 1");
        }
        this.f47760g0 = i7;
    }

    @Override // org.joda.time.g
    public long a(long j7, int i7) {
        return o().b(j7, ((long) i7) * ((long) this.f47760g0));
    }

    @Override // org.joda.time.g
    public long b(long j7, long j8) {
        return o().b(j7, g.e(j8, this.f47760g0));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return o().equals(oVar.o()) && f() == oVar.f() && this.f47760g0 == oVar.f47760g0;
    }

    @Override // org.joda.time.g
    public long g() {
        return o().g() * ((long) this.f47760g0);
    }

    public int hashCode() {
        long j7 = this.f47760g0;
        return ((int) (j7 ^ (j7 >>> 32))) + f().hashCode() + o().hashCode();
    }
}
