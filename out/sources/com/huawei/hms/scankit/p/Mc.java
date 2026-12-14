package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class Mc {
    static int a(Ic ic) {
        return a(ic, true) + a(ic, false);
    }

    static int b(Ic ic) {
        byte[][] bArrA = ic.a();
        int iC = ic.c();
        int iB = ic.b();
        int i7 = 0;
        for (int i8 = 0; i8 < iB - 1; i8++) {
            byte[] bArr = bArrA[i8];
            int i9 = 0;
            while (i9 < iC - 1) {
                byte b7 = bArr[i9];
                int i10 = i9 + 1;
                if (b7 == bArr[i10]) {
                    byte[] bArr2 = bArrA[i8 + 1];
                    if (b7 == bArr2[i9] && b7 == bArr2[i10]) {
                        i7++;
                    }
                }
                i9 = i10;
            }
        }
        return i7 * 3;
    }

    static int c(Ic ic) {
        byte[][] bArrA = ic.a();
        int iC = ic.c();
        int iB = ic.b();
        int i7 = 0;
        for (int i8 = 0; i8 < iB; i8++) {
            for (int i9 = 0; i9 < iC; i9++) {
                byte[] bArr = bArrA[i8];
                int i10 = i9 + 6;
                if (i10 < iC && bArr[i9] == 1 && bArr[i9 + 1] == 0 && bArr[i9 + 2] == 1 && bArr[i9 + 3] == 1 && bArr[i9 + 4] == 1 && bArr[i9 + 5] == 0 && bArr[i10] == 1 && (a(bArr, i9 - 4, i9) || a(bArr, i9 + 7, i9 + 11))) {
                    i7++;
                }
                int i11 = i8 + 6;
                if (i11 < iB && bArrA[i8][i9] == 1 && bArrA[i8 + 1][i9] == 0 && bArrA[i8 + 2][i9] == 1 && bArrA[i8 + 3][i9] == 1 && bArrA[i8 + 4][i9] == 1 && bArrA[i8 + 5][i9] == 0 && bArrA[i11][i9] == 1 && (a(bArrA, i9, i8 - 4, i8) || a(bArrA, i9, i8 + 7, i8 + 11))) {
                    i7++;
                }
            }
        }
        return i7 * 40;
    }

    static int d(Ic ic) {
        byte[][] bArrA = ic.a();
        int iC = ic.c();
        int iB = ic.b();
        int i7 = 0;
        for (int i8 = 0; i8 < iB; i8++) {
            byte[] bArr = bArrA[i8];
            for (int i9 = 0; i9 < iC; i9++) {
                if (bArr[i9] == 1) {
                    i7++;
                }
            }
        }
        int iB2 = ic.b() * ic.c();
        return ((Math.abs((i7 * 2) - iB2) * 10) / iB2) * 10;
    }

    private static boolean a(byte[] bArr, int i7, int i8) {
        int iMin = Math.min(i8, bArr.length);
        for (int iMax = Math.max(i7, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(byte[][] bArr, int i7, int i8, int i9) {
        int iMin = Math.min(i9, bArr.length);
        for (int iMax = Math.max(i8, 0); iMax < iMin; iMax++) {
            if (iMax < bArr.length && i7 < bArr[0].length && bArr[iMax][i7] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    static boolean a(int i7, int i8, int i9) {
        int i10;
        int i11;
        switch (i7) {
            case 0:
                i9 += i8;
                i10 = i9 & 1;
                if (i10 == 0) {
                    return true;
                }
                return false;
            case 1:
                i10 = i9 & 1;
                if (i10 == 0) {
                    return true;
                }
                return false;
            case 2:
                i10 = i8 % 3;
                if (i10 == 0) {
                    return true;
                }
                return false;
            case 3:
                i10 = (i9 + i8) % 3;
                if (i10 == 0) {
                    return true;
                }
                return false;
            case 4:
                i9 /= 2;
                i8 /= 3;
                i9 += i8;
                i10 = i9 & 1;
                if (i10 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i12 = i9 * i8;
                i10 = (i12 & 1) + (i12 % 3);
                if (i10 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i13 = i9 * i8;
                i11 = (i13 & 1) + (i13 % 3);
                i10 = i11 & 1;
                if (i10 == 0) {
                    return true;
                }
                return false;
            case 7:
                i11 = ((i9 * i8) % 3) + ((i9 + i8) & 1);
                i10 = i11 & 1;
                if (i10 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i7);
        }
    }

    private static int a(Ic ic, boolean z6) {
        int iB = z6 ? ic.b() : ic.c();
        int iC = z6 ? ic.c() : ic.b();
        byte[][] bArrA = ic.a();
        int i7 = 0;
        for (int i8 = 0; i8 < iB; i8++) {
            byte b7 = -1;
            int i9 = 0;
            for (int i10 = 0; i10 < iC; i10++) {
                byte b8 = z6 ? bArrA[i8][i10] : bArrA[i10][i8];
                if (b8 == b7) {
                    i9++;
                } else {
                    if (i9 >= 5) {
                        i7 += i9 - 2;
                    }
                    i9 = 1;
                    b7 = b8;
                }
            }
            if (i9 >= 5) {
                i7 += i9 - 2;
            }
        }
        return i7;
    }
}
