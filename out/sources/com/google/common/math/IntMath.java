package com.google.common.math;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.exoplayer2.PlaybackException;
import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.huawei.hms.framework.common.ExceptionCode;
import com.umeng.analytics.pro.bc;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public final class IntMath {

    @VisibleForTesting
    static final int FLOOR_SQRT_MAX_INT = 46340;

    @VisibleForTesting
    static final int MAX_POWER_OF_SQRT2_UNSIGNED = -1257966797;

    @VisibleForTesting
    static final int MAX_SIGNED_POWER_OF_TWO = 1073741824;

    @VisibleForTesting
    static final byte[] maxLog10ForLeadingZeros = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    @VisibleForTesting
    static final int[] powersOf10 = {1, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, ExceptionCode.CRASH_EXCEPTION, 100000000, 1000000000};

    @VisibleForTesting
    static final int[] halfPowersOf10 = {3, 31, TypedValues.AttributesType.TYPE_PATH_ROTATE, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
    private static final int[] factorials = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    @VisibleForTesting
    static int[] biggestBinomials = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* JADX INFO: renamed from: com.google.common.math.IntMath$1, reason: invalid class name */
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

    private IntMath() {
    }

    public static int binomial(int i7, int i8) {
        MathPreconditions.checkNonNegative("n", i7);
        MathPreconditions.checkNonNegative("k", i8);
        int i9 = 0;
        Preconditions.checkArgument(i8 <= i7, "k (%s) > n (%s)", i8, i7);
        if (i8 > (i7 >> 1)) {
            i8 = i7 - i8;
        }
        int[] iArr = biggestBinomials;
        if (i8 >= iArr.length || i7 > iArr[i8]) {
            return Integer.MAX_VALUE;
        }
        if (i8 == 0) {
            return 1;
        }
        if (i8 == 1) {
            return i7;
        }
        long j7 = 1;
        while (i9 < i8) {
            long j8 = j7 * ((long) (i7 - i9));
            i9++;
            j7 = j8 / ((long) i9);
        }
        return (int) j7;
    }

    @Beta
    public static int ceilingPowerOfTwo(int i7) {
        MathPreconditions.checkPositive("x", i7);
        if (i7 <= 1073741824) {
            return 1 << (-Integer.numberOfLeadingZeros(i7 - 1));
        }
        StringBuilder sb = new StringBuilder(58);
        sb.append("ceilingPowerOfTwo(");
        sb.append(i7);
        sb.append(") not representable as an int");
        throw new ArithmeticException(sb.toString());
    }

    public static int checkedAdd(int i7, int i8) {
        long j7 = ((long) i7) + ((long) i8);
        int i9 = (int) j7;
        MathPreconditions.checkNoOverflow(j7 == ((long) i9), "checkedAdd", i7, i8);
        return i9;
    }

    public static int checkedMultiply(int i7, int i8) {
        long j7 = ((long) i7) * ((long) i8);
        int i9 = (int) j7;
        MathPreconditions.checkNoOverflow(j7 == ((long) i9), "checkedMultiply", i7, i8);
        return i9;
    }

    public static int checkedPow(int i7, int i8) {
        MathPreconditions.checkNonNegative("exponent", i8);
        if (i7 == -2) {
            MathPreconditions.checkNoOverflow(i8 < 32, "checkedPow", i7, i8);
            return (i8 & 1) == 0 ? 1 << i8 : (-1) << i8;
        }
        if (i7 == -1) {
            return (i8 & 1) == 0 ? 1 : -1;
        }
        if (i7 == 0) {
            return i8 == 0 ? 1 : 0;
        }
        if (i7 == 1) {
            return 1;
        }
        if (i7 == 2) {
            MathPreconditions.checkNoOverflow(i8 < 31, "checkedPow", i7, i8);
            return 1 << i8;
        }
        int iCheckedMultiply = 1;
        while (i8 != 0) {
            if (i8 == 1) {
                return checkedMultiply(iCheckedMultiply, i7);
            }
            if ((i8 & 1) != 0) {
                iCheckedMultiply = checkedMultiply(iCheckedMultiply, i7);
            }
            i8 >>= 1;
            if (i8 > 0) {
                MathPreconditions.checkNoOverflow((-46340 <= i7) & (i7 <= FLOOR_SQRT_MAX_INT), "checkedPow", i7, i8);
                i7 *= i7;
            }
        }
        return iCheckedMultiply;
    }

    public static int checkedSubtract(int i7, int i8) {
        long j7 = ((long) i7) - ((long) i8);
        int i9 = (int) j7;
        MathPreconditions.checkNoOverflow(j7 == ((long) i9), "checkedSubtract", i7, i8);
        return i9;
    }

    public static int divide(int i7, int i8, RoundingMode roundingMode) {
        Preconditions.checkNotNull(roundingMode);
        if (i8 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i9 = i7 / i8;
        int i10 = i7 - (i8 * i9);
        if (i10 == 0) {
            return i9;
        }
        int i11 = ((i7 ^ i8) >> 31) | 1;
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(i10 == 0);
                return i9;
            case 2:
                return i9;
            case 3:
                if (i11 >= 0) {
                    return i9;
                }
                break;
            case 4:
                break;
            case 5:
                if (i11 <= 0) {
                    return i9;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i10);
                int iAbs2 = iAbs - (Math.abs(i8) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i9 & 1) != 0))) {
                            return i9;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i9;
                }
            default:
                throw new AssertionError();
        }
        return i9 + i11;
    }

    public static int factorial(int i7) {
        MathPreconditions.checkNonNegative("n", i7);
        int[] iArr = factorials;
        if (i7 < iArr.length) {
            return iArr[i7];
        }
        return Integer.MAX_VALUE;
    }

    @Beta
    public static int floorPowerOfTwo(int i7) {
        MathPreconditions.checkPositive("x", i7);
        return Integer.highestOneBit(i7);
    }

    public static int gcd(int i7, int i8) {
        MathPreconditions.checkNonNegative(bc.aB, i7);
        MathPreconditions.checkNonNegative("b", i8);
        if (i7 == 0) {
            return i8;
        }
        if (i8 == 0) {
            return i7;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i7);
        int iNumberOfTrailingZeros2 = i7 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(i8);
        int i9 = i8 >> iNumberOfTrailingZeros3;
        while (iNumberOfTrailingZeros2 != i9) {
            int i10 = iNumberOfTrailingZeros2 - i9;
            int i11 = (i10 >> 31) & i10;
            int i12 = (i10 - i11) - i11;
            i9 += i11;
            iNumberOfTrailingZeros2 = i12 >> Integer.numberOfTrailingZeros(i12);
        }
        return iNumberOfTrailingZeros2 << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros3);
    }

    public static boolean isPowerOfTwo(int i7) {
        return (i7 > 0) & ((i7 & (i7 + (-1))) == 0);
    }

    @Beta
    @GwtIncompatible
    public static boolean isPrime(int i7) {
        return LongMath.isPrime(i7);
    }

    @VisibleForTesting
    static int lessThanBranchFree(int i7, int i8) {
        return (~(~(i7 - i8))) >>> 31;
    }

    @GwtIncompatible
    public static int log10(int i7, RoundingMode roundingMode) {
        int iLessThanBranchFree;
        MathPreconditions.checkPositive("x", i7);
        int iLog10Floor = log10Floor(i7);
        int i8 = powersOf10[iLog10Floor];
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(i7 == i8);
            case 2:
            case 3:
                return iLog10Floor;
            case 4:
            case 5:
                iLessThanBranchFree = lessThanBranchFree(i8, i7);
                return iLog10Floor + iLessThanBranchFree;
            case 6:
            case 7:
            case 8:
                iLessThanBranchFree = lessThanBranchFree(halfPowersOf10[iLog10Floor], i7);
                return iLog10Floor + iLessThanBranchFree;
            default:
                throw new AssertionError();
        }
    }

    private static int log10Floor(int i7) {
        byte b7 = maxLog10ForLeadingZeros[Integer.numberOfLeadingZeros(i7)];
        return b7 - lessThanBranchFree(i7, powersOf10[b7]);
    }

    public static int log2(int i7, RoundingMode roundingMode) {
        MathPreconditions.checkPositive("x", i7);
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(i7));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i7 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i7);
                return (31 - iNumberOfLeadingZeros) + lessThanBranchFree(MAX_POWER_OF_SQRT2_UNSIGNED >>> iNumberOfLeadingZeros, i7);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i7);
    }

    public static int mean(int i7, int i8) {
        return (i7 & i8) + ((i7 ^ i8) >> 1);
    }

    public static int mod(int i7, int i8) {
        if (i8 > 0) {
            int i9 = i7 % i8;
            return i9 >= 0 ? i9 : i9 + i8;
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("Modulus ");
        sb.append(i8);
        sb.append(" must be > 0");
        throw new ArithmeticException(sb.toString());
    }

    @GwtIncompatible
    public static int pow(int i7, int i8) {
        MathPreconditions.checkNonNegative("exponent", i8);
        if (i7 == -2) {
            if (i8 < 32) {
                return (i8 & 1) == 0 ? 1 << i8 : -(1 << i8);
            }
            return 0;
        }
        if (i7 == -1) {
            return (i8 & 1) == 0 ? 1 : -1;
        }
        if (i7 == 0) {
            return i8 == 0 ? 1 : 0;
        }
        if (i7 == 1) {
            return 1;
        }
        if (i7 == 2) {
            if (i8 < 32) {
                return 1 << i8;
            }
            return 0;
        }
        int i9 = 1;
        while (i8 != 0) {
            if (i8 == 1) {
                return i7 * i9;
            }
            i9 *= (i8 & 1) == 0 ? 1 : i7;
            i7 *= i7;
            i8 >>= 1;
        }
        return i9;
    }

    @Beta
    public static int saturatedAdd(int i7, int i8) {
        return Ints.saturatedCast(((long) i7) + ((long) i8));
    }

    @Beta
    public static int saturatedMultiply(int i7, int i8) {
        return Ints.saturatedCast(((long) i7) * ((long) i8));
    }

    @Beta
    public static int saturatedPow(int i7, int i8) {
        MathPreconditions.checkNonNegative("exponent", i8);
        if (i7 == -2) {
            if (i8 >= 32) {
                return (i8 & 1) + Integer.MAX_VALUE;
            }
            return (i8 & 1) == 0 ? 1 << i8 : (-1) << i8;
        }
        if (i7 == -1) {
            return (i8 & 1) == 0 ? 1 : -1;
        }
        if (i7 == 0) {
            return i8 == 0 ? 1 : 0;
        }
        if (i7 == 1) {
            return 1;
        }
        if (i7 == 2) {
            if (i8 >= 31) {
                return Integer.MAX_VALUE;
            }
            return 1 << i8;
        }
        int i9 = ((i7 >>> 31) & i8 & 1) + Integer.MAX_VALUE;
        int iSaturatedMultiply = 1;
        while (i8 != 0) {
            if (i8 == 1) {
                return saturatedMultiply(iSaturatedMultiply, i7);
            }
            if ((i8 & 1) != 0) {
                iSaturatedMultiply = saturatedMultiply(iSaturatedMultiply, i7);
            }
            i8 >>= 1;
            if (i8 > 0) {
                if ((-46340 > i7) || (i7 > FLOOR_SQRT_MAX_INT)) {
                    return i9;
                }
                i7 *= i7;
            }
        }
        return iSaturatedMultiply;
    }

    @Beta
    public static int saturatedSubtract(int i7, int i8) {
        return Ints.saturatedCast(((long) i7) - ((long) i8));
    }

    @GwtIncompatible
    public static int sqrt(int i7, RoundingMode roundingMode) {
        int iLessThanBranchFree;
        MathPreconditions.checkNonNegative("x", i7);
        int iSqrtFloor = sqrtFloor(i7);
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.checkRoundingUnnecessary(iSqrtFloor * iSqrtFloor == i7);
            case 2:
            case 3:
                return iSqrtFloor;
            case 4:
            case 5:
                iLessThanBranchFree = lessThanBranchFree(iSqrtFloor * iSqrtFloor, i7);
                return iSqrtFloor + iLessThanBranchFree;
            case 6:
            case 7:
            case 8:
                iLessThanBranchFree = lessThanBranchFree((iSqrtFloor * iSqrtFloor) + iSqrtFloor, i7);
                return iSqrtFloor + iLessThanBranchFree;
            default:
                throw new AssertionError();
        }
    }

    private static int sqrtFloor(int i7) {
        return (int) Math.sqrt(i7);
    }
}
