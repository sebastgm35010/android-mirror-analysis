package j$.time;

import androidx.exifinterface.media.ExifInterface;
import j$.time.chrono.InterfaceC0886b;
import j$.time.chrono.InterfaceC0889e;
import j$.time.chrono.InterfaceC0894j;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements j$.time.temporal.l, j$.time.temporal.n, InterfaceC0889e, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f48286c = e0(i.f48280d, m.f48292e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f48287d = e0(i.f48281e, m.f48293f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f48288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f48289b;

    private k(i iVar, m mVar) {
        this.f48288a = iVar;
        this.f48289b = mVar;
    }

    public static k d0(int i7) {
        return new k(i.e0(i7, 12, 31), m.a0(0));
    }

    public static k e0(i iVar, m mVar) {
        Objects.requireNonNull(iVar, "date");
        Objects.requireNonNull(mVar, "time");
        return new k(iVar, mVar);
    }

    public static k f0(long j7, int i7, B b7) {
        Objects.requireNonNull(b7, "offset");
        long j8 = i7;
        j$.time.temporal.a.NANO_OF_SECOND.Z(j8);
        long jY = j7 + ((long) b7.Y());
        long j9 = 86400;
        return new k(i.g0(Math.floorDiv(jY, j9)), m.b0((((long) ((int) Math.floorMod(jY, j9))) * com.google.android.exoplayer2.C.NANOS_PER_SECOND) + j8));
    }

    private k i0(i iVar, long j7, long j8, long j9, long j10) {
        long j11 = j7 | j8 | j9 | j10;
        m mVarB0 = this.f48289b;
        if (j11 == 0) {
            return m0(iVar, mVarB0);
        }
        long j12 = j7 / 24;
        long j13 = j12 + (j8 / 1440) + (j9 / 86400) + (j10 / 86400000000000L);
        long j14 = 1;
        long j15 = ((j7 % 24) * 3600000000000L) + ((j8 % 1440) * 60000000000L) + ((j9 % 86400) * com.google.android.exoplayer2.C.NANOS_PER_SECOND) + (j10 % 86400000000000L);
        long jJ0 = mVarB0.j0();
        long j16 = (j15 * j14) + jJ0;
        long jFloorDiv = Math.floorDiv(j16, 86400000000000L) + (j13 * j14);
        long jFloorMod = Math.floorMod(j16, 86400000000000L);
        if (jFloorMod != jJ0) {
            mVarB0 = m.b0(jFloorMod);
        }
        return m0(iVar.i0(jFloorDiv), mVarB0);
    }

    private k m0(i iVar, m mVar) {
        return (this.f48288a == iVar && this.f48289b == mVar) ? this : new k(iVar, mVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private int v(k kVar) {
        int iV = this.f48288a.v(kVar.f48288a);
        return iV == 0 ? this.f48289b.compareTo(kVar.f48289b) : iV;
    }

    private Object writeReplace() {
        return new v((byte) 5, this);
    }

    public static k x(j$.time.temporal.m mVar) {
        if (mVar instanceof k) {
            return (k) mVar;
        }
        if (mVar instanceof E) {
            return ((E) mVar).R();
        }
        if (mVar instanceof s) {
            return ((s) mVar).K();
        }
        try {
            return new k(i.H(mVar), m.H(mVar));
        } catch (C0884c e7) {
            throw new C0884c("Unable to obtain LocalDateTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName(), e7);
        }
    }

    @Override // j$.time.chrono.InterfaceC0889e
    public final InterfaceC0894j C(B b7) {
        return E.H(this, b7, null);
    }

    public final int H() {
        return this.f48288a.K();
    }

    @Override // j$.time.chrono.InterfaceC0889e, java.lang.Comparable
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC0889e interfaceC0889e) {
        return interfaceC0889e instanceof k ? v((k) interfaceC0889e) : super.compareTo(interfaceC0889e);
    }

    public final int J() {
        return this.f48289b.K();
    }

    public final int K() {
        return this.f48289b.R();
    }

    public final int R() {
        return this.f48288a.Z();
    }

    public final int Y() {
        return this.f48289b.Y();
    }

    public final int Z() {
        return this.f48289b.Z();
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final InterfaceC0889e a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    public final int a0() {
        return this.f48288a.a0();
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        return sVar == j$.time.temporal.r.b() ? this.f48288a : super.b(sVar);
    }

    public final boolean b0(k kVar) {
        if (kVar instanceof k) {
            return v(kVar) > 0;
        }
        long jM = this.f48288a.M();
        long jM2 = kVar.f48288a.M();
        return jM > jM2 || (jM == jM2 && this.f48289b.j0() > kVar.f48289b.j0());
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return super.c(lVar);
    }

    public final boolean c0(k kVar) {
        if (kVar instanceof k) {
            return v(kVar) < 0;
        }
        long jM = this.f48288a.M();
        long jM2 = kVar.f48288a.M();
        return jM < jM2 || (jM == jM2 && this.f48289b.j0() < kVar.f48289b.j0());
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
            return ((j$.time.temporal.a) pVar).x() ? this.f48289b.e(pVar) : this.f48288a.e(pVar);
        }
        return pVar.R(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f48288a.equals(kVar.f48288a) && this.f48289b.equals(kVar.f48289b);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).x() ? this.f48289b.f(pVar) : this.f48288a.f(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final k m(long j7, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (k) temporalUnit.x(this, j7);
        }
        int i7 = j.f48285a[((ChronoUnit) temporalUnit).ordinal()];
        m mVar = this.f48289b;
        i iVar = this.f48288a;
        switch (i7) {
            case 1:
                return i0(this.f48288a, 0L, 0L, 0L, j7);
            case 2:
                k kVarM0 = m0(iVar.i0(j7 / 86400000000L), mVar);
                return kVarM0.i0(kVarM0.f48288a, 0L, 0L, 0L, (j7 % 86400000000L) * 1000);
            case 3:
                k kVarM1 = m0(iVar.i0(j7 / 86400000), mVar);
                return kVarM1.i0(kVarM1.f48288a, 0L, 0L, 0L, (j7 % 86400000) * 1000000);
            case 4:
                return h0(j7);
            case 5:
                return i0(this.f48288a, 0L, j7, 0L, 0L);
            case 6:
                return i0(this.f48288a, j7, 0L, 0L, 0L);
            case 7:
                k kVarM2 = m0(iVar.i0(j7 / 256), mVar);
                return kVarM2.i0(kVarM2.f48288a, (j7 % 256) * 12, 0L, 0L, 0L);
            default:
                return m0(iVar.m(j7, temporalUnit), mVar);
        }
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).x() ? this.f48289b.h(pVar) : this.f48288a.h(pVar);
        }
        return super.h(pVar);
    }

    public final k h0(long j7) {
        return i0(this.f48288a, 0L, 0L, j7, 0L);
    }

    public final int hashCode() {
        return this.f48288a.hashCode() ^ this.f48289b.hashCode();
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(i iVar) {
        return m0(iVar, this.f48289b);
    }

    @Override // j$.time.chrono.InterfaceC0889e
    public final m j() {
        return this.f48289b;
    }

    public final i j0() {
        return this.f48288a;
    }

    @Override // j$.time.chrono.InterfaceC0889e
    public final InterfaceC0886b k() {
        return this.f48288a;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final k l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (k) pVar.J(this, j7);
        }
        boolean zX = ((j$.time.temporal.a) pVar).x();
        m mVar = this.f48289b;
        i iVar = this.f48288a;
        return zX ? m0(iVar, mVar.l(j7, pVar)) : m0(iVar.l(j7, pVar), mVar);
    }

    public final k l0(i iVar) {
        return m0(iVar, this.f48289b);
    }

    final void n0(DataOutput dataOutput) throws IOException {
        this.f48288a.q0(dataOutput);
        this.f48289b.n0(dataOutput);
    }

    public final String toString() {
        return this.f48288a.toString() + ExifInterface.GPS_DIRECTION_TRUE + this.f48289b.toString();
    }
}
