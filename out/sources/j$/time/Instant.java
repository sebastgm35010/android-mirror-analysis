package j$.time;

import com.blankj.utilcode.constant.CacheConstants;
import com.google.android.exoplayer2.PlaybackException;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class Instant implements j$.time.temporal.l, j$.time.temporal.n, Comparable<Instant>, Serializable {
    private static final long serialVersionUID = -665713676816604388L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f48156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Instant f48155c = new Instant(0, 0);
    public static final Instant MIN = ofEpochSecond(-31557014167219200L, 0);
    public static final Instant MAX = ofEpochSecond(31556889864403199L, 999999999);

    private Instant(long j7, int i7) {
        this.f48156a = j7;
        this.f48157b = i7;
    }

    public static Instant now() {
        C0882a.f48158b.getClass();
        return ofEpochMilli(System.currentTimeMillis());
    }

    public static Instant ofEpochMilli(long j7) {
        long j8 = 1000;
        return v(Math.floorDiv(j7, j8), ((int) Math.floorMod(j7, j8)) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public static Instant ofEpochSecond(long j7, long j8) {
        return v(Math.addExact(j7, Math.floorDiv(j8, com.google.android.exoplayer2.C.NANOS_PER_SECOND)), (int) Math.floorMod(j8, com.google.android.exoplayer2.C.NANOS_PER_SECOND));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private static Instant v(long j7, int i7) {
        if ((((long) i7) | j7) == 0) {
            return f48155c;
        }
        if (j7 < -31557014167219200L || j7 > 31556889864403199L) {
            throw new C0884c("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j7, i7);
    }

    private Object writeReplace() {
        return new v((byte) 2, this);
    }

    private Instant x(long j7, long j8) {
        if ((j7 | j8) == 0) {
            return this;
        }
        return ofEpochSecond(Math.addExact(Math.addExact(this.f48156a, j7), j8 / com.google.android.exoplayer2.C.NANOS_PER_SECOND), ((long) this.f48157b) + (j8 % com.google.android.exoplayer2.C.NANOS_PER_SECOND));
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final Instant m(long j7, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (Instant) temporalUnit.x(this, j7);
        }
        switch (g.f48277b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return x(0L, j7);
            case 2:
                return x(j7 / 1000000, (j7 % 1000000) * 1000);
            case 3:
                return J(j7);
            case 4:
                return x(j7, 0L);
            case 5:
                return x(Math.multiplyExact(j7, 60), 0L);
            case 6:
                return x(Math.multiplyExact(j7, CacheConstants.HOUR), 0L);
            case 7:
                return x(Math.multiplyExact(j7, 43200), 0L);
            case 8:
                return x(Math.multiplyExact(j7, 86400), 0L);
            default:
                throw new j$.time.temporal.t("Unsupported unit: " + temporalUnit);
        }
    }

    public final Instant J(long j7) {
        return x(j7 / 1000, (j7 % 1000) * 1000000);
    }

    final void K(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.f48156a);
        dataOutput.writeInt(this.f48157b);
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l a(long j7, TemporalUnit temporalUnit) {
        return j7 == Long.MIN_VALUE ? m(Long.MAX_VALUE, temporalUnit).m(1L, temporalUnit) : m(-j7, temporalUnit);
    }

    @Override // j$.time.temporal.m
    public final Object b(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.NANOS;
        }
        if (sVar == j$.time.temporal.r.a() || sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.b() || sVar == j$.time.temporal.r.c()) {
            return null;
        }
        return sVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.l c(j$.time.temporal.l lVar) {
        return lVar.l(this.f48156a, j$.time.temporal.a.INSTANT_SECONDS).l(this.f48157b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int iCompare = Long.compare(this.f48156a, instant2.f48156a);
        return iCompare != 0 ? iCompare : this.f48157b - instant2.f48157b;
    }

    @Override // j$.time.temporal.m
    public final boolean d(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.NANO_OF_SECOND || pVar == j$.time.temporal.a.MICRO_OF_SECOND || pVar == j$.time.temporal.a.MILLI_OF_SECOND;
        }
        return pVar != null && pVar.H(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        return super.e(pVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.f48156a == instant.f48156a && this.f48157b == instant.f48157b;
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        int i7;
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        int i8 = g.f48276a[((j$.time.temporal.a) pVar).ordinal()];
        int i9 = this.f48157b;
        if (i8 == 1) {
            return i9;
        }
        if (i8 == 2) {
            i7 = i9 / 1000;
        } else {
            if (i8 != 3) {
                if (i8 == 4) {
                    return this.f48156a;
                }
                throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
            }
            i7 = i9 / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        }
        return i7;
    }

    public long getEpochSecond() {
        return this.f48156a;
    }

    public int getNano() {
        return this.f48157b;
    }

    @Override // j$.time.temporal.m
    public final int h(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return super.e(pVar).a(pVar.K(this), pVar);
        }
        int i7 = g.f48276a[((j$.time.temporal.a) pVar).ordinal()];
        int i8 = this.f48157b;
        if (i7 == 1) {
            return i8;
        }
        if (i7 == 2) {
            return i8 / 1000;
        }
        if (i7 == 3) {
            return i8 / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        }
        if (i7 == 4) {
            j$.time.temporal.a.INSTANT_SECONDS.Y(this.f48156a);
        }
        throw new j$.time.temporal.t(AbstractC0896d.a("Unsupported field: ", pVar));
    }

    public final int hashCode() {
        long j7 = this.f48156a;
        return (this.f48157b * 51) + ((int) (j7 ^ (j7 >>> 32)));
    }

    @Override // j$.time.temporal.l, j$.time.chrono.InterfaceC0894j
    public final j$.time.temporal.l i(i iVar) {
        return (Instant) iVar.c(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (r6 != r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r6 != r2) goto L20;
     */
    @Override // j$.time.temporal.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j$.time.temporal.l l(long r6, j$.time.temporal.p r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof j$.time.temporal.a
            if (r0 == 0) goto L52
            r0 = r8
            j$.time.temporal.a r0 = (j$.time.temporal.a) r0
            r0.Z(r6)
            int[] r1 = j$.time.g.f48276a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            int r2 = r5.f48157b
            long r3 = r5.f48156a
            if (r0 == r1) goto L4b
            r1 = 2
            if (r0 == r1) goto L45
            r1 = 3
            if (r0 == r1) goto L39
            r1 = 4
            if (r0 != r1) goto L2d
            int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r8 == 0) goto L2b
            j$.time.Instant r6 = v(r6, r2)
            goto L58
        L2b:
            r6 = r5
            goto L58
        L2d:
            j$.time.temporal.t r6 = new j$.time.temporal.t
            java.lang.String r7 = "Unsupported field: "
            java.lang.String r7 = j$.time.AbstractC0896d.a(r7, r8)
            r6.<init>(r7)
            throw r6
        L39:
            int r6 = (int) r6
            r7 = 1000000(0xf4240, float:1.401298E-39)
            int r6 = r6 * r7
            if (r6 == r2) goto L2b
        L40:
            j$.time.Instant r6 = v(r3, r6)
            goto L58
        L45:
            int r6 = (int) r6
            int r6 = r6 * 1000
            if (r6 == r2) goto L2b
            goto L40
        L4b:
            long r0 = (long) r2
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 == 0) goto L2b
            int r6 = (int) r6
            goto L40
        L52:
            j$.time.temporal.l r6 = r8.J(r5, r6)
            j$.time.Instant r6 = (j$.time.Instant) r6
        L58:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.Instant.l(long, j$.time.temporal.p):j$.time.temporal.l");
    }

    public Instant minusMillis(long j7) {
        return j7 == Long.MIN_VALUE ? J(Long.MAX_VALUE).J(1L) : J(-j7);
    }

    public long toEpochMilli() {
        long jMultiplyExact;
        int i7;
        long j7 = this.f48156a;
        int i8 = this.f48157b;
        if (j7 >= 0 || i8 <= 0) {
            jMultiplyExact = Math.multiplyExact(j7, 1000);
            i7 = i8 / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        } else {
            jMultiplyExact = Math.multiplyExact(j7 + 1, 1000);
            i7 = (i8 / PlaybackException.CUSTOM_ERROR_CODE_BASE) - 1000;
        }
        return Math.addExact(jMultiplyExact, i7);
    }

    public final String toString() {
        return j$.time.format.b.f48225f.a(this);
    }

    public Instant truncatedTo(TemporalUnit temporalUnit) {
        if (temporalUnit == ChronoUnit.NANOS) {
            return this;
        }
        Duration durationH = temporalUnit.H();
        if (durationH.getSeconds() > 86400) {
            throw new j$.time.temporal.t("Unit is too large to be used for truncation");
        }
        long jX = durationH.x();
        if (86400000000000L % jX != 0) {
            throw new j$.time.temporal.t("Unit must divide into a standard day without remainder");
        }
        long j7 = ((this.f48156a % 86400) * com.google.android.exoplayer2.C.NANOS_PER_SECOND) + ((long) this.f48157b);
        return x(0L, (Math.floorDiv(j7, jX) * jX) - j7);
    }
}
