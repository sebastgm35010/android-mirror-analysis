package com.google.android.gms.maps.model;

import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class AdvancedMarker extends Marker {
    public AdvancedMarker(com.google.android.libraries.navigation.internal.lr.p pVar) {
        super(pVar);
    }

    @Nullable
    public View getIconView() {
        try {
            return (View) com.google.android.libraries.navigation.internal.lg.n.a(this.f3513a.e());
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setIconView(@Nullable View view) {
        if (view != null && view.getParent() != null) {
            throw new IllegalArgumentException("View already has a parent, can not be used as Marker");
        }
        try {
            this.f3513a.r(new com.google.android.libraries.navigation.internal.lg.n(view));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
