package com.google.android.gms.maps;

import android.graphics.Point;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.libraries.navigation.internal.aaf.bi;
import com.google.android.libraries.navigation.internal.aaf.ge;
import com.google.android.libraries.navigation.internal.lq.cf;

/* JADX INFO: loaded from: classes3.dex */
public final class Projection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cf f3290a;

    public Projection(cf cfVar) {
        this.f3290a = cfVar;
    }

    public LatLng fromScreenLocation(Point point) {
        try {
            cf cfVar = this.f3290a;
            com.google.android.libraries.navigation.internal.lg.n nVar = new com.google.android.libraries.navigation.internal.lg.n(point);
            try {
                ((ge) cfVar).f6792a.c(com.google.android.libraries.navigation.internal.aav.b.PROJECTION_FROM_SCREEN_LOCATION);
                return ((ge) cfVar).f6793b.b((Point) com.google.android.libraries.navigation.internal.lg.n.a(nVar));
            } catch (Throwable th) {
                bi.a(th);
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (th instanceof Error) {
                    throw ((Error) th);
                }
                throw new RuntimeException(th);
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public VisibleRegion getVisibleRegion() {
        try {
            cf cfVar = this.f3290a;
            try {
                ((ge) cfVar).f6792a.c(com.google.android.libraries.navigation.internal.aav.b.PROJECTION_GET_FRUSTUM);
                return ((ge) cfVar).f6793b.c();
            } catch (Throwable th) {
                bi.a(th);
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (th instanceof Error) {
                    throw ((Error) th);
                }
                throw new RuntimeException(th);
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public Point toScreenLocation(LatLng latLng) {
        try {
            cf cfVar = this.f3290a;
            try {
                ((ge) cfVar).f6792a.c(com.google.android.libraries.navigation.internal.aav.b.PROJECTION_TO_SCREEN_LOCATION);
                return (Point) com.google.android.libraries.navigation.internal.lg.n.a(new com.google.android.libraries.navigation.internal.lg.n(((ge) cfVar).f6793b.a(latLng)));
            } catch (Throwable th) {
                bi.a(th);
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (th instanceof Error) {
                    throw ((Error) th);
                }
                throw new RuntimeException(th);
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
