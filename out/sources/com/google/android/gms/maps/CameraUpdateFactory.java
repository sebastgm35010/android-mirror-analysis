package com.google.android.gms.maps;

import android.graphics.Point;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class CameraUpdateFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static com.google.android.libraries.navigation.internal.lq.e f3257a;

    private CameraUpdateFactory() {
    }

    private static com.google.android.libraries.navigation.internal.lq.e a() {
        com.google.android.libraries.navigation.internal.lq.e eVar = f3257a;
        com.google.android.libraries.navigation.internal.kz.ba.k(eVar, "CameraUpdateFactory is not initialized");
        return eVar;
    }

    public static CameraUpdate newCameraPosition(CameraPosition cameraPosition) {
        try {
            return new CameraUpdate(a().a(cameraPosition));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate newLatLng(LatLng latLng) {
        try {
            return new CameraUpdate(a().b(latLng));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i7) {
        try {
            return new CameraUpdate(a().c(latLngBounds, i7));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate newLatLngZoom(LatLng latLng, float f7) {
        try {
            return new CameraUpdate(a().e(latLng, f7));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate scrollBy(float f7, float f8) {
        try {
            return new CameraUpdate(a().f(f7, f8));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate zoomBy(float f7) {
        try {
            return new CameraUpdate(a().g(f7));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate zoomIn() {
        try {
            return new CameraUpdate(a().i());
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate zoomOut() {
        try {
            return new CameraUpdate(a().j());
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate zoomTo(float f7) {
        try {
            return new CameraUpdate(a().k(f7));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i7, int i8, int i9) {
        try {
            return new CameraUpdate(a().d(latLngBounds, i7, i8, i9));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public static CameraUpdate zoomBy(float f7, Point point) {
        try {
            return new CameraUpdate(a().h(f7, point.x, point.y));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
