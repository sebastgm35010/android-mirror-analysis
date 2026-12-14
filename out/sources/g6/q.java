package g6;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends org.joda.time.g implements Serializable {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static HashMap f47764f0 = null;
    private static final long serialVersionUID = -6390301302770925357L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.joda.time.h f47765b;

    private q(org.joda.time.h hVar) {
        this.f47765b = hVar;
    }

    public static synchronized q n(org.joda.time.h hVar) {
        q qVar;
        try {
            HashMap map = f47764f0;
            if (map == null) {
                f47764f0 = new HashMap(7);
                qVar = null;
            } else {
                qVar = (q) map.get(hVar);
            }
            if (qVar == null) {
                qVar = new q(hVar);
                f47764f0.put(hVar, qVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return qVar;
    }

    private UnsupportedOperationException p() {
        return new UnsupportedOperationException(this.f47765b + " field is unsupported");
    }

    private Object readResolve() {
        return n(this.f47765b);
    }

    @Override // org.joda.time.g
    public long a(long j7, int i7) {
        throw p();
    }

    @Override // org.joda.time.g
    public long b(long j7, long j8) {
        throw p();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (qVar.o() == null) {
            return o() == null;
        }
        return qVar.o().equals(o());
    }

    @Override // org.joda.time.g
    public final org.joda.time.h f() {
        return this.f47765b;
    }

    @Override // org.joda.time.g
    public long g() {
        return 0L;
    }

    public int hashCode() {
        return o().hashCode();
    }

    @Override // org.joda.time.g
    public boolean k() {
        return true;
    }

    @Override // org.joda.time.g
    public boolean l() {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int compareTo(org.joda.time.g gVar) {
        return 0;
    }

    public String o() {
        return this.f47765b.j();
    }

    public String toString() {
        return "UnsupportedDurationField[" + o() + ']';
    }
}
