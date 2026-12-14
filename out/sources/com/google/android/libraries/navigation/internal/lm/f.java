package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<f> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f28351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte f28353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f28354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f28355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f28356g;

    public f(float[] fArr, float f7, float f8, long j7, byte b7, float f9, float f10) {
        ar.b(fArr != null && fArr.length == 4, "Input attitude array should be of length 4.");
        ar.b((Float.isNaN(fArr[0]) || Float.isNaN(fArr[1]) || Float.isNaN(fArr[2]) || Float.isNaN(fArr[3])) ? false : true, "Input attitude cannot contain NaNs.");
        ar.a(f7 >= 0.0f && f7 < 360.0f);
        ar.a(f8 >= 0.0f && f8 <= 180.0f);
        ar.a(f10 >= 0.0f && f10 <= 180.0f);
        ar.a(j7 >= 0);
        this.f28356g = fArr;
        this.f28350a = f7;
        this.f28351b = f8;
        this.f28354e = f9;
        this.f28355f = f10;
        this.f28352c = j7;
        this.f28353d = (byte) (((byte) (((byte) (b7 | 16)) | 4)) | 8);
    }

    public final boolean a() {
        return (this.f28353d & SignedBytes.MAX_POWER_OF_TWO) != 0;
    }

    public final boolean b() {
        return (this.f28353d & 32) != 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f28350a, fVar.f28350a) == 0 && Float.compare(this.f28351b, fVar.f28351b) == 0 && (b() == fVar.b() && (!b() || Float.compare(this.f28354e, fVar.f28354e) == 0)) && (a() == fVar.a() && (!a() || Float.compare(this.f28355f, fVar.f28355f) == 0)) && this.f28352c == fVar.f28352c && Arrays.equals(this.f28356g, fVar.f28356g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f28350a), Float.valueOf(this.f28351b), Float.valueOf(this.f28355f), Long.valueOf(this.f28352c), this.f28356g, Byte.valueOf(this.f28353d)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceOrientation[");
        sb.append("attitude=");
        sb.append(Arrays.toString(this.f28356g));
        sb.append(", headingDegrees=");
        sb.append(this.f28350a);
        sb.append(", headingErrorDegrees=");
        sb.append(this.f28351b);
        if (a()) {
            sb.append(", conservativeHeadingErrorDegrees=");
            sb.append(this.f28355f);
        }
        sb.append(", elapsedRealtimeNs=");
        sb.append(this.f28352c);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        float[] fArr = this.f28356g;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        float[] fArr2 = (float[]) fArr.clone();
        int iB = com.google.android.libraries.navigation.internal.la.d.b(parcel, 1);
        parcel.writeFloatArray(fArr2);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iB);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 4, this.f28350a);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 5, this.f28351b);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 6, this.f28352c);
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 7, this.f28353d);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 8, this.f28354e);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 9, this.f28355f);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
