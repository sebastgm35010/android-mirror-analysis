package com.google.android.libraries.navigation.internal.aaf;

import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes4.dex */
final class cg implements com.google.android.libraries.navigation.internal.lq.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cl f6397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLngBounds f6398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Float f6399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Float f6400d;

    public cg(cl clVar) {
        this.f6397a = clVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.v
    public final void a() {
        cl clVar = this.f6397a;
        this.f6398b = clVar.f6428r;
        this.f6399c = clVar.f6426p;
        this.f6400d = clVar.f6427q;
        clVar.f6428r = null;
        clVar.f6412b.B(null);
        this.f6397a.A();
        com.google.android.libraries.navigation.internal.lq.v vVar = this.f6397a.f6429s;
        if (vVar != null) {
            try {
                ((com.google.android.gms.maps.q) vVar).f3601a.onCameraStartedFollowingLocation();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.v
    public final void b() {
        LatLngBounds latLngBounds = this.f6398b;
        if (latLngBounds != null) {
            cl clVar = this.f6397a;
            clVar.f6428r = latLngBounds;
            clVar.f6412b.B(latLngBounds);
        }
        Float f7 = this.f6399c;
        if (f7 != null) {
            this.f6397a.aS(f7.floatValue());
        }
        Float f8 = this.f6400d;
        if (f8 != null) {
            this.f6397a.aR(f8.floatValue());
        }
        com.google.android.libraries.navigation.internal.lq.v vVar = this.f6397a.f6429s;
        if (vVar != null) {
            try {
                ((com.google.android.gms.maps.q) vVar).f3601a.onCameraStoppedFollowingLocation();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
    }
}
