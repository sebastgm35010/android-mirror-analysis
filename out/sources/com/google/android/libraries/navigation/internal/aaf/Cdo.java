package com.google.android.libraries.navigation.internal.aaf;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.aaf.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
final class Cdo extends com.google.android.libraries.navigation.internal.lm.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dp f6516a;

    public Cdo(dp dpVar) {
        this.f6516a = dpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lm.x
    public final void a(com.google.android.libraries.navigation.internal.lm.ab abVar) {
        int size = abVar.f28336b.size();
        Location location = size == 0 ? null : (Location) abVar.f28336b.get(size - 1);
        com.google.android.libraries.navigation.internal.lq.ar arVar = this.f6516a.f6519b;
        if (arVar != null) {
            try {
                arVar.a(new com.google.android.libraries.navigation.internal.lg.n(location));
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
    }
}
