package j$.desugar.sun.nio.fs;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f48040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f48041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f48042c;

    static {
        long j7 = 0;
        for (int iMax = Math.max(Math.min(48, 63), 0); iMax <= Math.max(Math.min(57, 63), 0); iMax++) {
            j7 |= 1 << iMax;
        }
        long jC = c('A', 'Z') | c('a', 'z');
        long jE = e("-_.!~*'()");
        long jD = jC | d("-_.!~*'()");
        long jE2 = j7 | jE | e(":@&=+$,");
        long jD2 = jD | d(":@&=+$,");
        f48040a = jE2 | e(";/");
        f48041b = jD2 | d(";/");
        f48042c = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    private static int a(char c7) {
        if (c7 >= '0' && c7 <= '9') {
            return c7 - '0';
        }
        if (c7 >= 'a' && c7 <= 'f') {
            return c7 - 'W';
        }
        if (c7 < 'A' || c7 > 'F') {
            throw new AssertionError();
        }
        return c7 - '7';
    }

    static o b(i iVar, URI uri, String str, String str2) {
        byte bA;
        if (!uri.isAbsolute()) {
            throw new IllegalArgumentException("URI is not absolute");
        }
        if (uri.isOpaque()) {
            throw new IllegalArgumentException("URI is not hierarchical");
        }
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equalsIgnoreCase("file")) {
            throw new IllegalArgumentException("URI scheme is not \"file\"");
        }
        if (uri.getRawAuthority() != null) {
            throw new IllegalArgumentException("URI has an authority component");
        }
        if (uri.getRawFragment() != null) {
            throw new IllegalArgumentException("URI has a fragment component");
        }
        if (uri.getRawQuery() != null) {
            throw new IllegalArgumentException("URI has a query component");
        }
        String rawPath = uri.getRawPath();
        int length = rawPath.length();
        if (length == 0) {
            throw new IllegalArgumentException("URI path component is empty");
        }
        if (rawPath.endsWith("/") && length > 1) {
            length--;
        }
        byte[] bArrCopyOf = new byte[length];
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int i9 = i7 + 1;
            char cCharAt = rawPath.charAt(i7);
            if (cCharAt == '%') {
                int i10 = i7 + 2;
                i7 += 3;
                bA = (byte) ((a(rawPath.charAt(i9)) << 4) | a(rawPath.charAt(i10)));
                if (bA == 0) {
                    throw new IllegalArgumentException("Nul character not allowed");
                }
            } else {
                if (cCharAt == 0 || cCharAt >= 128) {
                    throw new IllegalArgumentException("Bad escape");
                }
                bA = (byte) cCharAt;
                i7 = i9;
            }
            bArrCopyOf[i8] = bA;
            i8++;
        }
        if (i8 != length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i8);
        }
        return new o(iVar, new String(bArrCopyOf, q.a()), str, str2);
    }

    private static long c(char c7, char c8) {
        long j7 = 0;
        for (int iMax = Math.max(Math.min((int) c7, 127), 64) - 64; iMax <= Math.max(Math.min((int) c8, 127), 64) - 64; iMax++) {
            j7 |= 1 << iMax;
        }
        return j7;
    }

    private static long d(String str) {
        int length = str.length();
        long j7 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt >= '@' && cCharAt < 128) {
                j7 |= 1 << (cCharAt - '@');
            }
        }
        return j7;
    }

    private static long e(String str) {
        int length = str.length();
        long j7 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt < '@') {
                j7 |= 1 << cCharAt;
            }
        }
        return j7;
    }

    static URI f(o oVar) {
        byte[] bArrN = oVar.toAbsolutePath().n();
        StringBuilder sb = new StringBuilder("file:///");
        for (int i7 = 1; i7 < bArrN.length; i7++) {
            char c7 = (char) (bArrN[i7] & 255);
            if (c7 >= '@' ? c7 >= 128 || ((1 << (c7 - '@')) & f48041b) == 0 : ((1 << c7) & f48040a) == 0) {
                sb.append('%');
                char[] cArr = f48042c;
                sb.append(cArr[(c7 >> 4) & 15]);
                c7 = cArr[c7 & 15];
            }
            sb.append(c7);
        }
        if (sb.charAt(sb.length() - 1) != '/' && oVar.toFile().isDirectory()) {
            sb.append('/');
        }
        try {
            return new URI(sb.toString());
        } catch (URISyntaxException e7) {
            throw new AssertionError(e7);
        }
    }
}
