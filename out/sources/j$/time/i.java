package j$.time;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import j$.time.chrono.InterfaceC0886b;
import j$.time.chrono.InterfaceC0889e;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements j$.time.temporal.l, j$.time.temporal.n, InterfaceC0886b, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f48280d = e0(-999999999, 1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f48281e = e0(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final short f48283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f48284c;

    static {
        e0(1970, 1, 1);
    }

    private i(int i7, int i8, int i9) {
        this.f48282a = i7;
        this.f48283b = (short) i8;
        this.f48284c = (short) i9;
    }

    public static i H(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        i iVar = (i) mVar.b(j$.time.temporal.r.b());
        if (iVar != null) {
            return iVar;
        }
        throw new C0884c("Unable to obtain LocalDate from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName());
    }

    private int J(j$.time.temporal.p pVar) {
        int i7;
        int i8 = h.f48278a[((j$.time.temporal.a) pVar).ordinal()];
        short s6 = this.f48284c;
        int i9 = this.f48282a;
        switch (i8) {
            case 1:
                return s6;
            case 2:
                return Y();
            case 3:
                i7 = (s6 - 1) / 7;
                break;
            case 4:
                return i9 >= 1 ? i9 : 1 - i9;
            case 5:
                return R().n();
            case 6:
                i7 = (s6 - 1) % 7;
                break;
            case 7:
                return ((Y() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.t("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((Y() - 1) / 7) + 1;
            case 10:
                return this.f48283b;
            case 11:
                throw new j$.time.temporal.t("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return i9;
            case 13:
                return i9 >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        return i7 + 1;
    }

    public static i e0(int i7, int i8, int i9) {
        j$.time.temporal.a.YEAR.Z(i7);
        j$.time.temporal.a.MONTH_OF_YEAR.Z(i8);
        j$.time.temporal.a.DAY_OF_MONTH.Z(i9);
        return x(i7, i8, i9);
    }

    public static i f0(int i7, o oVar, int i8) {
        j$.time.temporal.a.YEAR.Z(i7);
        Objects.requireNonNull(oVar, "month");
        j$.time.temporal.a.DAY_OF_MONTH.Z(i8);
        return x(i7, oVar.n(), i8);
    }

    public static i g0(long j7) {
        long j8;
        j$.time.temporal.a.EPOCH_DAY.Z(j7);
        long j9 = 719468 + j7;
        if (j9 < 0) {
            long j10 = ((j7 + 719469) / 146097) - 1;
            j8 = j10 * 400;
            j9 += (-j10) * 146097;
        } else {
            j8 = 0;
        }
        long j11 = ((j9 * 400) + 591) / 146097;
        long j12 = j9 - ((j11 / 400) + (((j11 / 4) + (j11 * 365)) - (j11 / 100)));
        if (j12 < 0) {
            j11--;
            j12 = j9 - ((j11 / 400) + (((j11 / 4) + (365 * j11)) - (j11 / 100)));
        }
        int i7 = (int) j12;
        int i8 = ((i7 * 5) + 2) / 153;
        return new i(j$.time.temporal.a.YEAR.Y(j11 + j8 + ((long) (i8 / 10))), ((i8 + 2) % 12) + 1, (i7 - (((i8 * 306) + 5) / 10)) + 1);
    }

    private static i l0(int i7, int i8, int i9) {
        int i10;
        if (i8 != 2) {
            if (i8 == 4 || i8 == 6 || i8 == 9 || i8 == 11) {
                i10 = 30;
            }
            return new i(i7, i8, i9);
        }
        j$.time.chrono.t.f48208d.getClass();
        i10 = j$.time.chrono.t.x((long) i7) ? 29 : 28;
        i9 = Math.min(i9, i10);
        return new i(i7, i8, i9);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new v((byte) 3, this);
    }

    private static i x(int i7, int i8, int i9) {
        int i10 = 28;
        if (i9 > 28) {
            if (i8 != 2) {
                i10 = (i8 == 4 || i8 == 6 || i8 == 9 || i8 == 11) ? 30 : 31;
            } else {
                j$.time.chrono.t.f48208d.getClass();
                if (j$.time.chrono.t.x(i7)) {
                    i10 = 29;
                }
            }
            if (i9 > i10) {
                if (i9 == 29) {
                    throw new C0884c("Invalid date 'February 29' as '" + i7 + "' is not a leap year");
                }
                throw new C0884c("Invalid date '" + o.J(i8).name() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i9 + "'");
            }
        }
        return new i(i7, i8, i9);
    }

    @Override // j$.time.chrono.InterfaceC0886b, java.lang.Comparable
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC0886b interfaceC0886b) {
        return interfaceC0886b instanceof i ? v((i) interfaceC0886b) : super.compareTo(interfaceC0886b);
    }

    public final int K() {
        return this.f48284c;
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final long M() {
        long j7;
        long j8 = this.f48282a;
        long j9 = this.f48283b;
        long j10 = 365 * j8;
        if (j8 >= 0) {
            j7 = ((j8 + 399) / 400) + (((3 + j8) / 4) - ((99 + j8) / 100)) + j10;
        } else {
            j7 = j10 - ((j8 / (-400)) + ((j8 / (-4)) - (j8 / (-100))));
        }
        long j11 = (((367 * j9) - 362) / 12) + j7 + ((long) (this.f48284c - 1));
        if (j9 > 2) {
            j11 = !c0() ? j11 - 2 : j11 - 1;
        }
        return j11 - 719528;
    }

    public final EnumC0897e R() {
        return EnumC0897e.v(((int) Math.floorMod(M() + 3, 7)) + 1);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final InterfaceC0889e S(m mVar) {
        return k.e0(this, mVar);
    }

    public final int Y() {
        return (o.J(this.f48283b).v(c0()) + this.f48284c) - 1;
    }

    public final int Z() {
        return this.f48283b;
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    public final int a0() {
        return this.f48282a;
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        return sVar == j$.time.temporal.r.b() ? this : super.b(sVar);
    }

    public final boolean b0(i iVar) {
        if (iVar instanceof i) {
            return v(iVar) < 0;
        }
        return M() < iVar.M();
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return super.c(lVar);
    }

    public final boolean c0() {
        j$.time.chrono.t tVar = j$.time.chrono.t.f48208d;
        long j7 = this.f48282a;
        tVar.getClass();
        return j$.time.chrono.t.x(j7);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        return super.d(pVar);
    }

    public final int d0() {
        short s6 = this.f48283b;
        if (s6 != 2) {
            return (s6 == 4 || s6 == 6 || s6 == 9 || s6 == 11) ? 30 : 31;
        }
        return c0() ? 29 : 28;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        int iD0;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.R(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        if (!aVar.n()) {
            throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
        int i7 = h.f48278a[aVar.ordinal()];
        if (i7 == 1) {
            iD0 = d0();
        } else {
            if (i7 != 2) {
                if (i7 == 3) {
                    return j$.time.temporal.u.j(1L, (o.J(this.f48283b) != o.FEBRUARY || c0()) ? 5L : 4L);
                }
                if (i7 != 4) {
                    return pVar.v();
                }
                return j$.time.temporal.u.j(1L, this.f48282a <= 0 ? com.google.android.exoplayer2.C.NANOS_PER_SECOND : 999999999L);
            }
            iD0 = c0() ? 366 : 365;
        }
        return j$.time.temporal.u.j(1L, iD0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && v((i) obj) == 0;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        if (pVar == j$.time.temporal.a.EPOCH_DAY) {
            return M();
        }
        return pVar == j$.time.temporal.a.PROLEPTIC_MONTH ? ((((long) this.f48282a) * 12) + ((long) this.f48283b)) - 1 : J(pVar);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final j$.time.chrono.m g() {
        return j$.time.chrono.t.f48208d;
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? J(pVar) : super.h(pVar);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final i m(long j7, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (i) temporalUnit.x(this, j7);
        }
        switch (h.f48279b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return i0(j7);
            case 2:
                return i0(Math.multiplyExact(j7, 7));
            case 3:
                return j0(j7);
            case 4:
                return k0(j7);
            case 5:
                return k0(Math.multiplyExact(j7, 10));
            case 6:
                return k0(Math.multiplyExact(j7, 100));
            case 7:
                return k0(Math.multiplyExact(j7, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return l(Math.addExact(f(aVar), j7), aVar);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final int hashCode() {
        int i7 = this.f48282a;
        return (((i7 << 11) + (this.f48283b << 6)) + this.f48284c) ^ (i7 & (-2048));
    }

    public final i i0(long j7) {
        if (j7 == 0) {
            return this;
        }
        long j8 = ((long) this.f48284c) + j7;
        if (j8 > 0) {
            short s6 = this.f48283b;
            int i7 = this.f48282a;
            if (j8 <= 28) {
                return new i(i7, s6, (int) j8);
            }
            if (j8 <= 59) {
                long jD0 = d0();
                if (j8 <= jD0) {
                    return new i(i7, s6, (int) j8);
                }
                if (s6 < 12) {
                    return new i(i7, s6 + 1, (int) (j8 - jD0));
                }
                int i8 = i7 + 1;
                j$.time.temporal.a.YEAR.Z(i8);
                return new i(i8, 1, (int) (j8 - jD0));
            }
        }
        return g0(Math.addExact(M(), j7));
    }

    public final i j0(long j7) {
        if (j7 == 0) {
            return this;
        }
        long j8 = (((long) this.f48282a) * 12) + ((long) (this.f48283b - 1)) + j7;
        long j9 = 12;
        return l0(j$.time.temporal.a.YEAR.Y(Math.floorDiv(j8, j9)), ((int) Math.floorMod(j8, j9)) + 1, this.f48284c);
    }

    public final i k0(long j7) {
        return j7 == 0 ? this : l0(j$.time.temporal.a.YEAR.Y(((long) this.f48282a) + j7), this.f48283b, this.f48284c);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final i l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (i) pVar.J(this, j7);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.Z(j7);
        int i7 = h.f48278a[aVar.ordinal()];
        short s6 = this.f48284c;
        short s7 = this.f48283b;
        int i8 = this.f48282a;
        switch (i7) {
            case 1:
                int i9 = (int) j7;
                return s6 == i9 ? this : e0(i8, s7, i9);
            case 2:
                return o0((int) j7);
            case 3:
                return i0(Math.multiplyExact(j7 - f(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH), 7));
            case 4:
                if (i8 < 1) {
                    j7 = 1 - j7;
                }
                return p0((int) j7);
            case 5:
                return i0(j7 - ((long) R().n()));
            case 6:
                return i0(j7 - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return i0(j7 - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return g0(j7);
            case 9:
                return i0(Math.multiplyExact(j7 - f(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR), 7));
            case 10:
                int i10 = (int) j7;
                if (s7 == i10) {
                    return this;
                }
                j$.time.temporal.a.MONTH_OF_YEAR.Z(i10);
                return l0(i8, i10, s6);
            case 11:
                return j0(j7 - (((((long) i8) * 12) + ((long) s7)) - 1));
            case 12:
                return p0((int) j7);
            case 13:
                return f(j$.time.temporal.a.ERA) == j7 ? this : p0(1 - i8);
            default:
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public final i i(j$.time.temporal.n nVar) {
        return nVar instanceof i ? (i) nVar : (i) nVar.c(this);
    }

    public final i o0(int i7) {
        if (Y() == i7) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int i8 = this.f48282a;
        long j7 = i8;
        aVar.Z(j7);
        j$.time.temporal.a.DAY_OF_YEAR.Z(i7);
        j$.time.chrono.t.f48208d.getClass();
        boolean zX = j$.time.chrono.t.x(j7);
        if (i7 == 366 && !zX) {
            throw new C0884c("Invalid date 'DayOfYear 366' as '" + i8 + "' is not a leap year");
        }
        o oVarJ = o.J(((i7 - 1) / 31) + 1);
        if (i7 > (oVarJ.x(zX) + oVarJ.v(zX)) - 1) {
            oVarJ = oVarJ.K();
        }
        return new i(i8, oVarJ.n(), (i7 - oVarJ.v(zX)) + 1);
    }

    public final i p0(int i7) {
        if (this.f48282a == i7) {
            return this;
        }
        j$.time.temporal.a.YEAR.Z(i7);
        return l0(i7, this.f48283b, this.f48284c);
    }

    final void q0(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.f48282a);
        dataOutput.writeByte(this.f48283b);
        dataOutput.writeByte(this.f48284c);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final String toString() {
        int i7;
        int i8 = this.f48282a;
        int iAbs = Math.abs(i8);
        StringBuilder sb = new StringBuilder(10);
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
            if (i8 > 9999) {
                sb.append('+');
            }
            sb.append(i8);
        }
        short s6 = this.f48283b;
        sb.append(s6 < 10 ? "-0" : "-");
        sb.append((int) s6);
        short s7 = this.f48284c;
        sb.append(s7 < 10 ? "-0" : "-");
        sb.append((int) s7);
        return sb.toString();
    }

    final int v(i iVar) {
        int i7 = this.f48282a - iVar.f48282a;
        if (i7 != 0) {
            return i7;
        }
        int i8 = this.f48283b - iVar.f48283b;
        return i8 == 0 ? this.f48284c - iVar.f48284c : i8;
    }
}
