package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {
    public static float a(float f7, float f8) {
        float fAbs = Math.abs(f7 - f8);
        return fAbs > 180.0f ? 360.0f - fAbs : fAbs;
    }

    public static float b(double d7, double d8) {
        float degrees = 90.0f - ((float) Math.toDegrees(Math.atan2(d8, d7)));
        return degrees < 0.0f ? degrees + 360.0f : degrees;
    }

    public static float c(z zVar, z zVar2) {
        return b(zVar2.f3783a - zVar.f3783a, zVar2.f3784b - zVar.f3784b);
    }

    public static float d(float f7, float f8) {
        float f9 = f8 - f7;
        while (f9 > 180.0f) {
            f9 -= 360.0f;
        }
        while (f9 < -180.0f) {
            f9 += 360.0f;
        }
        return f9;
    }

    public static int e(z zVar, z zVar2, z zVar3) {
        int i7 = zVar3.f3783a;
        int i8 = i7 - zVar.f3783a;
        int i9 = zVar3.f3784b;
        long j7 = (((long) i8) * ((long) (i9 - zVar2.f3784b))) - (((long) (i9 - zVar.f3784b)) * ((long) (i7 - zVar2.f3783a)));
        return (int) (((long) (j7 != 0 ? 1 : 0)) | (j7 >> 63));
    }

    public static boolean f(z zVar, z zVar2, z zVar3) {
        int i7 = zVar.f3783a;
        int i8 = zVar.f3784b;
        int i9 = zVar2.f3783a;
        int i10 = zVar2.f3784b;
        int i11 = zVar3.f3783a;
        int i12 = zVar3.f3784b;
        if (i8 <= i12 && i10 <= i12) {
            return false;
        }
        if (i11 >= i7 && i11 >= i9) {
            return false;
        }
        if (i11 < i7 && i11 < i9) {
            return false;
        }
        int i13 = i11 - i7;
        long j7 = i10 - i8;
        long j8 = i12 - i8;
        if (i9 >= i7) {
            return ((long) i13) * j7 > j8 * ((long) (i9 - i7));
        }
        return ((long) i13) * j7 < j8 * ((long) (i9 - i7));
    }

    public static boolean g(z zVar, z zVar2, z zVar3, z zVar4) {
        int i7 = zVar2.f3783a;
        int i8 = zVar.f3783a;
        int i9 = i7 - i8;
        int i10 = zVar2.f3784b;
        int i11 = zVar.f3784b;
        int i12 = i10 - i11;
        int i13 = zVar4.f3783a;
        int i14 = zVar3.f3783a;
        int i15 = i13 - i14;
        int i16 = zVar4.f3784b;
        int i17 = zVar3.f3784b;
        int i18 = i16 - i17;
        int i19 = i14 - i8;
        int i20 = i17 - i11;
        long j7 = i18;
        long j8 = i9;
        long j9 = i15;
        long j10 = i12;
        long j11 = (j9 * j10) - (j7 * j8);
        if (j11 != 0) {
            long j12 = i20;
            double d7 = ((((long) (-i19)) * j10) + (j8 * j12)) / j11;
            if (d7 >= 0.0d && d7 <= 1.0d) {
                double d8 = ((((long) i19) * j7) - (j12 * j9)) / (-j11);
                if (d8 >= 0.0d && d8 <= 1.0d) {
                    return true;
                }
            }
            return false;
        }
        if (i19 == 0) {
            if (i20 == 0) {
                return true;
            }
            i19 = 0;
        }
        if ((((long) i19) * j10) - (((long) i20) * j8) != 0) {
            return false;
        }
        if (i9 == 0 && i12 == 0) {
            return i(zVar3, zVar4, zVar);
        }
        if (i15 == 0 && i18 == 0) {
            return i(zVar, zVar2, zVar3);
        }
        return i(zVar, zVar2, zVar3) || i(zVar, zVar2, zVar4) || i(zVar3, zVar4, zVar) || i(zVar3, zVar4, zVar2);
    }

    public static void h(z zVar, z zVar2, z zVar3, z zVar4, z zVar5) {
        double d7;
        int i7 = zVar.f3784b;
        int i8 = i7 - zVar2.f3784b;
        int i9 = zVar2.f3783a;
        int i10 = zVar.f3783a;
        int i11 = zVar4.f3783a;
        int i12 = zVar3.f3783a;
        int i13 = zVar4.f3784b;
        int i14 = zVar3.f3784b;
        long j7 = i9 - i10;
        long j8 = i8;
        long j9 = (((long) (i11 - i12)) * j8) + (((long) (i13 - i14)) * j7);
        if (j9 != 0) {
            d7 = ((((long) (i10 - i12)) * j8) + (((long) (i7 - i14)) * j7)) / j9;
        } else if (e(zVar, zVar2, zVar3) == 0) {
            d7 = 0.0d;
        } else {
            d7 = e(zVar, zVar2, zVar4) == 0 ? 1.0d : Double.NaN;
        }
        if (Double.isNaN(d7) || d7 < 0.0d || d7 > 1.0d) {
            return;
        }
        int i15 = zVar3.f3783a;
        zVar5.f3783a = (int) (((double) i15) + (((double) (zVar4.f3783a - i15)) * d7));
        int i16 = zVar3.f3784b;
        zVar5.f3784b = (int) (((double) i16) + (((double) (zVar4.f3784b - i16)) * d7));
    }

    private static boolean i(z zVar, z zVar2, z zVar3) {
        int i7;
        int i8 = zVar.f3783a;
        int i9 = zVar2.f3783a;
        int iMin = Math.min(i8, i9);
        int iMax = Math.max(i8, i9);
        int i10 = zVar.f3784b;
        int i11 = zVar2.f3784b;
        int iMin2 = Math.min(i10, i11);
        int iMax2 = Math.max(i10, i11);
        int i12 = zVar3.f3783a;
        return i12 <= iMax && i12 >= iMin && (i7 = zVar3.f3784b) <= iMax2 && i7 >= iMin2 && (i11 - i10) * (i12 - i8) == (i7 - i10) * (i9 - i8);
    }
}
