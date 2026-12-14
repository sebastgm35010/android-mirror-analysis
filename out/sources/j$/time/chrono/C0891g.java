package j$.time.chrono;

import androidx.exifinterface.media.ExifInterface;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0891g implements InterfaceC0889e, j$.time.temporal.l, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient InterfaceC0886b f48177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient j$.time.m f48178b;

    private C0891g(InterfaceC0886b interfaceC0886b, j$.time.m mVar) {
        Objects.requireNonNull(interfaceC0886b, "date");
        Objects.requireNonNull(mVar, "time");
        this.f48177a = interfaceC0886b;
        this.f48178b = mVar;
    }

    private C0891g K(InterfaceC0886b interfaceC0886b, long j7, long j8, long j9, long j10) {
        long j11 = j7 | j8 | j9 | j10;
        j$.time.m mVarB0 = this.f48178b;
        if (j11 == 0) {
            return Y(interfaceC0886b, mVarB0);
        }
        long j12 = j8 / 1440;
        long j13 = j7 / 24;
        long j14 = (j8 % 1440) * 60000000000L;
        long j15 = ((j7 % 24) * 3600000000000L) + j14 + ((j9 % 86400) * com.google.android.exoplayer2.C.NANOS_PER_SECOND) + (j10 % 86400000000000L);
        long jJ0 = mVarB0.j0();
        long j16 = j15 + jJ0;
        long jFloorDiv = Math.floorDiv(j16, 86400000000000L) + j13 + j12 + (j9 / 86400) + (j10 / 86400000000000L);
        long jFloorMod = Math.floorMod(j16, 86400000000000L);
        if (jFloorMod != jJ0) {
            mVarB0 = j$.time.m.b0(jFloorMod);
        }
        return Y(interfaceC0886b.m(jFloorDiv, (TemporalUnit) ChronoUnit.DAYS), mVarB0);
    }

    private C0891g Y(j$.time.temporal.l lVar, j$.time.m mVar) {
        InterfaceC0886b interfaceC0886b = this.f48177a;
        return (interfaceC0886b == lVar && this.f48178b == mVar) ? this : new C0891g(AbstractC0888d.v(interfaceC0886b.g(), lVar), mVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    static C0891g v(m mVar, j$.time.temporal.l lVar) {
        C0891g c0891g = (C0891g) lVar;
        AbstractC0885a abstractC0885a = (AbstractC0885a) mVar;
        if (abstractC0885a.equals(c0891g.g())) {
            return c0891g;
        }
        throw new ClassCastException("Chronology mismatch, required: " + abstractC0885a.L() + ", actual: " + c0891g.g().L());
    }

    private Object writeReplace() {
        return new F((byte) 2, this);
    }

    static C0891g x(InterfaceC0886b interfaceC0886b, j$.time.m mVar) {
        return new C0891g(interfaceC0886b, mVar);
    }

    @Override // j$.time.chrono.InterfaceC0889e
    public final InterfaceC0894j C(j$.time.B b7) {
        return l.x(b7, null, this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final C0891g m(long j7, TemporalUnit temporalUnit) {
        boolean z6 = temporalUnit instanceof ChronoUnit;
        InterfaceC0886b interfaceC0886b = this.f48177a;
        if (!z6) {
            return v(interfaceC0886b.g(), temporalUnit.x(this, j7));
        }
        int i7 = AbstractC0890f.f48176a[((ChronoUnit) temporalUnit).ordinal()];
        j$.time.m mVar = this.f48178b;
        switch (i7) {
            case 1:
                return K(this.f48177a, 0L, 0L, 0L, j7);
            case 2:
                C0891g c0891gY = Y(interfaceC0886b.m(j7 / 86400000000L, (TemporalUnit) ChronoUnit.DAYS), mVar);
                return c0891gY.K(c0891gY.f48177a, 0L, 0L, 0L, (j7 % 86400000000L) * 1000);
            case 3:
                C0891g c0891gY2 = Y(interfaceC0886b.m(j7 / 86400000, (TemporalUnit) ChronoUnit.DAYS), mVar);
                return c0891gY2.K(c0891gY2.f48177a, 0L, 0L, 0L, (j7 % 86400000) * 1000000);
            case 4:
                return J(j7);
            case 5:
                return K(this.f48177a, 0L, j7, 0L, 0L);
            case 6:
                return K(this.f48177a, j7, 0L, 0L, 0L);
            case 7:
                C0891g c0891gY3 = Y(interfaceC0886b.m(j7 / 256, (TemporalUnit) ChronoUnit.DAYS), mVar);
                return c0891gY3.K(c0891gY3.f48177a, (j7 % 256) * 12, 0L, 0L, 0L);
            default:
                return Y(interfaceC0886b.m(j7, temporalUnit), mVar);
        }
    }

    final C0891g J(long j7) {
        return K(this.f48177a, 0L, 0L, j7, 0L);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C0891g l(long j7, j$.time.temporal.p pVar) {
        boolean z6 = pVar instanceof j$.time.temporal.a;
        InterfaceC0886b interfaceC0886b = this.f48177a;
        if (!z6) {
            return v(interfaceC0886b.g(), pVar.J(this, j7));
        }
        boolean zX = ((j$.time.temporal.a) pVar).x();
        j$.time.m mVar = this.f48178b;
        return zX ? Y(interfaceC0886b, mVar.l(j7, pVar)) : Y(interfaceC0886b.l(j7, pVar), mVar);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar != null && pVar.H(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        return aVar.n() || aVar.x();
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).x() ? this.f48178b.e(pVar) : this.f48177a.e(pVar);
        }
        return pVar.R(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0889e) && compareTo((InterfaceC0889e) obj) == 0;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).x() ? this.f48178b.f(pVar) : this.f48177a.f(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).x() ? this.f48178b.h(pVar) : this.f48177a.h(pVar);
        }
        return e(pVar).a(f(pVar), pVar);
    }

    public final int hashCode() {
        return this.f48177a.hashCode() ^ this.f48178b.hashCode();
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(j$.time.i iVar) {
        return Y(iVar, this.f48178b);
    }

    @Override // j$.time.chrono.InterfaceC0889e
    public final j$.time.m j() {
        return this.f48178b;
    }

    @Override // j$.time.chrono.InterfaceC0889e
    public final InterfaceC0886b k() {
        return this.f48177a;
    }

    public final String toString() {
        return this.f48177a.toString() + ExifInterface.GPS_DIRECTION_TRUE + this.f48178b.toString();
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.f48177a);
        objectOutput.writeObject(this.f48178b);
    }
}
