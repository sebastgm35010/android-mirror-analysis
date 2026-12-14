package com.huawei.hms.scankit.p;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0548c;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0600ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f44473a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f44474b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger[] f44475c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.ka$a */
    enum a {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f44475c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i7 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f44475c;
            if (i7 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i7] = bigIntegerArr2[i7 - 1].multiply(bigIntegerValueOf);
            i7++;
        }
    }

    private static boolean a(int i7) {
        return i7 == 901 || i7 == 924 || i7 == 902 || i7 == 928 || i7 == 923 || i7 == 922;
    }

    private static int b(int[] iArr, int i7, StringBuilder sb) throws C0546a {
        int i8 = iArr[0];
        int[] iArr2 = new int[(i8 - i7) * 2];
        int[] iArr3 = new int[(i8 - i7) * 2];
        boolean z6 = false;
        int i9 = 0;
        while (i7 < iArr[0] && !z6) {
            int i10 = i7 + 1;
            int i11 = iArr[i7];
            if (i11 < 900) {
                iArr2[i9] = i11 / 30;
                iArr2[i9 + 1] = i11 % 30;
                i9 += 2;
            } else if (i11 == 900) {
                iArr2[i9] = 900;
                i9++;
            } else if (i11 == 913) {
                iArr2[i9] = 913;
                i7 += 2;
                iArr3[i9] = iArr[i10];
                i9++;
            } else {
                if (!a(i11)) {
                    throw C0546a.a();
                }
                z6 = true;
            }
            i7 = i10;
        }
        a(iArr2, iArr3, i9, sb);
        return i7;
    }

    private static a[] c(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws C0546a {
        a aVar3;
        int i7 = iArr2[1];
        if (i7 < 26) {
            iArr2[2] = (char) (i7 + 97);
        } else if (i7 == 900) {
            aVar = a.ALPHA;
        } else if (i7 != 913) {
            switch (i7) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    aVar3 = a.ALPHA_SHIFT;
                    aVar2 = aVar;
                    aVar = aVar3;
                    break;
                case 28:
                    aVar = a.MIXED;
                    break;
                case 29:
                    aVar3 = a.PUNCT_SHIFT;
                    aVar2 = aVar;
                    aVar = aVar3;
                    break;
                default:
                    throw C0546a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new a[]{aVar, aVar2};
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    private static a[] d(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws C0546a {
        int i7 = iArr2[1];
        if (i7 < 25) {
            iArr2[2] = f44474b[i7];
        } else if (i7 == 900) {
            aVar = a.ALPHA;
        } else if (i7 != 913) {
            switch (i7) {
                case 25:
                    aVar = a.PUNCT;
                    break;
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    aVar = a.LOWER;
                    break;
                case 28:
                    aVar = a.ALPHA;
                    break;
                case 29:
                    aVar2 = aVar;
                    aVar = a.PUNCT_SHIFT;
                    break;
                default:
                    throw C0546a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new a[]{aVar, aVar2};
    }

    private static a[] e(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws C0546a {
        int i7 = iArr2[1];
        if (i7 < 29) {
            iArr2[2] = f44473a[i7];
        } else if (i7 == 29 || i7 == 900) {
            aVar = a.ALPHA;
        } else {
            if (i7 != 913) {
                throw C0546a.a();
            }
            sb.append((char) iArr[iArr2[0]]);
        }
        return new a[]{aVar, aVar2};
    }

    private static a[] f(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws C0546a {
        a aVar3;
        int i7 = iArr2[1];
        if (i7 >= 29) {
            if (i7 == 29 || i7 == 900) {
                aVar3 = a.ALPHA;
            } else {
                if (i7 != 913) {
                    throw C0546a.a();
                }
                sb.append((char) iArr[iArr2[0]]);
            }
            return new a[]{aVar3, aVar2};
        }
        iArr2[2] = f44473a[i7];
        aVar3 = aVar2;
        return new a[]{aVar3, aVar2};
    }

    static C0550e a(int[] iArr, String str, Map<EnumC0549d, ?> map) throws C0546a {
        int i7;
        int iA;
        StringBuilder sb = new StringBuilder(iArr.length * 2);
        Charset charset = StandardCharsets.ISO_8859_1;
        int i8 = iArr[1];
        C0647wa c0647wa = new C0647wa();
        Charset charsetForName = charset;
        int i9 = 2;
        int i10 = i8;
        while (true) {
            int i11 = iArr[0];
            if (i9 > i11 || (i9 == i11 && sb.length() > 0)) {
                break;
            }
            if (i10 == 927) {
                iA = i9 + 1;
                charsetForName = Charset.forName(EnumC0548c.a(iArr[i9]).name());
            } else {
                iA = a(sb, i10, iArr, i9, charsetForName, c0647wa);
            }
            if (iA >= iArr.length) {
                throw C0546a.a();
            }
            i9 = iA + 1;
            i10 = iArr[iA];
        }
        if (sb.length() == 0) {
            throw C0546a.a();
        }
        if (charsetForName != StandardCharsets.ISO_8859_1) {
            C0550e c0550e = new C0550e(null, sb.toString(), null, str);
            c0550e.a(c0647wa);
            return c0550e;
        }
        int length = sb.length();
        byte[] bArr = new byte[length];
        for (i7 = 0; i7 < length; i7++) {
            bArr[i7] = (byte) sb.charAt(i7);
        }
        try {
            C0550e c0550e2 = new C0550e(null, new String(bArr, com.huawei.hms.scankit.aiscan.common.B.a(bArr, map)), null, str);
            c0550e2.a(c0647wa);
            return c0550e2;
        } catch (UnsupportedEncodingException unused) {
            throw C0546a.a();
        }
    }

    private static a[] b(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws C0546a {
        a aVar3;
        int i7 = iArr2[1];
        if (i7 < 26) {
            iArr2[2] = (char) (i7 + 65);
        } else {
            if (i7 == 26) {
                iArr2[2] = 32;
            } else if (i7 == 900) {
                aVar3 = a.ALPHA;
            } else {
                throw C0546a.a();
            }
            return new a[]{aVar3, aVar2};
        }
        aVar3 = aVar2;
        return new a[]{aVar3, aVar2};
    }

    private static int a(StringBuilder sb, int i7, int[] iArr, int i8, Charset charset, C0647wa c0647wa) throws C0546a {
        if (i7 == 913) {
            int i9 = i8 + 1;
            sb.append((char) iArr[i8]);
            return i9;
        }
        if (i7 != 928) {
            switch (i7) {
                case TypedValues.Custom.TYPE_INT /* 900 */:
                    return b(iArr, i8, sb);
                case TypedValues.Custom.TYPE_FLOAT /* 901 */:
                    break;
                case TypedValues.Custom.TYPE_COLOR /* 902 */:
                    return a(iArr, i8, sb);
                default:
                    switch (i7) {
                        case 922:
                        case 923:
                            throw C0546a.a();
                        case 924:
                            break;
                        case 925:
                            return i8 + 1;
                        case 926:
                            return i8 + 2;
                        default:
                            return b(iArr, i8 - 1, sb);
                    }
                    break;
            }
            return a(i7, iArr, charset, i8, sb);
        }
        return a(iArr, i8, c0647wa);
    }

    static int a(int[] iArr, int i7, C0647wa c0647wa) throws C0546a {
        int i8 = 0;
        if (i7 + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            while (i8 < 2) {
                iArr2[i8] = iArr[i7];
                i8++;
                i7++;
            }
            try {
                c0647wa.c(Integer.parseInt(a(iArr2, 2)));
                StringBuilder sb = new StringBuilder();
                int iB = b(iArr, i7, sb);
                c0647wa.b(sb.toString());
                int i9 = iArr[iB] == 923 ? iB + 1 : -1;
                a(iB, iArr, c0647wa);
                if (i9 != -1) {
                    int i10 = iB - i9;
                    if (c0647wa.a()) {
                        i10--;
                    }
                    c0647wa.a(Arrays.copyOfRange(iArr, i9, i10 + i9));
                }
                return iB;
            } catch (Exception unused) {
                throw C0546a.a();
            }
        }
        throw C0546a.a();
    }

    private static void a(int i7, int[] iArr, C0647wa c0647wa) throws C0546a {
        while (i7 < iArr[0]) {
            int i8 = iArr[i7];
            if (i8 == 923) {
                int i9 = iArr[i7 + 1];
                if (i9 == 0) {
                    StringBuilder sb = new StringBuilder();
                    i7 = b(iArr, i7 + 2, sb);
                    c0647wa.c(sb.toString());
                } else if (i9 == 3) {
                    StringBuilder sb2 = new StringBuilder();
                    i7 = b(iArr, i7 + 2, sb2);
                    c0647wa.d(sb2.toString());
                } else if (i9 == 4) {
                    StringBuilder sb3 = new StringBuilder();
                    i7 = b(iArr, i7 + 2, sb3);
                    c0647wa.a(sb3.toString());
                } else if (i9 == 1) {
                    StringBuilder sb4 = new StringBuilder();
                    i7 = a(iArr, i7 + 2, sb4);
                    c0647wa.b(Integer.parseInt(sb4.toString()));
                } else if (i9 == 2) {
                    StringBuilder sb5 = new StringBuilder();
                    i7 = a(iArr, i7 + 2, sb5);
                    c0647wa.b(Long.parseLong(sb5.toString()));
                } else if (i9 == 6) {
                    StringBuilder sb6 = new StringBuilder();
                    i7 = a(iArr, i7 + 2, sb6);
                    c0647wa.a(Integer.parseInt(sb6.toString()));
                } else if (i9 == 5) {
                    StringBuilder sb7 = new StringBuilder();
                    i7 = a(iArr, i7 + 2, sb7);
                    c0647wa.a(Long.parseLong(sb7.toString()));
                } else {
                    throw C0546a.a();
                }
            } else if (i8 == 922) {
                i7++;
                c0647wa.a(true);
            } else {
                throw C0546a.a();
            }
        }
    }

    private static void a(int[] iArr, int[] iArr2, int i7, StringBuilder sb) throws C0546a {
        a aVar = a.ALPHA;
        a aVar2 = aVar;
        int i8 = 0;
        while (i8 < i7) {
            int[] iArr3 = {i8, iArr[i8], 0};
            a[] aVarArrA = {aVar, aVar2};
            switch (C0596ja.f44466a[aVar.ordinal()]) {
                case 1:
                    aVarArrA = a(sb, iArr2, aVar, aVar2, iArr3);
                    break;
                case 2:
                    aVarArrA = c(sb, iArr2, aVar, aVar2, iArr3);
                    break;
                case 3:
                    aVarArrA = d(sb, iArr2, aVar, aVar2, iArr3);
                    break;
                case 4:
                    aVarArrA = e(sb, iArr2, aVar, aVar2, iArr3);
                    break;
                case 5:
                    aVarArrA = b(sb, iArr2, aVar, aVar2, iArr3);
                    break;
                case 6:
                    aVarArrA = f(sb, iArr2, aVar, aVar2, iArr3);
                    break;
            }
            aVar = aVarArrA[0];
            a aVar3 = aVarArrA[1];
            int i9 = iArr3[0];
            char c7 = (char) iArr3[2];
            if (c7 != 0) {
                sb.append(c7);
            }
            i8 = i9 + 1;
            aVar2 = aVar3;
        }
    }

    private static a[] a(StringBuilder sb, int[] iArr, a aVar, a aVar2, int[] iArr2) throws C0546a {
        int i7 = iArr2[1];
        if (i7 < 26) {
            iArr2[2] = (char) (i7 + 65);
        } else if (i7 == 900) {
            aVar = a.ALPHA;
        } else if (i7 != 913) {
            switch (i7) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    aVar = a.LOWER;
                    break;
                case 28:
                    aVar = a.MIXED;
                    break;
                case 29:
                    aVar2 = aVar;
                    aVar = a.PUNCT_SHIFT;
                    break;
                default:
                    throw C0546a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new a[]{aVar, aVar2};
    }

    private static int a(int i7, int[] iArr, Charset charset, int i8, StringBuilder sb) throws C0546a {
        int iA;
        int i9;
        int i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        long j7 = 0;
        boolean z6 = false;
        if (i7 == 901) {
            int[] iArr2 = new int[6];
            int i12 = i8 + 1;
            int i13 = iArr[i8];
            while (true) {
                i10 = iArr[0];
                if (i12 < i10 && !z6) {
                    int i14 = i11 + 1;
                    iArr2[i11] = i13;
                    j7 = (j7 * 900) + ((long) i13);
                    int i15 = i12 + 1;
                    i13 = iArr[i12];
                    if (i13 != 928) {
                        switch (i13) {
                            case TypedValues.Custom.TYPE_INT /* 900 */:
                            case TypedValues.Custom.TYPE_FLOAT /* 901 */:
                            case TypedValues.Custom.TYPE_COLOR /* 902 */:
                                break;
                            default:
                                switch (i13) {
                                    case 922:
                                    case 923:
                                    case 924:
                                        break;
                                    default:
                                        if (i14 % 5 != 0 || i14 <= 0) {
                                            i12 = i15;
                                            i11 = i14;
                                        } else {
                                            for (int i16 = 0; i16 < 6; i16++) {
                                                byteArrayOutputStream.write((byte) (j7 >> ((5 - i16) * 8)));
                                            }
                                            j7 = 0;
                                            i12 = i15;
                                            i11 = 0;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    z6 = true;
                    i11 = i14;
                }
            }
            if (i12 == i10 && i13 < 900) {
                iArr2[i11] = i13;
                i11++;
            }
            for (i9 = 0; i9 < i11; i9++) {
                byteArrayOutputStream.write((byte) iArr2[i9]);
            }
            iA = i12;
        } else {
            iA = i7 == 924 ? a(i8, iArr, false, 0, 0L, byteArrayOutputStream) : i8;
        }
        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return iA;
    }

    private static int a(int i7, int[] iArr, boolean z6, int i8, long j7, ByteArrayOutputStream byteArrayOutputStream) throws C0546a {
        while (i7 < iArr[0] && !z6) {
            int i9 = i7 + 1;
            int i10 = iArr[i7];
            if (i10 < 900) {
                i8++;
                j7 = (j7 * 900) + ((long) i10);
                i7 = i9;
            } else {
                if (i10 != 928) {
                    switch (i10) {
                        default:
                            switch (i10) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    throw C0546a.a();
                            }
                        case TypedValues.Custom.TYPE_INT /* 900 */:
                        case TypedValues.Custom.TYPE_FLOAT /* 901 */:
                        case TypedValues.Custom.TYPE_COLOR /* 902 */:
                            z6 = true;
                            break;
                    }
                }
                z6 = true;
            }
            if (i8 % 5 == 0 && i8 > 0) {
                for (int i11 = 0; i11 < 6; i11++) {
                    byteArrayOutputStream.write((byte) (j7 >> ((5 - i11) * 8)));
                }
                j7 = 0;
                i8 = 0;
            }
        }
        return i7;
    }

    private static int a(int[] iArr, int i7, StringBuilder sb) throws C0546a {
        int[] iArr2 = new int[15];
        boolean z6 = false;
        int i8 = 0;
        while (true) {
            int i9 = iArr[0];
            if (i7 < i9 && !z6) {
                int i10 = i7 + 1;
                int i11 = iArr[i7];
                if (i10 == i9) {
                    z6 = true;
                }
                if (i11 < 900) {
                    iArr2[i8] = i11;
                    i8++;
                    i7 = i10;
                } else if (i11 == 900 || i11 == 901 || i11 == 928) {
                    z6 = true;
                } else {
                    switch (i11) {
                        case 922:
                        case 923:
                        case 924:
                            z6 = true;
                            break;
                        default:
                            throw C0546a.a();
                    }
                }
                if (i8 % 15 == 0 || i11 == 902 || z6) {
                    if (i8 > 0) {
                        sb.append(a(iArr2, i8));
                        i8 = 0;
                    }
                }
            }
        }
        return i7;
    }

    private static String a(int[] iArr, int i7) throws C0546a {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i8 = 0; i8 < i7; i8++) {
            bigIntegerAdd = bigIntegerAdd.add(f44475c[(i7 - i8) - 1].multiply(BigInteger.valueOf(iArr[i8])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw C0546a.a();
    }
}
