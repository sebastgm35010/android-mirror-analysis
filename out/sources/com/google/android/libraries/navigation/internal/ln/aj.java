package com.google.android.libraries.navigation.internal.ln;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        IBinder iBinderJ = null;
        IBinder iBinderJ2 = null;
        PendingIntent pendingIntent = null;
        String strN = null;
        int iE = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 2) {
                iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
            } else if (iD == 3) {
                iBinderJ2 = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
            } else if (iD == 4) {
                pendingIntent = (PendingIntent) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, PendingIntent.CREATOR);
            } else if (iD != 6) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new ai(iE, iBinderJ, iBinderJ2, pendingIntent, strN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ai[i7];
    }
}
