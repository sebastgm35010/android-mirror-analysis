package com.google.android.libraries.navigation.internal.bc;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
final class c extends a {
    public static final Parcelable.Creator<c> CREATOR = new b();

    public c(com.google.android.libraries.navigation.internal.adi.c cVar) {
        super(cVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f20450a, i7);
    }
}
