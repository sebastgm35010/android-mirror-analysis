package f6;

import org.joda.time.format.j;
import org.joda.time.p;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c implements p {
    protected c() {
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(p pVar) {
        if (this == pVar) {
            return 0;
        }
        long jG = pVar.G();
        long jG2 = G();
        if (jG2 == jG) {
            return 0;
        }
        return jG2 < jG ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return G() == pVar.G() && g6.g.a(O(), pVar.O());
    }

    public int hashCode() {
        return ((int) (G() ^ (G() >>> 32))) + O().hashCode();
    }

    public String toString() {
        return j.b().e(this);
    }
}
