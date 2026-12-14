package com.huawei.hms.scankit.p;

import androidx.mediarouter.media.MediaRouter;
import com.google.common.base.Ascii;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Q extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f44159a = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED, 67, 322, 19, 274, 82, 7, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f44160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StringBuilder f44162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f44163e;

    public Q() {
        this(false);
    }

    private static boolean b(int[] iArr) {
        int i7 = Integer.MAX_VALUE;
        int i8 = 0;
        for (int i9 : iArr) {
            if (i9 < i7) {
                i7 = i9;
            }
            if (i9 > i8) {
                i8 = i9;
            }
        }
        return i8 / i7 > 6;
    }

    private static int c(int[] iArr) {
        int length = iArr.length;
        if (b(iArr)) {
            return -1;
        }
        int i7 = 0;
        while (true) {
            int i8 = Integer.MAX_VALUE;
            for (int i9 : iArr) {
                if (i9 < i8 && i9 > i7) {
                    i8 = i9;
                }
            }
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                int i14 = iArr[i13];
                if (i14 > i8) {
                    i12 |= 1 << ((length - 1) - i13);
                    i10++;
                    i11 += i14;
                }
            }
            if (i10 == 3) {
                for (int i15 = 0; i15 < length && i10 > 0; i15++) {
                    int i16 = iArr[i15];
                    if (i16 > i8) {
                        i10--;
                        if (i16 * 2 >= i11) {
                            return -1;
                        }
                    }
                }
                return i12;
            }
            if (i10 <= 3) {
                return -1;
            }
            i7 = i8;
        }
    }

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        int[] iArr = this.f44163e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f44162d;
        sb.setLength(0);
        int[] iArrA = a(c0650x, iArr);
        int iB = c0650x.b(iArrA[1]);
        int iD = c0650x.d();
        while (true) {
            Y.a(c0650x, iB, iArr);
            int iC = c(iArr);
            if (iC < 0) {
                throw C0546a.a();
            }
            char cA = a(iC);
            sb.append(cA);
            int i8 = iB;
            for (int i9 : iArr) {
                i8 += i9;
            }
            int iB2 = c0650x.b(i8);
            if (cA == '*') {
                sb.setLength(sb.length() - 1);
                int i10 = 0;
                for (int i11 : iArr) {
                    i10 += i11;
                }
                int i12 = (iB2 - iB) - i10;
                if (iB2 == iD || i12 * 5 >= i10) {
                    return a(sb, iArrA, iB, i10, i7);
                }
                throw C0546a.a();
            }
            iB = iB2;
        }
    }

    public Q(boolean z6) {
        this(z6, false);
    }

    public Q(boolean z6, boolean z7) {
        this.f44160b = z6;
        this.f44161c = z7;
        this.f44162d = new StringBuilder(20);
        this.f44163e = new int[9];
    }

    private com.huawei.hms.scankit.aiscan.common.x a(StringBuilder sb, int[] iArr, int i7, int i8, int i9) throws C0546a {
        String string;
        if (this.f44160b) {
            int length = sb.length() - 1;
            int iIndexOf = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f44162d.charAt(i10));
            }
            if (sb.charAt(length) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                sb.setLength(length);
            } else {
                throw C0546a.a();
            }
        }
        if (sb.length() != 0) {
            if (this.f44161c) {
                string = a(sb);
            } else {
                string = sb.toString();
            }
            float f7 = i9;
            return new com.huawei.hms.scankit.aiscan.common.x(string, null, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z(iArr[0], f7), new com.huawei.hms.scankit.aiscan.common.z(i7 + i8, f7)}, BarcodeFormat.CODE_39);
        }
        throw C0546a.a();
    }

    private static int[] a(C0650x c0650x, int[] iArr) throws C0546a {
        int iD = c0650x.d();
        int iB = c0650x.b(0);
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
                    if (c(iArr) == 148 && c0650x.a(Math.max(0, i8 - ((iB - i8) / 5)), i8, false, true)) {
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
            int[] iArr = f44159a;
            if (i8 >= iArr.length) {
                if (i7 == 148) {
                    return '*';
                }
                throw C0546a.a();
            }
            if (iArr[i8] == i7) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i8);
            }
            i8++;
        }
    }

    private static String a(CharSequence charSequence) throws C0546a {
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i7 = 0;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt != '+' && cCharAt != '$' && cCharAt != '%' && cCharAt != '/') {
                sb.append(cCharAt);
            } else {
                i7++;
                sb.append(a(cCharAt, charSequence.charAt(i7)));
            }
            i7++;
        }
        return sb.toString();
    }

    private static char a(char c7, char c8) throws C0546a {
        int i7;
        if (c7 != '$') {
            if (c7 != '%') {
                if (c7 != '+') {
                    if (c7 == '/') {
                        if (c8 < 'A' || c8 > 'O') {
                            if (c8 == 'Z') {
                                return ':';
                            }
                            throw C0546a.a();
                        }
                        i7 = c8 - ' ';
                    }
                    return (char) 0;
                }
                if (c8 < 'A' || c8 > 'Z') {
                    throw C0546a.a();
                }
                i7 = c8 + ' ';
            } else if (c8 >= 'A' && c8 <= 'E') {
                i7 = c8 - '&';
            } else if (c8 >= 'F' && c8 <= 'J') {
                i7 = c8 - 11;
            } else if (c8 >= 'K' && c8 <= 'O') {
                i7 = c8 + 16;
            } else {
                if (c8 < 'P' || c8 > 'T') {
                    if (c8 != 'U') {
                        if (c8 == 'V') {
                            return '@';
                        }
                        if (c8 == 'W') {
                            return '`';
                        }
                        if (c8 == 'X' || c8 == 'Y' || c8 == 'Z') {
                            return Ascii.MAX;
                        }
                        throw C0546a.a();
                    }
                    return (char) 0;
                }
                i7 = c8 + '+';
            }
        } else {
            if (c8 < 'A' || c8 > 'Z') {
                throw C0546a.a();
            }
            i7 = c8 - '@';
        }
        return (char) i7;
    }
}
