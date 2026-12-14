package com.google.android.libraries.navigation.internal.aak;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.IndoorBuilding;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class dc implements com.google.android.libraries.navigation.internal.oy.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aaf.cx f7456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final db f7457b;

    public dc(@NonNull com.google.android.libraries.navigation.internal.aaf.cx cxVar) {
        db dbVar = db.f7455a;
        this.f7456a = cxVar;
        this.f7457b = dbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void f() {
        final com.google.android.libraries.navigation.internal.aaf.cx cxVar = this.f7456a;
        synchronized (cxVar) {
            if (cxVar.f6482e != null) {
                cxVar.f6478a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.cv
                    @Override // java.lang.Runnable
                    public final void run() {
                        cx cxVar2 = cxVar;
                        com.google.android.libraries.navigation.internal.lq.aj ajVar = cxVar2.f6481d;
                        if (ajVar != null) {
                            try {
                                ((com.google.android.gms.maps.k) ajVar).f3451a.onIndoorBuildingFocused();
                            } catch (RemoteException e7) {
                                throw new RuntimeRemoteException(e7);
                            }
                        }
                        dm dmVar = cxVar2.f6480c;
                        if (dmVar != null) {
                            dmVar.a();
                        }
                    }
                });
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void g(com.google.android.libraries.navigation.internal.pb.a aVar) {
        final ac acVar = new ac(aVar);
        final com.google.android.libraries.navigation.internal.aaf.cx cxVar = this.f7456a;
        synchronized (cxVar) {
            if (cxVar.f6482e != null) {
                cxVar.f6478a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.cu
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.libraries.navigation.internal.aak.af afVar;
                        final com.google.android.libraries.navigation.internal.aak.ac acVar2 = acVar;
                        cx cxVar2 = cxVar;
                        if (cxVar2.f6481d != null) {
                            synchronized (cxVar2) {
                                afVar = cxVar2.f6482e;
                            }
                            try {
                                ((com.google.android.gms.maps.k) cxVar2.f6481d).f3451a.onIndoorLevelActivated(new IndoorBuilding(new cs(afVar, acVar2, cxVar2.f6479b)));
                            } catch (RemoteException e7) {
                                throw new RuntimeRemoteException(e7);
                            }
                        }
                        final dm dmVar = cxVar2.f6480c;
                        if (dmVar != null) {
                            dmVar.post(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.df
                                @Override // java.lang.Runnable
                                public final void run() {
                                    dm dmVar2 = dmVar;
                                    com.google.android.libraries.navigation.internal.aak.af afVar2 = dmVar2.f6512c;
                                    if (afVar2 != null) {
                                        com.google.android.libraries.navigation.internal.aak.ac acVar3 = acVar2;
                                        int iB = afVar2.b(acVar3);
                                        com.google.android.libraries.navigation.internal.aad.p.f("INDOOR", 3);
                                        if (dm.f(dmVar2.f6511b, acVar3)) {
                                            dmVar2.e(dmVar2.f6511b, iB);
                                        }
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void h() {
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void i() {
    }
}
