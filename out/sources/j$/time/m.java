package j$.time;

import com.blankj.utilcode.constant.CacheConstants;
import com.google.android.exoplayer2.PlaybackException;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements j$.time.temporal.l, j$.time.temporal.n, Comparable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f48292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f48293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f48294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final m[] f48295h = new m[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f48296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f48297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte f48298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f48299d;

    static {
        int i7 = 0;
        while (true) {
            m[] mVarArr = f48295h;
            if (i7 >= mVarArr.length) {
                m mVar = mVarArr[0];
                f48294g = mVar;
                f48292e = mVar;
                f48293f = new m(23, 59, 59, 999999999);
                return;
            }
            mVarArr[i7] = new m(i7, 0, 0, 0);
            i7++;
        }
    }

    private m(int i7, int i8, int i9, int i10) {
        this.f48296a = (byte) i7;
        this.f48297b = (byte) i8;
        this.f48298c = (byte) i9;
        this.f48299d = i10;
    }

    public static m H(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        m mVar2 = (m) mVar.b(j$.time.temporal.r.c());
        if (mVar2 != null) {
            return mVar2;
        }
        throw new C0884c("Unable to obtain LocalTime from TemporalAccessor: " + mVar + " of type " + mVar.getClass().getName());
    }

    private int J(j$.time.temporal.p pVar) {
        int i7 = l.f48290a[((j$.time.temporal.a) pVar).ordinal()];
        byte b7 = this.f48297b;
        int i8 = this.f48299d;
        byte b8 = this.f48296a;
        switch (i7) {
            case 1:
                return i8;
            case 2:
                throw new j$.time.temporal.t("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return i8 / 1000;
            case 4:
                throw new j$.time.temporal.t("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return i8 / PlaybackException.CUSTOM_ERROR_CODE_BASE;
            case 6:
                return (int) (j0() / 1000000);
            case 7:
                return this.f48298c;
            case 8:
                return k0();
            case 9:
                return b7;
            case 10:
                return (b8 * 60) + b7;
            case 11:
                return b8 % 12;
            case 12:
                int i9 = b8 % 12;
                if (i9 % 12 == 0) {
                    return 12;
                }
                return i9;
            case 13:
                return b8;
            case 14:
                if (b8 == 0) {
                    return 24;
                }
                return b8;
            case 15:
                return b8 / 12;
            default:
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
    }

    public static m a0(int i7) {
        j$.time.temporal.a.HOUR_OF_DAY.Z(i7);
        return f48295h[i7];
    }

    public static m b0(long j7) {
        j$.time.temporal.a.NANO_OF_DAY.Z(j7);
        int i7 = (int) (j7 / 3600000000000L);
        long j8 = j7 - (((long) i7) * 3600000000000L);
        int i8 = (int) (j8 / 60000000000L);
        long j9 = j8 - (((long) i8) * 60000000000L);
        int i9 = (int) (j9 / com.google.android.exoplayer2.C.NANOS_PER_SECOND);
        return x(i7, i8, i9, (int) (j9 - (((long) i9) * com.google.android.exoplayer2.C.NANOS_PER_SECOND)));
    }

    public static m c0(long j7) {
        j$.time.temporal.a.SECOND_OF_DAY.Z(j7);
        int i7 = (int) (j7 / 3600);
        long j8 = j7 - ((long) (i7 * CacheConstants.HOUR));
        int i8 = (int) (j8 / 60);
        return x(i7, i8, (int) (j8 - ((long) (i8 * 60))), 0);
    }

    static m i0(DataInput dataInput) throws IOException {
        int i7;
        int i8;
        int i9 = dataInput.readByte();
        int i10 = 0;
        if (i9 < 0) {
            i9 = ~i9;
            i7 = 0;
            i8 = 0;
        } else {
            byte b7 = dataInput.readByte();
            if (b7 < 0) {
                int i11 = ~b7;
                i8 = 0;
                i10 = i11;
                i7 = 0;
            } else {
                byte b8 = dataInput.readByte();
                if (b8 < 0) {
                    i7 = ~b8;
                } else {
                    i10 = dataInput.readInt();
                    i7 = b8;
                }
                i8 = i10;
                i10 = b7;
            }
        }
        j$.time.temporal.a.HOUR_OF_DAY.Z(i9);
        j$.time.temporal.a.MINUTE_OF_HOUR.Z(i10);
        j$.time.temporal.a.SECOND_OF_MINUTE.Z(i7);
        j$.time.temporal.a.NANO_OF_SECOND.Z(i8);
        return x(i9, i10, i7, i8);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new v((byte) 4, this);
    }

    private static m x(int i7, int i8, int i9, int i10) {
        return ((i8 | i9) | i10) == 0 ? f48295h[i7] : new m(i7, i8, i9, i10);
    }

    public final int K() {
        return this.f48296a;
    }

    public final int R() {
        return this.f48297b;
    }

    public final int Y() {
        return this.f48299d;
    }

    public final int Z() {
        return this.f48298c;
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a() || sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.c()) {
            return this;
        }
        if (sVar == j$.time.temporal.r.b()) {
            return null;
        }
        return sVar == j$.time.temporal.r.e() ? ChronoUnit.NANOS : sVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(j0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar.x();
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final m m(long j7, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (m) temporalUnit.x(this, j7);
        }
        switch (l.f48291b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return g0(j7);
            case 2:
                return g0((j7 % 86400000000L) * 1000);
            case 3:
                return g0((j7 % 86400000) * 1000000);
            case 4:
                return h0(j7);
            case 5:
                return f0(j7);
            case 6:
                return e0(j7);
            case 7:
                return e0((j7 % 2) * 12);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        return super.e(pVar);
    }

    public final m e0(long j7) {
        if (j7 == 0) {
            return this;
        }
        return x(((((int) (j7 % 24)) + this.f48296a) + 24) % 24, this.f48297b, this.f48298c, this.f48299d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f48296a == mVar.f48296a && this.f48297b == mVar.f48297b && this.f48298c == mVar.f48298c && this.f48299d == mVar.f48299d;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        if (pVar == j$.time.temporal.a.NANO_OF_DAY) {
            return j0();
        }
        return pVar == j$.time.temporal.a.MICRO_OF_DAY ? j0() / 1000 : J(pVar);
    }

    public final m f0(long j7) {
        if (j7 == 0) {
            return this;
        }
        int i7 = (this.f48296a * 60) + this.f48297b;
        int i8 = ((((int) (j7 % 1440)) + i7) + 1440) % 1440;
        return i7 == i8 ? this : x(i8 / 60, i8 % 60, this.f48298c, this.f48299d);
    }

    public final m g0(long j7) {
        if (j7 == 0) {
            return this;
        }
        long jJ0 = j0();
        long j8 = (((j7 % 86400000000000L) + jJ0) + 86400000000000L) % 86400000000000L;
        return jJ0 == j8 ? this : x((int) (j8 / 3600000000000L), (int) ((j8 / 60000000000L) % 60), (int) ((j8 / com.google.android.exoplayer2.C.NANOS_PER_SECOND) % 60), (int) (j8 % com.google.android.exoplayer2.C.NANOS_PER_SECOND));
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        return pVar instanceof j$.time.temporal.a ? J(pVar) : super.h(pVar);
    }

    public final m h0(long j7) {
        if (j7 == 0) {
            return this;
        }
        int i7 = (this.f48297b * 60) + (this.f48296a * 3600) + this.f48298c;
        int i8 = ((((int) (j7 % 86400)) + i7) + 86400) % 86400;
        return i7 == i8 ? this : x(i8 / CacheConstants.HOUR, (i8 / 60) % 60, i8 % 60, this.f48299d);
    }

    public final int hashCode() {
        long jJ0 = j0();
        return (int) (jJ0 ^ (jJ0 >>> 32));
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(i iVar) {
        boolean z6 = iVar instanceof m;
        Object objC = iVar;
        if (!z6) {
            objC = iVar.c(this);
        }
        return (m) objC;
    }

    public final long j0() {
        return (((long) this.f48298c) * com.google.android.exoplayer2.C.NANOS_PER_SECOND) + (((long) this.f48297b) * 60000000000L) + (((long) this.f48296a) * 3600000000000L) + ((long) this.f48299d);
    }

    public final int k0() {
        return (this.f48297b * 60) + (this.f48296a * 3600) + this.f48298c;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final m l(long j7, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (m) pVar.J(this, j7);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.Z(j7);
        int i7 = l.f48290a[aVar.ordinal()];
        byte b7 = this.f48297b;
        byte b8 = this.f48298c;
        int i8 = this.f48299d;
        byte b9 = this.f48296a;
        switch (i7) {
            case 1:
                return m0((int) j7);
            case 2:
                return b0(j7);
            case 3:
                return m0(((int) j7) * 1000);
            case 4:
                return b0(j7 * 1000);
            case 5:
                return m0(((int) j7) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
            case 6:
                return b0(j7 * 1000000);
            case 7:
                int i9 = (int) j7;
                if (b8 == i9) {
                    return this;
                }
                j$.time.temporal.a.SECOND_OF_MINUTE.Z(i9);
                return x(b9, b7, i9, i8);
            case 8:
                return h0(j7 - ((long) k0()));
            case 9:
                int i10 = (int) j7;
                if (b7 == i10) {
                    return this;
                }
                j$.time.temporal.a.MINUTE_OF_HOUR.Z(i10);
                return x(b9, i10, b8, i8);
            case 10:
                return f0(j7 - ((long) ((b9 * 60) + b7)));
            case 11:
                return e0(j7 - ((long) (b9 % 12)));
            case 12:
                if (j7 == 12) {
                    j7 = 0;
                }
                return e0(j7 - ((long) (b9 % 12)));
            case 13:
                int i11 = (int) j7;
                if (b9 == i11) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.Z(i11);
                return x(i11, b7, b8, i8);
            case 14:
                if (j7 == 24) {
                    j7 = 0;
                }
                int i12 = (int) j7;
                if (b9 == i12) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.Z(i12);
                return x(i12, b7, b8, i8);
            case 15:
                return e0((j7 - ((long) (b9 / 12))) * 12);
            default:
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
        }
    }

    public final m m0(int i7) {
        if (this.f48299d == i7) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.Z(i7);
        return x(this.f48296a, this.f48297b, this.f48298c, i7);
    }

    final void n0(DataOutput dataOutput) {
        int i7;
        byte b7 = this.f48298c;
        byte b8 = this.f48296a;
        byte b9 = this.f48297b;
        int i8 = this.f48299d;
        if (i8 != 0) {
            dataOutput.writeByte(b8);
            dataOutput.writeByte(b9);
            dataOutput.writeByte(b7);
            dataOutput.writeInt(i8);
            return;
        }
        if (b7 != 0) {
            dataOutput.writeByte(b8);
            dataOutput.writeByte(b9);
            i7 = ~b7;
        } else if (b9 == 0) {
            i7 = ~b8;
        } else {
            dataOutput.writeByte(b8);
            i7 = ~b9;
        }
        dataOutput.writeByte(i7);
    }

    public final String toString() {
        int i7;
        StringBuilder sb = new StringBuilder(18);
        byte b7 = this.f48296a;
        sb.append(b7 < 10 ? "0" : "");
        sb.append((int) b7);
        byte b8 = this.f48297b;
        sb.append(b8 < 10 ? ":0" : ":");
        sb.append((int) b8);
        byte b9 = this.f48298c;
        int i8 = this.f48299d;
        if (b9 > 0 || i8 > 0) {
            sb.append(b9 < 10 ? ":0" : ":");
            sb.append((int) b9);
            if (i8 > 0) {
                sb.append('.');
                int i9 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
                if (i8 % PlaybackException.CUSTOM_ERROR_CODE_BASE == 0) {
                    i7 = (i8 / PlaybackException.CUSTOM_ERROR_CODE_BASE) + 1000;
                } else {
                    if (i8 % 1000 == 0) {
                        i8 /= 1000;
                    } else {
                        i9 = 1000000000;
                    }
                    i7 = i8 + i9;
                }
                sb.append(Integer.toString(i7).substring(1));
            }
        }
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final int compareTo(m mVar) {
        int iCompare = Integer.compare(this.f48296a, mVar.f48296a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(this.f48297b, mVar.f48297b);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Integer.compare(this.f48298c, mVar.f48298c);
        return iCompare3 == 0 ? Integer.compare(this.f48299d, mVar.f48299d) : iCompare3;
    }
}
