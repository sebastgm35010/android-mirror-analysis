package com.google.android.libraries.navigation.internal.yz;

import com.google.api.client.util.escape.PercentEscaper;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f42193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f42194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f42195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ya.s f42196d;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        f42194b = charsetForName;
        f42195c = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        f42196d = com.google.android.libraries.navigation.internal.ya.s.e(PercentEscaper.SAFECHARS_URLENCODER).c(new com.google.android.libraries.navigation.internal.ya.l('0', '9')).c(new com.google.android.libraries.navigation.internal.ya.l('A', 'Z')).c(new com.google.android.libraries.navigation.internal.ya.l('a', 'z'));
        f42193a = charsetForName;
    }

    public static String a(String str, Charset charset) {
        if (charset.equals(f42193a)) {
            return o.f42174a.a(str);
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + length);
        boolean z6 = false;
        int i7 = 0;
        for (byte b7 : str.getBytes(charset)) {
            int iA = com.google.android.libraries.navigation.internal.za.m.a(b7);
            char c7 = (char) iA;
            if (f42196d.b(c7)) {
                sb.append(c7);
                i7++;
            } else if (iA == 32) {
                sb.append('+');
                i7++;
                z6 = true;
            } else {
                sb.append('%');
                char[] cArr = f42195c;
                sb.append(cArr[iA >> 4]);
                sb.append(cArr[iA & 15]);
                i7 += 3;
            }
        }
        return (z6 || i7 != str.length()) ? sb.toString() : str;
    }
}
