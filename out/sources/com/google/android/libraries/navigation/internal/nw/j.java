package com.google.android.libraries.navigation.internal.nw;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static double a(double d7, double d8) {
        double dAbs = Math.abs(d8 - d7);
        return dAbs < 180.0d ? dAbs : 360.0d - dAbs;
    }

    public static i b(int[] iArr) {
        int iMax;
        i iVar = new i();
        int i7 = iArr[1];
        iVar.f29674c = i7;
        iVar.f29675d = i7;
        for (int i8 = 1; i8 < iArr.length; i8 += 2) {
            int i9 = iArr[i8];
            iVar.f29674c = Math.min(i9, iVar.f29674c);
            iVar.f29675d = Math.max(i9, iVar.f29675d);
        }
        int i10 = iArr[0];
        int i11 = 0;
        int i12 = i10;
        for (int i13 = 0; i13 < iArr.length; i13 += 2) {
            int i14 = iArr[0];
            int i15 = iArr[i13];
            int iAbs = Math.abs(i14 - i15);
            if (iAbs > 536870912) {
                iAbs = 1073741824 - iAbs;
            }
            if (iAbs > i11) {
                i11 = iAbs;
                i12 = i15;
            }
        }
        int i16 = i10;
        boolean z6 = false;
        for (int i17 = 0; i17 < iArr.length; i17 += 2) {
            int i18 = iArr[i17];
            int iAbs2 = Math.abs(i18 - i12);
            if (iAbs2 > 536870912) {
                iAbs2 = 1073741824 - iAbs2;
                z6 = true;
            }
            if (iAbs2 > i11) {
                i16 = i18;
                i11 = iAbs2;
            }
        }
        if (z6) {
            iVar.f29672a = Math.max(i12, i16);
            iMax = Math.min(i12, i16);
        } else {
            iVar.f29672a = Math.min(i12, i16);
            iMax = Math.max(i12, i16);
        }
        iVar.f29673b = iMax;
        return iVar;
    }
}
