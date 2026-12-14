package com.huawei.hms.scankit.aiscan.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.scankit.p._a;

/* JADX INFO: loaded from: classes5.dex */
public class z implements Parcelable {
    public static final Parcelable.Creator<z> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f43827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f43828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f43829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43830d;

    public z(float f7, float f8, int i7) {
        this.f43830d = false;
        this.f43827a = f7;
        this.f43828b = f8;
        this.f43829c = i7;
    }

    public int a() {
        return this.f43829c;
    }

    public final float b() {
        return this.f43827a;
    }

    public final float c() {
        return this.f43828b;
    }

    public boolean d() {
        return this.f43830d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return ((double) Math.abs(this.f43827a - zVar.f43827a)) < 1.0E-4d && ((double) Math.abs(this.f43828b - zVar.f43828b)) < 1.0E-4d;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f43827a) * 31) + Float.floatToIntBits(this.f43828b);
    }

    public final String toString() {
        return "(" + this.f43827a + ',' + this.f43828b + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeFloat(this.f43827a);
        parcel.writeFloat(this.f43828b);
    }

    public static void a(z[] zVarArr) {
        float fA = a(zVarArr[0], zVarArr[1]);
        float fA2 = a(zVarArr[1], zVarArr[2]);
        float fA3 = a(zVarArr[0], zVarArr[2]);
        int[] iArrA = a(fA2, fA, fA3);
        int i7 = iArrA[0];
        int i8 = iArrA[1];
        int i9 = iArrA[2];
        z zVar = zVarArr[i7];
        z zVar2 = zVarArr[i8];
        z zVar3 = zVarArr[i9];
        float[] fArr = {fA2, fA3, fA};
        if (_a.f44295f % 2 == 0) {
            int i10 = ((fArr[i8] / fArr[i7]) > 1.1d ? 1 : ((fArr[i8] / fArr[i7]) == 1.1d ? 0 : -1));
        }
        if (a(zVar2, zVar, zVar3) < 0.0f) {
            zVar2 = zVar3;
            zVar3 = zVar2;
        }
        zVarArr[0] = zVar2;
        zVarArr[1] = zVar;
        zVarArr[2] = zVar3;
    }

    public z(float f7, float f8) {
        this.f43829c = 0;
        this.f43830d = false;
        this.f43827a = f7;
        this.f43828b = f8;
    }

    public z(float f7, float f8, boolean z6) {
        this.f43829c = 0;
        this.f43827a = f7;
        this.f43828b = f8;
        this.f43830d = z6;
    }

    protected z(Parcel parcel) {
        this.f43829c = 0;
        this.f43830d = false;
        this.f43827a = parcel.readFloat();
        this.f43828b = parcel.readFloat();
    }

    private static int[] a(float f7, float f8, float f9) {
        int i7;
        int i8 = 1;
        int i9 = 2;
        int i10 = 0;
        if (f7 < f8 || f7 < f9) {
            if (f9 < f7 || f9 < f8) {
                if (f7 > f7) {
                    i10 = 1;
                    i8 = 2;
                } else {
                    i7 = 2;
                    i9 = 1;
                    i8 = i7;
                }
            } else if (f7 > f8) {
                i10 = 2;
            }
            i9 = 0;
        } else if (f8 > f9) {
            i7 = 0;
            i10 = 1;
            i8 = i7;
        } else {
            i9 = 1;
            i8 = 0;
            i10 = 2;
        }
        return new int[]{i8, i9, i10};
    }

    public static float a(z zVar, z zVar2) {
        return n.a(zVar.f43827a, zVar.f43828b, zVar2.f43827a, zVar2.f43828b);
    }

    private static float a(z zVar, z zVar2, z zVar3) {
        float f7 = zVar2.f43827a;
        float f8 = zVar2.f43828b;
        return ((zVar3.f43827a - f7) * (zVar.f43828b - f8)) - ((zVar3.f43828b - f8) * (zVar.f43827a - f7));
    }
}
