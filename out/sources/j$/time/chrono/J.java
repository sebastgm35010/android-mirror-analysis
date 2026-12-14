package j$.time.chrono;

import j$.time.AbstractC0896d;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends AbstractC0888d {
    private static final long serialVersionUID = -8722293800195731463L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient j$.time.i f48170a;

    J(j$.time.i iVar) {
        Objects.requireNonNull(iVar, "isoDate");
        this.f48170a = iVar;
    }

    private int R() {
        return this.f48170a.a0() + 543;
    }

    private J Z(j$.time.i iVar) {
        return iVar.equals(this.f48170a) ? this : new J(iVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 8, this);
    }

    @Override // j$.time.chrono.AbstractC0888d
    final InterfaceC0886b H(long j7) {
        return Z(this.f48170a.j0(j7));
    }

    @Override // j$.time.chrono.AbstractC0888d
    final InterfaceC0886b J(long j7) {
        return Z(this.f48170a.k0(j7));
    }

    @Override // j$.time.chrono.AbstractC0888d
    /* JADX INFO: renamed from: K */
    public final InterfaceC0886b i(j$.time.temporal.n nVar) {
        return (J) super.i(nVar);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final long M() {
        return this.f48170a.M();
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final InterfaceC0889e S(j$.time.m mVar) {
        return C0891g.x(this, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final J l(long j7, j$.time.temporal.p pVar) {
        int iA;
        int i7;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (J) super.l(j7, pVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        if (f(aVar) == j7) {
            return this;
        }
        int[] iArr = I.f48169a;
        int i8 = iArr[aVar.ordinal()];
        j$.time.i iVar = this.f48170a;
        if (i8 == 4) {
            iA = H.f48168d.x(aVar).a(j7, aVar);
            i7 = iArr[aVar.ordinal()];
            if (i7 != 4) {
                if (R() < 1) {
                    iA = 1 - iA;
                }
                return Z(iVar.p0(iA - 543));
            }
            if (i7 != 6) {
                return Z(iVar.p0(iA - 543));
            }
            if (i7 == 7) {
                return Z(iVar.p0((-542) - R()));
            }
        } else {
            if (i8 == 5) {
                H.f48168d.x(aVar).b(j7, aVar);
                return Z(iVar.j0(j7 - (((((long) R()) * 12) + ((long) iVar.Z())) - 1)));
            }
            if (i8 == 6 || i8 == 7) {
                iA = H.f48168d.x(aVar).a(j7, aVar);
                i7 = iArr[aVar.ordinal()];
                if (i7 != 4) {
                    if (R() < 1) {
                        iA = 1 - iA;
                    }
                    return Z(iVar.p0(iA - 543));
                }
                if (i7 != 6) {
                    return Z(iVar.p0(iA - 543));
                }
                if (i7 == 7) {
                    return Z(iVar.p0((-542) - R()));
                }
            }
        }
        return Z(iVar.l(j7, pVar));
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final InterfaceC0886b a(long j7, TemporalUnit temporalUnit) {
        return (J) super.a(j7, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return (J) super.a(j7, temporalUnit);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.R(this);
        }
        if (!d(pVar)) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i7 = I.f48169a[aVar.ordinal()];
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            return this.f48170a.e(pVar);
        }
        if (i7 != 4) {
            return H.f48168d.x(aVar);
        }
        j$.time.temporal.u uVarV = j$.time.temporal.a.YEAR.v();
        return j$.time.temporal.u.j(1L, R() <= 0 ? (-(uVarV.e() + 543)) + 1 : 543 + uVarV.d());
    }

    @Override // j$.time.chrono.AbstractC0888d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J) {
            return this.f48170a.equals(((J) obj).f48170a);
        }
        return false;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = I.f48169a[((j$.time.temporal.a) pVar).ordinal()];
        if (i7 == 4) {
            int iR = R();
            if (iR < 1) {
                iR = 1 - iR;
            }
            return iR;
        }
        j$.time.i iVar = this.f48170a;
        if (i7 == 5) {
            return ((((long) R()) * 12) + ((long) iVar.Z())) - 1;
        }
        if (i7 == 6) {
            return R();
        }
        if (i7 != 7) {
            return iVar.f(pVar);
        }
        return R() < 1 ? 0 : 1;
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final m g() {
        return H.f48168d;
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b
    public final int hashCode() {
        H.f48168d.getClass();
        return this.f48170a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(j$.time.i iVar) {
        return (J) super.i(iVar);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b, j$.time.temporal.l
    public final InterfaceC0886b m(long j7, TemporalUnit temporalUnit) {
        return (J) super.m(j7, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l
    public final j$.time.temporal.l m(long j7, TemporalUnit temporalUnit) {
        return (J) super.m(j7, temporalUnit);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final n p() {
        return R() >= 1 ? K.BE : K.BEFORE_BE;
    }

    @Override // j$.time.chrono.AbstractC0888d
    final InterfaceC0886b x(long j7) {
        return Z(this.f48170a.i0(j7));
    }
}
