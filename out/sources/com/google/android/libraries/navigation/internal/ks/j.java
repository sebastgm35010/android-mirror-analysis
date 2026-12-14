package com.google.android.libraries.navigation.internal.ks;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27814c;

    public j(int i7, int i8, int i9) {
        this.f27812a = i7;
        this.f27813b = i8;
        this.f27814c = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f27812a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f27813b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f27814c);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
