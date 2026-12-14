package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
abstract class DurationUnitKt__DurationUnitJvmKt {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52795a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f52795a = iArr;
        }
    }

    public static final long a(long j7, DurationUnit sourceUnit, DurationUnit targetUnit) {
        Intrinsics.j(sourceUnit, "sourceUnit");
        Intrinsics.j(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j7, sourceUnit.getTimeUnit());
    }

    public static final long b(long j7, DurationUnit sourceUnit, DurationUnit targetUnit) {
        Intrinsics.j(sourceUnit, "sourceUnit");
        Intrinsics.j(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j7, sourceUnit.getTimeUnit());
    }
}
