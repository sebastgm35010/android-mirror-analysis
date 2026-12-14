package com.fasterxml.jackson.core.io;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class CharTypes {
    private static final byte[] HEX_BYTES;
    private static final char[] HEX_CHARS;
    static final int[] sHexValues;
    static final int[] sInputCodes;
    static final int[] sInputCodesComment;
    static final int[] sInputCodesJsNames;
    static final int[] sInputCodesUtf8;
    static final int[] sInputCodesUtf8JsNames;
    static final int[] sOutputEscapes128;

    static {
        int i7;
        char[] charArray = "0123456789ABCDEF".toCharArray();
        HEX_CHARS = charArray;
        int length = charArray.length;
        HEX_BYTES = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            HEX_BYTES[i8] = (byte) HEX_CHARS[i8];
        }
        int[] iArr = new int[256];
        for (int i9 = 0; i9 < 32; i9++) {
            iArr[i9] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        sInputCodes = iArr;
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        for (int i10 = 128; i10 < 256; i10++) {
            if ((i10 & 224) == 192) {
                i7 = 2;
            } else if ((i10 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                i7 = 3;
            } else {
                i7 = (i10 & 248) == 240 ? 4 : -1;
            }
            iArr2[i10] = i7;
        }
        sInputCodesUtf8 = iArr2;
        int[] iArr3 = new int[256];
        Arrays.fill(iArr3, -1);
        for (int i11 = 33; i11 < 256; i11++) {
            if (Character.isJavaIdentifierPart((char) i11)) {
                iArr3[i11] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        sInputCodesJsNames = iArr3;
        int[] iArr4 = new int[256];
        System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
        Arrays.fill(iArr4, 128, 128, 0);
        sInputCodesUtf8JsNames = iArr4;
        int[] iArr5 = new int[256];
        sInputCodesComment = iArr5;
        System.arraycopy(sInputCodesUtf8, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        int[] iArr6 = new int[128];
        for (int i12 = 0; i12 < 32; i12++) {
            iArr6[i12] = -1;
        }
        iArr6[34] = 34;
        iArr6[92] = 92;
        iArr6[8] = 98;
        iArr6[9] = 116;
        iArr6[12] = 102;
        iArr6[10] = 110;
        iArr6[13] = 114;
        sOutputEscapes128 = iArr6;
        int[] iArr7 = new int[128];
        sHexValues = iArr7;
        Arrays.fill(iArr7, -1);
        for (int i13 = 0; i13 < 10; i13++) {
            sHexValues[i13 + 48] = i13;
        }
        for (int i14 = 0; i14 < 6; i14++) {
            int[] iArr8 = sHexValues;
            int i15 = i14 + 10;
            iArr8[i14 + 97] = i15;
            iArr8[i14 + 65] = i15;
        }
    }

    public static void appendQuoted(StringBuilder sb, String str) {
        int[] iArr = sOutputEscapes128;
        int length = iArr.length;
        int length2 = str.length();
        for (int i7 = 0; i7 < length2; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt >= length || iArr[cCharAt] == 0) {
                sb.append(cCharAt);
            } else {
                sb.append('\\');
                int i8 = iArr[cCharAt];
                if (i8 < 0) {
                    sb.append('u');
                    sb.append('0');
                    sb.append('0');
                    int i9 = -(i8 + 1);
                    char[] cArr = HEX_CHARS;
                    sb.append(cArr[i9 >> 4]);
                    sb.append(cArr[i9 & 15]);
                } else {
                    sb.append((char) i8);
                }
            }
        }
    }

    public static int charToHex(int i7) {
        if (i7 > 127) {
            return -1;
        }
        return sHexValues[i7];
    }

    public static byte[] copyHexBytes() {
        return (byte[]) HEX_BYTES.clone();
    }

    public static char[] copyHexChars() {
        return (char[]) HEX_CHARS.clone();
    }

    public static int[] get7BitOutputEscapes() {
        return sOutputEscapes128;
    }

    public static int[] getInputCodeComment() {
        return sInputCodesComment;
    }

    public static int[] getInputCodeLatin1() {
        return sInputCodes;
    }

    public static int[] getInputCodeLatin1JsNames() {
        return sInputCodesJsNames;
    }

    public static int[] getInputCodeUtf8() {
        return sInputCodesUtf8;
    }

    public static int[] getInputCodeUtf8JsNames() {
        return sInputCodesUtf8JsNames;
    }
}
