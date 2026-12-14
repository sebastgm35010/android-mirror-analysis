package com.google.android.libraries.navigation.internal.kz;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<bi> CREATOR = new bj();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f28165b;

    public bi(int i7, List list) {
        this.f28164a = i7;
        this.f28165b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f28164a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 2, this.f28165b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
