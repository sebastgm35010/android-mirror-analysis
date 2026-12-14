package com.google.android.libraries.navigation.internal.yl;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends RuntimeException {
    public e(String str) {
        super(str);
    }

    public static e a(String str, String str2, int i7) {
        return new e(d(str, str2, i7, i7 + 1));
    }

    public static e b(String str, String str2, int i7, int i8) {
        return new e(d(str, str2, i7, i8));
    }

    public static e c(String str, String str2, int i7) {
        return new e(d(str, str2, i7, -1));
    }

    private static String d(String str, String str2, int i7, int i8) {
        if (i8 < 0) {
            i8 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i7 > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i7 - 5, i7);
        } else {
            sb.append((CharSequence) str2, 0, i7);
        }
        sb.append('[');
        sb.append(str2.substring(i7, i8));
        sb.append(']');
        if (str2.length() - i8 > 8) {
            sb.append((CharSequence) str2, i8, i8 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i8, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
