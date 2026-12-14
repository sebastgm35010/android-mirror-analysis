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
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements Comparable<Duration>, Serializable {
    public static final Duration ZERO = new Duration(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f48149c = BigInteger.valueOf(com.google.android.exoplayer2.C.NANOS_PER_SECOND);
    private static final long serialVersionUID = 3078945930695997490L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f48150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48151b;

    private Duration(long j7, int i7) {
        this.f48150a = j7;
        this.f48151b = i7;
    }

    private static Duration n(long j7, int i7) {
        return (((long) i7) | j7) == 0 ? ZERO : new Duration(j7, i7);
    }

    public static Duration of(long j7, TemporalUnit temporalUnit) {
        Duration duration = ZERO;
        duration.getClass();
        Objects.requireNonNull(temporalUnit, "unit");
        if (temporalUnit == ChronoUnit.DAYS) {
            return duration.v(Math.multiplyExact(j7, 86400), 0L);
        }
        if (temporalUnit.v()) {
            throw new j$.time.temporal.t("Unit must not have an estimated duration");
        }
        if (j7 == 0) {
            return duration;
        }
        if (temporalUnit instanceof ChronoUnit) {
            int i7 = f.f48224a[((ChronoUnit) temporalUnit).ordinal()];
            if (i7 == 1) {
                return duration.v(0L, j7);
            }
            if (i7 == 2) {
                return duration.v((j7 / com.google.android.exoplayer2.C.NANOS_PER_SECOND) * 1000, 0L).v(0L, (j7 % com.google.android.exoplayer2.C.NANOS_PER_SECOND) * 1000);
            }
            if (i7 == 3) {
                return duration.v(j7 / 1000, (j7 % 1000) * 1000000);
            }
            if (i7 != 4) {
                j7 = Math.multiplyExact(temporalUnit.H().f48150a, j7);
            }
            return duration.v(j7, 0L);
        }
        Duration durationH = temporalUnit.H();
        durationH.getClass();
        if (j7 == 0) {
            durationH = duration;
        } else if (j7 != 1) {
            BigInteger bigIntegerExact = BigDecimal.valueOf(durationH.f48150a).add(BigDecimal.valueOf(durationH.f48151b, 9)).multiply(BigDecimal.valueOf(j7)).movePointRight(9).toBigIntegerExact();
            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerExact.divideAndRemainder(f48149c);
            if (bigIntegerArrDivideAndRemainder[0].bitLength() > 63) {
                throw new ArithmeticException("Exceeds capacity of Duration: " + bigIntegerExact);
            }
            durationH = ofSeconds(bigIntegerArrDivideAndRemainder[0].longValue(), bigIntegerArrDivideAndRemainder[1].intValue());
        }
        return duration.v(durationH.getSeconds(), 0L).v(0L, durationH.getNano());
    }

    public static Duration ofDays(long j7) {
        return n(Math.multiplyExact(j7, 86400), 0);
    }

    public static Duration ofHours(long j7) {
        return n(Math.multiplyExact(j7, CacheConstants.HOUR), 0);
    }

    public static Duration ofMillis(long j7) {
        long j8 = j7 / 1000;
        int i7 = (int) (j7 % 1000);
        if (i7 < 0) {
            i7 += 1000;
            j8--;
        }
        return n(j8, i7 * PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public static Duration ofMinutes(long j7) {
        return n(Math.multiplyExact(j7, 60), 0);
    }

    public static Duration ofNanos(long j7) {
        long j8 = j7 / com.google.android.exoplayer2.C.NANOS_PER_SECOND;
        int i7 = (int) (j7 % com.google.android.exoplayer2.C.NANOS_PER_SECOND);
        if (i7 < 0) {
            i7 = (int) (((long) i7) + com.google.android.exoplayer2.C.NANOS_PER_SECOND);
            j8--;
        }
        return n(j8, i7);
    }

    public static Duration ofSeconds(long j7) {
        return n(j7, 0);
    }

    public static Duration ofSeconds(long j7, long j8) {
        return n(Math.addExact(j7, Math.floorDiv(j8, com.google.android.exoplayer2.C.NANOS_PER_SECOND)), (int) Math.floorMod(j8, com.google.android.exoplayer2.C.NANOS_PER_SECOND));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Duration v(long j7, long j8) {
        if ((j7 | j8) == 0) {
            return this;
        }
        return ofSeconds(Math.addExact(Math.addExact(this.f48150a, j7), j8 / com.google.android.exoplayer2.C.NANOS_PER_SECOND), ((long) this.f48151b) + (j8 % com.google.android.exoplayer2.C.NANOS_PER_SECOND));
    }

    private Object writeReplace() {
        return new v((byte) 1, this);
    }

    final void H(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.f48150a);
        dataOutput.writeInt(this.f48151b);
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iCompare = Long.compare(this.f48150a, duration.f48150a);
        return iCompare != 0 ? iCompare : this.f48151b - duration.f48151b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        return this.f48150a == duration.f48150a && this.f48151b == duration.f48151b;
    }

    public int getNano() {
        return this.f48151b;
    }

    public long getSeconds() {
        return this.f48150a;
    }

    public int hashCode() {
        long j7 = this.f48150a;
        return (this.f48151b * 51) + ((int) (j7 ^ (j7 >>> 32)));
    }

    public boolean isZero() {
        return (((long) this.f48151b) | this.f48150a) == 0;
    }

    public Duration minus(Duration duration) {
        long seconds = duration.getSeconds();
        int nano = duration.getNano();
        return seconds == Long.MIN_VALUE ? v(Long.MAX_VALUE, -nano).v(1L, 0L) : v(-seconds, -nano);
    }

    public long toMillis() {
        long j7 = this.f48151b;
        long j8 = this.f48150a;
        if (j8 < 0) {
            j8++;
            j7 -= com.google.android.exoplayer2.C.NANOS_PER_SECOND;
        }
        return Math.addExact(Math.multiplyExact(j8, 1000), j7 / 1000000);
    }

    public long toSeconds() {
        return this.f48150a;
    }

    public final String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j7 = this.f48150a;
        int i7 = this.f48151b;
        long j8 = (j7 >= 0 || i7 <= 0) ? j7 : 1 + j7;
        long j9 = j8 / 3600;
        int i8 = (int) ((j8 % 3600) / 60);
        int i9 = (int) (j8 % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j9 != 0) {
            sb.append(j9);
            sb.append('H');
        }
        if (i8 != 0) {
            sb.append(i8);
            sb.append('M');
        }
        if (i9 == 0 && i7 == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (j7 >= 0 || i7 <= 0 || i9 != 0) {
            sb.append(i9);
        } else {
            sb.append("-0");
        }
        if (i7 > 0) {
            int length = sb.length();
            sb.append(j7 < 0 ? 2000000000 - ((long) i7) : ((long) i7) + com.google.android.exoplayer2.C.NANOS_PER_SECOND);
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }

    public final long x() {
        long j7 = this.f48151b;
        long j8 = this.f48150a;
        if (j8 < 0) {
            j8++;
            j7 -= com.google.android.exoplayer2.C.NANOS_PER_SECOND;
        }
        return Math.addExact(Math.multiplyExact(j8, com.google.android.exoplayer2.C.NANOS_PER_SECOND), j7);
    }
}
