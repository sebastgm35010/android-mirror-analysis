package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class P extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[][] f44133a;

    static {
        int[] iArr = new int[6];
        // fill-array-data instruction
        iArr[0] = 1;
        iArr[1] = 2;
        iArr[2] = 2;
        iArr[3] = 2;
        iArr[4] = 3;
        iArr[5] = 1;
        f44133a = new int[][]{new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, iArr, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};
    }

    private static boolean a(C0650x c0650x, int i7, int i8) {
        return c0650x.a(i7, i8, false, false);
    }

    private static float b(C0650x c0650x, int[] iArr, int i7) {
        int[] iArr2 = new int[7];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        for (int i8 : iArr) {
            i7 += i8;
        }
        boolean z6 = true;
        int i9 = 0;
        while (z6 && i7 < c0650x.d()) {
            if (c0650x.a(i7)) {
                i9++;
                i7++;
            } else {
                iArr2[6] = i9;
                z6 = false;
            }
        }
        int[][] iArr3 = f44133a;
        return Y.a(iArr2, iArr3[iArr3.length - 1], 0.7f);
    }

    private int[] c(StringBuilder sb, int[] iArr) throws C0546a {
        int i7;
        int i8;
        int i9 = iArr[0];
        int i10 = iArr[1] == 1 ? 1 : 0;
        int i11 = iArr[2] == 1 ? 1 : 0;
        int i12 = iArr[3] == 1 ? 1 : 0;
        int i13 = iArr[4];
        int i14 = iArr[5] == 1 ? 1 : 0;
        int i15 = iArr[6] == 1 ? 1 : 0;
        if (i9 < 100) {
            if (i9 < 10) {
                sb.append('0');
            }
            sb.append(i9);
            i7 = i12;
        } else {
            i7 = i9 == 106 ? i12 : 0;
            if (i9 != 106) {
                switch (i9) {
                    case 100:
                        i8 = 100;
                        break;
                    case 101:
                        i8 = 101;
                        break;
                    case 102:
                        break;
                    default:
                        throw C0546a.a();
                }
                return new int[]{i9, i10, i11, i7, i8, i14, i15};
            }
            i15 = 1;
        }
        i8 = i13;
        return new int[]{i9, i10, i11, i7, i8, i14, i15};
    }

    private static int[] a(C0650x c0650x) throws C0546a {
        int iD = c0650x.d();
        int iB = c0650x.b(0);
        int[] iArr = new int[6];
        boolean z6 = false;
        int i7 = 0;
        int i8 = iB;
        while (iB < iD) {
            if (c0650x.a(iB) != z6) {
                iArr[i7] = iArr[i7] + 1;
            } else {
                if (i7 == 5) {
                    int i9 = -1;
                    float f7 = 0.25f;
                    for (int i10 = 103; i10 <= 105; i10++) {
                        float fA = Y.a(iArr, f44133a[i10], 0.7f);
                        if (fA < f7) {
                            i9 = i10;
                            f7 = fA;
                        }
                    }
                    if (i9 >= 0) {
                        return new int[]{i8, iB, i9};
                    }
                    i8 += iArr[0] + iArr[1];
                    int i11 = i7 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i11);
                    iArr[i11] = 0;
                    iArr[i7] = 0;
                    i7--;
                } else {
                    i7++;
                }
                iArr[i7] = 1;
                z6 = !z6;
            }
            iB++;
        }
        throw C0546a.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int[] b(StringBuilder sb, int[] iArr) throws C0546a {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = iArr[0];
        int i12 = 1;
        int i13 = iArr[1] == 1 ? 1 : 0;
        int i14 = iArr[2] == 1 ? 1 : 0;
        int i15 = iArr[3] == 1 ? 1 : 0;
        int i16 = iArr[4];
        int i17 = iArr[5] == 1 ? 1 : 0;
        int i18 = iArr[6] == 1 ? 1 : 0;
        if (i11 >= 96) {
            if (i11 != 106) {
                i15 = 0;
            }
            if (i11 != 106) {
                int i19 = 101;
                switch (i11) {
                    case 96:
                    case 97:
                    case 102:
                        i12 = i13;
                        break;
                    case 98:
                        i7 = i18;
                        i17 = 1;
                        i12 = i13;
                        i8 = i14;
                        i9 = i15;
                        i10 = 101;
                        break;
                    case 99:
                        i19 = 99;
                        i12 = i13;
                        i8 = i14;
                        i9 = i15;
                        i10 = i19;
                        i7 = i18;
                        break;
                    case 100:
                        if (i14 == 0 && i13 != 0) {
                            i8 = 1;
                            i9 = i15;
                            i10 = i16;
                            i17 = i17;
                            i7 = i18;
                            i12 = 0;
                        } else {
                            if (i14 != 0 && i13 != 0) {
                                i12 = 0;
                                i8 = 0;
                            }
                            i9 = i15;
                            i10 = i16;
                            i7 = i18;
                        }
                        break;
                    case 101:
                        i12 = i13;
                        i8 = i14;
                        i9 = i15;
                        i10 = i19;
                        i7 = i18;
                        break;
                    default:
                        throw C0546a.a();
                }
            } else {
                int i20 = i17;
                i7 = 1;
                i12 = i13;
                i8 = i14;
                i9 = i15;
                i10 = i16;
                i17 = i20;
            }
            return new int[]{i11, i12, i8, i9, i10, i17, i7};
        }
        if (i13 == i14) {
            sb.append((char) (i11 + 32));
        } else {
            sb.append((char) (i11 + 160));
        }
        i12 = 0;
        i8 = i14;
        i9 = i15;
        i10 = i16;
        i7 = i18;
        return new int[]{i11, i12, i8, i9, i10, i17, i7};
    }

    private static int a(C0650x c0650x, int[] iArr, int i7) throws C0546a {
        float fA;
        Y.a(c0650x, i7, iArr);
        float f7 = 0.25f;
        int i8 = -1;
        int i9 = 0;
        while (true) {
            int[][] iArr2 = f44133a;
            if (i9 >= iArr2.length) {
                break;
            }
            int[] iArr3 = iArr2[i9];
            if (i9 == iArr2.length - 1) {
                fA = b(c0650x, iArr, i7);
            } else {
                fA = Y.a(iArr, iArr3, 0.7f);
            }
            if (fA < f7) {
                i8 = i9;
                f7 = fA;
            }
            i9++;
        }
        if (i8 >= 0) {
            return i8;
        }
        throw C0546a.a();
    }

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        int i8;
        int[] iArrA = a(c0650x);
        int i9 = iArrA[0];
        int i10 = i9 - (((iArrA[1] - i9) / 11) * 10);
        if (i10 > 0 && i10 < i9) {
            if (!a(c0650x, i10, i9)) {
                throw C0546a.a();
            }
        }
        int i11 = iArrA[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i11));
        if (i11 == 103) {
            i8 = 101;
        } else if (i11 == 104) {
            i8 = 100;
        } else {
            i8 = i11 == 105 ? 99 : 0;
        }
        if (i8 != 0) {
            StringBuilder sb = new StringBuilder(20);
            int[] iArr = new int[7];
            iArr[6] = i8;
            a(sb, iArrA, iArr, i11, c0650x, arrayList);
            int i12 = iArr[0];
            int i13 = iArr[1];
            int i14 = iArr[2];
            int i15 = iArr[3];
            int i16 = iArr[4];
            boolean z6 = iArr[5] == 1;
            int i17 = iArr[6];
            int i18 = i13 - i12;
            if ((i15 - (i16 * i14)) % 103 == i14) {
                int length = sb.length();
                if (length != 0) {
                    if (length > 0 && z6) {
                        if (i17 == 99) {
                            sb.delete(length - 2, length);
                        } else {
                            sb.delete(length - 1, length);
                        }
                    }
                    float f7 = iArrA[0];
                    float f8 = i12 + ((i18 * 13) / 11);
                    int size = arrayList.size();
                    byte[] bArr = new byte[size];
                    for (int i19 = 0; i19 < size; i19++) {
                        bArr[i19] = arrayList.get(i19).byteValue();
                    }
                    float f9 = i7;
                    return new com.huawei.hms.scankit.aiscan.common.x(sb.toString(), bArr, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z(f7, f9), new com.huawei.hms.scankit.aiscan.common.z(f8, f9)}, BarcodeFormat.CODE_128);
                }
                throw C0546a.a();
            }
            throw C0546a.a();
        }
        throw C0546a.a();
    }

    private void a(StringBuilder sb, int[] iArr, int[] iArr2, int i7, C0650x c0650x, List<Byte> list) throws C0546a {
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = 6;
        int[] iArr3 = new int[6];
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 1;
        int i23 = iArr2[6];
        int i24 = i13;
        int i25 = i12;
        int i26 = i7;
        while (i19 == 0) {
            int iA = a(c0650x, iArr3, i24);
            list.add(Byte.valueOf((byte) iA));
            if (iA != 106) {
                int i27 = i18 + 1;
                i26 += i27 * iA;
                i8 = i27;
                i9 = 1;
            } else {
                i8 = i18;
                i9 = i22;
            }
            int i28 = i24;
            for (int i29 = i11; i29 < i14; i29++) {
                i28 += iArr3[i29];
            }
            if (iA != 105) {
                int i30 = i23;
                int[] iArrC = {iA, i16, i17, i9, i23, 0, i19};
                if (i30 == 101) {
                    iArrC = a(sb, iArrC);
                } else if (i30 == 100) {
                    iArrC = b(sb, iArrC);
                } else if (i30 == 99) {
                    iArrC = c(sb, iArrC);
                }
                int i31 = iArrC[i11];
                int i32 = iArrC[1] == 1 ? 1 : i11;
                int i33 = iArrC[2] == 1 ? 1 : i11;
                int i34 = iArrC[3] == 1 ? 1 : i11;
                int i35 = iArrC[5] == 1 ? 1 : i11;
                int i36 = iArrC[6] == 1 ? 1 : 0;
                if (i20 != 0) {
                    i10 = iArrC[4] == 101 ? 100 : 101;
                } else {
                    i10 = iArrC[4];
                }
                i18 = i8;
                i25 = i24;
                i16 = i32;
                i17 = i33;
                i22 = i34;
                i20 = i35;
                i24 = i28;
                i19 = i36;
                i23 = i10;
                i15 = i21;
                i11 = 0;
                i21 = i31;
                i14 = 6;
            } else {
                throw C0546a.a();
            }
        }
        iArr2[i11] = i25;
        iArr2[1] = i24;
        iArr2[2] = i15;
        iArr2[3] = i26;
        iArr2[4] = i18;
        iArr2[5] = i22;
        iArr2[6] = i23;
    }

    private int[] a(StringBuilder sb, int[] iArr) throws C0546a {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = iArr[0];
        int i12 = 1;
        int i13 = iArr[1] == 1 ? 1 : 0;
        int i14 = iArr[2] == 1 ? 1 : 0;
        int i15 = iArr[3] == 1 ? 1 : 0;
        int i16 = iArr[4];
        int i17 = iArr[5] == 1 ? 1 : 0;
        int i18 = iArr[6] == 1 ? 1 : 0;
        if (i11 >= 64) {
            if (i11 >= 96) {
                if (i11 != 106) {
                    i15 = 0;
                }
                if (i11 != 106) {
                    int i19 = 100;
                    switch (i11) {
                        case 96:
                        case 97:
                        case 102:
                            i12 = i13;
                            i8 = i14;
                            i9 = i15;
                            i10 = i16;
                            i7 = i18;
                            break;
                        case 98:
                            i7 = i18;
                            i17 = 1;
                            i12 = i13;
                            i8 = i14;
                            i9 = i15;
                            i10 = 100;
                            break;
                        case 99:
                            i19 = 99;
                        case 100:
                            i12 = i13;
                            i8 = i14;
                            i9 = i15;
                            i10 = i19;
                            i7 = i18;
                            break;
                        case 101:
                            if (i14 == 0 && i13 != 0) {
                                i8 = 1;
                                i9 = i15;
                                i10 = i16;
                                i17 = i17;
                                i7 = i18;
                                i12 = 0;
                            } else {
                                if (i14 == 0 || i13 == 0) {
                                    i8 = i14;
                                } else {
                                    i12 = 0;
                                    i8 = 0;
                                }
                                i9 = i15;
                                i10 = i16;
                                i7 = i18;
                            }
                            break;
                        default:
                            throw C0546a.a();
                    }
                } else {
                    int i20 = i17;
                    i7 = 1;
                    i12 = i13;
                    i8 = i14;
                    i9 = i15;
                    i10 = i16;
                    i17 = i20;
                }
            } else if (i13 == i14) {
                sb.append((char) (i11 - 64));
            } else {
                sb.append((char) (i11 + 64));
            }
            return new int[]{i11, i12, i8, i9, i10, i17, i7};
        }
        if (i13 == i14) {
            sb.append((char) (i11 + 32));
        } else {
            sb.append((char) (i11 + 160));
        }
        i12 = 0;
        i8 = i14;
        i9 = i15;
        i10 = i16;
        i7 = i18;
        return new int[]{i11, i12, i8, i9, i10, i17, i7};
    }
}
