package com.google.android.libraries.navigation.internal.lv;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.bb;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<k> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final bb f28565b;

    public k(int i7, bb bbVar) {
        this.f28564a = i7;
        this.f28565b = bbVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28564a);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.f28565b, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
