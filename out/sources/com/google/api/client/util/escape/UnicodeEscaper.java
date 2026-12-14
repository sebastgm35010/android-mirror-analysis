package com.google.api.client.util.escape;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UnicodeEscaper extends Escaper {
    private static final int DEST_PAD = 32;

    protected static int codePointAt(CharSequence charSequence, int i7, int i8) {
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
        int i9 = i7 + 1;
        char cCharAt = charSequence.charAt(i7);
        if (cCharAt < 55296 || cCharAt > 57343) {
            return cCharAt;
        }
        if (cCharAt > 56319) {
            StringBuilder sb = new StringBuilder(82);
            sb.append("Unexpected low surrogate character '");
            sb.append(cCharAt);
            sb.append("' with value ");
            sb.append((int) cCharAt);
            sb.append(" at index ");
            sb.append(i7);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i9 == i8) {
            return -cCharAt;
        }
        char cCharAt2 = charSequence.charAt(i9);
        if (Character.isLowSurrogate(cCharAt2)) {
            return Character.toCodePoint(cCharAt, cCharAt2);
        }
        StringBuilder sb2 = new StringBuilder(83);
        sb2.append("Expected low surrogate but got char '");
        sb2.append(cCharAt2);
        sb2.append("' with value ");
        sb2.append((int) cCharAt2);
        sb2.append(" at index ");
        sb2.append(i9);
        throw new IllegalArgumentException(sb2.toString());
    }

    private static char[] growBuffer(char[] cArr, int i7, int i8) {
        char[] cArr2 = new char[i8];
        if (i7 > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i7);
        }
        return cArr2;
    }

    @Override // com.google.api.client.util.escape.Escaper
    public abstract String escape(String str);

    protected abstract char[] escape(int i7);

    protected final String escapeSlow(String str, int i7) {
        int length = str.length();
        char[] cArrCharBufferFromThreadLocal = Platform.charBufferFromThreadLocal();
        int i8 = 0;
        int length2 = 0;
        while (i7 < length) {
            int iCodePointAt = codePointAt(str, i7, length);
            if (iCodePointAt < 0) {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] cArrEscape = escape(iCodePointAt);
            int i9 = (Character.isSupplementaryCodePoint(iCodePointAt) ? 2 : 1) + i7;
            if (cArrEscape != null) {
                int i10 = i7 - i8;
                int i11 = length2 + i10;
                int length3 = cArrEscape.length + i11;
                if (cArrCharBufferFromThreadLocal.length < length3) {
                    cArrCharBufferFromThreadLocal = growBuffer(cArrCharBufferFromThreadLocal, length2, ((length3 + length) - i7) + 32);
                }
                if (i10 > 0) {
                    str.getChars(i8, i7, cArrCharBufferFromThreadLocal, length2);
                    length2 = i11;
                }
                if (cArrEscape.length > 0) {
                    System.arraycopy(cArrEscape, 0, cArrCharBufferFromThreadLocal, length2, cArrEscape.length);
                    length2 += cArrEscape.length;
                }
                i8 = i9;
            }
            i7 = nextEscapeIndex(str, i9, length);
        }
        int i12 = length - i8;
        if (i12 > 0) {
            int i13 = i12 + length2;
            if (cArrCharBufferFromThreadLocal.length < i13) {
                cArrCharBufferFromThreadLocal = growBuffer(cArrCharBufferFromThreadLocal, length2, i13);
            }
            str.getChars(i8, length, cArrCharBufferFromThreadLocal, length2);
            length2 = i13;
        }
        return new String(cArrCharBufferFromThreadLocal, 0, length2);
    }

    protected abstract int nextEscapeIndex(CharSequence charSequence, int i7, int i8);
}
