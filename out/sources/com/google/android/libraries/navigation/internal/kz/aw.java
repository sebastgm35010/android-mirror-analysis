package com.google.android.libraries.navigation.internal.kz;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<aw> CREATOR = new ax();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f28137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f28138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f28139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28141i;

    public aw(int i7, int i8, int i9, long j7, long j8, @Nullable String str, @Nullable String str2, int i10, int i11) {
        this.f28133a = i7;
        this.f28134b = i8;
        this.f28135c = i9;
        this.f28136d = j7;
        this.f28137e = j8;
        this.f28138f = str;
        this.f28139g = str2;
        this.f28140h = i10;
        this.f28141i = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f28133a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28134b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f28135c);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 4, this.f28136d);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 5, this.f28137e);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 6, this.f28138f);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 7, this.f28139g);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 8, this.f28140h);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 9, this.f28141i);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
