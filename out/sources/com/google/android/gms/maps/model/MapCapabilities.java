package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes3.dex */
public final class MapCapabilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lr.n f3511a;

    public MapCapabilities(com.google.android.libraries.navigation.internal.lr.n nVar) {
        ba.j(nVar);
        this.f3511a = nVar;
    }

    public boolean isAdvancedMarkersAvailable() {
        try {
            return this.f3511a.a();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isDataDrivenStylingAvailable() {
        return false;
    }
}
