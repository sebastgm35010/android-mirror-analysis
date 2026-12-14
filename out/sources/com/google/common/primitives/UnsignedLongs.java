package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtCompatible
public final class UnsignedLongs {
    public static final long MAX_VALUE = -1;

    enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(long[] jArr, long[] jArr2) {
            int iMin = Math.min(jArr.length, jArr2.length);
            for (int i7 = 0; i7 < iMin; i7++) {
                long j7 = jArr[i7];
                long j8 = jArr2[i7];
                if (j7 != j8) {
                    return UnsignedLongs.compare(j7, j8);
                }
            }
            return jArr.length - jArr2.length;
        }
    }

    private static final class ParseOverflowDetection {
        static final long[] maxValueDivs = new long[37];
        static final int[] maxValueMods = new int[37];
        static final int[] maxSafeDigits = new int[37];

        static {
            BigInteger bigInteger = new BigInteger("10000000000000000", 16);
            for (int i7 = 2; i7 <= 36; i7++) {
                long j7 = i7;
                maxValueDivs[i7] = UnsignedLongs.divide(-1L, j7);
                maxValueMods[i7] = (int) UnsignedLongs.remainder(-1L, j7);
                maxSafeDigits[i7] = bigInteger.toString(i7).length() - 1;
            }
        }

        private ParseOverflowDetection() {
        }

        static boolean overflowInParse(long j7, int i7, int i8) {
            if (j7 < 0) {
                return true;
            }
            long j8 = maxValueDivs[i8];
            if (j7 < j8) {
                return false;
            }
            return j7 > j8 || i7 > maxValueMods[i8];
        }
    }

    private UnsignedLongs() {
    }

    public static int compare(long j7, long j8) {
        return Longs.compare(flip(j7), flip(j8));
    }

    @CanIgnoreReturnValue
    public static long decode(String str) {
        ParseRequest parseRequestFromString = ParseRequest.fromString(str);
        try {
            return parseUnsignedLong(parseRequestFromString.rawValue, parseRequestFromString.radix);
        } catch (NumberFormatException e7) {
            String strValueOf = String.valueOf(str);
            NumberFormatException numberFormatException = new NumberFormatException(strValueOf.length() != 0 ? "Error parsing value: ".concat(strValueOf) : new String("Error parsing value: "));
            numberFormatException.initCause(e7);
            throw numberFormatException;
        }
    }

    public static long divide(long j7, long j8) {
        if (j8 < 0) {
            return compare(j7, j8) < 0 ? 0L : 1L;
        }
        if (j7 >= 0) {
            return j7 / j8;
        }
        long j9 = ((j7 >>> 1) / j8) << 1;
        return j9 + ((long) (compare(j7 - (j9 * j8), j8) < 0 ? 0 : 1));
    }

    private static long flip(long j7) {
        return j7 ^ Long.MIN_VALUE;
    }

    public static String join(String str, long... jArr) {
        Preconditions.checkNotNull(str);
        if (jArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(jArr.length * 5);
        sb.append(toString(jArr[0]));
        for (int i7 = 1; i7 < jArr.length; i7++) {
            sb.append(str);
            sb.append(toString(jArr[i7]));
        }
        return sb.toString();
    }

    public static Comparator<long[]> lexicographicalComparator() {
        return LexicographicalComparator.INSTANCE;
    }

    public static long max(long... jArr) {
        Preconditions.checkArgument(jArr.length > 0);
        long jFlip = flip(jArr[0]);
        for (int i7 = 1; i7 < jArr.length; i7++) {
            long jFlip2 = flip(jArr[i7]);
            if (jFlip2 > jFlip) {
                jFlip = jFlip2;
            }
        }
        return flip(jFlip);
    }

    public static long min(long... jArr) {
        Preconditions.checkArgument(jArr.length > 0);
        long jFlip = flip(jArr[0]);
        for (int i7 = 1; i7 < jArr.length; i7++) {
            long jFlip2 = flip(jArr[i7]);
            if (jFlip2 < jFlip) {
                jFlip = jFlip2;
            }
        }
        return flip(jFlip);
    }

    @CanIgnoreReturnValue
    public static long parseUnsignedLong(String str) {
        return parseUnsignedLong(str, 10);
    }

    public static long remainder(long j7, long j8) {
        if (j8 < 0) {
            return compare(j7, j8) < 0 ? j7 : j7 - j8;
        }
        if (j7 >= 0) {
            return j7 % j8;
        }
        long j9 = j7 - ((((j7 >>> 1) / j8) << 1) * j8);
        if (compare(j9, j8) < 0) {
            j8 = 0;
        }
        return j9 - j8;
    }

    public static void sort(long[] jArr) {
        Preconditions.checkNotNull(jArr);
        sort(jArr, 0, jArr.length);
    }

    public static void sortDescending(long[] jArr) {
        Preconditions.checkNotNull(jArr);
        sortDescending(jArr, 0, jArr.length);
    }

    public static String toString(long j7) {
        return toString(j7, 10);
    }

    @CanIgnoreReturnValue
    public static long parseUnsignedLong(String str, int i7) {
        Preconditions.checkNotNull(str);
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        if (i7 < 2 || i7 > 36) {
            StringBuilder sb = new StringBuilder(26);
            sb.append("illegal radix: ");
            sb.append(i7);
            throw new NumberFormatException(sb.toString());
        }
        int i8 = ParseOverflowDetection.maxSafeDigits[i7] - 1;
        long j7 = 0;
        for (int i9 = 0; i9 < str.length(); i9++) {
            int iDigit = Character.digit(str.charAt(i9), i7);
            if (iDigit == -1) {
                throw new NumberFormatException(str);
            }
            if (i9 > i8 && ParseOverflowDetection.overflowInParse(j7, iDigit, i7)) {
                throw new NumberFormatException(str.length() != 0 ? "Too large for unsigned long: ".concat(str) : new String("Too large for unsigned long: "));
            }
            j7 = (j7 * ((long) i7)) + ((long) iDigit);
        }
        return j7;
    }

    public static String toString(long j7, int i7) {
        Preconditions.checkArgument(i7 >= 2 && i7 <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i7);
        if (j7 == 0) {
            return "0";
        }
        if (j7 > 0) {
            return Long.toString(j7, i7);
        }
        int i8 = 64;
        char[] cArr = new char[64];
        int i9 = i7 - 1;
        if ((i7 & i9) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i7);
            do {
                i8--;
                cArr[i8] = Character.forDigit(((int) j7) & i9, i7);
                j7 >>>= iNumberOfTrailingZeros;
            } while (j7 != 0);
        } else {
            long jDivide = (i7 & 1) == 0 ? (j7 >>> 1) / ((long) (i7 >>> 1)) : divide(j7, i7);
            long j8 = i7;
            int i10 = 63;
            cArr[63] = Character.forDigit((int) (j7 - (jDivide * j8)), i7);
            while (jDivide > 0) {
                i10--;
                cArr[i10] = Character.forDigit((int) (jDivide % j8), i7);
                jDivide /= j8;
            }
            i8 = i10;
        }
        return new String(cArr, i8, 64 - i8);
    }

    public static void sort(long[] jArr, int i7, int i8) {
        Preconditions.checkNotNull(jArr);
        Preconditions.checkPositionIndexes(i7, i8, jArr.length);
        for (int i9 = i7; i9 < i8; i9++) {
            jArr[i9] = flip(jArr[i9]);
        }
        Arrays.sort(jArr, i7, i8);
        while (i7 < i8) {
            jArr[i7] = flip(jArr[i7]);
            i7++;
        }
    }

    public static void sortDescending(long[] jArr, int i7, int i8) {
        Preconditions.checkNotNull(jArr);
        Preconditions.checkPositionIndexes(i7, i8, jArr.length);
        for (int i9 = i7; i9 < i8; i9++) {
            jArr[i9] = Long.MAX_VALUE ^ jArr[i9];
        }
        Arrays.sort(jArr, i7, i8);
        while (i7 < i8) {
            jArr[i7] = jArr[i7] ^ Long.MAX_VALUE;
            i7++;
        }
    }
}
