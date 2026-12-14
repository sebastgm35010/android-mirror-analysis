package g6;

/* JADX INFO: loaded from: classes8.dex */
public class m extends c {
    private static final long serialVersionUID = -8346152187724495365L;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final long f47756f0;

    public m(org.joda.time.h hVar, long j7) {
        super(hVar);
        this.f47756f0 = j7;
    }

    @Override // org.joda.time.g
    public long a(long j7, int i7) {
        return g.c(j7, ((long) i7) * this.f47756f0);
    }

    @Override // org.joda.time.g
    public long b(long j7, long j8) {
        return g.c(j7, g.f(j8, this.f47756f0));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return f() == mVar.f() && this.f47756f0 == mVar.f47756f0;
    }

    @Override // org.joda.time.g
    public final long g() {
        return this.f47756f0;
    }

    public int hashCode() {
        long j7 = this.f47756f0;
        return ((int) (j7 ^ (j7 >>> 32))) + f().hashCode();
    }

    @Override // org.joda.time.g
    public final boolean k() {
        return true;
    }
}
