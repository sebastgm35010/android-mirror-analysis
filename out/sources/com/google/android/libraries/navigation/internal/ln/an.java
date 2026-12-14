package com.google.android.libraries.navigation.internal.ln;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class an implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        ak akVar = null;
        IBinder iBinderJ = null;
        IBinder iBinderJ2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderJ3 = null;
        String strN = null;
        int iE = 1;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 1:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 2:
                    akVar = (ak) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, ak.CREATOR);
                    break;
                case 3:
                    iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderJ2 = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
                    break;
                case 6:
                    iBinderJ3 = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
                    break;
                case 7:
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
                case 8:
                    strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new am(iE, akVar, iBinderJ, iBinderJ2, pendingIntent, iBinderJ3, strN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new am[i7];
    }
}
