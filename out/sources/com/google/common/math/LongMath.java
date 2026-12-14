package com.google.common.math;

import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.MediaPeriodQueue;
import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Longs;
import com.google.common.primitives.UnsignedLongs;
import com.umeng.analytics.pro.bc;
import java.math.RoundingMode;
import okhttp3.internal.connection.RealConnection;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public final class LongMath {

    @VisibleForTesting
    static final long FLOOR_SQRT_MAX_LONG = 3037000499L;

    @VisibleForTesting
    static final long MAX_POWER_OF_SQRT2_UNSIGNED = -5402926248376769404L;

    @VisibleForTesting
    static final long MAX_SIGNED_POWER_OF_TWO = 4611686018427387904L;
    private static final int SIEVE_30 = -545925251;

    @VisibleForTesting
    static final byte[] maxLog10ForLeadingZeros = {19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};

    @VisibleForTesting
    @GwtIncompatible
    static final long[] powersOf10 = {1, 10, 100, 1000, WorkRequest.MIN_BACKOFF_MILLIS, 100000, 1000000, 10000000, 100000000, C.NANOS_PER_SECOND, RealConnection.IDLE_CONNECTION_HEALTHY_NS, 100000000000L, MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    @VisibleForTesting
    @GwtIncompatible
    static final long[] halfPowersOf10 = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};
    static final long[] factorials = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};
    static final int[] biggestBinomials = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, 265, 206, 169, 143, 125, 111, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};

    @VisibleForTesting
    static final int[] biggestSimpleBinomials = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, 419, 287, FtpReply.REPLY_214_HELP_MESSAGE, 169, 139, 119, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};
    private static final long[][] millerRabinBaseSets = {new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};

    /* JADX INFO: renamed from: com.google.common.math.LongMath$1, reason: invalid class name */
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
                $SwitchMap$java$math$RoundingMode[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private enum MillerRabinTester {
        SMALL { // from class: com.google.common.math.LongMath.MillerRabinTester.1
            @Override // com.google.common.math.LongMath.MillerRabinTester
            long mulMod(long j7, long j8, long j9) {
                return (j7 * j8) % j9;
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            long squareMod(long j7, long j8) {
                return (j7 * j7) % j8;
            }
        },
        LARGE { // from class: com.google.common.math.LongMath.MillerRabinTester.2
            private long plusMod(long j7, long j8, long j9) {
                long j10 = j7 + j8;
                return j7 >= j9 - j8 ? j10 - j9 : j10;
            }

            private long times2ToThe32Mod(long j7, long j8) {
                int i7 = 32;
                do {
                    int iMin = Math.min(i7, Long.numberOfLeadingZeros(j7));
                    j7 = UnsignedLongs.remainder(j7 << iMin, j8);
                    i7 -= iMin;
                } while (i7 > 0);
                return j7;
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            long mulMod(long j7, long j8, long j9) {
                long j10 = j7 >>> 32;
                long j11 = j8 >>> 32;
                long j12 = j7 & 4294967295L;
                long j13 = j8 & 4294967295L;
                long jTimes2ToThe32Mod = times2ToThe32Mod(j10 * j11, j9) + (j10 * j13);
                if (jTimes2ToThe32Mod < 0) {
                    jTimes2ToThe32Mod = UnsignedLongs.remainder(jTimes2ToThe32Mod, j9);
                }
                return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + (j11 * j12), j9), UnsignedLongs.remainder(j12 * j13, j9), j9);
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            long squareMod(long j7, long j8) {
                long j9 = j7 >>> 32;
                long j10 = j7 & 4294967295L;
                long jTimes2ToThe32Mod = times2ToThe32Mod(j9 * j9, j8);
                long jRemainder = j9 * j10 * 2;
                if (jRemainder < 0) {
                    jRemainder = UnsignedLongs.remainder(jRemainder, j8);
                }
                return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + jRemainder, j8), UnsignedLongs.remainder(j10 * j10, j8), j8);
            }
        };

        private long powMod(long j7, long j8, long j9) {
            long jMulMod = 1;
            while (j8 != 0) {
                if ((j8 & 1) != 0) {
                    jMulMod = mulMod(jMulMod, j7, j9);
                }
                j7 = squareMod(j7, j9);
                j8 >>= 1;
            }
            return jMulMod;
        }

        static boolean test(long j7, long j8) {
            return (j8 <= LongMath.FLOOR_SQRT_MAX_LONG ? SMALL : LARGE).testWitness(j7, j8);
        }

        private boolean testWitness(long j7, long j8) {
            long j9 = j8 - 1;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j9);
            long j10 = j9 >> iNumberOfTrailingZeros;
            long j11 = j7 % j8;
            if (j11 == 0) {
                return true;
            }
            long jPowMod = powMod(j11, j10, j8);
            if (jPowMod == 1) {
                return true;
            }
            int i7 = 0;
            while (jPowMod != j9) {
                i7++;
                if (i7 == iNumberOfTrailingZeros) {
                    return false;
                }
                jPowMod = squareMod(jPowMod, j8);
            }
            return true;
        }

        abstract long mulMod(long j7, long j8, long j9);

        abstract long squareMod(long j7, long j8);

        /* synthetic */ MillerRabinTester(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private LongMath() {
    }

    public static long binomial(int i7, int i8) {
        MathPreconditions.checkNonNegative("n", i7);
        MathPreconditions.checkNonNegative("k", i8);
        Preconditions.checkArgument(i8 <= i7, "k (%s) > n (%s)", i8, i7);
        if (i8 > (i7 >> 1)) {
            i8 = i7 - i8;
        }
        long jMultiplyFraction = 1;
        if (i8 == 0) {
            return 1L;
        }
        if (i8 == 1) {
            return i7;
        }
        long[] jArr = factorials;
        if (i7 < jArr.length) {
            return jArr[i7] / (jArr[i8] * jArr[i7 - i8]);
        }
        int[] iArr = biggestBinomials;
        if (i8 >= iArr.length || i7 > iArr[i8]) {
            return Long.MAX_VALUE;
        }
        int[] iArr2 = biggestSimpleBinomials;
        if (i8 < iArr2.length && i7 <= iArr2[i8]) {
            int i9 = i7 - 1;
            long j7 = i7;
            for (int i10 = 2; i10 <= i8; i10++) {
                j7 = (j7 * ((long) i9)) / ((long) i10);
                i9--;
            }
            return j7;
        }
        long j8 = i7;
        int iLog2 = log2(j8, RoundingMode.CEILING);
        int i11 = i7 - 1;
        int i12 = iLog2;
        int i13 = 2;
        long j9 = j8;
        long j10 = 1;
        while (i13 <= i8) {
            i12 += iLog2;
            if (i12 < 63) {
                j9 *= (long) i11;
                j10 *= (long) i13;
            } else {
                jMultiplyFraction = multiplyFraction(jMultiplyFraction, j9, j10);
                j9 = i11;
                j10 = i13;
                i12 = iLog2;
            }
            i13++;
            i11--;
        }
        return multiplyFraction(jMultiplyFraction, j9, j10);
    }

    @Beta
    public static long ceilingPowerOfTwo(long j7) {
        MathPreconditions.checkPositive("x", j7);
        if (j7 <= 4611686018427387904L) {
            return 1 << (-Long.numberOfLeadingZeros(j7 - 1));
        }
        StringBuilder sb = new StringBuilder(70);
        sb.append("ceilingPowerOfTwo(");
        sb.append(j7);
        sb.append(") is not representable as a long");
        throw new ArithmeticException(sb.toString());
    }

    @GwtIncompatible
    public static long checkedAdd(long j7, long j8) {
        long j9 = j7 + j8;
        MathPreconditions.checkNoOverflow(((j7 ^ j8) < 0) | ((j7 ^ j9) >= 0), "checkedAdd", j7, j8);
        return j9;
    }

    public static long checkedMultiply(long j7, long j8) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j7) + Long.numberOfLeadingZeros(~j7) + Long.numberOfLeadingZeros(j8) + Long.numberOfLeadingZeros(~j8);
        if (iNumberOfLeadingZeros > 65) {
            return j7 * j8;
        }
        MathPreconditions.checkNoOverflow(iNumberOfLeadingZeros >= 64, "checkedMultiply", j7, j8);
        MathPreconditions.checkNoOverflow((j7 >= 0) | (j8 != Long.MIN_VALUE), "checkedMultiply", j7, j8);
        long j9 = j7 * j8;
        MathPreconditions.checkNoOverflow(j7 == 0 || j9 / j7 == j8, "checkedMultiply", j7, j8);
        return j9;
    }

    @GwtIncompatible
    public static long checkedPow(long j7, int i7) {
        MathPreconditions.checkNonNegative("exponent", i7);
        long jCheckedMultiply = 1;
        if ((j7 >= -2) && (j7 <= 2)) {
            int i8 = (int) j7;
            if (i8 == -2) {
                MathPreconditions.checkNoOverflow(i7 < 64, "checkedPow", j7, i7);
                return (i7 & 1) == 0 ? 1 << i7 : (-1) << i7;
            }
            if (i8 == -1) {
                return (i7 & 1) == 0 ? 1L : -1L;
            }
            if (i8 == 0) {
                return i7 == 0 ? 1L : 0L;
            }
            if (i8 == 1) {
                return 1L;
            }
            if (i8 != 2) {
                throw new AssertionError();
            }
            MathPreconditions.checkNoOverflow(i7 < 63, "checkedPow", j7, i7);
            return 1 << i7;
        }
        long j8 = j7;
        int i9 = i7;
        while (i9 != 0) {
            if (i9 == 1) {
                return checkedMultiply(jCheckedMultiply, j8);
            }
            if ((i9 & 1) != 0) {
                jCheckedMultiply = checkedMultiply(jCheckedMultiply, j8);
            }
            long j9 = jCheckedMultiply;
            int i10 = i9 >> 1;
            if (i10 > 0) {
                MathPreconditions.checkNoOverflow(-3037000499L <= j8 && j8 <= FLOOR_SQRT_MAX_LONG, "checkedPow", j8, i10);
                j8 *= j8;
            }
            i9 = i10;
            jCheckedMultiply = j9;
        }
        return jCheckedMultiply;
    }

    @GwtIncompatible
    public static long checkedSubtract(long j7, long j8) {
        long j9 = j7 - j8;
        MathPreconditions.checkNoOverflow(((j7 ^ j8) >= 0) | ((j7 ^ j9) >= 0), "checkedSubtract", j7, j8);
        return j9;
    }

    @GwtIncompatible
    public static long divide(long j7, long j8, RoundingMode roundingMode) {
        Preconditions.checkNotNull(roundingMode);
        long j9 = j7 / j8;
        long j10 = j7 - (j8 * j9);
        if (j10 == 0) {
            return j9;
        }
        int i7 = ((int) ((j7 ^ j8) >> 63)) | 1;
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(j10 == 0);
                return j9;
            case 2:
                return j9;
            case 3:
                if (i7 >= 0) {
                    return j9;
                }
                break;
            case 4:
                break;
            case 5:
                if (i7 <= 0) {
                    return j9;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j10);
                long jAbs2 = jAbs - (Math.abs(j8) - jAbs);
                if (jAbs2 == 0) {
                    if (!((((1 & j9) != 0) & (roundingMode == RoundingMode.HALF_EVEN)) | (roundingMode == RoundingMode.HALF_UP))) {
                        return j9;
                    }
                } else if (jAbs2 <= 0) {
                    return j9;
                }
            default:
                throw new AssertionError();
        }
        return j9 + ((long) i7);
    }

    @GwtIncompatible
    public static long factorial(int i7) {
        MathPreconditions.checkNonNegative("n", i7);
        long[] jArr = factorials;
        if (i7 < jArr.length) {
            return jArr[i7];
        }
        return Long.MAX_VALUE;
    }

    static boolean fitsInInt(long j7) {
        return ((long) ((int) j7)) == j7;
    }

    @Beta
    public static long floorPowerOfTwo(long j7) {
        MathPreconditions.checkPositive("x", j7);
        return 1 << (63 - Long.numberOfLeadingZeros(j7));
    }

    public static long gcd(long j7, long j8) {
        MathPreconditions.checkNonNegative(bc.aB, j7);
        MathPreconditions.checkNonNegative("b", j8);
        if (j7 == 0) {
            return j8;
        }
        if (j8 == 0) {
            return j7;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j7);
        long jNumberOfTrailingZeros = j7 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j8);
        long j9 = j8 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j9) {
            long j10 = jNumberOfTrailingZeros - j9;
            long j11 = (j10 >> 63) & j10;
            long j12 = (j10 - j11) - j11;
            j9 += j11;
            jNumberOfTrailingZeros = j12 >> Long.numberOfTrailingZeros(j12);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static boolean isPowerOfTwo(long j7) {
        return (j7 > 0) & ((j7 & (j7 - 1)) == 0);
    }

    @Beta
    @GwtIncompatible
    public static boolean isPrime(long j7) {
        if (j7 < 2) {
            MathPreconditions.checkNonNegative("n", j7);
            return false;
        }
        if (j7 < 66) {
            return ((722865708377213483 >> (((int) j7) + (-2))) & 1) != 0;
        }
        if (((1 << ((int) (j7 % 30))) & SIEVE_30) != 0 || j7 % 7 == 0 || j7 % 11 == 0 || j7 % 13 == 0) {
            return false;
        }
        if (j7 < 289) {
            return true;
        }
        for (long[] jArr : millerRabinBaseSets) {
            if (j7 <= jArr[0]) {
                for (int i7 = 1; i7 < jArr.length; i7++) {
                    if (!MillerRabinTester.test(jArr[i7], j7)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new AssertionError();
    }

    @VisibleForTesting
    static int lessThanBranchFree(long j7, long j8) {
        return (int) ((~(~(j7 - j8))) >>> 63);
    }

    @GwtIncompatible
    public static int log10(long j7, RoundingMode roundingMode) {
        int iLessThanBranchFree;
        MathPreconditions.checkPositive("x", j7);
        int iLog10Floor = log10Floor(j7);
        long j8 = powersOf10[iLog10Floor];
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(j7 == j8);
            case 2:
            case 3:
                return iLog10Floor;
            case 4:
            case 5:
                iLessThanBranchFree = lessThanBranchFree(j8, j7);
                return iLog10Floor + iLessThanBranchFree;
            case 6:
            case 7:
            case 8:
                iLessThanBranchFree = lessThanBranchFree(halfPowersOf10[iLog10Floor], j7);
                return iLog10Floor + iLessThanBranchFree;
            default:
                throw new AssertionError();
        }
    }

    @GwtIncompatible
    static int log10Floor(long j7) {
        byte b7 = maxLog10ForLeadingZeros[Long.numberOfLeadingZeros(j7)];
        return b7 - lessThanBranchFree(j7, powersOf10[b7]);
    }

    public static int log2(long j7, RoundingMode roundingMode) {
        MathPreconditions.checkPositive("x", j7);
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(j7));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 64 - Long.numberOfLeadingZeros(j7 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j7);
                return (63 - iNumberOfLeadingZeros) + lessThanBranchFree(MAX_POWER_OF_SQRT2_UNSIGNED >>> iNumberOfLeadingZeros, j7);
            default:
                throw new AssertionError("impossible");
        }
        return 63 - Long.numberOfLeadingZeros(j7);
    }

    public static long mean(long j7, long j8) {
        return (j7 & j8) + ((j7 ^ j8) >> 1);
    }

    @GwtIncompatible
    public static int mod(long j7, int i7) {
        return (int) mod(j7, i7);
    }

    static long multiplyFraction(long j7, long j8, long j9) {
        if (j7 == 1) {
            return j8 / j9;
        }
        long jGcd = gcd(j7, j9);
        return (j7 / jGcd) * (j8 / (j9 / jGcd));
    }

    @GwtIncompatible
    public static long pow(long j7, int i7) {
        MathPreconditions.checkNonNegative("exponent", i7);
        if (-2 > j7 || j7 > 2) {
            long j8 = 1;
            while (i7 != 0) {
                if (i7 == 1) {
                    return j8 * j7;
                }
                j8 *= (i7 & 1) == 0 ? 1L : j7;
                j7 *= j7;
                i7 >>= 1;
            }
            return j8;
        }
        int i8 = (int) j7;
        if (i8 == -2) {
            if (i7 < 64) {
                return (i7 & 1) == 0 ? 1 << i7 : -(1 << i7);
            }
            return 0L;
        }
        if (i8 == -1) {
            return (i7 & 1) == 0 ? 1L : -1L;
        }
        if (i8 == 0) {
            return i7 == 0 ? 1L : 0L;
        }
        if (i8 == 1) {
            return 1L;
        }
        if (i8 != 2) {
            throw new AssertionError();
        }
        if (i7 < 64) {
            return 1 << i7;
        }
        return 0L;
    }

    @GwtIncompatible
    public static double roundToDouble(long j7, RoundingMode roundingMode) {
        double dNextUp;
        long jCeil;
        double d7 = j7;
        long jFloor = (long) d7;
        int iCompare = jFloor == Long.MAX_VALUE ? -1 : Longs.compare(j7, jFloor);
        int[] iArr = AnonymousClass1.$SwitchMap$java$math$RoundingMode;
        switch (iArr[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(iCompare == 0);
                return d7;
            case 2:
                if (j7 >= 0) {
                    return iCompare >= 0 ? d7 : DoubleUtils.nextDown(d7);
                }
                return iCompare <= 0 ? d7 : Math.nextUp(d7);
            case 3:
                return iCompare >= 0 ? d7 : DoubleUtils.nextDown(d7);
            case 4:
                if (j7 >= 0) {
                    return iCompare <= 0 ? d7 : Math.nextUp(d7);
                }
                return iCompare >= 0 ? d7 : DoubleUtils.nextDown(d7);
            case 5:
                return iCompare <= 0 ? d7 : Math.nextUp(d7);
            case 6:
            case 7:
            case 8:
                if (iCompare >= 0) {
                    dNextUp = Math.nextUp(d7);
                    jCeil = (long) Math.ceil(dNextUp);
                } else {
                    double dNextDown = DoubleUtils.nextDown(d7);
                    jFloor = (long) Math.floor(dNextDown);
                    dNextUp = d7;
                    d7 = dNextDown;
                    jCeil = jFloor;
                }
                long j8 = j7 - jFloor;
                long j9 = jCeil - j7;
                if (jCeil == Long.MAX_VALUE) {
                    j9++;
                }
                int iCompare2 = Longs.compare(j8, j9);
                if (iCompare2 < 0) {
                    return d7;
                }
                if (iCompare2 > 0) {
                    return dNextUp;
                }
                int i7 = iArr[roundingMode.ordinal()];
                if (i7 == 6) {
                    return j7 >= 0 ? d7 : dNextUp;
                }
                if (i7 == 7) {
                    return j7 >= 0 ? dNextUp : d7;
                }
                if (i7 == 8) {
                    return (DoubleUtils.getSignificand(d7) & 1) == 0 ? d7 : dNextUp;
                }
                throw new AssertionError("impossible");
            default:
                throw new AssertionError("impossible");
        }
    }

    @Beta
    public static long saturatedAdd(long j7, long j8) {
        long j9 = j7 + j8;
        return (((j8 ^ j7) > 0L ? 1 : ((j8 ^ j7) == 0L ? 0 : -1)) < 0) | ((j7 ^ j9) >= 0) ? j9 : ((j9 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    @Beta
    public static long saturatedMultiply(long j7, long j8) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j7) + Long.numberOfLeadingZeros(~j7) + Long.numberOfLeadingZeros(j8) + Long.numberOfLeadingZeros(~j8);
        if (iNumberOfLeadingZeros > 65) {
            return j7 * j8;
        }
        long j9 = ((j7 ^ j8) >>> 63) + Long.MAX_VALUE;
        if ((iNumberOfLeadingZeros < 64) || ((j8 == Long.MIN_VALUE) & (j7 < 0))) {
            return j9;
        }
        long j10 = j7 * j8;
        return (j7 == 0 || j10 / j7 == j8) ? j10 : j9;
    }

    @Beta
    public static long saturatedPow(long j7, int i7) {
        MathPreconditions.checkNonNegative("exponent", i7);
        long jSaturatedMultiply = 1;
        if (!(j7 >= -2) || !(j7 <= 2)) {
            long j8 = ((j7 >>> 63) & ((long) (i7 & 1))) + Long.MAX_VALUE;
            while (i7 != 0) {
                if (i7 == 1) {
                    return saturatedMultiply(jSaturatedMultiply, j7);
                }
                if ((i7 & 1) != 0) {
                    jSaturatedMultiply = saturatedMultiply(jSaturatedMultiply, j7);
                }
                i7 >>= 1;
                if (i7 > 0) {
                    if ((-3037000499L > j7) || (j7 > FLOOR_SQRT_MAX_LONG)) {
                        return j8;
                    }
                    j7 *= j7;
                }
            }
            return jSaturatedMultiply;
        }
        int i8 = (int) j7;
        if (i8 == -2) {
            if (i7 >= 64) {
                return ((long) (i7 & 1)) + Long.MAX_VALUE;
            }
            return (i7 & 1) == 0 ? 1 << i7 : (-1) << i7;
        }
        if (i8 == -1) {
            return (i7 & 1) == 0 ? 1L : -1L;
        }
        if (i8 == 0) {
            return i7 == 0 ? 1L : 0L;
        }
        if (i8 == 1) {
            return 1L;
        }
        if (i8 != 2) {
            throw new AssertionError();
        }
        if (i7 >= 63) {
            return Long.MAX_VALUE;
        }
        return 1 << i7;
    }

    @Beta
    public static long saturatedSubtract(long j7, long j8) {
        long j9 = j7 - j8;
        return (((j8 ^ j7) > 0L ? 1 : ((j8 ^ j7) == 0L ? 0 : -1)) >= 0) | ((j7 ^ j9) >= 0) ? j9 : ((j9 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    @GwtIncompatible
    public static long sqrt(long j7, RoundingMode roundingMode) {
        MathPreconditions.checkNonNegative("x", j7);
        if (fitsInInt(j7)) {
            return IntMath.sqrt((int) j7, roundingMode);
        }
        long jSqrt = (long) Math.sqrt(j7);
        long j8 = jSqrt * jSqrt;
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(j8 == j7);
                return jSqrt;
            case 2:
            case 3:
                return j7 < j8 ? jSqrt - 1 : jSqrt;
            case 4:
            case 5:
                return j7 > j8 ? jSqrt + 1 : jSqrt;
            case 6:
            case 7:
            case 8:
                long j9 = jSqrt - ((long) (j7 < j8 ? 1 : 0));
                return j9 + ((long) lessThanBranchFree((j9 * j9) + j9, j7));
            default:
                throw new AssertionError();
        }
    }

    @GwtIncompatible
    public static long mod(long j7, long j8) {
        if (j8 <= 0) {
            throw new ArithmeticException("Modulus must be positive");
        }
        long j9 = j7 % j8;
        return j9 >= 0 ? j9 : j9 + j8;
    }
}
