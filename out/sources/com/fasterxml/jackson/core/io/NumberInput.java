package com.fasterxml.jackson.core.io;

/* JADX INFO: loaded from: classes3.dex */
public final class NumberInput {
    static final long L_BILLION = 1000000000;
    public static final String NASTY_SMALL_DOUBLE = "2.2250738585072012e-308";
    static final String MIN_LONG_STR_NO_SIGN = String.valueOf(Long.MIN_VALUE).substring(1);
    static final String MAX_LONG_STR = String.valueOf(Long.MAX_VALUE);

    public static boolean inLongRange(char[] cArr, int i7, int i8, boolean z6) {
        String str = z6 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str.length();
        if (i8 < length) {
            return true;
        }
        if (i8 > length) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            int iCharAt = cArr[i7 + i9] - str.charAt(i9);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static double parseAsDouble(String str, double d7) {
        if (str == null) {
            return d7;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return d7;
        }
        try {
            return parseDouble(strTrim);
        } catch (NumberFormatException unused) {
            return d7;
        }
    }

    public static int parseAsInt(String str, int i7) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return i7;
        }
        int i8 = 0;
        if (length > 0) {
            char cCharAt = strTrim.charAt(0);
            if (cCharAt == '+') {
                strTrim = strTrim.substring(1);
                length = strTrim.length();
            } else if (cCharAt == '-') {
                i8 = 1;
            }
        }
        while (i8 < length) {
            char cCharAt2 = strTrim.charAt(i8);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (int) parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                    return i7;
                }
            }
            i8++;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (NumberFormatException unused2) {
            return i7;
        }
    }

    public static long parseAsLong(String str, long j7) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return j7;
        }
        int i7 = 0;
        if (length > 0) {
            char cCharAt = strTrim.charAt(0);
            if (cCharAt == '+') {
                strTrim = strTrim.substring(1);
                length = strTrim.length();
            } else if (cCharAt == '-') {
                i7 = 1;
            }
        }
        while (i7 < length) {
            char cCharAt2 = strTrim.charAt(i7);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (long) parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                    return j7;
                }
            }
            i7++;
        }
        try {
            return Long.parseLong(strTrim);
        } catch (NumberFormatException unused2) {
            return j7;
        }
    }

    public static double parseDouble(String str) throws NumberFormatException {
        if (NASTY_SMALL_DOUBLE.equals(str)) {
            return Double.MIN_VALUE;
        }
        return Double.parseDouble(str);
    }

    public static int parseInt(char[] cArr, int i7, int i8) {
        int i9 = cArr[i7] - '0';
        int i10 = i8 + i7;
        int i11 = i7 + 1;
        if (i11 >= i10) {
            return i9;
        }
        int i12 = (i9 * 10) + (cArr[i11] - '0');
        int i13 = i7 + 2;
        if (i13 >= i10) {
            return i12;
        }
        int i14 = (i12 * 10) + (cArr[i13] - '0');
        int i15 = i7 + 3;
        if (i15 >= i10) {
            return i14;
        }
        int i16 = (i14 * 10) + (cArr[i15] - '0');
        int i17 = i7 + 4;
        if (i17 >= i10) {
            return i16;
        }
        int i18 = (i16 * 10) + (cArr[i17] - '0');
        int i19 = i7 + 5;
        if (i19 >= i10) {
            return i18;
        }
        int i20 = (i18 * 10) + (cArr[i19] - '0');
        int i21 = i7 + 6;
        if (i21 >= i10) {
            return i20;
        }
        int i22 = (i20 * 10) + (cArr[i21] - '0');
        int i23 = i7 + 7;
        if (i23 >= i10) {
            return i22;
        }
        int i24 = (i22 * 10) + (cArr[i23] - '0');
        int i25 = i7 + 8;
        return i25 < i10 ? (i24 * 10) + (cArr[i25] - '0') : i24;
    }

    public static long parseLong(char[] cArr, int i7, int i8) {
        int i9 = i8 - 9;
        return (((long) parseInt(cArr, i7, i9)) * 1000000000) + ((long) parseInt(cArr, i7 + i9, 9));
    }

    public static long parseLong(String str) {
        if (str.length() <= 9) {
            return parseInt(str);
        }
        return Long.parseLong(str);
    }

    public static boolean inLongRange(String str, boolean z6) {
        String str2 = z6 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str2.length();
        int length2 = str.length();
        if (length2 < length) {
            return true;
        }
        if (length2 > length) {
            return false;
        }
        for (int i7 = 0; i7 < length; i7++) {
            int iCharAt = str.charAt(i7) - str2.charAt(i7);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static int parseInt(String str) {
        char cCharAt = str.charAt(0);
        int length = str.length();
        int i7 = 1;
        boolean z6 = cCharAt == '-';
        if (z6) {
            if (length != 1 && length <= 10) {
                cCharAt = str.charAt(1);
                i7 = 2;
            } else {
                return Integer.parseInt(str);
            }
        } else if (length > 9) {
            return Integer.parseInt(str);
        }
        if (cCharAt > '9' || cCharAt < '0') {
            return Integer.parseInt(str);
        }
        int i8 = cCharAt - '0';
        if (i7 < length) {
            int i9 = i7 + 1;
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return Integer.parseInt(str);
            }
            i8 = (i8 * 10) + (cCharAt2 - '0');
            if (i9 < length) {
                int i10 = i7 + 2;
                char cCharAt3 = str.charAt(i9);
                if (cCharAt3 > '9' || cCharAt3 < '0') {
                    return Integer.parseInt(str);
                }
                i8 = (i8 * 10) + (cCharAt3 - '0');
                if (i10 < length) {
                    while (true) {
                        int i11 = i10 + 1;
                        char cCharAt4 = str.charAt(i10);
                        if (cCharAt4 > '9' || cCharAt4 < '0') {
                            break;
                        }
                        i8 = (i8 * 10) + (cCharAt4 - '0');
                        if (i11 < length) {
                            i10 = i11;
                        }
                    }
                    return Integer.parseInt(str);
                }
            }
        }
        return z6 ? -i8 : i8;
    }
}
