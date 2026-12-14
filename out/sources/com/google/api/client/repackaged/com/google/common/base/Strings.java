package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import com.google.api.client.repackaged.com.google.common.annotations.VisibleForTesting;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
public final class Strings {
    private Strings() {
    }

    public static String commonPrefix(CharSequence charSequence, CharSequence charSequence2) {
        Preconditions.checkNotNull(charSequence);
        Preconditions.checkNotNull(charSequence2);
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        int i7 = 0;
        while (i7 < iMin && charSequence.charAt(i7) == charSequence2.charAt(i7)) {
            i7++;
        }
        int i8 = i7 - 1;
        if (validSurrogatePairAt(charSequence, i8) || validSurrogatePairAt(charSequence2, i8)) {
            i7--;
        }
        return charSequence.subSequence(0, i7).toString();
    }

    public static String commonSuffix(CharSequence charSequence, CharSequence charSequence2) {
        Preconditions.checkNotNull(charSequence);
        Preconditions.checkNotNull(charSequence2);
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        int i7 = 0;
        while (i7 < iMin && charSequence.charAt((charSequence.length() - i7) - 1) == charSequence2.charAt((charSequence2.length() - i7) - 1)) {
            i7++;
        }
        if (validSurrogatePairAt(charSequence, (charSequence.length() - i7) - 1) || validSurrogatePairAt(charSequence2, (charSequence2.length() - i7) - 1)) {
            i7--;
        }
        return charSequence.subSequence(charSequence.length() - i7, charSequence.length()).toString();
    }

    @Nullable
    public static String emptyToNull(@Nullable String str) {
        if (isNullOrEmpty(str)) {
            return null;
        }
        return str;
    }

    public static boolean isNullOrEmpty(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    public static String nullToEmpty(@Nullable String str) {
        return str == null ? "" : str;
    }

    public static String padEnd(String str, int i7, char c7) {
        Preconditions.checkNotNull(str);
        if (str.length() >= i7) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i7);
        sb.append(str);
        for (int length = str.length(); length < i7; length++) {
            sb.append(c7);
        }
        return sb.toString();
    }

    public static String padStart(String str, int i7, char c7) {
        Preconditions.checkNotNull(str);
        if (str.length() >= i7) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i7);
        for (int length = str.length(); length < i7; length++) {
            sb.append(c7);
        }
        sb.append(str);
        return sb.toString();
    }

    public static String repeat(String str, int i7) {
        Preconditions.checkNotNull(str);
        if (i7 <= 1) {
            Preconditions.checkArgument(i7 >= 0, "invalid count: %s", Integer.valueOf(i7));
            return i7 == 0 ? "" : str;
        }
        int length = str.length();
        long j7 = ((long) length) * ((long) i7);
        int i8 = (int) j7;
        if (i8 != j7) {
            throw new ArrayIndexOutOfBoundsException("Required array size too large: " + String.valueOf(j7));
        }
        char[] cArr = new char[i8];
        str.getChars(0, length, cArr, 0);
        while (true) {
            int i9 = i8 - length;
            if (length >= i9) {
                System.arraycopy(cArr, 0, cArr, length, i9);
                return new String(cArr);
            }
            System.arraycopy(cArr, 0, cArr, length, length);
            length <<= 1;
        }
    }

    @VisibleForTesting
    static boolean validSurrogatePairAt(CharSequence charSequence, int i7) {
        return i7 >= 0 && i7 <= charSequence.length() + (-2) && Character.isHighSurrogate(charSequence.charAt(i7)) && Character.isLowSurrogate(charSequence.charAt(i7 + 1));
    }
}
