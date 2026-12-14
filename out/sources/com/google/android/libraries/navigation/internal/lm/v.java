package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f28379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ae[] f28380e;

    public v(int i7, int i8, int i9, long j7, ae[] aeVarArr) {
        this.f28379d = i7 < 1000 ? 0 : 1000;
        this.f28376a = i8;
        this.f28377b = i9;
        this.f28378c = j7;
        this.f28380e = aeVarArr;
    }

    public final boolean a() {
        return this.f28379d < 1000;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f28376a == vVar.f28376a && this.f28377b == vVar.f28377b && this.f28378c == vVar.f28378c && this.f28379d == vVar.f28379d && Arrays.equals(this.f28380e, vVar.f28380e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f28379d)});
    }

    public final String toString() {
        return "LocationAvailability[" + a() + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f28376a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28377b);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 3, this.f28378c);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, this.f28379d);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 5, this.f28380e, i7);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 6, a());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
