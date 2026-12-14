package j$.net;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class URLDecoder {
    static {
        BitSet bitSet = URLEncoder.f48045a;
    }

    public static String a(String str, Charset charset) {
        Objects.requireNonNull(charset, "Charset");
        int length = str.length();
        StringBuilder sb = new StringBuilder(length > 500 ? length / 2 : length);
        byte[] bArr = null;
        int i7 = 0;
        boolean z6 = false;
        while (i7 < length) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '%') {
                if (bArr == null) {
                    try {
                        bArr = new byte[(length - i7) / 3];
                    } catch (NumberFormatException e7) {
                        throw new IllegalArgumentException("URLDecoder: Illegal hex characters in escape (%) pattern - " + e7.getMessage());
                    }
                }
                int i8 = 0;
                while (true) {
                    int i9 = i7 + 2;
                    if (i9 >= length || cCharAt != '%') {
                        break;
                    }
                    int i10 = i7 + 1;
                    if (!b(str.charAt(i10)) || !b(str.charAt(i9))) {
                        throw new IllegalArgumentException("URLDecoder: Illegal hex characters in escape (%) pattern : " + str.substring(i7, i7 + 3));
                    }
                    int i11 = i7 + 3;
                    int i12 = Integer.parseInt(str.subSequence(i10, i11).toString(), 16);
                    if (i12 < 0) {
                        throw new IllegalArgumentException("URLDecoder: Illegal hex characters in escape (%) pattern - negative value : " + str.substring(i7, i11));
                    }
                    int i13 = i8 + 1;
                    bArr[i8] = (byte) i12;
                    if (i11 < length) {
                        cCharAt = str.charAt(i11);
                    }
                    i8 = i13;
                    i7 = i11;
                }
                if (i7 < length && cCharAt == '%') {
                    throw new IllegalArgumentException("URLDecoder: Incomplete trailing escape (%) pattern");
                }
                sb.append(new String(bArr, 0, i8, charset));
            } else if (cCharAt != '+') {
                sb.append(cCharAt);
                i7++;
            } else {
                sb.append(' ');
                i7++;
            }
            z6 = true;
        }
        return z6 ? sb.toString() : str;
    }

    private static boolean b(char c7) {
        return ('0' <= c7 && c7 <= '9') || ('a' <= c7 && c7 <= 'f') || ('A' <= c7 && c7 <= 'F');
    }

    public static String decode(String str, String str2) throws UnsupportedEncodingException {
        if (str2.isEmpty()) {
            throw new UnsupportedEncodingException("URLDecoder: empty string enc parameter");
        }
        try {
            return a(str, Charset.forName(str2));
        } catch (IllegalCharsetNameException | UnsupportedCharsetException unused) {
            throw new UnsupportedEncodingException(str2);
        }
    }
}
