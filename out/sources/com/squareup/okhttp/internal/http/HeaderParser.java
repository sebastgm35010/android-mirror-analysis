package com.squareup.okhttp.internal.http;

/* JADX INFO: loaded from: classes7.dex */
public final class HeaderParser {
    private HeaderParser() {
    }

    public static int parseSeconds(String str, int i7) {
        try {
            long j7 = Long.parseLong(str);
            if (j7 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j7 < 0) {
                return 0;
            }
            return (int) j7;
        } catch (NumberFormatException unused) {
            return i7;
        }
    }

    public static int skipUntil(String str, int i7, String str2) {
        while (i7 < str.length() && str2.indexOf(str.charAt(i7)) == -1) {
            i7++;
        }
        return i7;
    }

    public static int skipWhitespace(String str, int i7) {
        char cCharAt;
        while (i7 < str.length() && ((cCharAt = str.charAt(i7)) == ' ' || cCharAt == '\t')) {
            i7++;
        }
        return i7;
    }
}
