package com.google.android.libraries.navigation.internal.aak;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.GroundOverlay;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.fp;
import com.google.android.libraries.navigation.internal.ace.gh;
import com.google.android.libraries.navigation.internal.ace.gi;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends com.google.android.libraries.navigation.internal.nu.ao implements com.google.android.libraries.navigation.internal.aaf.cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    public static final jn f7238a = jn.WORLD_ENCODING_LAT_LNG_DOUBLE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static final List f7239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.nu.y f7240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aaf.cq f7241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final cu f7242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.ace.an f7245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final v f7246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @VisibleForTesting
    public boolean f7247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    public boolean f7248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private final Executor f7249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    private final gh f7250m;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        f7239b = Arrays.asList(fValueOf, fValueOf, fValueOf2, fValueOf, fValueOf2, fValueOf2, fValueOf, fValueOf2);
    }

    public aa(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull com.google.android.libraries.navigation.internal.aaf.cq cqVar, int i7) {
        v vVar = new v(yVar);
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        cu cuVar = cu.f7421b;
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7240c = yVar;
        this.f7241d = cqVar;
        this.f7244g = i7;
        this.f7246i = vVar;
        this.f7249l = executorA;
        com.google.android.libraries.navigation.internal.aad.s.k(cuVar, "multiZoomStyleFactoryPhoenix");
        this.f7242e = cuVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f7243f = zVar;
        this.f7247j = false;
        this.f7248k = false;
        this.f7245h = (com.google.android.libraries.navigation.internal.ace.an) com.google.android.libraries.navigation.internal.ace.ao.f11484a.q();
        this.f7250m = (gh) gi.f12135a.q();
    }

    private static LatLng f(@NonNull com.google.android.libraries.geo.mapcore.api.model.z zVar, @NonNull com.google.android.libraries.geo.mapcore.api.model.z zVar2, double d7) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarC = zVar.C(zVar2);
        zVarC.S(-d7);
        zVarC.Q(zVar2);
        return new LatLng(zVarC.b(), zVarC.d());
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        this.f7249l.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.z
            @Override // java.lang.Runnable
            public final void run() {
                aa aaVar = this.f7655a;
                aaVar.f7243f.a();
                if (aaVar.f7247j && !aaVar.f7248k && aaVar.f7241d.E()) {
                    com.google.android.libraries.navigation.internal.aaf.cq cqVar = aaVar.f7241d;
                    cqVar.f6448c.a();
                    fp fpVar = cqVar.f6446a;
                    com.google.android.libraries.navigation.internal.lq.ah ahVar = fpVar.f6706b;
                    if (ahVar == null) {
                        fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_CLICK_WITHOUT_LISTENER);
                        return;
                    }
                    try {
                        ((com.google.android.gms.maps.j) ahVar).f3450a.onGroundOverlayClick(new GroundOverlay(cqVar));
                        fpVar.f6710f.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_CLICK_WITH_LISTENER);
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
            }
        });
    }

    public final float c() {
        if (this.f7241d.F()) {
            return this.f7241d.A();
        }
        return 0.0f;
    }

    @Nullable
    public final com.google.android.libraries.navigation.internal.nu.ap d() {
        if (this.f7241d.E()) {
            return this;
        }
        return null;
    }

    public final void e() {
        double[] dArr;
        aa aaVar = this;
        LatLngBounds latLngBoundsD = aaVar.f7241d.D();
        LatLng latLngH = aaVar.f7241d.h();
        double dA = aaVar.f7241d.a();
        com.google.android.libraries.navigation.internal.aad.s.k(latLngBoundsD, "bounds");
        com.google.android.libraries.navigation.internal.aad.s.k(latLngH, "anchor");
        if (dA == 0.0d) {
            LatLng latLng = latLngBoundsD.northeast;
            double d7 = latLng.latitude;
            LatLng latLng2 = latLngBoundsD.southwest;
            double d8 = latLng2.latitude;
            double d9 = latLng2.longitude;
            double d10 = latLng.longitude;
            if (d9 > d10 && d10 == -180.0d) {
                d10 = 180.0d;
            }
            dArr = new double[]{d7, d9, d7, d10, d8, d10, d8, d9};
        } else {
            LatLng latLng3 = latLngBoundsD.northeast;
            com.google.android.libraries.geo.mapcore.api.model.z zVarA = com.google.android.libraries.geo.mapcore.api.model.z.A(latLng3.latitude, latLng3.longitude);
            LatLng latLng4 = latLngBoundsD.southwest;
            com.google.android.libraries.geo.mapcore.api.model.z zVarA2 = com.google.android.libraries.geo.mapcore.api.model.z.A(latLng4.latitude, latLng4.longitude);
            com.google.android.libraries.geo.mapcore.api.model.z zVarA3 = com.google.android.libraries.geo.mapcore.api.model.z.A(latLngBoundsD.northeast.latitude, latLngBoundsD.southwest.longitude);
            com.google.android.libraries.geo.mapcore.api.model.z zVarA4 = com.google.android.libraries.geo.mapcore.api.model.z.A(latLngBoundsD.southwest.latitude, latLngBoundsD.northeast.longitude);
            com.google.android.libraries.geo.mapcore.api.model.z zVarA5 = com.google.android.libraries.geo.mapcore.api.model.z.A(latLngH.latitude, latLngH.longitude);
            double radians = Math.toRadians(dA);
            LatLng latLngF = f(zVarA, zVarA5, radians);
            LatLng latLngF2 = f(zVarA2, zVarA5, radians);
            LatLng latLngF3 = f(zVarA3, zVarA5, radians);
            LatLng latLngF4 = f(zVarA4, zVarA5, radians);
            aaVar = this;
            dArr = new double[]{latLngF3.latitude, latLngF3.longitude, latLngF.latitude, latLngF.longitude, latLngF4.latitude, latLngF4.longitude, latLngF2.latitude, latLngF2.longitude};
        }
        gh ghVar = aaVar.f7250m;
        com.google.android.libraries.navigation.internal.adh.x xVarB = com.google.android.libraries.navigation.internal.nw.k.b(dArr);
        if (!ghVar.f15117b.G()) {
            ghVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = ghVar.f15117b;
        gi giVar = (gi) biVar;
        gi giVar2 = gi.f12135a;
        giVar.f12137b |= 1;
        giVar.f12138c = xVarB;
        if (!biVar.G()) {
            ghVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = ghVar.f15117b;
        gi giVar3 = (gi) biVar2;
        giVar3.f12137b |= 2;
        giVar3.f12141f = 4;
        if (!biVar2.G()) {
            ghVar.x();
        }
        gi.e((gi) ghVar.f15117b);
        if (!ghVar.f15117b.G()) {
            ghVar.x();
        }
        ((gi) ghVar.f15117b).f12140e = com.google.android.libraries.navigation.internal.adh.ay.f15111a;
        ghVar.c(f7239b);
        com.google.android.libraries.navigation.internal.ace.an anVar = aaVar.f7245h;
        gh ghVar2 = aaVar.f7250m;
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b;
        gi giVar4 = (gi) ghVar2.v();
        com.google.android.libraries.navigation.internal.ace.ao aoVar2 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
        giVar4.getClass();
        aoVar.f11487c = giVar4;
        aoVar.f11486b |= 1;
    }
}
