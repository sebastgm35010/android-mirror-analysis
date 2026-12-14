package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends com.google.android.libraries.navigation.internal.d.a implements al {
    public ak(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.libraries.navigation.internal.kz.al
    public final Account e() throws RemoteException {
        Parcel parcelY = y(2, a());
        Account account = (Account) com.google.android.libraries.navigation.internal.d.c.a(parcelY, Account.CREATOR);
        parcelY.recycle();
        return account;
    }
}
