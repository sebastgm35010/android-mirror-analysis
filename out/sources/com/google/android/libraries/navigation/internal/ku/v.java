package com.google.android.libraries.navigation.internal.ku;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<v> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27899d;

    public v(boolean z6, String str, int i7, int i8) {
        this.f27896a = z6;
        this.f27897b = str;
        this.f27898c = ab.a(i7) - 1;
        this.f27899d = f.a(i8) - 1;
    }

    public final int a() {
        return f.a(this.f27899d);
    }

    public final int b() {
        return ab.a(this.f27898c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        boolean z6 = this.f27896a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 1, z6);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f27897b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f27898c);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, this.f27899d);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
