package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0614nc extends AbstractC0637tc {

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.nc$a */
    private enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc, com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.a(str, barcodeFormat, i7, i8, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int length = str.length();
        if (length >= 1 && length <= 80) {
            int iA = 0;
            for (int i7 = 0; i7 < length; i7++) {
                char cCharAt = str.charAt(i7);
                if (cCharAt < ' ' || cCharAt > '~') {
                    switch (cCharAt) {
                        case 241:
                        case 242:
                        case 243:
                        case 244:
                            break;
                        default:
                            throw new IllegalArgumentException("Bad character in input: " + cCharAt);
                    }
                }
            }
            ArrayList<int[]> arrayList = new ArrayList();
            int i8 = 1;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i9 < length) {
                int iA2 = a(str, i9, i11);
                if (iA2 == i11) {
                    switch (str.charAt(i9)) {
                        case 241:
                            iA2 = 102;
                            break;
                        case 242:
                            iA2 = 97;
                            break;
                        case 243:
                            iA2 = 96;
                            break;
                        case 244:
                            iA2 = 100;
                            break;
                        default:
                            if (i11 == 100) {
                                iA2 = str.charAt(i9) - ' ';
                            } else {
                                try {
                                    iA2 = Integer.parseInt(str.substring(i9, i9 + 2));
                                    i9++;
                                } catch (NumberFormatException unused) {
                                    throw new IllegalArgumentException("contents substring can not format integer");
                                }
                            }
                            break;
                    }
                    i9++;
                } else if (i11 == 0) {
                    iA2 = iA2 == 100 ? 104 : 105;
                    i11 = iA2;
                } else {
                    i11 = iA2;
                }
                arrayList.add(P.f44133a[iA2]);
                i10 += iA2 * i8;
                if (i9 != 0) {
                    i8++;
                }
            }
            int[][] iArr = P.f44133a;
            arrayList.add(iArr[i10 % 103]);
            arrayList.add(iArr[106]);
            int i12 = 0;
            for (int[] iArr2 : arrayList) {
                for (int i13 : iArr2) {
                    i12 += i13;
                }
            }
            boolean[] zArr = new boolean[i12];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                iA += AbstractC0637tc.a(zArr, iA, (int[]) it.next(), true);
            }
            return zArr;
        }
        throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + length);
    }

    private static a a(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        if (i7 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i7);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i8 = i7 + 1;
        if (i8 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i8);
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            return a.TWO_DIGITS;
        }
        return a.ONE_DIGIT;
    }

    private static int a(CharSequence charSequence, int i7, int i8) {
        a aVar;
        a aVarA;
        a aVarA2;
        a aVarA3 = a(charSequence, i7);
        a aVar2 = a.UNCODABLE;
        if (aVarA3 != aVar2 && aVarA3 != (aVar = a.ONE_DIGIT)) {
            if (i8 == 99) {
                return 99;
            }
            if (i8 == 100) {
                a aVar3 = a.FNC_1;
                if (aVarA3 == aVar3 || (aVarA = a(charSequence, i7 + 2)) == aVar2 || aVarA == aVar) {
                    return 100;
                }
                if (aVarA == aVar3) {
                    return a(charSequence, i7 + 3) == a.TWO_DIGITS ? 99 : 100;
                }
                int i9 = i7 + 4;
                while (true) {
                    aVarA2 = a(charSequence, i9);
                    if (aVarA2 != a.TWO_DIGITS) {
                        break;
                    }
                    i9 += 2;
                }
                return aVarA2 == a.ONE_DIGIT ? 100 : 99;
            }
            if (aVarA3 == a.FNC_1) {
                aVarA3 = a(charSequence, i7 + 1);
            }
            if (aVarA3 == a.TWO_DIGITS) {
                return 99;
            }
        }
        return 100;
    }
}
