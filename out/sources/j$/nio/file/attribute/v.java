package j$.nio.file.attribute;

import com.google.android.exoplayer2.PlaybackException;
import j$.time.Instant;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeUnit f48089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f48090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Instant f48091c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f48092d;

    private v(long j7, TimeUnit timeUnit) {
        this.f48090b = j7;
        this.f48089a = timeUnit;
    }

    public static v H(long j7) {
        return new v(j7, TimeUnit.MILLISECONDS);
    }

    private static long J(long j7, long j8, long j9) {
        if (j7 > j9) {
            return Long.MAX_VALUE;
        }
        if (j7 < (-j9)) {
            return Long.MIN_VALUE;
        }
        return j7 * j8;
    }

    private long R(long j7) {
        long epochSecond;
        long seconds;
        TimeUnit timeUnit = this.f48089a;
        if (timeUnit != null) {
            seconds = timeUnit.convert(j7, TimeUnit.DAYS);
            epochSecond = this.f48090b;
        } else {
            timeUnit = TimeUnit.SECONDS;
            epochSecond = Y().getEpochSecond();
            seconds = TimeUnit.DAYS.toSeconds(j7);
        }
        return timeUnit.toNanos(epochSecond - seconds);
    }

    private static void n(StringBuilder sb, int i7, int i8) {
        while (i7 > 0) {
            sb.append((char) ((i8 / i7) + 48));
            i8 %= i7;
            i7 /= 10;
        }
    }

    public static v x(long j7, TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "unit");
        return new v(j7, timeUnit);
    }

    public final long K(TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "unit");
        TimeUnit timeUnit2 = this.f48089a;
        if (timeUnit2 != null) {
            return timeUnit.convert(this.f48090b, timeUnit2);
        }
        long jConvert = timeUnit.convert(this.f48091c.getEpochSecond(), TimeUnit.SECONDS);
        if (jConvert == Long.MIN_VALUE || jConvert == Long.MAX_VALUE) {
            return jConvert;
        }
        long jConvert2 = timeUnit.convert(this.f48091c.getNano(), TimeUnit.NANOSECONDS);
        long j7 = jConvert + jConvert2;
        if (((jConvert2 ^ j7) & (jConvert ^ j7)) < 0) {
            return jConvert < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return j7;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    public final Instant Y() {
        Instant instantOfEpochSecond;
        long j7;
        long j8;
        long jFloorDiv;
        if (this.f48091c == null) {
            int i7 = u.f48088a[this.f48089a.ordinal()];
            long J = this.f48090b;
            int iFloorMod = 0;
            switch (i7) {
                case 1:
                    j7 = 86400;
                    j8 = 106751991167300L;
                    J = J(this.f48090b, j7, j8);
                    if (J <= -31557014167219200L) {
                        instantOfEpochSecond = Instant.MIN;
                    } else if (J >= 31556889864403199L) {
                        instantOfEpochSecond = Instant.MAX;
                    } else {
                        instantOfEpochSecond = Instant.ofEpochSecond(J, iFloorMod);
                    }
                    this.f48091c = instantOfEpochSecond;
                    break;
                case 2:
                    j7 = 3600;
                    j8 = 2562047788015215L;
                    J = J(this.f48090b, j7, j8);
                    if (J <= -31557014167219200L) {
                        instantOfEpochSecond = Instant.MIN;
                    } else if (J >= 31556889864403199L) {
                        instantOfEpochSecond = Instant.MAX;
                    } else {
                        instantOfEpochSecond = Instant.ofEpochSecond(J, iFloorMod);
                    }
                    this.f48091c = instantOfEpochSecond;
                    break;
                case 3:
                    J = J(this.f48090b, 60L, 153722867280912930L);
                case 4:
                    if (J <= -31557014167219200L) {
                        instantOfEpochSecond = Instant.MIN;
                    } else if (J >= 31556889864403199L) {
                        instantOfEpochSecond = Instant.MAX;
                    } else {
                        instantOfEpochSecond = Instant.ofEpochSecond(J, iFloorMod);
                    }
                    this.f48091c = instantOfEpochSecond;
                    break;
                case 5:
                    jFloorDiv = Math.floorDiv(J, 1000L);
                    iFloorMod = ((int) Math.floorMod(J, 1000L)) * PlaybackException.CUSTOM_ERROR_CODE_BASE;
                    J = jFloorDiv;
                    if (J <= -31557014167219200L) {
                        instantOfEpochSecond = Instant.MIN;
                    } else if (J >= 31556889864403199L) {
                        instantOfEpochSecond = Instant.MAX;
                    } else {
                        instantOfEpochSecond = Instant.ofEpochSecond(J, iFloorMod);
                    }
                    this.f48091c = instantOfEpochSecond;
                    break;
                case 6:
                    jFloorDiv = Math.floorDiv(J, 1000000L);
                    iFloorMod = ((int) Math.floorMod(J, 1000000L)) * 1000;
                    J = jFloorDiv;
                    if (J <= -31557014167219200L) {
                        instantOfEpochSecond = Instant.MIN;
                    } else if (J >= 31556889864403199L) {
                        instantOfEpochSecond = Instant.MAX;
                    } else {
                        instantOfEpochSecond = Instant.ofEpochSecond(J, iFloorMod);
                    }
                    this.f48091c = instantOfEpochSecond;
                    break;
                case 7:
                    jFloorDiv = Math.floorDiv(J, com.google.android.exoplayer2.C.NANOS_PER_SECOND);
                    iFloorMod = (int) Math.floorMod(J, com.google.android.exoplayer2.C.NANOS_PER_SECOND);
                    J = jFloorDiv;
                    if (J <= -31557014167219200L) {
                        instantOfEpochSecond = Instant.MIN;
                    } else if (J >= 31556889864403199L) {
                        instantOfEpochSecond = Instant.MAX;
                    } else {
                        instantOfEpochSecond = Instant.ofEpochSecond(J, iFloorMod);
                    }
                    this.f48091c = instantOfEpochSecond;
                    break;
                default:
                    throw new AssertionError("Unit not handled");
            }
        }
        return this.f48091c;
    }

    public final long Z() {
        TimeUnit timeUnit = this.f48089a;
        if (timeUnit != null) {
            return timeUnit.toMillis(this.f48090b);
        }
        long epochSecond = this.f48091c.getEpochSecond();
        int nano = this.f48091c.getNano();
        long j7 = epochSecond * 1000;
        if (((Math.abs(epochSecond) | 1000) >>> 31) == 0 || j7 / 1000 == epochSecond) {
            return j7 + ((long) (nano / PlaybackException.CUSTOM_ERROR_CODE_BASE));
        }
        return epochSecond < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v) && compareTo((v) obj) == 0;
    }

    public final int hashCode() {
        return Y().hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final String toString() {
        long epochSecond;
        int nano;
        long jFloorDiv;
        long jFloorMod;
        if (this.f48092d == null) {
            if (this.f48091c == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                TimeUnit timeUnit2 = this.f48089a;
                if (timeUnit2.compareTo(timeUnit) >= 0) {
                    epochSecond = timeUnit2.toSeconds(this.f48090b);
                    nano = 0;
                } else {
                    epochSecond = Y().getEpochSecond();
                    nano = Y().getNano();
                }
            } else {
                epochSecond = Y().getEpochSecond();
                nano = Y().getNano();
            }
            if (epochSecond >= -62167219200L) {
                long j7 = epochSecond - 253402300800L;
                jFloorDiv = Math.floorDiv(j7, 315569520000L) + 1;
                jFloorMod = Math.floorMod(j7, 315569520000L);
            } else {
                long j8 = epochSecond + 62167219200L;
                jFloorDiv = j8 / 315569520000L;
                jFloorMod = j8 % 315569520000L;
            }
            j$.time.k kVarF0 = j$.time.k.f0(jFloorMod - 62167219200L, nano, j$.time.B.f48140e);
            int iA0 = (((int) jFloorDiv) * 10000) + kVarF0.a0();
            if (iA0 <= 0) {
                iA0--;
            }
            int iY = kVarF0.Y();
            StringBuilder sb = new StringBuilder(64);
            sb.append(iA0 < 0 ? "-" : "");
            int iAbs = Math.abs(iA0);
            if (iAbs < 10000) {
                n(sb, 1000, Math.abs(iAbs));
            } else {
                sb.append(String.valueOf(iAbs));
            }
            sb.append('-');
            n(sb, 10, kVarF0.R());
            sb.append('-');
            n(sb, 10, kVarF0.H());
            sb.append('T');
            n(sb, 10, kVarF0.J());
            sb.append(':');
            n(sb, 10, kVarF0.K());
            sb.append(':');
            n(sb, 10, kVarF0.Z());
            if (iY != 0) {
                sb.append('.');
                int i7 = 100000000;
                while (iY % 10 == 0) {
                    iY /= 10;
                    i7 /= 10;
                }
                n(sb, i7, iY);
            }
            sb.append('Z');
            this.f48092d = sb.toString();
        }
        return this.f48092d;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final int compareTo(v vVar) {
        long epochSecond;
        long j7 = this.f48090b;
        TimeUnit timeUnit = this.f48089a;
        if (timeUnit != null && timeUnit == vVar.f48089a) {
            return Long.compare(j7, vVar.f48090b);
        }
        long epochSecond2 = Y().getEpochSecond();
        int iCompare = Long.compare(epochSecond2, vVar.Y().getEpochSecond());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Long.compare(Y().getNano(), vVar.Y().getNano());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        if (epochSecond2 != 31556889864403199L && epochSecond2 != -31557014167219200L) {
            return 0;
        }
        long days = timeUnit != null ? timeUnit.toDays(j7) : TimeUnit.SECONDS.toDays(Y().getEpochSecond());
        TimeUnit timeUnit2 = vVar.f48089a;
        if (timeUnit2 != null) {
            epochSecond = vVar.f48090b;
        } else {
            timeUnit2 = TimeUnit.SECONDS;
            epochSecond = vVar.Y().getEpochSecond();
        }
        long days2 = timeUnit2.toDays(epochSecond);
        return days == days2 ? Long.compare(R(days), vVar.R(days2)) : Long.compare(days, days2);
    }
}
