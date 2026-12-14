package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.location.Location;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.FollowMyLocationOptions;

/* JADX INFO: loaded from: classes4.dex */
public final class br implements bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ol.i f6356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bu f6357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ac f6358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aef.db f6360e = com.google.android.libraries.navigation.internal.aef.db.UNKNOWN_CAMERA_TYPE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FollowMyLocationOptions f6361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ow.gn f6362g;

    public br(Context context, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.ir.e eVar, ac acVar, com.google.android.libraries.navigation.internal.no.i iVar, float f7) {
        this.f6357b = new bu(context, acVar, f7, aVar, iVar.c(), eVar);
        this.f6362g = iVar.B;
        this.f6358c = acVar;
    }

    private final void j() {
        CameraPosition cameraPositionC = this.f6358c.c();
        this.f6358c.i(new CameraPosition(cameraPositionC.target, cameraPositionC.zoom, 0.0f, 0.0f), 400);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void a() {
        this.f6356a = null;
        j();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void b() {
        j();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void c(Location location) {
        if (this.f6356a == null) {
            return;
        }
        bu buVar = this.f6357b;
        buVar.f6367a = location;
        buVar.f6370d.m(com.google.android.libraries.navigation.internal.di.q.c(location));
        buVar.f6370d.b(buVar.f6371e);
        this.f6362g.b();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void d(float f7) {
        this.f6359d = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void e() {
        f(this.f6360e, this.f6361f);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void f(com.google.android.libraries.navigation.internal.aef.db dbVar, FollowMyLocationOptions followMyLocationOptions) {
        this.f6360e = dbVar;
        this.f6361f = followMyLocationOptions;
        com.google.android.libraries.navigation.internal.ol.f fVar = new com.google.android.libraries.navigation.internal.ol.f();
        if (dbVar == com.google.android.libraries.navigation.internal.aef.db.CAMERA_3D) {
            fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_AND_BEARING;
            fVar.f30072b = 18.0f;
            fVar.f30073c = 45.0f;
        } else if (dbVar == com.google.android.libraries.navigation.internal.aef.db.CAMERA_2D_NORTH_UP || dbVar == com.google.android.libraries.navigation.internal.aef.db.CAMERA_2D_HEADING_UP) {
            fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_ONLY;
            fVar.f30072b = 16.0f;
            fVar.f30073c = 0.0f;
            fVar.f30074d = 0.0f;
        }
        FollowMyLocationOptions followMyLocationOptions2 = this.f6361f;
        if (followMyLocationOptions2 == null || followMyLocationOptions2.getZoomLevel() == null) {
            float f7 = this.f6359d;
            if (f7 > 0.0f) {
                fVar.f30072b = f7;
            }
        } else {
            fVar.f30072b = this.f6361f.getZoomLevel().floatValue();
        }
        com.google.android.libraries.navigation.internal.ol.i iVarA = fVar.a();
        this.f6356a = iVarA;
        bu buVar = this.f6357b;
        buVar.f6369c.f(iVarA, false);
        buVar.f6368b.b(buVar.f6369c);
        buVar.f6372f.g(buVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final boolean g() {
        return this.f6356a != null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void i() {
        this.f6356a = null;
    }
}
