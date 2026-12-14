package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d extends c {
    public static double d(double d7, double d8) {
        return d7 < d8 ? d8 : d7;
    }

    public static float e(float f7, float f8) {
        return f7 < f8 ? f8 : f7;
    }

    public static int f(int i7, int i8) {
        return i7 < i8 ? i8 : i7;
    }

    public static long g(long j7, long j8) {
        return j7 < j8 ? j8 : j7;
    }

    public static double h(double d7, double d8) {
        return d7 > d8 ? d8 : d7;
    }

    public static float i(float f7, float f8) {
        return f7 > f8 ? f8 : f7;
    }

    public static int j(int i7, int i8) {
        return i7 > i8 ? i8 : i7;
    }

    public static long k(long j7, long j8) {
        return j7 > j8 ? j8 : j7;
    }

    public static double l(double d7, double d8, double d9) {
        if (d8 <= d9) {
            if (d7 < d8) {
                return d8;
            }
            return d7 > d9 ? d9 : d7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d9 + " is less than minimum " + d8 + '.');
    }

    public static float m(float f7, float f8, float f9) {
        if (f8 <= f9) {
            if (f7 < f8) {
                return f8;
            }
            return f7 > f9 ? f9 : f7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f9 + " is less than minimum " + f8 + '.');
    }

    public static int n(int i7, int i8, int i9) {
        if (i8 <= i9) {
            if (i7 < i8) {
                return i8;
            }
            return i7 > i9 ? i9 : i7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i9 + " is less than minimum " + i8 + '.');
    }

    public static long o(long j7, long j8, long j9) {
        if (j8 <= j9) {
            if (j7 < j8) {
                return j8;
            }
            return j7 > j9 ? j9 : j7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j9 + " is less than minimum " + j8 + '.');
    }

    public static IntProgression p(int i7, int i8) {
        return IntProgression.INSTANCE.a(i7, i8, -1);
    }

    public static boolean q(ClosedRange closedRange, double d7) {
        Intrinsics.j(closedRange, "<this>");
        return closedRange.contains(Float.valueOf((float) d7));
    }

    public static int r(IntRange intRange, Random random) {
        Intrinsics.j(intRange, "<this>");
        Intrinsics.j(random, "random");
        try {
            return RandomKt.d(random, intRange);
        } catch (IllegalArgumentException e7) {
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    public static IntProgression s(IntProgression intProgression, int i7) {
        Intrinsics.j(intProgression, "<this>");
        c.a(i7 > 0, Integer.valueOf(i7));
        IntProgression.Companion companion = IntProgression.INSTANCE;
        int first = intProgression.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        int last = intProgression.getCom.mapbox.api.directions.v5.DirectionsCriteria.DESTINATION_LAST java.lang.String();
        if (intProgression.getStep() <= 0) {
            i7 = -i7;
        }
        return companion.a(first, last, i7);
    }

    public static IntRange t(int i7, int i8) {
        return i8 <= Integer.MIN_VALUE ? IntRange.INSTANCE.a() : new IntRange(i7, i8 - 1);
    }
}
