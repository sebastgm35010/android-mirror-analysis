package com.google.android.libraries.navigation.internal.lx;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<e> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28610b;

    public e(boolean z6, int i7) {
        this.f28609a = z6;
        this.f28610b = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 2, this.f28609a);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f28610b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
