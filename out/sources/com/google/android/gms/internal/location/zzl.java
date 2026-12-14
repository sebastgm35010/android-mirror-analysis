package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 1) {
            int i9 = parcel.readInt();
            String[] strArrCreateStringArray = parcel.createStringArray();
            zzc.zzb(parcel);
            zzb(i9, strArrCreateStringArray);
        } else if (i7 == 2) {
            int i10 = parcel.readInt();
            String[] strArrCreateStringArray2 = parcel.createStringArray();
            zzc.zzb(parcel);
            zzd(i10, strArrCreateStringArray2);
        } else {
            if (i7 != 3) {
                return false;
            }
            int i11 = parcel.readInt();
            PendingIntent pendingIntent = (PendingIntent) zzc.zza(parcel, PendingIntent.CREATOR);
            zzc.zzb(parcel);
            zzc(i11, pendingIntent);
        }
        return true;
    }
}
