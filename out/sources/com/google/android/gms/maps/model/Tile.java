package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class Tile extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<Tile> CREATOR = new ac();
    public final byte[] data;
    public final int height;
    public final int width;

    public Tile(int i7, int i8, byte[] bArr) {
        this.width = i7;
        this.height = i8;
        this.data = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.width);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.height);
        com.google.android.libraries.navigation.internal.la.d.k(parcel, 4, this.data);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
