package com.google.android.libraries.navigation.internal.lq;

import android.os.RemoteException;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.StreetViewPanoramaOptions;

/* JADX INFO: loaded from: classes4.dex */
public interface i {
    e a() throws RemoteException;

    q b(com.google.android.libraries.navigation.internal.lg.l lVar) throws RemoteException;

    s c(com.google.android.libraries.navigation.internal.lg.l lVar, GoogleMapOptions googleMapOptions) throws RemoteException;

    cl d(com.google.android.libraries.navigation.internal.lg.l lVar) throws RemoteException;

    cn e(com.google.android.libraries.navigation.internal.lg.l lVar, StreetViewPanoramaOptions streetViewPanoramaOptions) throws RemoteException;

    com.google.android.libraries.navigation.internal.lr.b f() throws RemoteException;

    void g(com.google.android.libraries.navigation.internal.lg.l lVar, int i7) throws RemoteException;
}
