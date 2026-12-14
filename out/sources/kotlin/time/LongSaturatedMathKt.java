package kotlin.time;

import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"", EasyDriveProp.VALUE, "Lkotlin/time/Duration;", bc.aB, "(J)J", "origin1", "origin2", "Lkotlin/time/DurationUnit;", "unit", bc.aL, "(JJLkotlin/time/DurationUnit;)J", "value1", "value2", "b", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nlongSaturatedMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,81:1\n80#1:82\n80#1:83\n80#1:84\n80#1:85\n80#1:86\n80#1:87\n*S KotlinDebug\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n14#1:82\n17#1:83\n36#1:84\n46#1:85\n53#1:86\n57#1:87\n*E\n"})
public final class LongSaturatedMathKt {
    private static final long a(long j7) {
        return j7 < 0 ? Duration.INSTANCE.b() : Duration.INSTANCE.a();
    }

    private static final long b(long j7, long j8, DurationUnit durationUnit) {
        long j9 = j7 - j8;
        if (((j9 ^ j7) & (~(j9 ^ j8))) >= 0) {
            return DurationKt.o(j9, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return Duration.N(a(j9));
        }
        long jA = DurationUnitKt__DurationUnitJvmKt.a(1L, durationUnit2, durationUnit);
        long j10 = (j7 / jA) - (j8 / jA);
        long j11 = (j7 % jA) - (j8 % jA);
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.K(DurationKt.o(j10, durationUnit2), DurationKt.o(j11, durationUnit));
    }

    public static final long c(long j7, long j8, DurationUnit unit) {
        Intrinsics.j(unit, "unit");
        if (((j8 - 1) | 1) == Long.MAX_VALUE) {
            return j7 == j8 ? Duration.INSTANCE.c() : Duration.N(a(j8));
        }
        return (1 | (j7 - 1)) == Long.MAX_VALUE ? a(j7) : b(j7, j8, unit);
    }
}
