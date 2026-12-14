package com.google.android.libraries.navigation.internal.kz;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<bg> CREATOR = new bh();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28163e;

    public bg(int i7, boolean z6, boolean z7, int i8, int i9) {
        this.f28159a = i7;
        this.f28160b = z6;
        this.f28161c = z7;
        this.f28162d = i8;
        this.f28163e = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f28159a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 2, this.f28160b);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, this.f28161c);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, this.f28162d);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 5, this.f28163e);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
