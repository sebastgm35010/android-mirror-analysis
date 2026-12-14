package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class StreetViewSource extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<StreetViewSource> CREATOR = new z();
    public static final StreetViewSource DEFAULT = new StreetViewSource(0);
    public static final StreetViewSource OUTDOOR = new StreetViewSource(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3572a;

    public StreetViewSource(int i7) {
        this.f3572a = i7;
    }

    public static boolean a(int i7) {
        return i7 == 0 || i7 == 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StreetViewSource) && this.f3572a == ((StreetViewSource) obj).f3572a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3572a)});
    }

    public String toString() {
        String str;
        int i7 = this.f3572a;
        if (i7 != 0) {
            str = i7 != 1 ? String.format("UNKNOWN(%s)", Integer.valueOf(i7)) : "OUTDOOR";
        } else {
            str = "DEFAULT";
        }
        return String.format("StreetViewSource:%s", str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f3572a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, i8);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
