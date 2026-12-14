package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class bc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        Account account = null;
        int iE = 0;
        int iE2 = 0;
        com.google.android.libraries.navigation.internal.ko.a aVar = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 2) {
                account = (Account) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, Account.CREATOR);
            } else if (iD == 3) {
                iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                aVar = (com.google.android.libraries.navigation.internal.ko.a) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.ko.a.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new bb(iE, account, iE2, aVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new bb[i7];
    }
}
