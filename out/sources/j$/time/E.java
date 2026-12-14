package j$.time;

import j$.time.chrono.InterfaceC0886b;
import j$.time.chrono.InterfaceC0889e;
import j$.time.chrono.InterfaceC0894j;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class E implements j$.time.temporal.l, InterfaceC0894j, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f48152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f48153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A f48154c;

    private E(k kVar, A a7, B b7) {
        this.f48152a = kVar;
        this.f48153b = b7;
        this.f48154c = a7;
    }

    public static E H(k kVar, A a7, B b7) {
        Objects.requireNonNull(kVar, "localDateTime");
        Objects.requireNonNull(a7, "zone");
        if (a7 instanceof B) {
            return new E(kVar, a7, (B) a7);
        }
        j$.time.zone.f fVarV = a7.v();
        List listG = fVarV.g(kVar);
        if (listG.size() == 1) {
            b7 = (B) listG.get(0);
        } else if (listG.size() == 0) {
            j$.time.zone.b bVarF = fVarV.f(kVar);
            kVar = kVar.h0(bVarF.x().getSeconds());
            b7 = bVarF.H();
        } else if (b7 == null || !listG.contains(b7)) {
            b7 = (B) listG.get(0);
            Objects.requireNonNull(b7, "offset");
        }
        return new E(kVar, a7, b7);
    }

    static E K(ObjectInput objectInput) throws IOException {
        k kVar = k.f48286c;
        i iVar = i.f48280d;
        k kVarE0 = k.e0(i.e0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), m.i0(objectInput));
        B bD0 = B.d0(objectInput);
        A a7 = (A) v.a(objectInput);
        Objects.requireNonNull(a7, "zone");
        if (!(a7 instanceof B) || bD0.equals(a7)) {
            return new E(kVarE0, a7, bD0);
        }
        throw new IllegalArgumentException("ZoneId must match ZoneOffset");
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private static E v(long j7, int i7, A a7) {
        B bD = a7.v().d(Instant.ofEpochSecond(j7, i7));
        return new E(k.f0(j7, i7, bD), a7, bD);
    }

    private Object writeReplace() {
        return new v((byte) 6, this);
    }

    public static E x(Instant instant, A a7) {
        Objects.requireNonNull(instant, "instant");
        return v(instant.getEpochSecond(), instant.getNano(), a7);
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final A E() {
        return this.f48154c;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final E m(long j7, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (E) temporalUnit.x(this, j7);
        }
        boolean zN = temporalUnit.n();
        B b7 = this.f48153b;
        A a7 = this.f48154c;
        k kVar = this.f48152a;
        if (zN) {
            return H(kVar.m(j7, temporalUnit), a7, b7);
        }
        k kVarM = kVar.m(j7, temporalUnit);
        Objects.requireNonNull(kVarM, "localDateTime");
        Objects.requireNonNull(b7, "offset");
        Objects.requireNonNull(a7, "zone");
        return a7.v().g(kVarM).contains(b7) ? new E(kVarM, a7, b7) : v(kVarM.X(b7), kVarM.Y(), a7);
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final InterfaceC0889e P() {
        return this.f48152a;
    }

    public final k R() {
        return this.f48152a;
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final E i(j$.time.temporal.n nVar) {
        boolean z6 = nVar instanceof i;
        B b7 = this.f48153b;
        k kVar = this.f48152a;
        A a7 = this.f48154c;
        if (z6) {
            return H(k.e0((i) nVar, kVar.j()), a7, b7);
        }
        if (nVar instanceof m) {
            return H(k.e0(kVar.j0(), (m) nVar), a7, b7);
        }
        if (nVar instanceof k) {
            return H((k) nVar, a7, b7);
        }
        if (nVar instanceof s) {
            s sVar = (s) nVar;
            return H(sVar.K(), a7, sVar.w());
        }
        if (nVar instanceof Instant) {
            Instant instant = (Instant) nVar;
            return v(instant.getEpochSecond(), instant.getNano(), a7);
        }
        if (!(nVar instanceof B)) {
            return (E) nVar.c(this);
        }
        B b8 = (B) nVar;
        return (b8.equals(b7) || !a7.v().g(kVar).contains(b8)) ? this : new E(kVar, a7, b8);
    }

    final void Z(DataOutput dataOutput) {
        this.f48152a.n0(dataOutput);
        this.f48153b.e0(dataOutput);
        this.f48154c.K(dataOutput);
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final InterfaceC0894j a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        return sVar == j$.time.temporal.r.b() ? this.f48152a.j0() : super.b(sVar);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        return (pVar instanceof j$.time.temporal.a) || (pVar != null && pVar.H(this));
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) ? pVar.v() : this.f48152a.e(pVar);
        }
        return pVar.R(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e7 = (E) obj;
        return this.f48152a.equals(e7.f48152a) && this.f48153b.equals(e7.f48153b) && this.f48154c.equals(e7.f48154c);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = D.f48148a[((j$.time.temporal.a) pVar).ordinal()];
        if (i7 != 1) {
            return i7 != 2 ? this.f48152a.f(pVar) : this.f48153b.Y();
        }
        return V();
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return super.h(pVar);
        }
        int i7 = D.f48148a[((j$.time.temporal.a) pVar).ordinal()];
        if (i7 != 1) {
            return i7 != 2 ? this.f48152a.h(pVar) : this.f48153b.Y();
        }
        throw new j$.time.temporal.t("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    public final int hashCode() {
        return (this.f48152a.hashCode() ^ this.f48153b.hashCode()) ^ Integer.rotateLeft(this.f48154c.hashCode(), 3);
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final m j() {
        return this.f48152a.j();
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final InterfaceC0886b k() {
        return this.f48152a.j0();
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (E) pVar.J(this, j7);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i7 = D.f48148a[aVar.ordinal()];
        k kVar = this.f48152a;
        A a7 = this.f48154c;
        if (i7 == 1) {
            return v(j7, kVar.Y(), a7);
        }
        B b7 = this.f48153b;
        if (i7 != 2) {
            return H(kVar.l(j7, pVar), a7, b7);
        }
        B bB0 = B.b0(aVar.Y(j7));
        return (bB0.equals(b7) || !a7.v().g(kVar).contains(bB0)) ? this : new E(kVar, a7, bB0);
    }

    public final String toString() {
        String string = this.f48152a.toString();
        B b7 = this.f48153b;
        String str = string + b7.toString();
        A a7 = this.f48154c;
        if (b7 == a7) {
            return str;
        }
        return str + "[" + a7.toString() + "]";
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final B w() {
        return this.f48153b;
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final InterfaceC0894j y(A a7) {
        Objects.requireNonNull(a7, "zone");
        return this.f48154c.equals(a7) ? this : H(this.f48152a, a7, this.f48153b);
    }
}
