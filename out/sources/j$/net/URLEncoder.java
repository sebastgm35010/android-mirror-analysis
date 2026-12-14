package j$.net;

import java.io.CharArrayWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class URLEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static BitSet f48045a = new BitSet(256);

    static {
        for (int i7 = 97; i7 <= 122; i7++) {
            f48045a.set(i7);
        }
        for (int i8 = 65; i8 <= 90; i8++) {
            f48045a.set(i8);
        }
        for (int i9 = 48; i9 <= 57; i9++) {
            f48045a.set(i9);
        }
        BitSet bitSet = f48045a;
        bitSet.set(32);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        bitSet.set(42);
        j$.sun.security.action.a.a();
    }

    public static String a(String str, Charset charset) {
        int i7;
        char cCharAt;
        Objects.requireNonNull(charset, "charset");
        StringBuilder sb = new StringBuilder(str.length());
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        int i8 = 0;
        boolean z6 = false;
        while (i8 < str.length()) {
            char cCharAt2 = str.charAt(i8);
            BitSet bitSet = f48045a;
            if (bitSet.get(cCharAt2)) {
                if (cCharAt2 == ' ') {
                    cCharAt2 = '+';
                    z6 = true;
                }
                sb.append(cCharAt2);
                i8++;
            } else {
                do {
                    charArrayWriter.write(cCharAt2);
                    if (cCharAt2 >= 55296 && cCharAt2 <= 56319 && (i7 = i8 + 1) < str.length() && (cCharAt = str.charAt(i7)) >= 56320 && cCharAt <= 57343) {
                        charArrayWriter.write(cCharAt);
                        i8 = i7;
                    }
                    i8++;
                    if (i8 >= str.length()) {
                        break;
                    }
                    cCharAt2 = str.charAt(i8);
                } while (!bitSet.get(cCharAt2));
                charArrayWriter.flush();
                byte[] bytes = new String(charArrayWriter.toCharArray()).getBytes(charset);
                for (int i9 = 0; i9 < bytes.length; i9++) {
                    sb.append('%');
                    char cForDigit = Character.forDigit((bytes[i9] >> 4) & 15, 16);
                    if (Character.isLetter(cForDigit)) {
                        cForDigit = (char) (cForDigit - ' ');
                    }
                    sb.append(cForDigit);
                    char cForDigit2 = Character.forDigit(bytes[i9] & 15, 16);
                    if (Character.isLetter(cForDigit2)) {
                        cForDigit2 = (char) (cForDigit2 - ' ');
                    }
                    sb.append(cForDigit2);
                }
                charArrayWriter.reset();
                z6 = true;
            }
        }
        return z6 ? sb.toString() : str;
    }

    public static String encode(String str, String str2) throws UnsupportedEncodingException {
        if (str2 == null) {
            throw new NullPointerException("charsetName");
        }
        try {
            return a(str, Charset.forName(str2));
        } catch (IllegalCharsetNameException | UnsupportedCharsetException unused) {
            throw new UnsupportedEncodingException(str2);
        }
    }
}
