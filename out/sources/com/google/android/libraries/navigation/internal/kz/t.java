package com.google.android.libraries.navigation.internal.kz;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<t> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bg f28226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final int[] f28229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final int[] f28231f;

    public t(bg bgVar, boolean z6, boolean z7, @Nullable int[] iArr, int i7, @Nullable int[] iArr2) {
        this.f28226a = bgVar;
        this.f28227b = z6;
        this.f28228c = z7;
        this.f28229d = iArr;
        this.f28230e = i7;
        this.f28231f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        bg bgVar = this.f28226a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 1, bgVar, i7);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 2, this.f28227b);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, this.f28228c);
        com.google.android.libraries.navigation.internal.la.d.o(parcel, 4, this.f28229d);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 5, this.f28230e);
        com.google.android.libraries.navigation.internal.la.d.o(parcel, 6, this.f28231f);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
