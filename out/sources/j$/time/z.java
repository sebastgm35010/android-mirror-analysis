package j$.time;

import j$.time.chrono.AbstractC0885a;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements j$.time.temporal.l, j$.time.temporal.n, Comparable, Serializable {
    private static final long serialVersionUID = 4183400860270640070L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48362b;

    static {
        j$.time.format.q qVar = new j$.time.format.q();
        qVar.l(j$.time.temporal.a.YEAR, 4, 10, j$.time.format.x.EXCEEDS_PAD);
        qVar.e('-');
        qVar.k(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        qVar.v();
    }

    private z(int i7, int i8) {
        this.f48361a = i7;
        this.f48362b = i8;
    }

    static z K(DataInput dataInput) throws IOException {
        int i7 = dataInput.readInt();
        byte b7 = dataInput.readByte();
        j$.time.temporal.a.YEAR.Z(i7);
        j$.time.temporal.a.MONTH_OF_YEAR.Z(b7);
        return new z(i7, b7);
    }

    private z R(int i7, int i8) {
        return (this.f48361a == i7 && this.f48362b == i8) ? this : new z(i7, i8);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private long v() {
        return ((((long) this.f48361a) * 12) + ((long) this.f48362b)) - 1;
    }

    private Object writeReplace() {
        return new v((byte) 12, this);
    }

    public final z H(long j7) {
        if (j7 == 0) {
            return this;
        }
        long j8 = (((long) this.f48361a) * 12) + ((long) (this.f48362b - 1)) + j7;
        long j9 = 12;
        return R(j$.time.temporal.a.YEAR.Y(Math.floorDiv(j8, j9)), ((int) Math.floorMod(j8, j9)) + 1);
    }

    public final z J(long j7) {
        return j7 == 0 ? this : R(j$.time.temporal.a.YEAR.Y(((long) this.f48361a) + j7), this.f48362b);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final z l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (z) pVar.J(this, j7);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.Z(j7);
        int i7 = y.f48359a[aVar.ordinal()];
        int i8 = this.f48361a;
        if (i7 == 1) {
            int i9 = (int) j7;
            j$.time.temporal.a.MONTH_OF_YEAR.Z(i9);
            return R(i8, i9);
        }
        if (i7 == 2) {
            return H(j7 - v());
        }
        int i10 = this.f48362b;
        if (i7 == 3) {
            if (i8 < 1) {
                j7 = 1 - j7;
            }
            int i11 = (int) j7;
            j$.time.temporal.a.YEAR.Z(i11);
            return R(i11, i10);
        }
        if (i7 == 4) {
            int i12 = (int) j7;
            j$.time.temporal.a.YEAR.Z(i12);
            return R(i12, i10);
        }
        if (i7 != 5) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        if (f(j$.time.temporal.a.ERA) == j7) {
            return this;
        }
        int i13 = 1 - i8;
        j$.time.temporal.a.YEAR.Z(i13);
        return R(i13, i10);
    }

    final void Z(DataOutput dataOutput) {
        dataOutput.writeInt(this.f48361a);
        dataOutput.writeByte(this.f48362b);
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
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.MONTHS : super.b(sVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        if (!((AbstractC0885a) j$.time.chrono.m.Q(lVar)).equals(j$.time.chrono.t.f48208d)) {
            throw new C0884c("Adjustment only supported on ISO date-time");
        }
        return lVar.l(v(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        z zVar = (z) obj;
        int i7 = this.f48361a - zVar.f48361a;
        return i7 == 0 ? this.f48362b - zVar.f48362b : i7;
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.YEAR || pVar == j$.time.temporal.a.MONTH_OF_YEAR || pVar == j$.time.temporal.a.PROLEPTIC_MONTH || pVar == j$.time.temporal.a.YEAR_OF_ERA || pVar == j$.time.temporal.a.ERA;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.j(1L, this.f48361a <= 0 ? com.google.android.exoplayer2.C.NANOS_PER_SECOND : 999999999L);
        }
        return super.e(pVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f48361a == zVar.f48361a && this.f48362b == zVar.f48362b;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = y.f48359a[((j$.time.temporal.a) pVar).ordinal()];
        if (i7 == 1) {
            return this.f48362b;
        }
        if (i7 == 2) {
            return v();
        }
        int i8 = this.f48361a;
        if (i7 == 3) {
            if (i8 < 1) {
                i8 = 1 - i8;
            }
            return i8;
        }
        if (i7 == 4) {
            return i8;
        }
        if (i7 == 5) {
            return i8 < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return e(pVar).a(f(pVar), pVar);
    }

    public final int hashCode() {
        return (this.f48362b << 27) ^ this.f48361a;
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(i iVar) {
        return (z) iVar.c(this);
    }

    public final String toString() {
        int i7;
        int i8 = this.f48361a;
        int iAbs = Math.abs(i8);
        StringBuilder sb = new StringBuilder(9);
        if (iAbs < 1000) {
            if (i8 < 0) {
                sb.append(i8 + top.canyie.pine.xposed.callbacks.a.PRIORITY_LOWEST);
                i7 = 1;
            } else {
                sb.append(i8 + 10000);
                i7 = 0;
            }
            sb.deleteCharAt(i7);
        } else {
            sb.append(i8);
        }
        int i9 = this.f48362b;
        sb.append(i9 < 10 ? "-0" : "-");
        sb.append(i9);
        return sb.toString();
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final z m(long j7, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (z) temporalUnit.x(this, j7);
        }
        switch (y.f48360b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return H(j7);
            case 2:
                return J(j7);
            case 3:
                return J(Math.multiplyExact(j7, 10));
            case 4:
                return J(Math.multiplyExact(j7, 100));
            case 5:
                return J(Math.multiplyExact(j7, 1000));
            case 6:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return l(Math.addExact(f(aVar), j7), aVar);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + temporalUnit);
        }
    }
}
