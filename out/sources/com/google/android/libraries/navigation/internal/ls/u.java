package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends com.google.android.libraries.navigation.internal.la.a implements Comparable<u> {
    public static final Parcelable.Creator<u> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28533b;

    public u(int i7, int i8) {
        this.f28532a = i7;
        this.f28533b = i8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(u uVar) {
        int i7 = this.f28532a;
        int i8 = uVar.f28532a;
        if (i7 < i8) {
            return -1;
        }
        if (i7 > i8) {
            return 1;
        }
        int i9 = this.f28533b;
        int i10 = uVar.f28533b;
        if (i9 < i10) {
            return -1;
        }
        return i9 > i10 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u) && compareTo((u) obj) == 0;
    }

    public final int hashCode() {
        return (this.f28532a * 31) + this.f28533b;
    }

    public final String toString() {
        return "GenericDimension(" + this.f28532a + SearchAddress.SEPARATOR + this.f28533b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28532a);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28533b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
