package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public final class DoubleMath {

    @VisibleForTesting
    static final int MAX_FACTORIAL = 170;
    private static final double MAX_INT_AS_DOUBLE = 2.147483647E9d;
    private static final double MAX_LONG_AS_DOUBLE_PLUS_ONE = 9.223372036854776E18d;
    private static final double MIN_INT_AS_DOUBLE = -2.147483648E9d;
    private static final double MIN_LONG_AS_DOUBLE = -9.223372036854776E18d;
    private static final double LN_2 = Math.log(2.0d);

    @VisibleForTesting
    static final double[] everySixteenthFactorial = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: renamed from: com.google.common.math.DoubleMath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$math$RoundingMode;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            $SwitchMap$java$math$RoundingMode = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private DoubleMath() {
    }

    @CanIgnoreReturnValue
    @GwtIncompatible
    private static double checkFinite(double d7) {
        Preconditions.checkArgument(DoubleUtils.isFinite(d7));
        return d7;
    }

    public static double factorial(int i7) {
        MathPreconditions.checkNonNegative("n", i7);
        if (i7 > MAX_FACTORIAL) {
            return Double.POSITIVE_INFINITY;
        }
        double d7 = 1.0d;
        for (int i8 = (i7 & (-16)) + 1; i8 <= i7; i8++) {
            d7 *= (double) i8;
        }
        return d7 * everySixteenthFactorial[i7 >> 4];
    }

    public static int fuzzyCompare(double d7, double d8, double d9) {
        if (fuzzyEquals(d7, d8, d9)) {
            return 0;
        }
        if (d7 < d8) {
            return -1;
        }
        if (d7 > d8) {
            return 1;
        }
        return Booleans.compare(Double.isNaN(d7), Double.isNaN(d8));
    }

    public static boolean fuzzyEquals(double d7, double d8, double d9) {
        MathPreconditions.checkNonNegative("tolerance", d9);
        return Math.copySign(d7 - d8, 1.0d) <= d9 || d7 == d8 || (Double.isNaN(d7) && Double.isNaN(d8));
    }

    @GwtIncompatible
    public static boolean isMathematicalInteger(double d7) {
        return DoubleUtils.isFinite(d7) && (d7 == 0.0d || 52 - Long.numberOfTrailingZeros(DoubleUtils.getSignificand(d7)) <= Math.getExponent(d7));
    }

    @GwtIncompatible
    public static boolean isPowerOfTwo(double d7) {
        if (d7 <= 0.0d || !DoubleUtils.isFinite(d7)) {
            return false;
        }
        long significand = DoubleUtils.getSignificand(d7);
        return (significand & (significand - 1)) == 0;
    }

    public static double log2(double d7) {
        return Math.log(d7) / LN_2;
    }

    @GwtIncompatible
    @Deprecated
    public static double mean(double... dArr) {
        Preconditions.checkArgument(dArr.length > 0, "Cannot take mean of 0 values");
        double dCheckFinite = checkFinite(dArr[0]);
        long j7 = 1;
        for (int i7 = 1; i7 < dArr.length; i7++) {
            checkFinite(dArr[i7]);
            j7++;
            dCheckFinite += (dArr[i7] - dCheckFinite) / j7;
        }
        return dCheckFinite;
    }

    @GwtIncompatible
    static double roundIntermediate(double d7, RoundingMode roundingMode) {
        if (!DoubleUtils.isFinite(d7)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(isMathematicalInteger(d7));
                return d7;
            case 2:
                return (d7 >= 0.0d || isMathematicalInteger(d7)) ? d7 : ((long) d7) - 1;
            case 3:
                return (d7 <= 0.0d || isMathematicalInteger(d7)) ? d7 : ((long) d7) + 1;
            case 4:
                return d7;
            case 5:
                if (isMathematicalInteger(d7)) {
                    return d7;
                }
                return ((long) d7) + ((long) (d7 > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(d7);
            case 7:
                double dRint = Math.rint(d7);
                return Math.abs(d7 - dRint) == 0.5d ? d7 + Math.copySign(0.5d, d7) : dRint;
            case 8:
                double dRint2 = Math.rint(d7);
                return Math.abs(d7 - dRint2) == 0.5d ? d7 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    @GwtIncompatible
    public static BigInteger roundToBigInteger(double d7, RoundingMode roundingMode) {
        double dRoundIntermediate = roundIntermediate(d7, roundingMode);
        if ((MIN_LONG_AS_DOUBLE - dRoundIntermediate < 1.0d) && (dRoundIntermediate < MAX_LONG_AS_DOUBLE_PLUS_ONE)) {
            return BigInteger.valueOf((long) dRoundIntermediate);
        }
        BigInteger bigIntegerShiftLeft = BigInteger.valueOf(DoubleUtils.getSignificand(dRoundIntermediate)).shiftLeft(Math.getExponent(dRoundIntermediate) - 52);
        return dRoundIntermediate < 0.0d ? bigIntegerShiftLeft.negate() : bigIntegerShiftLeft;
    }

    @GwtIncompatible
    public static int roundToInt(double d7, RoundingMode roundingMode) {
        double dRoundIntermediate = roundIntermediate(d7, roundingMode);
        MathPreconditions.checkInRangeForRoundingInputs((dRoundIntermediate > -2.147483649E9d) & (dRoundIntermediate < 2.147483648E9d), d7, roundingMode);
        return (int) dRoundIntermediate;
    }

    @GwtIncompatible
    public static long roundToLong(double d7, RoundingMode roundingMode) {
        double dRoundIntermediate = roundIntermediate(d7, roundingMode);
        MathPreconditions.checkInRangeForRoundingInputs((MIN_LONG_AS_DOUBLE - dRoundIntermediate < 1.0d) & (dRoundIntermediate < MAX_LONG_AS_DOUBLE_PLUS_ONE), d7, roundingMode);
        return (long) dRoundIntermediate;
    }

    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    @GwtIncompatible
    public static int log2(double d7, RoundingMode roundingMode) {
        boolean z6;
        boolean z7;
        boolean zIsPowerOfTwo;
        Preconditions.checkArgument(d7 > 0.0d && DoubleUtils.isFinite(d7), "x must be positive and finite");
        int exponent = Math.getExponent(d7);
        if (!DoubleUtils.isNormal(d7)) {
            return log2(d7 * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(d7));
                return exponent;
            case 2:
                return exponent;
            case 3:
                z6 = !isPowerOfTwo(d7);
                if (!z6) {
                    return exponent;
                }
                return exponent + 1;
            case 4:
                z7 = exponent < 0;
                zIsPowerOfTwo = isPowerOfTwo(d7);
                z6 = (!zIsPowerOfTwo) & z7;
                if (!z6) {
                    return exponent;
                }
                return exponent + 1;
            case 5:
                z7 = exponent >= 0;
                zIsPowerOfTwo = isPowerOfTwo(d7);
                z6 = (!zIsPowerOfTwo) & z7;
                if (!z6) {
                    return exponent;
                }
                return exponent + 1;
            case 6:
            case 7:
            case 8:
                double dScaleNormalize = DoubleUtils.scaleNormalize(d7);
                if (dScaleNormalize * dScaleNormalize <= 2.0d) {
                    return exponent;
                }
                return exponent + 1;
            default:
                throw new AssertionError();
        }
    }

    @Deprecated
    public static double mean(int... iArr) {
        Preconditions.checkArgument(iArr.length > 0, "Cannot take mean of 0 values");
        long j7 = 0;
        for (int i7 : iArr) {
            j7 += (long) i7;
        }
        return j7 / ((double) iArr.length);
    }

    @Deprecated
    public static double mean(long... jArr) {
        Preconditions.checkArgument(jArr.length > 0, "Cannot take mean of 0 values");
        double d7 = jArr[0];
        long j7 = 1;
        for (int i7 = 1; i7 < jArr.length; i7++) {
            j7++;
            d7 += (jArr[i7] - d7) / j7;
        }
        return d7;
    }

    @GwtIncompatible
    @Deprecated
    public static double mean(Iterable<? extends Number> iterable) {
        return mean(iterable.iterator());
    }

    @GwtIncompatible
    @Deprecated
    public static double mean(Iterator<? extends Number> it) {
        Preconditions.checkArgument(it.hasNext(), "Cannot take mean of 0 values");
        double dCheckFinite = checkFinite(it.next().doubleValue());
        long j7 = 1;
        while (it.hasNext()) {
            j7++;
            dCheckFinite += (checkFinite(it.next().doubleValue()) - dCheckFinite) / j7;
        }
        return dCheckFinite;
    }
}
