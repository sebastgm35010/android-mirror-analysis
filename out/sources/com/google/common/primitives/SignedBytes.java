package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class SignedBytes {
    public static final byte MAX_POWER_OF_TWO = 64;

    private enum LexicographicalComparator implements Comparator<byte[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "SignedBytes.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int iMin = Math.min(bArr.length, bArr2.length);
            for (int i7 = 0; i7 < iMin; i7++) {
                int iCompare = SignedBytes.compare(bArr[i7], bArr2[i7]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return bArr.length - bArr2.length;
        }
    }

    private SignedBytes() {
    }

    public static byte checkedCast(long j7) {
        byte b7 = (byte) j7;
        Preconditions.checkArgument(((long) b7) == j7, "Out of range: %s", j7);
        return b7;
    }

    public static int compare(byte b7, byte b8) {
        return b7 - b8;
    }

    public static String join(String str, byte... bArr) {
        Preconditions.checkNotNull(str);
        if (bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 5);
        sb.append((int) bArr[0]);
        for (int i7 = 1; i7 < bArr.length; i7++) {
            sb.append(str);
            sb.append((int) bArr[i7]);
        }
        return sb.toString();
    }

    public static Comparator<byte[]> lexicographicalComparator() {
        return LexicographicalComparator.INSTANCE;
    }

    public static byte max(byte... bArr) {
        Preconditions.checkArgument(bArr.length > 0);
        byte b7 = bArr[0];
        for (int i7 = 1; i7 < bArr.length; i7++) {
            byte b8 = bArr[i7];
            if (b8 > b7) {
                b7 = b8;
            }
        }
        return b7;
    }

    public static byte min(byte... bArr) {
        Preconditions.checkArgument(bArr.length > 0);
        byte b7 = bArr[0];
        for (int i7 = 1; i7 < bArr.length; i7++) {
            byte b8 = bArr[i7];
            if (b8 < b7) {
                b7 = b8;
            }
        }
        return b7;
    }

    public static byte saturatedCast(long j7) {
        if (j7 > 127) {
            return Ascii.DEL;
        }
        return j7 < -128 ? UnsignedBytes.MAX_POWER_OF_TWO : (byte) j7;
    }

    public static void sortDescending(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        sortDescending(bArr, 0, bArr.length);
    }

    public static void sortDescending(byte[] bArr, int i7, int i8) {
        Preconditions.checkNotNull(bArr);
        Preconditions.checkPositionIndexes(i7, i8, bArr.length);
        Arrays.sort(bArr, i7, i8);
        Bytes.reverse(bArr, i7, i8);
    }
}
