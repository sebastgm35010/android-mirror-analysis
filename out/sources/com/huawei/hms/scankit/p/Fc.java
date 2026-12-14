package com.huawei.hms.scankit.p;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.common.primitives.SignedBytes;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.EnumC0548c;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: loaded from: classes5.dex */
final class Fc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f44010c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f44008a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f44009b = {59, 60, 62, SignedBytes.MAX_POWER_OF_TWO, SocksProxyConstants.V4_REPLY_REQUEST_REJECTED_OR_FAILED, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f44011d = new byte[128];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Charset f44012e = StandardCharsets.ISO_8859_1;

    static {
        int i7 = 0;
        byte[] bArr = new byte[128];
        f44010c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i8 = 0;
        while (true) {
            byte[] bArr2 = f44008a;
            if (i8 >= bArr2.length) {
                break;
            }
            byte b7 = bArr2[i8];
            if (b7 > 0) {
                f44010c[b7] = (byte) i8;
            }
            i8++;
        }
        Arrays.fill(f44011d, (byte) -1);
        while (true) {
            byte[] bArr3 = f44009b;
            if (i7 >= bArr3.length) {
                return;
            }
            byte b8 = bArr3[i7];
            if (b8 > 0) {
                f44011d[b8] = (byte) i7;
            }
            i7++;
        }
    }

    private static boolean a(char c7) {
        return c7 == ' ' || (c7 >= 'a' && c7 <= 'z');
    }

    private static boolean b(char c7) {
        return c7 == ' ' || (c7 >= 'A' && c7 <= 'Z');
    }

    private static boolean c(char c7) {
        return c7 >= '0' && c7 <= '9';
    }

