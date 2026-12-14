package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        ArrayList arrayListP = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            if (com.google.android.libraries.navigation.internal.la.c.d(i7) != 2) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                arrayListP = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, q.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new s(arrayListP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new s[i7];
    }
}
