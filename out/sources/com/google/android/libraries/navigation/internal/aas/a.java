package com.google.android.libraries.navigation.internal.aas;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aar.n;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8267a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8268b = new a(null, null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final byte[][] f8269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    public final c[] f8270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final byte[][] f8271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    public final b[] f8272f;

    public a(@Nullable byte[][] bArr, @Nullable c[] cVarArr, @Nullable byte[][] bArr2, @Nullable b[] bVarArr) {
        this.f8269c = bArr;
        this.f8270d = cVarArr;
        this.f8271e = bArr2;
        this.f8272f = bVarArr;
    }

    public static int b(float f7, float f8, @Nullable byte[][] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int iD = d(((f8 + 180.0f) / 360.0f) * length, length);
        int length2 = bArr[iD].length;
        return bArr[iD][d(((90.0f - f7) / 180.0f) * length2, length2)] & 255;
    }

    private static int d(float f7, int i7) {
        int i8 = (int) f7;
        while (i8 < 0) {
            i8 += i7;
        }
        return i8 % i7;
    }

    @NonNull
    private static String e(@Nullable int[] iArr) {
        if (iArr == null) {
            return "<null[]>";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(iArr.length);
        sb.append("[");
        for (int i7 = 0; i7 < iArr.length; i7++) {
            if (i7 > 0) {
                sb.append(";");
            }
            sb.append(i7);
            sb.append(":");
            sb.append(iArr[i7]);
        }
        sb.append("]");
        return sb.toString();
    }

    @NonNull
    private static String f(@Nullable Object[] objArr) {
        if (objArr == null) {
            return "<null[]>";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(objArr.length);
        sb.append("[");
        for (int i7 = 0; i7 < objArr.length; i7++) {
            if (i7 > 0) {
                sb.append(";");
            }
            sb.append(i7);
            sb.append(":");
            sb.append(objArr[i7]);
        }
        sb.append("]");
        return sb.toString();
    }

    @Nullable
    private static int[] g(@Nullable byte[][] bArr) {
        if (bArr == null) {
            return null;
        }
        int i7 = 0;
        int iMax = 0;
        while (true) {
            if (i7 >= bArr.length) {
                break;
            }
            for (byte b7 : bArr[i7]) {
                iMax = Math.max(iMax, b7 & 255);
            }
            i7++;
        }
        int[] iArr = new int[iMax + 1];
        for (byte[] bArr2 : bArr) {
            for (byte b8 : bArr2) {
                int i8 = b8 & 255;
                iArr[i8] = iArr[i8] + 1;
            }
        }
        return iArr;
    }

    public final float a(@NonNull n nVar, float f7, float f8, float f9) {
        p.f(f8267a, 2);
        s.k(nVar, "world");
        s.i(f7, "rayTiltDeg cannot be NaN");
        s.i(f8, "rayBearingDeg cannot be NaN");
        byte[][] bArr = this.f8269c;
        if (bArr == null) {
            return 200.0f;
        }
        float f10 = nVar.f8261b;
        float f11 = f8 - f10;
        float radians = (float) Math.toRadians(f8);
        float radians2 = (float) Math.toRadians(f10);
        float radians3 = (float) Math.toRadians(nVar.f8262c);
        float radians4 = (float) Math.toRadians(nVar.f8263d);
        float radians5 = (float) Math.toRadians(f7);
        float fCos = (float) Math.cos(radians - radians3);
        int iB = b(f7, f11, bArr);
        c cVar = iB == 0 ? null : this.f8270d[iB];
        if (cVar == null) {
            return 200.0f;
        }
        float f12 = radians5 - (radians4 * fCos);
        double d7 = radians - radians2;
        float fSin = (float) Math.sin(d7);
        float fCos2 = (float) Math.cos(d7);
        double d8 = f12;
        float fSin2 = (float) Math.sin(d8);
        float fCos3 = (float) Math.cos(d8);
        Float fA = cVar.a(fSin * fCos3, fCos2 * fCos3, fSin2);
        if (fA != null) {
            return fA.floatValue();
        }
        return 200.0f;
    }

    public final boolean c() {
        return this.f8271e != null;
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("planeIndexPixelMap", e(g(this.f8269c)));
        ajVarF.g("planes", f(this.f8270d));
        ajVarF.g("panoIndexPixelMap", e(g(this.f8271e)));
        ajVarF.g("panos", f(this.f8272f));
        return ajVarF.toString();
    }
}
