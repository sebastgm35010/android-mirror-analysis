package com.google.android.libraries.navigation.internal.aak;

import android.os.RemoteException;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.mapbox.api.tilequery.TilequeryCriteria;
import java.util.Arrays;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class ak implements com.google.android.libraries.navigation.internal.nu.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final al f7266a;

    public ak(@NonNull al alVar) {
        this.f7266a = alVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.x
    public final void a(@NonNull com.google.android.libraries.navigation.internal.nu.aq aqVar, @NonNull com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(aqVar, "pickObject");
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "pickLocation");
        com.google.android.libraries.navigation.internal.adh.cy cyVarR = aqVar.b().r();
        if (cyVarR instanceof ed) {
            ed edVar = (ed) cyVarR;
            com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().L();
            al alVar = this.f7266a;
            alVar.f7267a.a();
            try {
                if (alVar.f7274h != null) {
                    com.google.android.libraries.navigation.internal.aad.s.k(edVar, "labelRenderOp");
                    com.google.android.libraries.navigation.internal.aad.s.k(zVar, EasyDriveProp.LOC);
                    com.google.android.libraries.navigation.internal.ace.cx cxVarA = com.google.android.libraries.navigation.internal.qv.c.a(edVar);
                    PointOfInterest pointOfInterest = null;
                    if (!cxVarA.equals(com.google.android.libraries.navigation.internal.ace.bh.V.f15124b)) {
                        int i7 = cxVarA.f11735b;
                        if ((i7 & 16) != 0 && (i7 & 32) != 0) {
                            com.google.android.libraries.navigation.internal.ads.f fVar = com.google.android.libraries.navigation.internal.ads.f.f15551a;
                            com.google.android.libraries.navigation.internal.ads.e eVar = (com.google.android.libraries.navigation.internal.ads.e) fVar.q();
                            com.google.android.libraries.navigation.internal.zw.b bVar = com.google.android.libraries.navigation.internal.zw.b.f42720a;
                            com.google.android.libraries.navigation.internal.zw.a aVar = (com.google.android.libraries.navigation.internal.zw.a) bVar.q();
                            long j7 = cxVarA.f11739f;
                            if (!aVar.f15117b.G()) {
                                aVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adh.bi biVar = aVar.f15117b;
                            com.google.android.libraries.navigation.internal.zw.b bVar2 = (com.google.android.libraries.navigation.internal.zw.b) biVar;
                            bVar2.f42722b |= 1;
                            bVar2.f42723c = j7;
                            long j8 = cxVarA.f11740g;
                            if (!biVar.G()) {
                                aVar.x();
                            }
                            com.google.android.libraries.navigation.internal.zw.b bVar3 = (com.google.android.libraries.navigation.internal.zw.b) aVar.f15117b;
                            bVar3.f42722b |= 2;
                            bVar3.f42724d = j8;
                            com.google.android.libraries.navigation.internal.zw.b bVar4 = (com.google.android.libraries.navigation.internal.zw.b) aVar.v();
                            if (!eVar.f15117b.G()) {
                                eVar.x();
                            }
                            com.google.android.libraries.navigation.internal.ads.f fVar2 = (com.google.android.libraries.navigation.internal.ads.f) eVar.f15117b;
                            bVar4.getClass();
                            fVar2.f15554c = bVar4;
                            fVar2.f15553b |= 1;
                            com.google.android.libraries.navigation.internal.ads.f fVar3 = (com.google.android.libraries.navigation.internal.ads.f) eVar.v();
                            byte[] bArrM = fVar3.m();
                            com.google.android.libraries.navigation.internal.ads.e eVar2 = (com.google.android.libraries.navigation.internal.ads.e) fVar.q();
                            if ((fVar3.f15553b & 1) != 0) {
                                com.google.android.libraries.navigation.internal.zw.b bVar5 = fVar3.f15554c;
                                if (bVar5 != null) {
                                    bVar = bVar5;
                                }
                                if (!eVar2.f15117b.G()) {
                                    eVar2.x();
                                }
                                com.google.android.libraries.navigation.internal.ads.f fVar4 = (com.google.android.libraries.navigation.internal.ads.f) eVar2.f15117b;
                                bVar.getClass();
                                fVar4.f15554c = bVar;
                                fVar4.f15553b |= 1;
                            }
                            String str = fVar3.f15555d;
                            if (!str.isEmpty()) {
                                if (!eVar2.f15117b.G()) {
                                    eVar2.x();
                                }
                                com.google.android.libraries.navigation.internal.ads.f fVar5 = (com.google.android.libraries.navigation.internal.ads.f) eVar2.f15117b;
                                fVar5.f15553b |= 2;
                                fVar5.f15555d = str;
                            }
                            if (!Arrays.equals(((com.google.android.libraries.navigation.internal.ads.f) eVar2.v()).m(), bArrM)) {
                                throw new IllegalArgumentException("The place id is not normalized");
                            }
                            pointOfInterest = new PointOfInterest(f.d(zVar.t()), Base64.encodeToString(bArrM, 11), com.google.android.libraries.navigation.internal.qv.c.c(edVar));
                        }
                    }
                    if (pointOfInterest != null) {
                        try {
                            ((com.google.android.gms.maps.p) alVar.f7274h).f3600a.onPoiClick(pointOfInterest);
                        } catch (RemoteException e7) {
                            throw new RuntimeRemoteException(e7);
                        }
                    }
                }
                alVar.f7269c.c();
            } catch (Throwable th) {
                alVar.f7269c.c();
                throw th;
            }
        }
        this.f7266a.b();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.x
    public final void b(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f7266a.a(zVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.x
    public final void c(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        al alVar = this.f7266a;
        alVar.f7267a.a();
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, TilequeryCriteria.TILEQUERY_GEOMETRY_POINT);
        LatLng latLngD = f.d(zVar.t());
        alVar.f7268b.k();
        try {
            com.google.android.libraries.navigation.internal.lq.av avVar = alVar.f7272f;
            if (avVar != null) {
                try {
                    avVar.a(latLngD);
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                }
            }
            alVar.f7269c.c();
            this.f7266a.b();
        } catch (Throwable th) {
            alVar.f7269c.c();
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.x
    public final void d(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f7266a.a(zVar);
    }
}
