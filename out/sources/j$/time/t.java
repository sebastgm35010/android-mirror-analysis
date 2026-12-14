package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements j$.time.temporal.l, j$.time.temporal.n, Comparable, Serializable {
    private static final long serialVersionUID = 7264499704384272492L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f48309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f48310b;

    static {
        m mVar = m.f48292e;
        B b7 = B.f48142g;
        mVar.getClass();
        v(mVar, b7);
        m mVar2 = m.f48293f;
        B b8 = B.f48141f;
        mVar2.getClass();
        v(mVar2, b8);
    }

    private t(m mVar, B b7) {
        Objects.requireNonNull(mVar, "time");
        this.f48309a = mVar;
        Objects.requireNonNull(b7, "offset");
        this.f48310b = b7;
    }

    static t H(ObjectInput objectInput) {
        return new t(m.i0(objectInput), B.d0(objectInput));
    }

    private t J(m mVar, B b7) {
        return (this.f48309a == mVar && this.f48310b.equals(b7)) ? this : new t(mVar, b7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static t v(m mVar, B b7) {
        return new t(mVar, b7);
    }

    private Object writeReplace() {
        return new v((byte) 9, this);
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.f()) {
            return this.f48310b;
        }
        if (((sVar == j$.time.temporal.r.g()) || (sVar == j$.time.temporal.r.a())) || sVar == j$.time.temporal.r.b()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.c()) {
            return this.f48309a;
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.NANOS : sVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(this.f48309a.j0(), j$.time.temporal.a.NANO_OF_DAY).l(this.f48310b.Y(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int iCompare;
        t tVar = (t) obj;
        B b7 = tVar.f48310b;
        B b8 = this.f48310b;
        boolean zEquals = b8.equals(b7);
        m mVar = tVar.f48309a;
        m mVar2 = this.f48309a;
        return (zEquals || (iCompare = Long.compare(mVar2.j0() - (((long) b8.Y()) * com.google.android.exoplayer2.C.NANOS_PER_SECOND), mVar.j0() - (((long) tVar.f48310b.Y()) * com.google.android.exoplayer2.C.NANOS_PER_SECOND))) == 0) ? mVar2.compareTo(mVar) : iCompare;
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar.x() || pVar == j$.time.temporal.a.OFFSET_SECONDS;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.OFFSET_SECONDS ? pVar.v() : this.f48309a.e(pVar);
        }
        return pVar.R(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f48309a.equals(tVar.f48309a) && this.f48310b.equals(tVar.f48310b);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.OFFSET_SECONDS ? this.f48310b.Y() : this.f48309a.f(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return super.h(pVar);
    }

    public final int hashCode() {
        return this.f48309a.hashCode() ^ this.f48310b.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(i iVar) {
        if (iVar instanceof m) {
            return J((m) iVar, this.f48310b);
        }
        if (iVar instanceof B) {
            return J(this.f48309a, (B) iVar);
        }
        boolean z6 = iVar instanceof t;
        Object objC = iVar;
        if (!z6) {
            objC = iVar.c(this);
        }
        return (t) objC;
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (t) pVar.J(this, j7);
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.OFFSET_SECONDS;
        m mVar = this.f48309a;
        return pVar == aVar ? J(mVar, B.b0(((j$.time.temporal.a) pVar).Y(j7))) : J(mVar.l(j7, pVar), this.f48310b);
    }

    public final String toString() {
        return this.f48309a.toString() + this.f48310b.toString();
    }

    final void writeExternal(ObjectOutput objectOutput) {
        this.f48309a.n0(objectOutput);
        this.f48310b.e0(objectOutput);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final t m(long j7, TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? J(this.f48309a.m(j7, temporalUnit), this.f48310b) : (t) temporalUnit.x(this, j7);
    }
}
