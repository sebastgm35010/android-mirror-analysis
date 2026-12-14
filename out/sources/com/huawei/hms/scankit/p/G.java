package com.huawei.hms.scankit.p;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes5.dex */
final class G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f44014b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f44016d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f44013a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f44015c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f44017e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', Ascii.MAX};

    /* JADX INFO: Access modifiers changed from: private */
    enum a {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE,
        UPPER_ENCODE
    }

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        f44014b = cArr;
        f44016d = cArr;
    }

    static C0550e a(byte[] bArr, Map<EnumC0549d, ?> map) throws C0546a {
        C0658z c0658z = new C0658z(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        a aVarA = a.ASCII_ENCODE;
        do {
            a aVar = a.ASCII_ENCODE;
            if (aVarA == aVar) {
                aVarA = a(c0658z, sb, sb2);
            } else {
                int i7 = F.f44001a[aVarA.ordinal()];
                if (i7 == 1) {
                    b(c0658z, sb);
                } else if (i7 == 2) {
                    d(c0658z, sb);
                } else if (i7 == 3) {
                    a(c0658z, sb);
                } else if (i7 == 4) {
                    c(c0658z, sb);
                } else {
                    if (i7 != 5) {
                        throw C0546a.a("AIScanException");
                    }
                    a(c0658z, sb, arrayList);
                }
                aVarA = aVar;
            }
            if (aVarA == a.PAD_ENCODE) {
                break;
            }
        } while (c0658z.a() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        int length = sb.length();
        byte[] bArr2 = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            bArr2[i8] = (byte) sb.charAt(i8);
        }
        try {
            String str = new String(bArr2, com.huawei.hms.scankit.aiscan.common.B.a(bArr2, map));
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            return new C0550e(bArr, str, arrayList, null);
        } catch (UnsupportedEncodingException unused) {
            throw C0546a.a();
        }
    }

    private static void b(C0658z c0658z, StringBuilder sb) throws C0546a {
        int iA;
        int[] iArr = new int[3];
        boolean z6 = false;
        int i7 = 0;
        while (c0658z.a() != 8 && (iA = c0658z.a(8)) != 254) {
            a(iA, c0658z.a(8), iArr);
            for (int i8 = 0; i8 < 3; i8++) {
                int[] iArrB = b(sb, i7, iArr[i8], z6);
                i7 = iArrB[0];
                z6 = iArrB[1] == 1;
            }
            if (c0658z.a() <= 0) {
                return;
            }
        }
    }

    private static void c(C0658z c0658z, StringBuilder sb) {
        while (c0658z.a() > 16) {
            for (int i7 = 0; i7 < 4; i7++) {
                int iA = c0658z.a(6);
                if (iA == 31) {
                    int iB = 8 - c0658z.b();
                    if (iB != 8) {
                        c0658z.a(iB);
                        return;
                    }
                    return;
                }
                if ((iA & 32) == 0) {
                    iA |= 64;
                }
                sb.append((char) iA);
            }
            if (c0658z.a() <= 0) {
                return;
            }
        }
    }

    private static void d(C0658z c0658z, StringBuilder sb) throws C0546a {
        int iA;
        int[] iArr = new int[3];
        boolean z6 = false;
        int i7 = 0;
        while (c0658z.a() != 8 && (iA = c0658z.a(8)) != 254) {
            a(iA, c0658z.a(8), iArr);
            for (int i8 = 0; i8 < 3; i8++) {
                int[] iArrA = a(sb, i7, iArr[i8], z6);
                i7 = iArrA[0];
                z6 = iArrA[1] == 1;
            }
            if (c0658z.a() <= 0) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    private static int[] b(StringBuilder sb, int i7, int i8, boolean z6) throws C0546a {
        ?? r9;
        boolean z7;
        if (i7 != 0) {
            if (i7 == 1) {
                if (z6) {
                    i8 += 128;
                }
                sb.append((char) i8);
            } else if (i7 == 2) {
                char[] cArr = f44014b;
                if (i8 < cArr.length) {
                    char c7 = cArr[i8];
                    if (z6) {
                        c7 = (char) (c7 + 128);
                    }
                    sb.append(c7);
                    z7 = false;
                } else if (i8 == 27) {
                    sb.append((char) 29);
                    z7 = z6;
                } else {
                    if (i8 != 30) {
                        throw C0546a.a("AIScanException");
                    }
                    z7 = true;
                }
                i7 = 0;
                r9 = z7;
            } else if (i7 == 3) {
                sb.append((char) (z6 ? i8 + 224 : i8 + 96));
            } else {
                throw C0546a.a("AIScanException");
            }
            i7 = 0;
            r9 = 0;
        } else if (i8 < 3) {
            i7 = i8 + 1;
            r9 = z6;
        } else {
            char[] cArr2 = f44013a;
            if (i8 < cArr2.length) {
                char c8 = cArr2[i8];
                if (z6) {
                    c8 = (char) (c8 + 128);
                }
                sb.append(c8);
                r9 = 0;
            } else {
                throw C0546a.a("AIScanException");
            }
        }
        return new int[]{i7, r9};
    }

    private static a a(C0658z c0658z, StringBuilder sb, StringBuilder sb2) throws C0546a {
        boolean z6 = false;
        do {
            int iA = c0658z.a(8);
            if (iA == 0) {
                throw C0546a.a("AIScanException");
            }
            if (iA <= 128) {
                if (z6) {
                    iA += 128;
                }
                sb.append((char) (iA - 1));
                return a.ASCII_ENCODE;
            }
            if (iA == 129) {
                return a.PAD_ENCODE;
            }
            if (iA <= 229) {
                int i7 = iA - 130;
                if (i7 < 10) {
                    sb.append('0');
                }
                sb.append(i7);
            } else {
                a aVarA = a(iA, sb, sb2, c0658z);
                if (aVarA != null) {
                    if (aVarA != a.UPPER_ENCODE) {
                        return aVarA;
                    }
                    z6 = true;
                }
            }
        } while (c0658z.a() > 0);
        return a.ASCII_ENCODE;
    }

    private static a a(int i7, StringBuilder sb, StringBuilder sb2, C0658z c0658z) throws C0546a {
        switch (i7) {
            case FtpReply.REPLY_230_USER_LOGGED_IN /* 230 */:
                return a.C40_ENCODE;
            case 231:
                return a.BASE256_ENCODE;
            case 232:
                sb.append((char) 29);
                return null;
            case 233:
            case 234:
            case 241:
                return null;
            case 235:
                return a.UPPER_ENCODE;
            case 236:
                sb.append("[)>\u001e05\u001d");
                sb2.insert(0, "\u001e\u0004");
                return null;
            case 237:
                sb.append("[)>\u001e06\u001d");
                sb2.insert(0, "\u001e\u0004");
                return null;
            case 238:
                return a.ANSIX12_ENCODE;
            case 239:
                return a.TEXT_ENCODE;
            case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                return a.EDIFACT_ENCODE;
            default:
                if (i7 == 254 && c0658z.a() == 0) {
                    return null;
                }
                throw C0546a.a("AIScanException");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    private static int[] a(StringBuilder sb, int i7, int i8, boolean z6) throws C0546a {
        ?? r9;
        boolean z7;
        if (i7 != 0) {
            if (i7 == 1) {
                if (z6) {
                    i8 = (char) (i8 + 128);
                }
                sb.append(i8);
            } else if (i7 == 2) {
                char[] cArr = f44016d;
                if (i8 < cArr.length) {
                    char c7 = cArr[i8];
                    if (z6) {
                        c7 = (char) (c7 + 128);
                    }
                    sb.append(c7);
                    z7 = false;
                } else if (i8 == 27) {
                    sb.append((char) 29);
                    z7 = z6;
                } else {
                    if (i8 != 30) {
                        throw C0546a.a("AIScanException");
                    }
                    z7 = true;
                }
                i7 = 0;
                r9 = z7;
            } else if (i7 == 3) {
                char[] cArr2 = f44017e;
                if (i8 < cArr2.length) {
                    char c8 = cArr2[i8];
                    if (z6) {
                        c8 = (char) (c8 + 128);
                    }
                    sb.append(c8);
                } else {
                    throw C0546a.a("AIScanException");
                }
            } else {
                throw C0546a.a("AIScanException");
            }
            i7 = 0;
            r9 = 0;
        } else if (i8 < 3) {
            i7 = i8 + 1;
            r9 = z6;
        } else {
            char[] cArr3 = f44015c;
            if (i8 < cArr3.length) {
                char c9 = cArr3[i8];
                if (z6) {
                    c9 = (char) (c9 + 128);
                }
                sb.append(c9);
                r9 = 0;
            } else {
                throw C0546a.a("AIScanException");
            }
        }
        return new int[]{i7, r9};
    }

    private static void a(C0658z c0658z, StringBuilder sb) throws C0546a {
        int iA;
        int[] iArr = new int[3];
        while (c0658z.a() != 8 && (iA = c0658z.a(8)) != 254) {
            a(iA, c0658z.a(8), iArr);
            for (int i7 = 0; i7 < 3; i7++) {
                int i8 = iArr[i7];
                if (i8 == 0) {
                    sb.append('\r');
                } else if (i8 == 1) {
                    sb.append('*');
                } else if (i8 == 2) {
                    sb.append('>');
                } else if (i8 == 3) {
                    sb.append(' ');
                } else if (i8 < 14) {
                    sb.append((char) (i8 + 44));
                } else if (i8 < 40) {
                    sb.append((char) (i8 + 51));
                } else {
                    throw C0546a.a("AIScanException");
                }
            }
            if (c0658z.a() <= 0) {
                return;
            }
        }
    }

    private static void a(int i7, int i8, int[] iArr) {
        int i9 = ((i7 << 8) + i8) - 1;
        int i10 = i9 / 1600;
        iArr[0] = i10;
        int i11 = i9 - (i10 * 1600);
        int i12 = i11 / 40;
        iArr[1] = i12;
        iArr[2] = i11 - (i12 * 40);
    }

    private static void a(C0658z c0658z, StringBuilder sb, Collection<byte[]> collection) throws C0546a {
        int iC = c0658z.c();
        int i7 = iC + 2;
        int iA = a(c0658z.a(8), iC + 1);
        if (iA == 0) {
            iA = c0658z.a() / 8;
        } else if (iA >= 250) {
            iA = ((iA - 249) * 250) + a(c0658z.a(8), i7);
            i7 = iC + 3;
        }
        if (iA >= 0) {
            byte[] bArr = new byte[iA];
            int i8 = 0;
            while (i8 < iA) {
                if (c0658z.a() >= 8) {
                    bArr[i8] = (byte) a(c0658z.a(8), i7);
                    i8++;
                    i7++;
                } else {
                    throw C0546a.a("AIScanException");
                }
            }
            collection.add(bArr);
            try {
                sb.append(new String(bArr, "ISO8859_1"));
                return;
            } catch (UnsupportedEncodingException e7) {
                throw new IllegalStateException("Platform does not support required encoding: " + e7);
            }
        }
        throw C0546a.a("AIScanException");
    }

    private static int a(int i7, int i8) {
        int i9 = i7 - (((i8 * 149) % 255) + 1);
        return i9 >= 0 ? i9 : i9 + 256;
    }
}
