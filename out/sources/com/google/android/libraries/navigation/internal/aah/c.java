package com.google.android.libraries.navigation.internal.aah;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7099b;

    public c(int i7, int i8) {
        this.f7098a = i7;
        this.f7099b = i8;
    }

    public static c b(double d7, double d8) {
        return new c(b.b(d8), b.a(d7));
    }

    public static boolean e(c cVar, c cVar2, c cVar3) {
        int i7 = cVar.f7098a;
        int i8 = cVar.f7099b;
        int i9 = cVar2.f7098a;
        int i10 = cVar2.f7099b;
        int i11 = cVar3.f7098a;
        int i12 = cVar3.f7099b;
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

    public static boolean f(c cVar, c cVar2, c cVar3, c cVar4) {
        int i7 = cVar2.f7098a;
        int i8 = cVar.f7098a;
        int i9 = i7 - i8;
        int i10 = cVar2.f7099b;
        int i11 = cVar.f7099b;
        int i12 = i10 - i11;
        int i13 = cVar4.f7098a;
        int i14 = cVar3.f7098a;
        int i15 = i13 - i14;
        int i16 = cVar4.f7099b;
        int i17 = cVar3.f7099b;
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
            return h(cVar3, cVar4, cVar);
        }
        if (i15 == 0 && i18 == 0) {
            return h(cVar, cVar2, cVar3);
        }
        return g(cVar, cVar2, cVar3) || g(cVar, cVar2, cVar4) || g(cVar3, cVar4, cVar) || g(cVar3, cVar4, cVar2);
    }

    private static boolean g(c cVar, c cVar2, c cVar3) {
        int i7 = cVar2.f7098a;
        int i8 = cVar.f7098a;
        int i9 = cVar2.f7099b;
        int i10 = cVar.f7099b;
        int i11 = cVar3.f7098a - i8;
        int i12 = cVar3.f7099b - i10;
        long j7 = i9 - i10;
        long j8 = i7 - i8;
        long j9 = (((long) i11) * j8) + (((long) i12) * j7);
        if (j9 >= 0) {
            return j9 <= (j8 * j8) + (j7 * j7);
        }
        return false;
    }

    private static boolean h(c cVar, c cVar2, c cVar3) {
        int i7 = cVar2.f7098a;
        int i8 = cVar.f7098a;
        int i9 = cVar2.f7099b;
        int i10 = cVar.f7099b;
        int i11 = cVar3.f7098a - i8;
        int i12 = cVar3.f7099b - i10;
        long j7 = i9 - i10;
        long j8 = i12;
        long j9 = i7 - i8;
        long j10 = i11;
        double dSqrt = Math.sqrt((j9 * j9) + (j7 * j7));
        double dSqrt2 = Math.sqrt((j10 * j10) + (j8 * j8));
        if (dSqrt2 <= dSqrt) {
            return ((double) ((j9 * j10) + (j7 * j8))) == dSqrt * dSqrt2;
        }
        return false;
    }

    public final LatLng a() {
        double dAtan = Math.atan(Math.exp(((double) this.f7099b) * 5.8516723170686385E-9d)) - 0.7853981633974483d;
        double degrees = Math.toDegrees(dAtan + dAtan);
        double degrees2 = Math.toDegrees(((double) this.f7098a) * 5.8516723170686385E-9d);
        while (degrees2 > 180.0d) {
            degrees2 -= 360.0d;
        }
        while (degrees2 < -180.0d) {
            degrees2 += 360.0d;
        }
        return new LatLng(degrees, degrees2);
    }

    public final void c(c cVar) {
        d(cVar.f7098a, cVar.f7099b);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        c cVar = (c) obj;
        int i7 = this.f7098a;
        int i8 = cVar.f7098a;
        return i7 == i8 ? this.f7099b - cVar.f7099b : i7 - i8;
    }

    public final void d(int i7, int i8) {
        this.f7098a = i7;
        this.f7099b = i8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7098a == cVar.f7098a && this.f7099b == cVar.f7099b;
    }

    public final int hashCode() {
        int i7 = this.f7098a;
        int i8 = this.f7099b;
        int i9 = i7 - i8;
        int i10 = (i8 - i9) ^ (i9 << 8);
        int i11 = i10 >> 13;
        int i12 = i11 ^ ((-i9) - i10);
        int i13 = ((i9 - i10) - i12) ^ (i12 >> 12);
        int i14 = ((i10 - i12) - i13) ^ (i13 << 16);
        int i15 = ((i12 - i13) - i14) ^ (i14 >> 5);
        int i16 = ((i13 - i14) - i15) ^ (i15 >> 3);
        int i17 = i15 - i16;
        int i18 = ((i14 - i15) - i16) ^ (i16 << 10);
        return (i18 >> 15) ^ (i17 - i18);
    }

    public final String toString() {
        return "(" + this.f7098a + "," + this.f7099b + ")";
    }

    public c() {
        this(0, 0);
    }

    public c(LatLng latLng) {
        this(b.b(latLng.longitude), b.a(latLng.latitude));
    }
}
