package org.joda.time.format;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f59670a = Math.log(10.0d);

    public static void a(Appendable appendable, int i7, int i8) throws IOException {
        int iLog;
        if (i7 < 0) {
            appendable.append('-');
            if (i7 == Integer.MIN_VALUE) {
                while (i8 > 10) {
                    appendable.append('0');
                    i8--;
                }
                appendable.append("2147483648");
                return;
            }
            i7 = -i7;
        }
        if (i7 < 10) {
            while (i8 > 1) {
                appendable.append('0');
                i8--;
            }
            appendable.append((char) (i7 + 48));
            return;
        }
        if (i7 < 100) {
            while (i8 > 2) {
                appendable.append('0');
                i8--;
            }
            int i9 = ((i7 + 1) * 13421772) >> 27;
            appendable.append((char) (i9 + 48));
            appendable.append((char) (((i7 - (i9 << 3)) - (i9 << 1)) + 48));
            return;
        }
        if (i7 < 1000) {
            iLog = 3;
        } else {
            iLog = i7 < 10000 ? 4 : ((int) (Math.log(i7) / f59670a)) + 1;
        }
        while (i8 > iLog) {
            appendable.append('0');
            i8--;
        }
        appendable.append(Integer.toString(i7));
    }

    public static void b(StringBuffer stringBuffer, int i7, int i8) {
        try {
            a(stringBuffer, i7, i8);
        } catch (IOException unused) {
        }
    }

    public static void c(Appendable appendable, int i7) throws IOException {
        if (i7 < 0) {
            appendable.append('-');
            if (i7 == Integer.MIN_VALUE) {
                appendable.append("2147483648");
                return;
            }
            i7 = -i7;
        }
        if (i7 < 10) {
            appendable.append((char) (i7 + 48));
        } else {
            if (i7 >= 100) {
                appendable.append(Integer.toString(i7));
                return;
            }
            int i8 = ((i7 + 1) * 13421772) >> 27;
            appendable.append((char) (i8 + 48));
            appendable.append((char) (((i7 - (i8 << 3)) - (i8 << 1)) + 48));
        }
    }

    public static void d(Appendable appendable, long j7) throws IOException {
        int i7 = (int) j7;
        if (i7 == j7) {
            c(appendable, i7);
        } else {
            appendable.append(Long.toString(j7));
        }
    }

    public static void e(StringBuffer stringBuffer, long j7) {
        try {
            d(stringBuffer, j7);
        } catch (IOException unused) {
        }
    }

    static String f(String str, int i7) {
        String strConcat = str.length() <= i7 + 35 ? str : str.substring(0, i7 + 32).concat("...");
        if (i7 <= 0) {
            return "Invalid format: \"" + strConcat + '\"';
        }
        if (i7 >= str.length()) {
            return "Invalid format: \"" + strConcat + "\" is too short";
        }
        return "Invalid format: \"" + strConcat + "\" is malformed at \"" + strConcat.substring(i7) + '\"';
    }

    static int g(CharSequence charSequence, int i7) {
        int iCharAt = charSequence.charAt(i7) - '0';
        return (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i7 + 1)) - 48;
    }
}
