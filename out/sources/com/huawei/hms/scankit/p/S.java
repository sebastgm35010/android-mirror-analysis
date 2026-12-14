package com.huawei.hms.scankit.p;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.base.Ascii;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Arrays;
import java.util.Map;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes5.dex */
public final class S extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f44198a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f44199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f44200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StringBuilder f44201d = new StringBuilder(20);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f44202e = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, TypedValues.CycleType.TYPE_WAVE_OFFSET, TypedValues.CycleType.TYPE_EASING, 418, HttpStatusCodes.STATUS_CODE_NOT_FOUND, TypedValues.CycleType.TYPE_VISIBILITY, 394, 360, 356, 354, 308, 282, 344, FtpReply.REPLY_332_NEED_ACCOUNT_FOR_LOGIN, 326, 300, 278, 436, 434, 428, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, FtpReply.REPLY_350_REQUESTED_FILE_ACTION_PENDING_FURTHER_INFORMATION};
        f44199b = iArr;
        f44200c = iArr[47];
    }

    private static int b(int[] iArr) {
        int i7 = 0;
        for (int i8 : iArr) {
            i7 += i8;
        }
        int length = iArr.length;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            int iRound = Math.round((iArr[i10] * 9.0f) / i7);
            if (iRound < 1 || iRound > 4) {
                return -1;
            }
            if ((i10 & 1) == 0) {
                for (int i11 = 0; i11 < iRound; i11++) {
                    i9 = (i9 << 1) | 1;
                }
            } else {
                i9 <<= iRound;
            }
        }
        return i9;
    }

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        int[] iArrA = a(c0650x);
        int iB = c0650x.b(iArrA[1]);
        int iD = c0650x.d();
        int[] iArr = this.f44202e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f44201d;
        sb.setLength(0);
        while (true) {
            Y.a(c0650x, iB, iArr);
            int iB2 = b(iArr);
            if (iB2 < 0) {
                throw C0546a.a();
            }
            char cA = a(iB2);
            sb.append(cA);
            int i8 = iB;
            for (int i9 : iArr) {
                i8 += i9;
            }
            int iB3 = c0650x.b(i8);
            if (cA == '*') {
                sb.deleteCharAt(sb.length() - 1);
                int i10 = 0;
                for (int i11 : iArr) {
                    i10 += i11;
                }
                if (iB3 == iD || !c0650x.a(iB3)) {
                    throw C0546a.a();
                }
                if (sb.length() < 2) {
                    throw C0546a.a();
                }
                a(sb);
                sb.setLength(sb.length() - 2);
                float f7 = i7;
                return new com.huawei.hms.scankit.aiscan.common.x(b(sb), null, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z(iArrA[0], f7), new com.huawei.hms.scankit.aiscan.common.z(iB + ((i10 * 10) / 9), f7)}, BarcodeFormat.CODE_93);
            }
            iB = iB3;
        }
    }

    private static String b(CharSequence charSequence) throws C0546a {
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i7 = 0;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt < 'a' || cCharAt > 'd') {
                sb.append(cCharAt);
            } else if (i7 < length - 1) {
                i7++;
                sb.append(a(cCharAt, charSequence.charAt(i7)));
            } else {
                throw C0546a.a();
            }
            i7++;
        }
        return sb.toString();
    }

    private int[] a(C0650x c0650x) throws C0546a {
        int iD = c0650x.d();
        int iB = c0650x.b(0);
        Arrays.fill(this.f44202e, 0);
        int[] iArr = this.f44202e;
        int length = iArr.length;
        boolean z6 = false;
        int i7 = 0;
        int i8 = iB;
        while (iB < iD) {
            if (c0650x.a(iB) != z6) {
                if (i7 >= 0 && i7 < iArr.length) {
                    iArr[i7] = iArr[i7] + 1;
                } else {
                    throw C0546a.a();
                }
            } else {
                if (i7 != length - 1) {
                    i7++;
                } else {
                    if (b(iArr) == f44200c) {
                        return new int[]{i8, iB};
                    }
                    i8 += iArr[0] + iArr[1];
                    int i9 = i7 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i9);
                    iArr[i9] = 0;
                    iArr[i7] = 0;
                    i7--;
                }
                iArr[i7] = 1;
                z6 = !z6;
            }
            iB++;
        }
        throw C0546a.a();
    }

    private static char a(int i7) throws C0546a {
        int i8 = 0;
        while (true) {
            int[] iArr = f44199b;
            if (i8 < iArr.length) {
                if (iArr[i8] == i7) {
                    return f44198a[i8];
                }
                i8++;
            } else {
                throw C0546a.a();
            }
        }
    }

    private static char a(char c7, char c8) throws C0546a {
        int i7;
        switch (c7) {
            case 'a':
                if (c8 < 'A' || c8 > 'Z') {
                    throw C0546a.a();
                }
                i7 = c8 - '@';
                break;
            case 'b':
                if (c8 >= 'A' && c8 <= 'E') {
                    i7 = c8 - '&';
                } else if (c8 >= 'F' && c8 <= 'J') {
                    i7 = c8 - 11;
                } else if (c8 >= 'K' && c8 <= 'O') {
                    i7 = c8 + 16;
                } else {
                    if (c8 < 'P' || c8 > 'S') {
                        if (c8 < 'T' || c8 > 'Z') {
                            throw C0546a.a();
                        }
                        return Ascii.MAX;
                    }
                    i7 = c8 + '+';
                }
                break;
            case 'c':
                if (c8 < 'A' || c8 > 'O') {
                    if (c8 == 'Z') {
                        return ':';
                    }
                    throw C0546a.a();
                }
                i7 = c8 - ' ';
                break;
            case 'd':
                if (c8 < 'A' || c8 > 'Z') {
                    throw C0546a.a();
                }
                i7 = c8 + ' ';
                break;
            default:
                return (char) 0;
        }
        return (char) i7;
    }

    private static void a(CharSequence charSequence) throws C0546a {
        int length = charSequence.length();
        a(charSequence, length - 2, 20);
        a(charSequence, length - 1, 15);
    }

    private static void a(CharSequence charSequence, int i7, int i8) throws C0546a {
        int iIndexOf = 0;
        int i9 = 1;
        for (int i10 = i7 - 1; i10 >= 0; i10--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i10)) * i9;
            i9++;
            if (i9 > i8) {
                i9 = 1;
            }
        }
        if (charSequence.charAt(i7) != f44198a[iIndexOf % 47]) {
            throw C0546a.a();
        }
    }
}
