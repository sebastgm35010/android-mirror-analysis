package j$.time.chrono;

import j$.time.AbstractC0896d;
import j$.time.temporal.TemporalUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC0888d {
    private static final long serialVersionUID = -5207853542612002020L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient p f48203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f48204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f48205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f48206d;

    private r(p pVar, int i7, int i8, int i9) {
        pVar.R(i7, i8, i9);
        this.f48203a = pVar;
        this.f48204b = i7;
        this.f48205c = i8;
        this.f48206d = i9;
    }

    private r(p pVar, long j7) {
        int[] iArrY = pVar.Y((int) j7);
        this.f48203a = pVar;
        this.f48204b = iArrY[0];
        this.f48205c = iArrY[1];
        this.f48206d = iArrY[2];
    }

    private int R() {
        return this.f48203a.K(this.f48204b, this.f48205c) + this.f48206d;
    }

    static r Y(p pVar, int i7, int i8, int i9) {
        return new r(pVar, i7, i8, i9);
    }

    static r Z(p pVar, long j7) {
        return new r(pVar, j7);
    }

    private r c0(int i7, int i8, int i9) {
        p pVar = this.f48203a;
        int iZ = pVar.Z(i7, i8);
        if (i9 > iZ) {
            i9 = iZ;
        }
        return new r(pVar, i7, i8, i9);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 6, this);
    }

    @Override // j$.time.chrono.AbstractC0888d
    final InterfaceC0886b J(long j7) {
        return j7 == 0 ? this : c0(Math.addExact(this.f48204b, (int) j7), this.f48205c, this.f48206d);
    }

    @Override // j$.time.chrono.AbstractC0888d
    /* JADX INFO: renamed from: K */
    public final InterfaceC0886b i(j$.time.temporal.n nVar) {
        return (r) super.i(nVar);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final long M() {
        return this.f48203a.R(this.f48204b, this.f48205c, this.f48206d);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final InterfaceC0889e S(j$.time.m mVar) {
        return C0891g.x(this, mVar);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final InterfaceC0886b a(long j7, TemporalUnit temporalUnit) {
        return (r) super.a(j7, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return (r) super.a(j7, temporalUnit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0888d
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final r x(long j7) {
        return new r(this.f48203a, M() + j7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0888d
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final r H(long j7) {
        if (j7 == 0) {
            return this;
        }
        long j8 = (((long) this.f48204b) * 12) + ((long) (this.f48205c - 1)) + j7;
        return c0(this.f48203a.H(Math.floorDiv(j8, 12L)), ((int) Math.floorMod(j8, 12L)) + 1, this.f48206d);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final r l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (r) super.l(j7, pVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        p pVar2 = this.f48203a;
        pVar2.c0(aVar).b(j7, aVar);
        int i7 = (int) j7;
        int i8 = q.f48202a[aVar.ordinal()];
        int i9 = this.f48206d;
        int i10 = this.f48205c;
        int i11 = this.f48204b;
        switch (i8) {
            case 1:
                return c0(i11, i10, i7);
            case 2:
                return x(Math.min(i7, pVar2.a0(i11)) - R());
            case 3:
                return x((j7 - f(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return x(j7 - ((long) (((int) Math.floorMod(M() + 3, 7)) + 1)));
            case 5:
                return x(j7 - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return x(j7 - f(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new r(pVar2, j7);
            case 8:
                return x((j7 - f(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return c0(i11, i7, i9);
            case 10:
                return H(j7 - (((((long) i11) * 12) + ((long) i10)) - 1));
            case 11:
                if (i11 < 1) {
                    i7 = 1 - i7;
                }
                return c0(i7, i10, i9);
            case 12:
                return c0(i7, i10, i9);
            case 13:
                return c0(1 - i11, i10, i9);
            default:
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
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
        int i7 = q.f48202a[aVar.ordinal()];
        int i8 = this.f48204b;
        p pVar2 = this.f48203a;
        if (i7 == 1) {
            return j$.time.temporal.u.j(1L, pVar2.Z(i8, this.f48205c));
        }
        if (i7 != 2) {
            return i7 != 3 ? pVar2.c0(aVar) : j$.time.temporal.u.j(1L, 5L);
        }
        return j$.time.temporal.u.j(1L, pVar2.a0(i8));
    }

    @Override // j$.time.chrono.AbstractC0888d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f48204b == rVar.f48204b && this.f48205c == rVar.f48205c && this.f48206d == rVar.f48206d && this.f48203a.equals(rVar.f48203a);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i7 = q.f48202a[((j$.time.temporal.a) pVar).ordinal()];
        int i8 = this.f48205c;
        int i9 = this.f48206d;
        int i10 = this.f48204b;
        switch (i7) {
            case 1:
                return i9;
            case 2:
                return R();
            case 3:
                return ((i9 - 1) / 7) + 1;
            case 4:
                return ((int) Math.floorMod(M() + 3, 7)) + 1;
            case 5:
                return ((i9 - 1) % 7) + 1;
            case 6:
                return ((R() - 1) % 7) + 1;
            case 7:
                return M();
            case 8:
                return ((R() - 1) / 7) + 1;
            case 9:
                return i8;
            case 10:
                return ((((long) i10) * 12) + ((long) i8)) - 1;
            case 11:
                return i10;
            case 12:
                return i10;
            case 13:
                return i10 <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final m g() {
        return this.f48203a;
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b
    public final int hashCode() {
        int iHashCode = this.f48203a.L().hashCode();
        int i7 = this.f48204b;
        return (iHashCode ^ (i7 & (-2048))) ^ (((i7 << 11) + (this.f48205c << 6)) + this.f48206d);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(j$.time.i iVar) {
        return (r) super.i(iVar);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.chrono.InterfaceC0886b, j$.time.temporal.l
    public final InterfaceC0886b m(long j7, TemporalUnit temporalUnit) {
        return (r) super.m(j7, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0888d, j$.time.temporal.l
    public final j$.time.temporal.l m(long j7, TemporalUnit temporalUnit) {
        return (r) super.m(j7, temporalUnit);
    }

    @Override // j$.time.chrono.InterfaceC0886b
    public final n p() {
        return s.AH;
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.f48203a);
        objectOutput.writeInt(h(j$.time.temporal.a.YEAR));
        objectOutput.writeByte(h(j$.time.temporal.a.MONTH_OF_YEAR));
        objectOutput.writeByte(h(j$.time.temporal.a.DAY_OF_MONTH));
    }
}
