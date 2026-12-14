package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
public final class Utf8 {
    private Utf8() {
    }

    public static int encodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i7 = 0;
        while (i7 < length && charSequence.charAt(i7) < 128) {
            i7++;
        }
        int iEncodedLengthGeneral = length;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt >= 2048) {
                iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i7);
                break;
            }
            iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
            i7++;
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        long j7 = ((long) iEncodedLengthGeneral) + 4294967296L;
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(j7);
        throw new IllegalArgumentException(sb.toString());
    }

    private static int encodedLengthGeneral(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = 0;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt < 2048) {
                i8 += (127 - cCharAt) >>> 31;
            } else {
                i8 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i7) == cCharAt) {
                        throw new IllegalArgumentException(unpairedSurrogateMsg(i7));
                    }
                    i7++;
                }
            }
            i7++;
        }
        return i8;
    }

    public static boolean isWellFormed(byte[] bArr) {
        return isWellFormed(bArr, 0, bArr.length);
    }

    private static boolean isWellFormedSlowPath(byte[] bArr, int i7, int i8) {
        byte b7;
        while (i7 < i8) {
            int i9 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 < 0) {
                if (b8 < -32) {
                    if (i9 != i8 && b8 >= -62) {
                        i7 += 2;
                        if (bArr[i9] > -65) {
                        }
                    }
                    return false;
                }
                if (b8 < -16) {
                    int i10 = i7 + 2;
                    if (i10 < i8 && (b7 = bArr[i9]) <= -65 && ((b8 != -32 || b7 >= -96) && (b8 != -19 || -96 > b7))) {
                        i7 += 3;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return false;
                }
                if (i7 + 3 >= i8) {
                    return false;
                }
                int i11 = i7 + 2;
                byte b9 = bArr[i9];
                if (b9 <= -65 && (((b8 << 28) + (b9 + 112)) >> 30) == 0) {
                    int i12 = i7 + 3;
                    if (bArr[i11] <= -65) {
                        i7 += 4;
                        if (bArr[i12] > -65) {
                        }
                    }
                }
                return false;
            }
            i7 = i9;
        }
        return true;
    }

    private static String unpairedSurrogateMsg(int i7) {
        StringBuilder sb = new StringBuilder(39);
        sb.append("Unpaired surrogate at index ");
        sb.append(i7);
        return sb.toString();
    }

    public static boolean isWellFormed(byte[] bArr, int i7, int i8) {
        int i9 = i8 + i7;
        Preconditions.checkPositionIndexes(i7, i9, bArr.length);
        while (i7 < i9) {
            if (bArr[i7] < 0) {
                return isWellFormedSlowPath(bArr, i7, i9);
            }
            i7++;
        }
        return true;
    }
}
