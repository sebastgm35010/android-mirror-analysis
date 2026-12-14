package com.google.android.libraries.navigation.internal.lp;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.d.c;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.d.a implements b {
    public a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.auth.IApiTokenService");
    }

    @Override // com.google.android.libraries.navigation.internal.lp.b
    public final Bundle e(Bundle bundle) throws RemoteException {
        Parcel parcelA = a();
        c.b(parcelA, bundle);
        Parcel parcelY = y(1, parcelA);
        Bundle bundle2 = (Bundle) c.a(parcelY, Bundle.CREATOR);
        parcelY.recycle();
        return bundle2;
    }
}
