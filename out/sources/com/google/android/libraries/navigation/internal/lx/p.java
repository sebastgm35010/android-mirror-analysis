package com.google.android.libraries.navigation.internal.lx;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<p> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28627c;

    public p(boolean z6, boolean z7, int i7) {
        this.f28625a = z6;
        this.f28626b = z7;
        this.f28627c = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 2, this.f28625a);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, this.f28626b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, this.f28627c);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
