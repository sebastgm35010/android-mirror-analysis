package kotlin.time;

import com.google.android.exoplayer2.PlaybackException;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.d;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\b\u001a\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\b\u001a\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\b\u001a\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"", "Lkotlin/time/DurationUnit;", "unit", "Lkotlin/time/Duration;", "o", "(JLkotlin/time/DurationUnit;)J", "nanos", "n", "(J)J", "millis", "m", "normalNanos", "k", "normalMillis", bc.aI, "normalValue", "", "unitDiscriminator", bc.aM, "(JI)J", "l", "j", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1494:1\n1447#1,6:1496\n1450#1,3:1502\n1447#1,6:1505\n1447#1,6:1511\n1450#1,3:1520\n1#2:1495\n1734#3,3:1517\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n*L\n1371#1:1496,6\n1405#1:1502,3\n1408#1:1505,6\n1411#1:1511,6\n1447#1:1520,3\n1436#1:1517,3\n*E\n"})
public final class DurationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(long j7, int i7) {
        return Duration.m((j7 << 1) + ((long) i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j7) {
        return Duration.m((j7 << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j7) {
        return (-4611686018426L > j7 || j7 >= 4611686018427L) ? i(d.o(j7, -4611686018427387903L, 4611686018427387903L)) : k(m(j7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j7) {
        return Duration.m(j7 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j7) {
        return (-4611686018426999999L > j7 || j7 >= 4611686018427000000L) ? i(n(j7)) : k(j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j7) {
        return j7 * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(long j7) {
        return j7 / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public static final long o(long j7, DurationUnit unit) {
        Intrinsics.j(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jB = DurationUnitKt__DurationUnitJvmKt.b(4611686018426999999L, durationUnit, unit);
        return ((-jB) > j7 || j7 > jB) ? i(d.o(DurationUnitKt__DurationUnitJvmKt.a(j7, unit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : k(DurationUnitKt__DurationUnitJvmKt.b(j7, unit, durationUnit));
    }
}
