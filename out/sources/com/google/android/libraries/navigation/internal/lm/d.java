package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<d> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28349b;

    public d(int i7, int i8) {
        this.f28348a = i7;
        this.f28349b = i8;
    }

    public final int a() {
        int i7 = this.f28348a;
        if (i7 > 22 || i7 < 0) {
            return 4;
        }
        return i7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f28348a == dVar.f28348a && this.f28349b == dVar.f28349b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f28348a), Integer.valueOf(this.f28349b)});
    }

    public final String toString() {
        String string;
        int iA = a();
        if (iA == 0) {
            string = "IN_VEHICLE";
        } else if (iA == 1) {
            string = "ON_BICYCLE";
        } else if (iA == 2) {
            string = "ON_FOOT";
        } else if (iA == 3) {
            string = "STILL";
        } else if (iA == 4) {
            string = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        } else if (iA == 5) {
            string = "TILTING";
        } else if (iA == 7) {
            string = "WALKING";
        } else if (iA == 8) {
            string = "RUNNING";
        } else if (iA != 16) {
            string = iA != 17 ? Integer.toString(iA) : "IN_RAIL_VEHICLE";
        } else {
            string = "IN_ROAD_VEHICLE";
        }
        return "DetectedActivity [type=" + string + ", confidence=" + this.f28349b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        ba.j(parcel);
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28348a);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28349b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
