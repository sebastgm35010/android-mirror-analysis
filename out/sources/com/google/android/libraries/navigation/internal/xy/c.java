package com.google.android.libraries.navigation.internal.xy;

import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface c extends IInterface {
    void close() throws RemoteException;

    void create(ParcelFileDescriptor parcelFileDescriptor, String str) throws RemoteException;
}
