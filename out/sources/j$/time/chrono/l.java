package j$.time.chrono;

import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class l implements InterfaceC0894j, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient C0891g f48186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient j$.time.B f48187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient j$.time.A f48188c;

    private l(j$.time.A a7, j$.time.B b7, C0891g c0891g) {
        Objects.requireNonNull(c0891g, "dateTime");
        this.f48186a = c0891g;
        Objects.requireNonNull(b7, "offset");
        this.f48187b = b7;
        Objects.requireNonNull(a7, "zone");
        this.f48188c = a7;
    }

    static l H(m mVar, Instant instant, j$.time.A a7) {
        j$.time.B bD = a7.v().d(instant);
        Objects.requireNonNull(bD, "offset");
        return new l(a7, bD, (C0891g) mVar.s(j$.time.k.f0(instant.getEpochSecond(), instant.getNano(), bD)));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    static l v(m mVar, j$.time.temporal.l lVar) {
        l lVar2 = (l) lVar;
        AbstractC0885a abstractC0885a = (AbstractC0885a) mVar;
        if (abstractC0885a.equals(lVar2.g())) {
            return lVar2;
        }
        throw new ClassCastException("Chronology mismatch, required: " + abstractC0885a.L() + ", actual: " + lVar2.g().L());
    }

    private Object writeReplace() {
        return new F((byte) 3, this);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    static InterfaceC0894j x(j$.time.A a7, j$.time.B b7, C0891g c0891g) {
        Objects.requireNonNull(c0891g, "localDateTime");
        Objects.requireNonNull(a7, "zone");
        if (a7 instanceof j$.time.B) {
            return new l(a7, (j$.time.B) a7, c0891g);
        }
        j$.time.zone.f fVarV = a7.v();
        j$.time.k kVarX = j$.time.k.x(c0891g);
        List listG = fVarV.g(kVarX);
        if (listG.size() == 1) {
            b7 = (j$.time.B) listG.get(0);
        } else if (listG.size() == 0) {
            j$.time.zone.b bVarF = fVarV.f(kVarX);
            c0891g = c0891g.J(bVarF.x().getSeconds());
            b7 = bVarF.H();
        } else if (b7 == null || !listG.contains(b7)) {
            b7 = (j$.time.B) listG.get(0);
        }
        Objects.requireNonNull(b7, "offset");
        return new l(a7, b7, c0891g);
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final j$.time.A E() {
        return this.f48188c;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0894j m(long j7, TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? i(this.f48186a.m(j7, temporalUnit)) : v(g(), temporalUnit.x(this, j7));
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final InterfaceC0889e P() {
        return this.f48186a;
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        return (pVar instanceof j$.time.temporal.a) || (pVar != null && pVar.H(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0894j) && compareTo((InterfaceC0894j) obj) == 0;
    }

    public final int hashCode() {
        return (this.f48186a.hashCode() ^ this.f48187b.hashCode()) ^ Integer.rotateLeft(this.f48188c.hashCode(), 3);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return v(g(), pVar.J(this, j7));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i7 = AbstractC0895k.f48185a[aVar.ordinal()];
        if (i7 == 1) {
            return m(j7 - V(), ChronoUnit.SECONDS);
        }
        j$.time.A a7 = this.f48188c;
        C0891g c0891g = this.f48186a;
        if (i7 != 2) {
            return x(a7, this.f48187b, c0891g.l(j7, pVar));
        }
        return H(g(), Instant.ofEpochSecond(c0891g.X(j$.time.B.b0(aVar.Y(j7))), c0891g.j().Y()), a7);
    }

    public final String toString() {
        String string = this.f48186a.toString();
        j$.time.B b7 = this.f48187b;
        String str = string + b7.toString();
        j$.time.A a7 = this.f48188c;
        if (b7 == a7) {
            return str;
        }
        return str + "[" + a7.toString() + "]";
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final j$.time.B w() {
        return this.f48187b;
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.f48186a);
        objectOutput.writeObject(this.f48187b);
        objectOutput.writeObject(this.f48188c);
    }

    @Override // j$.time.chrono.InterfaceC0894j
    public final InterfaceC0894j y(j$.time.A a7) {
        return x(a7, this.f48187b, this.f48186a);
    }
}
