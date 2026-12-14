package com.google.android.libraries.navigation.internal.lm;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        List listP = ab.f28335a;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            if (com.google.android.libraries.navigation.internal.la.c.d(i7) != 1) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                listP = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, Location.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new ab(listP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ab[i7];
    }
}
