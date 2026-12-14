package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<e> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28498a;

    public e(byte[] bArr) {
        this.f28498a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.k(parcel, 2, this.f28498a);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
