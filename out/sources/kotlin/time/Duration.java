package kotlin.time;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.PlaybackException;
import com.google.common.primitives.Longs;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.d;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.6")
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b$\b\u0087@\u0018\u0000 K2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001LB\u0011\b\u0000\u0012\u0006\u0010-\u001a\u00020\u000b¢\u0006\u0004\bJ\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010%\u001a\u00020$*\u00060\u001ej\u0002`\u001f2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0010R\u0014\u0010/\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0007R\u0014\u00102\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u00008Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u001a\u00108\u001a\u00020\u00148@X\u0081\u0004¢\u0006\f\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010(R\u001a\u0010;\u001a\u00020\u00148@X\u0081\u0004¢\u0006\f\u0012\u0004\b:\u00107\u001a\u0004\b9\u0010(R\u001a\u0010>\u001a\u00020\u00148@X\u0081\u0004¢\u0006\f\u0012\u0004\b=\u00107\u001a\u0004\b<\u0010(R\u001a\u0010A\u001a\u00020\u00148@X\u0081\u0004¢\u0006\f\u0012\u0004\b@\u00107\u001a\u0004\b?\u0010(R\u0011\u0010C\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bB\u0010\u0007R\u0011\u0010E\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bD\u0010\u0007R\u0011\u0010G\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bF\u0010\u0007R\u0011\u0010I\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bH\u0010\u0007\u0088\u0001-\u0092\u0001\u00020\u000b\u0082\u0002\u0004\n\u0002\b!¨\u0006M"}, d2 = {"Lkotlin/time/Duration;", "", "", "F", "(J)Z", ExifInterface.LONGITUDE_EAST, "N", "(J)J", "other", "K", "(JJ)J", "", "thisMillis", "otherNanos", bc.aI, "(JJJ)J", "J", "I", "H", "D", "", "l", "(JJ)I", "Lkotlin/time/DurationUnit;", "unit", "L", "(JLkotlin/time/DurationUnit;)J", "", "M", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "", "j", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "C", "(J)I", "", "n", "(JLjava/lang/Object;)Z", "b", "rawValue", "B", EasyDriveProp.VALUE, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(J)Lkotlin/time/DurationUnit;", "storageUnit", "p", "absoluteValue", "q", "getHoursComponent$annotations", "()V", "hoursComponent", bc.aK, "getMinutesComponent$annotations", "minutesComponent", bc.aJ, "getSecondsComponent$annotations", "secondsComponent", "y", "getNanosecondsComponent$annotations", "nanosecondsComponent", "r", "inWholeDays", bc.aH, "inWholeHours", bc.aO, "inWholeMinutes", bc.aN, "inWholeSeconds", "m", "f0", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@JvmInline
@WasExperimental(markerClass = {ExperimentalTime.class})
@SourceDebugExtension({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1494:1\n38#1:1495\n38#1:1496\n38#1:1497\n38#1:1498\n38#1:1499\n683#1,2:1500\n700#1,2:1509\n170#2,6:1502\n1#3:1508\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n39#1:1495\n40#1:1496\n458#1:1497\n478#1:1498\n662#1:1499\n979#1:1500,2\n1070#1:1509,2\n1021#1:1502,6\n*E\n"})
public final class Duration implements Comparable<Duration> {

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final long f52789g0 = m(0);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final long f52790h0 = DurationKt.i(4611686018427387903L);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final long f52791i0 = DurationKt.i(-4611686018427387903L);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long rawValue;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001d\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\u0082\u0002\u0004\n\u0002\b!¨\u0006\r"}, d2 = {"Lkotlin/time/Duration$Companion;", "", "Lkotlin/time/Duration;", "ZERO", "J", bc.aL, "()J", "INFINITE", bc.aB, "NEG_INFINITE", "b", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return Duration.f52790h0;
        }

        public final long b() {
            return Duration.f52791i0;
        }

        public final long c() {
            return Duration.f52789g0;
        }

        private Companion() {
        }
    }

    private static final DurationUnit A(long j7) {
        return F(j7) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    private static final long B(long j7) {
        return j7 >> 1;
    }

    public static int C(long j7) {
        return Long.hashCode(j7);
    }

    public static final boolean D(long j7) {
        return !H(j7);
    }

    private static final boolean E(long j7) {
        return (((int) j7) & 1) == 1;
    }

    private static final boolean F(long j7) {
        return (((int) j7) & 1) == 0;
    }

    public static final boolean H(long j7) {
        return j7 == f52790h0 || j7 == f52791i0;
    }

    public static final boolean I(long j7) {
        return j7 < 0;
    }

    public static final long J(long j7, long j8) {
        return K(j7, N(j8));
    }

    public static final long K(long j7, long j8) {
        if (H(j7)) {
            if (D(j8) || (j8 ^ j7) >= 0) {
                return j7;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (H(j8)) {
            return j8;
        }
        if ((((int) j7) & 1) != (((int) j8) & 1)) {
            return E(j7) ? i(j7, B(j7), B(j8)) : i(j7, B(j8), B(j7));
        }
        long jB = B(j7) + B(j8);
        return F(j7) ? DurationKt.l(jB) : DurationKt.j(jB);
    }

    public static final long L(long j7, DurationUnit unit) {
        Intrinsics.j(unit, "unit");
        if (j7 == f52790h0) {
            return Long.MAX_VALUE;
        }
        if (j7 == f52791i0) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.a(B(j7), A(j7), unit);
    }

    public static String M(long j7) {
        if (j7 == 0) {
            return "0s";
        }
        if (j7 == f52790h0) {
            return "Infinity";
        }
        if (j7 == f52791i0) {
            return "-Infinity";
        }
        boolean zI = I(j7);
        StringBuilder sb = new StringBuilder();
        if (zI) {
            sb.append('-');
        }
        long jP = p(j7);
        long jR = r(jP);
        int iQ = q(jP);
        int iV = v(jP);
        int iZ = z(jP);
        int iY = y(jP);
        int i7 = 0;
        boolean z6 = jR != 0;
        boolean z7 = iQ != 0;
        boolean z8 = iV != 0;
        boolean z9 = (iZ == 0 && iY == 0) ? false : true;
        if (z6) {
            sb.append(jR);
            sb.append('d');
            i7 = 1;
        }
        if (z7 || (z6 && (z8 || z9))) {
            int i8 = i7 + 1;
            if (i7 > 0) {
                sb.append(' ');
            }
            sb.append(iQ);
            sb.append('h');
            i7 = i8;
        }
        if (z8 || (z9 && (z7 || z6))) {
            int i9 = i7 + 1;
            if (i7 > 0) {
                sb.append(' ');
            }
            sb.append(iV);
            sb.append('m');
            i7 = i9;
        }
        if (z9) {
            int i10 = i7 + 1;
            if (i7 > 0) {
                sb.append(' ');
            }
            if (iZ != 0 || z6 || z7 || z8) {
                j(j7, sb, iZ, iY, 9, bc.aH, false);
            } else if (iY >= 1000000) {
                j(j7, sb, iY / PlaybackException.CUSTOM_ERROR_CODE_BASE, iY % PlaybackException.CUSTOM_ERROR_CODE_BASE, 6, "ms", false);
            } else if (iY >= 1000) {
                j(j7, sb, iY / 1000, iY % 1000, 3, V6Worldview.USA, false);
            } else {
                sb.append(iY);
                sb.append("ns");
            }
            i7 = i10;
        }
        if (zI && i7 > 1) {
            sb.insert(1, '(').append(')');
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static final long N(long j7) {
        return DurationKt.h(-B(j7), ((int) j7) & 1);
    }

    private static final long i(long j7, long j8, long j9) {
        long jN = DurationKt.n(j9);
        long j10 = j8 + jN;
        if (-4611686018426L > j10 || j10 >= 4611686018427L) {
            return DurationKt.i(d.o(j10, -4611686018427387903L, 4611686018427387903L));
        }
        return DurationKt.k(DurationKt.m(j10) + (j9 - DurationKt.m(jN)));
    }

    private static final void j(long j7, StringBuilder sb, int i7, int i8, int i9, String str, boolean z6) {
        sb.append(i7);
        if (i8 != 0) {
            sb.append('.');
            String strO0 = StringsKt__StringsKt.o0(String.valueOf(i8), i9, '0');
            int i10 = -1;
            int length = strO0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i11 = length - 1;
                    if (strO0.charAt(length) != '0') {
                        i10 = length;
                        break;
                    } else if (i11 < 0) {
                        break;
                    } else {
                        length = i11;
                    }
                }
            }
            int i12 = i10 + 1;
            if (z6 || i12 >= 3) {
                sb.append((CharSequence) strO0, 0, ((i10 + 3) / 3) * 3);
                Intrinsics.i(sb, "append(...)");
            } else {
                sb.append((CharSequence) strO0, 0, i12);
                Intrinsics.i(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    public static int l(long j7, long j8) {
        long j9 = j7 ^ j8;
        if (j9 < 0 || (((int) j9) & 1) == 0) {
            return Intrinsics.m(j7, j8);
        }
        int i7 = (((int) j7) & 1) - (((int) j8) & 1);
        return I(j7) ? -i7 : i7;
    }

    public static long m(long j7) {
        if (DurationJvmKt.a()) {
            if (F(j7)) {
                long jB = B(j7);
                if (-4611686018426999999L > jB || jB >= 4611686018427000000L) {
                    throw new AssertionError(B(j7) + " ns is out of nanoseconds range");
                }
            } else {
                long jB2 = B(j7);
                if (-4611686018427387903L > jB2 || jB2 >= Longs.MAX_POWER_OF_TWO) {
                    throw new AssertionError(B(j7) + " ms is out of milliseconds range");
                }
                long jB3 = B(j7);
                if (-4611686018426L <= jB3 && jB3 < 4611686018427L) {
                    throw new AssertionError(B(j7) + " ms is denormalized");
                }
            }
        }
        return j7;
    }

    public static boolean n(long j7, Object obj) {
        return (obj instanceof Duration) && j7 == ((Duration) obj).getRawValue();
    }

    public static final boolean o(long j7, long j8) {
        return j7 == j8;
    }

    public static final long p(long j7) {
        return I(j7) ? N(j7) : j7;
    }

    public static final int q(long j7) {
        if (H(j7)) {
            return 0;
        }
        return (int) (s(j7) % ((long) 24));
    }

    public static final long r(long j7) {
        return L(j7, DurationUnit.DAYS);
    }

    public static final long s(long j7) {
        return L(j7, DurationUnit.HOURS);
    }

    public static final long t(long j7) {
        return L(j7, DurationUnit.MINUTES);
    }

    public static final long u(long j7) {
        return L(j7, DurationUnit.SECONDS);
    }

    public static final int v(long j7) {
        if (H(j7)) {
            return 0;
        }
        return (int) (t(j7) % ((long) 60));
    }

    public static final int y(long j7) {
        if (H(j7)) {
            return 0;
        }
        return (int) (E(j7) ? DurationKt.m(B(j7) % ((long) 1000)) : B(j7) % ((long) 1000000000));
    }

    public static final int z(long j7) {
        if (H(j7)) {
            return 0;
        }
        return (int) (u(j7) % ((long) 60));
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Duration duration) {
        return k(duration.getRawValue());
    }

    public boolean equals(Object obj) {
        return n(this.rawValue, obj);
    }

    public int hashCode() {
        return C(this.rawValue);
    }

    public int k(long j7) {
        return l(this.rawValue, j7);
    }

    public String toString() {
        return M(this.rawValue);
    }
}
