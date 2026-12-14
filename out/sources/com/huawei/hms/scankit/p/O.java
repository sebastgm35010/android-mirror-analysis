package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class O extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f44119a = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f44120b = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f44121c = {'A', 'B', 'C', 'D'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StringBuilder f44122d = new StringBuilder(20);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f44123e = new int[80];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f44124f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44125g;

    private int b() throws C0546a {
        for (int i7 = 1; i7 < this.f44124f; i7 += 2) {
            int iB = b(i7);
            if (iB != -1 && a(f44121c, f44119a[iB])) {
                int i8 = 0;
                for (int i9 = i7; i9 < i7 + 7; i9++) {
                    i8 += this.f44123e[i9];
                }
                if (i7 == 1 || this.f44123e[i7 - 1] >= i8 / 2) {
                    return i7;
                }
            }
        }
        throw C0546a.a();
    }

    private void c(int i7) throws C0546a {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f44122d.length() - 1;
        int i8 = i7;
        int i9 = 0;
        while (true) {
            int i10 = f44120b[this.f44122d.charAt(i9)];
            for (int i11 = 6; i11 >= 0; i11--) {
                int i12 = (i11 & 1) + ((i10 & 1) * 2);
                iArr[i12] = iArr[i12] + this.f44123e[i8 + i11];
                iArr2[i12] = iArr2[i12] + 1;
                i10 >>= 1;
            }
            if (i9 >= length) {
                break;
            }
            i8 += 8;
            i9++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i13 = 0; i13 < 2; i13++) {
            fArr2[i13] = 0.0f;
            int i14 = i13 + 2;
            float f7 = iArr[i13] / iArr2[i13];
            int i15 = iArr[i14];
            int i16 = iArr2[i14];
            float f8 = (f7 + (i15 / i16)) / 2.0f;
            fArr2[i14] = f8;
            fArr[i13] = f8;
            fArr[i14] = ((i15 * 2.0f) + 1.5f) / i16;
        }
        int i17 = 0;
        int i18 = i7;
        loop3: while (true) {
            int i19 = f44120b[this.f44122d.charAt(i17)];
            for (int i20 = 6; i20 >= 0; i20--) {
                int i21 = (i20 & 1) + ((i19 & 1) * 2);
                float f9 = this.f44123e[i18 + i20];
                if (f9 < fArr2[i21] || f9 > fArr[i21]) {
                    break loop3;
                }
                i19 >>= 1;
            }
            if (i17 >= length) {
                return;
            }
            i18 += 8;
            i17++;
        }
        throw C0546a.a();
    }

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        Arrays.fill(this.f44123e, 0);
        a(c0650x);
        int[] iArrA = a();
        int i8 = iArrA[0];
        int i9 = iArrA[1];
        for (int i10 = 0; i10 < this.f44122d.length(); i10++) {
            StringBuilder sb = this.f44122d;
            sb.setCharAt(i10, f44119a[sb.charAt(i10)]);
        }
        char cCharAt = this.f44122d.charAt(0);
        char[] cArr = f44121c;
        if (!a(cArr, cCharAt)) {
            throw C0546a.a();
        }
        StringBuilder sb2 = this.f44122d;
        if (!a(cArr, sb2.charAt(sb2.length() - 1))) {
            throw C0546a.a();
        }
        if (this.f44122d.length() <= 3) {
            throw C0546a.a();
        }
        int i11 = this.f44125g;
        for (int i12 = 0; i12 < i8; i12++) {
            i11 += this.f44123e[i12];
        }
        float f7 = i11;
        while (i8 < i9 - 1) {
            i11 += this.f44123e[i8];
            i8++;
        }
        float f8 = i7;
        return new com.huawei.hms.scankit.aiscan.common.x(this.f44122d.toString(), null, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z(f7, f8), new com.huawei.hms.scankit.aiscan.common.z(i11, f8)}, BarcodeFormat.CODABAR);
    }

    private int b(int i7) {
        int i8 = i7 + 7;
        if (i8 >= this.f44124f) {
            return -1;
        }
        int[] iArr = this.f44123e;
        HashSet hashSet = new HashSet();
        for (int i9 = i7; i9 < i8; i9++) {
            hashSet.add(Integer.valueOf(iArr[i9]));
        }
        Iterator it = hashSet.iterator();
        int i10 = 0;
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        if (hashSet.size() > 0) {
            int size = iIntValue / hashSet.size();
            int i11 = 128;
            int i12 = 0;
            for (int i13 = 0; i13 < 7; i13++) {
                i11 >>= 1;
                if (iArr[i7 + i13] > size) {
                    i12 |= i11;
                }
            }
            while (true) {
                int[] iArr2 = f44120b;
                if (i10 >= iArr2.length) {
                    break;
                }
                if (iArr2[i10] == i12) {
                    return i10;
                }
                i10++;
            }
        }
        return -1;
    }

    private int[] a() throws C0546a {
        int i7;
        int iB = b();
        int i8 = 0;
        this.f44122d.setLength(0);
        int i9 = iB;
        while (true) {
            int iB2 = b(i9);
            if (iB2 != -1) {
                this.f44122d.append((char) iB2);
                i7 = i9 + 8;
                if ((this.f44122d.length() > 1 && a(f44121c, f44119a[iB2])) || i7 >= this.f44124f) {
                    break;
                }
                i9 = i7;
            } else {
                throw C0546a.a();
            }
        }
        int i10 = this.f44123e[i9 + 7];
        for (int i11 = -8; i11 < -1; i11++) {
            i8 += this.f44123e[i7 + i11];
        }
        if (i7 < this.f44124f && i10 < i8 / 2) {
            throw C0546a.a();
        }
        c(iB);
        return new int[]{iB, i7};
    }

    private void a(C0650x c0650x) throws C0546a {
        int i7 = 0;
        this.f44124f = 0;
        int iC = c0650x.c(0);
        this.f44125g = iC;
        int iD = c0650x.d();
        if (iC < iD) {
            boolean z6 = true;
            while (iC < iD) {
                if (c0650x.a(iC) != z6) {
                    i7++;
                } else {
                    a(i7);
                    z6 = !z6;
                    i7 = 1;
                }
                iC++;
            }
            a(i7);
            return;
        }
        throw C0546a.a();
    }

    private void a(int i7) throws C0546a {
        try {
            int[] iArr = this.f44123e;
            int i8 = this.f44124f;
            iArr[i8] = i7;
            int i9 = i8 + 1;
            this.f44124f = i9;
            if (i9 >= iArr.length) {
                int[] iArr2 = new int[i9 * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i9);
                this.f44123e = iArr2;
            }
        } catch (NumberFormatException unused) {
            throw C0546a.a();
        }
    }

    public static boolean a(char[] cArr, char c7) {
        if (cArr != null) {
            for (char c8 : cArr) {
                if (c8 == c7) {
                    return true;
                }
            }
        }
        return false;
    }
}
