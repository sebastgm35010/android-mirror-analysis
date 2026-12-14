package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class UnicodeEscaper extends Escaper {
    private static final int DEST_PAD = 32;

    protected UnicodeEscaper() {
    }

    protected static int codePointAt(CharSequence charSequence, int i7, int i8) {
        Preconditions.checkNotNull(charSequence);
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
        int i9 = i7 + 1;
        char cCharAt = charSequence.charAt(i7);
        if (cCharAt < 55296 || cCharAt > 57343) {
            return cCharAt;
        }
        if (cCharAt > 56319) {
            String strValueOf = String.valueOf(charSequence);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 88);
            sb.append("Unexpected low surrogate character '");
            sb.append(cCharAt);
            sb.append("' with value ");
            sb.append((int) cCharAt);
            sb.append(" at index ");
            sb.append(i7);
            sb.append(" in '");
            sb.append(strValueOf);
            sb.append("'");
            throw new IllegalArgumentException(sb.toString());
        }
        if (i9 == i8) {
            return -cCharAt;
        }
        char cCharAt2 = charSequence.charAt(i9);
        if (Character.isLowSurrogate(cCharAt2)) {
            return Character.toCodePoint(cCharAt, cCharAt2);
        }
        String strValueOf2 = String.valueOf(charSequence);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 89);
        sb2.append("Expected low surrogate but got char '");
        sb2.append(cCharAt2);
        sb2.append("' with value ");
        sb2.append((int) cCharAt2);
        sb2.append(" at index ");
        sb2.append(i9);
        sb2.append(" in '");
        sb2.append(strValueOf2);
        sb2.append("'");
        throw new IllegalArgumentException(sb2.toString());
    }

    private static char[] growBuffer(char[] cArr, int i7, int i8) {
        if (i8 < 0) {
            throw new AssertionError("Cannot increase internal buffer any further");
        }
        char[] cArr2 = new char[i8];
        if (i7 > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i7);
        }
        return cArr2;
    }

    @Override // com.google.common.escape.Escaper
    public String escape(String str) {
        Preconditions.checkNotNull(str);
        int length = str.length();
        int iNextEscapeIndex = nextEscapeIndex(str, 0, length);
        return iNextEscapeIndex == length ? str : escapeSlow(str, iNextEscapeIndex);
    }

    @CheckForNull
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
                    cArrCharBufferFromThreadLocal = growBuffer(cArrCharBufferFromThreadLocal, length2, length3 + (length - i7) + 32);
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

    protected int nextEscapeIndex(CharSequence charSequence, int i7, int i8) {
        while (i7 < i8) {
            int iCodePointAt = codePointAt(charSequence, i7, i8);
            if (iCodePointAt < 0 || escape(iCodePointAt) != null) {
                break;
            }
            i7 += Character.isSupplementaryCodePoint(iCodePointAt) ? 2 : 1;
        }
        return i7;
    }
}
