package com.google.android.libraries.navigation.internal.lq;

import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
public interface e {
    com.google.android.libraries.navigation.internal.lg.l a(CameraPosition cameraPosition) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l b(LatLng latLng) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l c(LatLngBounds latLngBounds, int i7) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l d(LatLngBounds latLngBounds, int i7, int i8, int i9) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l e(LatLng latLng, float f7) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l f(float f7, float f8) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l g(float f7) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l h(float f7, int i7, int i8) throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l i() throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l j() throws RemoteException;

    com.google.android.libraries.navigation.internal.lg.l k(float f7) throws RemoteException;
}
