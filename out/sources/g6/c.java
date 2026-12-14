package g6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends org.joda.time.g implements Serializable {
    private static final long serialVersionUID = -2554245107589433218L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.joda.time.h f47737b;

    protected c(org.joda.time.h hVar) {
        if (hVar == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.f47737b = hVar;
    }

    @Override // org.joda.time.g
    public final org.joda.time.h f() {
        return this.f47737b;
    }

    @Override // org.joda.time.g
    public final boolean l() {
        return true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int compareTo(org.joda.time.g gVar) {
        long jG = gVar.g();
        long jG2 = g();
        if (jG2 == jG) {
            return 0;
        }
        return jG2 < jG ? -1 : 1;
    }

    public final String n() {
        return this.f47737b.j();
    }

    public String toString() {
        return "DurationField[" + n() + ']';
    }
}
