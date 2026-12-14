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
public final class s implements j$.time.temporal.l, j$.time.temporal.n, Comparable, Serializable {
    private static final long serialVersionUID = 2287754244819255394L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f48307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f48308b;

    static {
        k kVar = k.f48286c;
        B b7 = B.f48142g;
        kVar.getClass();
        v(kVar, b7);
        k kVar2 = k.f48287d;
        B b8 = B.f48141f;
        kVar2.getClass();
        v(kVar2, b8);
    }

    private s(k kVar, B b7) {
        Objects.requireNonNull(kVar, "dateTime");
        this.f48307a = kVar;
        Objects.requireNonNull(b7, "offset");
        this.f48308b = b7;
    }

    static s J(ObjectInput objectInput) {
        k kVar = k.f48286c;
        i iVar = i.f48280d;
        return new s(k.e0(i.e0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), m.i0(objectInput)), B.d0(objectInput));
    }

    private s R(k kVar, B b7) {
        return (this.f48307a == kVar && this.f48308b.equals(b7)) ? this : new s(kVar, b7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static s v(k kVar, B b7) {
        return new s(kVar, b7);
    }

    private Object writeReplace() {
        return new v((byte) 10, this);
    }

    public static s x(Instant instant, B b7) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(b7, "zone");
        B bD = j$.time.zone.f.i(b7).d(instant);
        return new s(k.f0(instant.getEpochSecond(), instant.getNano(), bD), bD);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final s m(long j7, TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? R(this.f48307a.m(j7, temporalUnit), this.f48308b) : (s) temporalUnit.x(this, j7);
    }

    public final k K() {
        return this.f48307a;
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.f()) {
            return this.f48308b;
        }
        if (sVar == j$.time.temporal.r.g()) {
            return null;
        }
        j$.time.temporal.s sVarB = j$.time.temporal.r.b();
        k kVar = this.f48307a;
        if (sVar == sVarB) {
            return kVar.j0();
        }
        if (sVar == j$.time.temporal.r.c()) {
            return kVar.j();
        }
        if (sVar == j$.time.temporal.r.a()) {
            return j$.time.chrono.t.f48208d;
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.NANOS : sVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        k kVar = this.f48307a;
        return lVar.l(kVar.j0().M(), aVar).l(kVar.j().j0(), j$.time.temporal.a.NANO_OF_DAY).l(this.f48308b.Y(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int iCompare;
        s sVar = (s) obj;
        B b7 = sVar.f48308b;
        B b8 = this.f48308b;
        boolean zEquals = b8.equals(b7);
        k kVar = sVar.f48307a;
        k kVar2 = this.f48307a;
        if (zEquals) {
            iCompare = kVar2.compareTo(kVar);
        } else {
            iCompare = Long.compare(kVar2.X(b8), kVar.X(sVar.f48308b));
            if (iCompare == 0) {
                iCompare = kVar2.j().Y() - kVar.j().Y();
            }
        }
        return iCompare == 0 ? kVar2.compareTo(kVar) : iCompare;
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        return (pVar instanceof j$.time.temporal.a) || (pVar != null && pVar.H(this));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) ? pVar.v() : this.f48307a.e(pVar);
        }
        return pVar.R(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f48307a.equals(sVar.f48307a) && this.f48308b.equals(sVar.f48308b);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = r.f48306a[((j$.time.temporal.a) pVar).ordinal()];
        B b7 = this.f48308b;
        k kVar = this.f48307a;
        if (i7 != 1) {
            return i7 != 2 ? kVar.f(pVar) : b7.Y();
        }
        return kVar.X(b7);
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return super.h(pVar);
        }
        int i7 = r.f48306a[((j$.time.temporal.a) pVar).ordinal()];
        if (i7 != 1) {
            return i7 != 2 ? this.f48307a.h(pVar) : this.f48308b.Y();
        }
        throw new j$.time.temporal.t("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    public final int hashCode() {
        return this.f48307a.hashCode() ^ this.f48308b.hashCode();
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(i iVar) {
        return R(this.f48307a.l0(iVar), this.f48308b);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (s) pVar.J(this, j7);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i7 = r.f48306a[aVar.ordinal()];
        B b7 = this.f48308b;
        k kVar = this.f48307a;
        if (i7 != 1) {
            return i7 != 2 ? R(kVar.l(j7, pVar), b7) : R(kVar, B.b0(aVar.Y(j7)));
        }
        return x(Instant.ofEpochSecond(j7, kVar.Y()), b7);
    }

    public final String toString() {
        return this.f48307a.toString() + this.f48308b.toString();
    }

    public final B w() {
        return this.f48308b;
    }

    final void writeExternal(ObjectOutput objectOutput) {
        this.f48307a.n0(objectOutput);
        this.f48308b.e0(objectOutput);
    }
}
