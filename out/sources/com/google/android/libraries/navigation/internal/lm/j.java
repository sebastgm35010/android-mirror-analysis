package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28359b;

    public j(long j7, boolean z6) {
        this.f28358a = j7;
        this.f28359b = z6;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f28358a == jVar.f28358a && this.f28359b == jVar.f28359b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f28358a), Boolean.valueOf(this.f28359b)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceOrientationRequest[samplingPeriodMicros=");
        sb.append(this.f28358a);
        sb.append(true != this.f28359b ? "" : ", withVelocity");
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        long j7 = this.f28358a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 2, j7);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 6, this.f28359b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
