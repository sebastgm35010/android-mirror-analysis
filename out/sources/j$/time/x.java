package j$.time;

import j$.time.chrono.AbstractC0885a;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements j$.time.temporal.l, j$.time.temporal.n, Comparable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f48357b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48358a;

    static {
        j$.time.format.q qVar = new j$.time.format.q();
        qVar.l(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.x.EXCEEDS_PAD);
        qVar.v();
    }

    private x(int i7) {
        this.f48358a = i7;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static x v(int i7) {
        j$.time.temporal.a.YEAR.Z(i7);
        return new x(i7);
    }

    private Object writeReplace() {
        return new v((byte) 11, this);
    }

    public final x H(long j7) {
        return j7 == 0 ? this : v(j$.time.temporal.a.YEAR.Y(((long) this.f48358a) + j7));
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final x l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (x) pVar.J(this, j7);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.Z(j7);
        int i7 = w.f48355a[aVar.ordinal()];
        int i8 = this.f48358a;
        if (i7 == 1) {
            if (i8 < 1) {
                j7 = 1 - j7;
            }
            return v((int) j7);
        }
        if (i7 == 2) {
            return v((int) j7);
        }
        if (i7 == 3) {
            return f(j$.time.temporal.a.ERA) == j7 ? this : v(1 - i8);
        }
        throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
    }

    final void K(DataOutput dataOutput) {
        dataOutput.writeInt(this.f48358a);
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a()) {
            return j$.time.chrono.t.f48208d;
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.YEARS : super.b(sVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        if (!((AbstractC0885a) j$.time.chrono.m.Q(lVar)).equals(j$.time.chrono.t.f48208d)) {
            throw new C0884c("Adjustment only supported on ISO date-time");
        }
        return lVar.l(this.f48358a, j$.time.temporal.a.YEAR);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f48358a - ((x) obj).f48358a;
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.YEAR || pVar == j$.time.temporal.a.YEAR_OF_ERA || pVar == j$.time.temporal.a.ERA;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.j(1L, this.f48358a <= 0 ? com.google.android.exoplayer2.C.NANOS_PER_SECOND : 999999999L);
        }
        return super.e(pVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            return this.f48358a == ((x) obj).f48358a;
        }
        return false;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = w.f48355a[((j$.time.temporal.a) pVar).ordinal()];
        int i8 = this.f48358a;
        if (i7 == 1) {
            if (i8 < 1) {
                i8 = 1 - i8;
            }
            return i8;
        }
        if (i7 == 2) {
            return i8;
        }
        if (i7 == 3) {
            return i8 < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return e(pVar).a(f(pVar), pVar);
    }

    public final int hashCode() {
        return this.f48358a;
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(i iVar) {
        return (x) iVar.c(this);
    }

    public final String toString() {
        return Integer.toString(this.f48358a);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final x m(long j7, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (x) temporalUnit.x(this, j7);
        }
        int i7 = w.f48356b[((ChronoUnit) temporalUnit).ordinal()];
        if (i7 == 1) {
            return H(j7);
        }
        if (i7 == 2) {
            return H(Math.multiplyExact(j7, 10));
        }
        if (i7 == 3) {
            return H(Math.multiplyExact(j7, 100));
        }
        if (i7 == 4) {
            return H(Math.multiplyExact(j7, 1000));
        }
        if (i7 == 5) {
            j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
            return l(Math.addExact(f(aVar), j7), aVar);
        }
        throw new j$.time.temporal.t("Unsupported unit: " + temporalUnit);
    }
}
