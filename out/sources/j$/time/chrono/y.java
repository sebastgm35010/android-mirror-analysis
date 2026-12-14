package j$.time.chrono;

import j$.time.AbstractC0896d;
import j$.time.C0884c;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends AbstractC0888d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final j$.time.i f48213d = j$.time.i.e0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient j$.time.i f48214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient z f48215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient int f48216c;

    y(j$.time.i iVar) {
        if (iVar.b0(f48213d)) {
            throw new C0884c("JapaneseDate before Meiji 6 is not supported");
        }
        z zVarO = z.o(iVar);
        this.f48215b = zVarO;
        this.f48216c = (iVar.a0() - zVarO.r().a0()) + 1;
        this.f48214a = iVar;
    }

    private y Y(j$.time.i iVar) {
        return iVar.equals(this.f48214a) ? this : new y(iVar);
    }

    private y Z(z zVar, int i7) {
        w.f48211d.getClass();
        if (!(zVar instanceof z)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int iA0 = (zVar.r().a0() + i7) - 1;
        if (i7 != 1 && (iA0 < -999999999 || iA0 > 999999999 || iA0 < zVar.r().a0() || zVar != z.o(j$.time.i.e0(iA0, 1, 1)))) {
            throw new C0884c("Invalid yearOfEra value");
        }
        return Y(this.f48214a.p0(iA0));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 4, this);
    }

    @Override // j$.time.chrono.AbstractC0888d
    final InterfaceC0886b H(long j7) {
        return Y(this.f48214a.j0(j7));
    }

    @Override // j$.time.chrono.AbstractC0888d
    final InterfaceC0886b J(long j7) {
        return Y(this.f48214a.k0(j7));
    }

    @Override // j$.time.chrono.AbstractC0888d
    /* JADX INFO: renamed from: K */
    public final InterfaceC0886b i(j$.time.temporal.n nVar) {
        return (y) super.i(nVar);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final long M() {
        return this.f48214a.M();
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final y l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (y) super.l(j7, pVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        if (f(aVar) == j7) {
            return this;
        }
        int[] iArr = x.f48212a;
        int i7 = iArr[aVar.ordinal()];
        j$.time.i iVar = this.f48214a;
        if (i7 == 3 || i7 == 8 || i7 == 9) {
            int iA = w.f48211d.x(aVar).a(j7, aVar);
            int i8 = iArr[aVar.ordinal()];
            if (i8 == 3) {
                return Z(this.f48215b, iA);
            }
            if (i8 == 8) {
                return Z(z.t(iA), this.f48216c);
            }
            if (i8 == 9) {
                return Y(iVar.p0(iA));
            }
        }
        return Y(iVar.l(j7, pVar));
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final InterfaceC0889e S(j$.time.m mVar) {
        return C0891g.x(this, mVar);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final InterfaceC0886b a(long j7, TemporalUnit temporalUnit) {
        return (y) super.a(j7, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return (y) super.a(j7, temporalUnit);
    }

    @Override // j$.time.chrono.InterfaceC0886b, j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (pVar instanceof j$.time.temporal.a) {
            return pVar.n();
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        int iD0;
        long jA0;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.R(this);
        }
        if (!d(pVar)) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i7 = x.f48212a[aVar.ordinal()];
        j$.time.i iVar = this.f48214a;
        if (i7 != 1) {
            z zVar = this.f48215b;
            if (i7 == 2) {
                z zVarS = zVar.s();
                if (zVarS == null || zVarS.r().a0() != iVar.a0()) {
                    iD0 = iVar.c0() ? 366 : 365;
                } else {
                    iD0 = zVarS.r().Y() - 1;
                }
                if (this.f48216c == 1) {
                    iD0 -= zVar.r().Y() - 1;
                }
            } else {
                if (i7 != 3) {
                    return w.f48211d.x(aVar);
                }
                int iA0 = zVar.r().a0();
                z zVarS2 = zVar.s();
                jA0 = zVarS2 != null ? (zVarS2.r().a0() - iA0) + 1 : 999999999 - iA0;
            }
            return j$.time.temporal.u.j(1L, jA0);
        }
        iD0 = iVar.d0();
        jA0 = iD0;
        return j$.time.temporal.u.j(1L, jA0);
    }

    @Override // j$.time.chrono.AbstractC0888d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.f48214a.equals(((y) obj).f48214a);
        }
        return false;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = x.f48212a[((j$.time.temporal.a) pVar).ordinal()];
        int i8 = this.f48216c;
        z zVar = this.f48215b;
        j$.time.i iVar = this.f48214a;
        switch (i7) {
            case 2:
                return i8 == 1 ? (iVar.Y() - zVar.r().Y()) + 1 : iVar.Y();
            case 3:
                return i8;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
            case 8:
                return zVar.n();
            default:
                return iVar.f(pVar);
        }
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final m g() {
        return w.f48211d;
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b
    public final int hashCode() {
        w.f48211d.getClass();
        return this.f48214a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(j$.time.i iVar) {
        return (y) super.i(iVar);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b, j$.time.temporal.l
    public final InterfaceC0886b m(long j7, TemporalUnit temporalUnit) {
        return (y) super.m(j7, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l
    public final j$.time.temporal.l m(long j7, TemporalUnit temporalUnit) {
        return (y) super.m(j7, temporalUnit);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final n p() {
        return this.f48215b;
    }

    @Override // j$.time.chrono.AbstractC0888d
    final InterfaceC0886b x(long j7) {
        return Y(this.f48214a.i0(j7));
    }
}