    private static boolean d(char c7) {
        byte[] bArr = f44010c;
        if (com.huawei.hms.scankit.util.b.a(bArr, (int) c7)) {
            return bArr[c7] != -1;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private static boolean e(char c7) {
        if (com.huawei.hms.scankit.util.b.a(f44010c, (int) c7)) {
            return f44011d[c7] != -1;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private static boolean f(char c7) {
        return c7 == '\t' || c7 == '\n' || c7 == '\r' || (c7 >= ' ' && c7 <= '~');
    }

    static String a(String str, Ac ac, Charset charset) throws WriterException {
        StringBuilder sb = new StringBuilder(str.length());
        if (charset == null) {
            charset = f44012e;
        } else if (f44012e.equals(charset)) {
            com.huawei.hms.scankit.util.a.a("PDF417", "else");
        } else {
            EnumC0548c enumC0548cA = EnumC0548c.a(charset.name());
            if (enumC0548cA != null) {
                a(enumC0548cA.a(), sb);
            }
        }
        int length = str.length();
        int i7 = Ec.f44000a[ac.ordinal()];
        if (i7 == 1) {
            a(str, 0, length, sb, 0);
        } else if (i7 == 2) {
            byte[] bytes = str.getBytes(charset);
            a(bytes, 0, bytes.length, 1, sb);
        } else if (i7 != 3) {
            int i8 = 0;
            int i9 = 0;
            int iA = 0;
            while (i8 < length) {
                int iA2 = a(str, i8);
                if (iA2 >= 13) {
                    sb.append((char) 902);
                    a(str, i8, iA2, sb);
                    i8 += iA2;
                    iA = 0;
                    i9 = 2;
                } else {
                    int iB = b(str, i8);
                    if (iB >= 5 || iA2 == length) {
                        if (i9 != 0) {
                            sb.append((char) 900);
                            i9 = 0;
                            iA = 0;
                        }
                        iA = a(str, i8, iB, sb, iA);
                        i8 += iB;
                    } else {
                        int iA3 = a(str, i8, charset);
                        if (iA3 == 0) {
                            iA3 = 1;
                        }
                        int i10 = iA3 + i8;
                        byte[] bytes2 = str.substring(i8, i10).getBytes(charset);
                        if (bytes2.length == 1 && i9 == 0) {
                            a(bytes2, 0, 1, 0, sb);
                        } else {
                            a(bytes2, 0, bytes2.length, i9, sb);
                            i9 = 1;
                            iA = 0;
                        }
                        i8 = i10;
                    }
                }
            }
        } else {
            sb.append((char) 902);
            a(str, 0, length, sb);
        }
        return sb.toString();
    }

    private static int b(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = i7;
        while (i8 < length) {
            char cCharAt = charSequence.charAt(i8);
            int i9 = 0;
            while (i9 < 13 && c(cCharAt) && i8 < length) {
                i9++;
                i8++;
                if (i8 < length) {
                    cCharAt = charSequence.charAt(i8);
                }
            }
            if (i9 >= 13) {
                return (i8 - i7) - i9;
            }
            if (i9 <= 0) {
                if (!f(charSequence.charAt(i8))) {
                    break;
                }
                i8++;
            }
        }
        return i8 - i7;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x00f4 A[EDGE_INSN: B:73:0x00f4->B:55:0x00f4 BREAK  A[LOOP:0: B:3:0x000f->B:90:0x000f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x000f A[SYNTHETIC] */
    private static int a(CharSequence charSequence, int i7, int i8, StringBuilder sb, int i9) {
        StringBuilder sb2 = new StringBuilder(i8);
        int i10 = i9;
        int i11 = 0;
        while (true) {
            int i12 = i7 + i11;
            char cCharAt = charSequence.charAt(i12);
            if (i10 == 0) {
                if (b(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb2.append((char) 26);
                    } else {
                        sb2.append((char) (cCharAt - 'A'));
                    }
                } else if (a(cCharAt)) {
                    sb2.append((char) 27);
                    i10 = 1;
                } else if (d(cCharAt)) {
                    sb2.append((char) 28);
                    i10 = 2;
                } else {
                    sb2.append((char) 29);
                    sb2.append((char) f44011d[cCharAt]);
                }
                i11++;
                if (i11 >= i8) {
                    break;
                    break;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (e(cCharAt)) {
                            sb2.append((char) f44011d[cCharAt]);
                        } else {
                            sb2.append((char) 29);
                            i10 = 0;
                        }
                    } else if (d(cCharAt)) {
                        sb2.append((char) f44010c[cCharAt]);
                    } else if (b(cCharAt)) {
                        sb2.append((char) 28);
                        i10 = 0;
                    } else if (a(cCharAt)) {
                        sb2.append((char) 27);
                        i10 = 1;
                    } else {
                        int i13 = i12 + 1;
                        if (i13 < i8 && e(charSequence.charAt(i13))) {
                            sb2.append((char) 25);
                            i10 = 3;
                        } else {
                            sb2.append((char) 29);
                            sb2.append((char) f44011d[cCharAt]);
                        }
                    }
                } else if (a(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb2.append((char) 26);
                    } else {
                        sb2.append((char) (cCharAt - 'a'));
                    }
                } else if (b(cCharAt)) {
                    sb2.append((char) 27);
                    sb2.append((char) (cCharAt - 'A'));
                } else if (d(cCharAt)) {
                    sb2.append((char) 28);
                    i10 = 2;
                } else {
                    sb2.append((char) 29);
                    sb2.append((char) f44011d[cCharAt]);
                }
                i11++;
                if (i11 >= i8) {
                    break;
                }
            }
        }
        int length = sb2.length();
        char cCharAt2 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            if (i14 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * 30) + sb2.charAt(i14));
                sb.append(cCharAt2);
            } else {
                cCharAt2 = sb2.charAt(i14);
            }
        }
        if (length % 2 != 0) {
            sb.append((char) ((cCharAt2 * 30) + 29));
        }
        return i10;
    }

    private static void a(byte[] bArr, int i7, int i8, int i9, StringBuilder sb) {
        int i10;
        if (i8 == 1 && i9 == 0) {
            sb.append((char) 913);
        } else if (i8 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        if (i8 >= 6) {
            char[] cArr = new char[5];
            i10 = i7;
            while ((i7 + i8) - i10 >= 6) {
                long j7 = 0;
                for (int i11 = 0; i11 < 6; i11++) {
                    j7 = (j7 << 8) + ((long) (bArr[i10 + i11] & 255));
                }
                for (int i12 = 0; i12 < 5; i12++) {
                    cArr[i12] = (char) (j7 % 900);
                    j7 /= 900;
                }
                for (int i13 = 4; i13 >= 0; i13--) {
                    sb.append(cArr[i13]);
                }
                i10 += 6;
            }
        } else {
            i10 = i7;
        }
        while (i10 < i7 + i8) {
            sb.append((char) (bArr[i10] & 255));
            i10++;
        }
    }

    private static void a(String str, int i7, int i8, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i8 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i9 = 0;
        while (i9 < i8) {
            sb2.setLength(0);
            int iMin = Math.min(44, i8 - i9);
            if (str.length() > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append('1');
                int i10 = i7 + i9;
                sb3.append(str.substring(i10, i10 + iMin));
                BigInteger bigInteger = new BigInteger(sb3.toString());
                do {
                    sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                    bigInteger = bigInteger.divide(bigIntegerValueOf);
                } while (!bigInteger.equals(bigIntegerValueOf2));
            }
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i9 += iMin;
        }
    }

    private static int a(CharSequence charSequence, int i7) {
        return C0590hc.a(charSequence, i7);
    }

    private static int a(String str, int i7, Charset charset) throws WriterException {
        int i8;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i9 = i7;
        while (i9 < length) {
            char cCharAt = str.charAt(i9);
            int i10 = 0;
            while (i10 < 13 && c(cCharAt) && (i8 = i9 + (i10 = i10 + 1)) < length) {
                cCharAt = str.charAt(i8);
            }
            if (i10 >= 13) {
                return i9 - i7;
            }
            char cCharAt2 = str.charAt(i9);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new WriterException("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i9++;
        }
        return i9 - i7;
    }

    private static void a(int i7, StringBuilder sb) throws WriterException {
        if (i7 >= 0 && i7 < 900) {
            sb.append((char) 927);
            sb.append((char) i7);
            return;
        }
        if (i7 < 810900) {
            sb.append((char) 926);
            sb.append((char) ((i7 / TypedValues.Custom.TYPE_INT) - 1));
            sb.append((char) (i7 % TypedValues.Custom.TYPE_INT));
        } else if (i7 < 811800) {
            sb.append((char) 925);
            sb.append((char) (810900 - i7));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was " + i7);
        }
    }
}
