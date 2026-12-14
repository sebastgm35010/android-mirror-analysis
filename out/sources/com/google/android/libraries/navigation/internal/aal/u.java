package com.google.android.libraries.navigation.internal.aal;

import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.bt;
import com.google.android.libraries.navigation.internal.aaf.gd;
import com.google.android.libraries.navigation.internal.aaf.hw;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.aaf.ac {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7874b = "u";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final c f7875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final aa f7876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.g f7878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.u f7879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f7880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final bl f7881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final be f7882j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final View f7883k;

    public u(@NonNull bl blVar, @NonNull View view, @NonNull c cVar) {
        aa aaVar = aa.f7657a;
        this.f7881i = blVar;
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7882j = null;
        } else {
            be beVarC = blVar.c();
            com.google.android.libraries.navigation.internal.aad.s.k(beVarC, "WorldModelState must not be null.");
            this.f7882j = beVarC;
        }
        this.f7883k = view;
        this.f7875c = cVar;
        com.google.android.libraries.navigation.internal.aad.s.k(aaVar, "CameraUtils must not be null");
        this.f7876d = aaVar;
        this.f7877e = false;
        this.f7878f = null;
        this.f7879g = null;
        this.f7880h = new CopyOnWriteArrayList();
    }

    public static void A(com.google.android.libraries.navigation.internal.lq.u uVar, CameraPosition cameraPosition) {
        if (uVar == null) {
            return;
        }
        try {
            uVar.a(cameraPosition);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    private final void F(CameraPosition cameraPosition, int i7, int i8) {
        com.google.android.libraries.navigation.internal.aad.s.k(cameraPosition, "CameraPosition must not be null.");
        com.google.android.libraries.navigation.internal.aad.t.a(i7 == -1 || i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid duration: "));
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new j(this, cameraPosition, i7, i8));
        } else {
            com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
            B("CAMERA_UPDATE_NEW_CAMERA_POSITION", cameraPosition, i7, i8);
        }
    }

    @VisibleForTesting
    static int y(int i7) {
        if (i7 == -1) {
            return 330;
        }
        return i7;
    }

    @VisibleForTesting
    final void B(String str, CameraPosition cameraPosition, int i7, int i8) {
        E(cameraPosition, i7, false, i8);
    }

    @VisibleForTesting
    final void C(aw awVar, String str, CameraPosition cameraPosition, int i7, int i8) {
        D(awVar, cameraPosition, i7, false, i8);
    }

    @VisibleForTesting
    final void D(aw awVar, CameraPosition cameraPosition, int i7, boolean z6, int i8) {
        String str = f7874b;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(cameraPosition.zoom));
        com.google.android.libraries.navigation.internal.lq.g gVar = this.f7878f;
        t tVar = gVar != null ? new t(this, gVar) : null;
        this.f7878f = null;
        awVar.j();
        CameraPosition cameraPositionG = awVar.f7766a.g(cameraPosition);
        com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(cameraPositionG.zoom));
        CameraPosition cameraPositionB = this.f7875c.b(cameraPositionG, awVar);
        if (!cameraPositionB.equals(cameraPositionG)) {
            com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        }
        int i9 = i7 == -1 ? 330 : i7;
        awVar.k(z6 ? Float.valueOf(cameraPositionB.zoom) : null);
        v axVar = i9 == 0 ? new ax(cameraPositionB, false, i8) : new aj(cameraPositionB, false, false, i9, i8);
        if (tVar != null) {
            axVar = new b(axVar, tVar);
        }
        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        this.f7881i.e(axVar);
    }

    @VisibleForTesting
    final void E(CameraPosition cameraPosition, int i7, boolean z6, int i8) {
        String str = f7874b;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(cameraPosition.zoom));
        com.google.android.libraries.navigation.internal.lq.g gVar = this.f7878f;
        t tVar = gVar != null ? new t(this, gVar) : null;
        this.f7878f = null;
        CameraPosition cameraPositionG = this.f7882j.g(cameraPosition);
        com.google.android.libraries.navigation.internal.aad.s.c(!Float.isNaN(cameraPositionG.zoom));
        CameraPosition cameraPositionC = this.f7875c.c(cameraPositionG, this.f7882j);
        if (!cameraPositionC.equals(cameraPositionG)) {
            com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        }
        int i9 = i7 == -1 ? 330 : i7;
        this.f7882j.v(z6 ? Float.valueOf(cameraPositionC.zoom) : null);
        v axVar = i9 == 0 ? new ax(cameraPositionC, false, i8) : new aj(cameraPositionC, false, false, i9, i8);
        if (tVar != null) {
            axVar = new b(axVar, tVar);
        }
        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        this.f7881i.e(axVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final float a(LatLng latLng) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLng, "LatLng must not be null.");
        this.f7875c.h(latLng);
        return 21.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final float b() {
        return 2.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final CameraPosition c() {
        com.google.android.libraries.navigation.internal.aeo.d.s();
        if (!com.google.android.libraries.navigation.internal.aeo.d.g()) {
            return this.f7882j.c();
        }
        k kVar = new k();
        this.f7881i.d(kVar);
        return kVar.f7849a;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final CameraPosition d(LatLngBounds latLngBounds) {
        com.google.android.libraries.navigation.internal.aad.ak akVarJ;
        com.google.android.libraries.navigation.internal.aad.v vVar = new com.google.android.libraries.navigation.internal.aad.v(this.f7883k.getWidth(), this.f7883k.getHeight());
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            g gVar = new g(vVar);
            this.f7881i.d(gVar);
            akVarJ = gVar.f7833a;
        } else {
            akVarJ = this.f7882j.j(vVar);
        }
        com.google.android.libraries.navigation.internal.aad.v vVar2 = (com.google.android.libraries.navigation.internal.aad.v) akVarJ;
        return z(latLngBounds, vVar2.f6121a, vVar2.f6122b, 0);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final /* bridge */ /* synthetic */ gd e() {
        View view = this.f7883k;
        com.google.android.libraries.navigation.internal.aad.v vVar = new com.google.android.libraries.navigation.internal.aad.v(view.getWidth(), view.getHeight());
        if (!com.google.android.libraries.navigation.internal.aeo.d.g()) {
            return this.f7882j.m(vVar);
        }
        l lVar = new l(vVar);
        this.f7881i.d(lVar);
        return lVar.f7850a;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void f(com.google.android.libraries.navigation.internal.lq.u uVar) {
        if (uVar != null) {
            this.f7880h.add(uVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void g(bt btVar) {
        this.f7881i.e(new al(this, btVar));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void h(CameraPosition cameraPosition, int i7) {
        F(cameraPosition, i7, 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void i(CameraPosition cameraPosition, int i7) {
        F(cameraPosition, i7, 2);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void j(LatLng latLng, int i7) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLng, "LatLng must not be null.");
        com.google.android.libraries.navigation.internal.aad.t.a(i7 == -1 || i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid duration: "));
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new d(this, latLng, i7));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        CameraPosition.Builder builder = CameraPosition.builder(c());
        builder.target(latLng);
        B("CAMERA_UPDATE_NEW_LATLNG", builder.build(), i7, 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void k(LatLngBounds latLngBounds, int i7, int i8) {
        com.google.android.libraries.navigation.internal.aad.t.c(latLngBounds, "LatLngBounds must not be null.");
        com.google.android.libraries.navigation.internal.aad.t.a(i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Padding must be non-negative: "));
        com.google.android.libraries.navigation.internal.aad.t.a(i8 == -1 || i8 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i8, "Invalid duration: "));
        View view = this.f7883k;
        com.google.android.libraries.navigation.internal.aad.v vVar = new com.google.android.libraries.navigation.internal.aad.v(view.getWidth(), view.getHeight());
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new h(this, vVar, i7, latLngBounds, i8));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        com.google.android.libraries.navigation.internal.aad.v vVar2 = (com.google.android.libraries.navigation.internal.aad.v) this.f7882j.j(vVar);
        int i9 = vVar2.f6122b;
        boolean z6 = i7 < i9 / 2 || i7 < vVar2.f6121a / 2;
        com.google.android.libraries.navigation.internal.aad.t.a(z6, "Additional padding must be less than half the existing padded map view width or height: " + i7 + " vs " + vVar2.f6121a + "x" + i9);
        B("CAMERA_UPDATE_NEW_LATLNG_BOUNDS", z(latLngBounds, vVar2.f6121a, vVar2.f6122b, i7), i8, 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void l(LatLngBounds latLngBounds, int i7, int i8, int i9, int i10) {
        com.google.android.libraries.navigation.internal.aad.t.c(latLngBounds, "LatLngBounds must not be null.");
        com.google.android.libraries.navigation.internal.aad.t.a(i7 > 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Width must be non-negative: "));
        com.google.android.libraries.navigation.internal.aad.t.a(i8 > 0, com.google.android.libraries.navigation.internal.b.b.b(i8, "Height must be non-negative: "));
        com.google.android.libraries.navigation.internal.aad.t.a(i9 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i9, "Padding must be non-negative: "));
        com.google.android.libraries.navigation.internal.aad.t.a(i10 == -1 || i10 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i10, "Invalid duration: "));
        com.google.android.libraries.navigation.internal.aad.v vVar = new com.google.android.libraries.navigation.internal.aad.v(i7, i8);
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new i(this, vVar, i9, latLngBounds, i10));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        com.google.android.libraries.navigation.internal.aad.v vVar2 = (com.google.android.libraries.navigation.internal.aad.v) this.f7882j.j(vVar);
        int i11 = vVar2.f6122b;
        boolean z6 = i9 < i11 / 2 || i9 < vVar2.f6121a / 2;
        com.google.android.libraries.navigation.internal.aad.t.a(z6, "Additional camera padding must be less than half of the existing padded map view width or height: " + i9 + " vs " + vVar2.f6121a + "x" + i11);
        B("CAMERA_UPDATE_NEW_LATLNG_BOUNDS_WITH_DIMENSIONS", z(latLngBounds, vVar2.f6121a, vVar2.f6122b, i9), i10, 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void m(LatLng latLng, float f7, int i7) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLng, "LatLng must not be null.");
        com.google.android.libraries.navigation.internal.aad.t.a(i7 == -1 || i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid duration: "));
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new e(this, latLng, f7, i7));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        CameraPosition.Builder builder = CameraPosition.builder(c());
        builder.target(latLng);
        builder.zoom(f7);
        B("CAMERA_UPDATE_NEW_LATLNG_ZOOM", builder.build(), i7, 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void n() {
        this.f7880h.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void o(com.google.android.libraries.navigation.internal.lq.u uVar) {
        if (uVar != null) {
            this.f7880h.remove(uVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void p(float f7, float f8, int i7) {
        com.google.android.libraries.navigation.internal.aad.t.a(i7 == -1 || i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid duration: "));
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new s(this, f7, f8, i7));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        CameraPosition cameraPositionC = c();
        LatLng latLngH = this.f7882j.h(f7, f8, true);
        com.google.android.libraries.navigation.internal.aad.s.a(latLngH != null, "Unable to scroll to an invalid location.");
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionC);
        builder.target(latLngH);
        B("CAMERA_UPDATE_SCROLL_BY", builder.build(), y(i7), 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void q(com.google.android.libraries.navigation.internal.lq.u uVar) {
        this.f7879g = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void r(int i7, int i8, int i9, int i10) {
        az azVar = new az(i7, i8, i9, i10);
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new m(azVar));
        } else {
            this.f7882j.r(azVar);
            String str = f7874b;
            com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
            if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                this.f7882j.o();
                this.f7882j.k();
            }
        }
        this.f7881i.f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aal.bj
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void s() {
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new n(this));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera stopped during a cancellation");
        com.google.android.libraries.navigation.internal.aad.s.d(this.f7878f == null, "stopAnimation() is not a CameraUpdate.");
        B("MAP_STOP_ANIMATION", c(), 0, -4);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void t(com.google.android.libraries.navigation.internal.aaf.ab abVar, int i7, com.google.android.libraries.navigation.internal.lq.g gVar, hw hwVar) {
        boolean z6 = true;
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        com.google.android.libraries.navigation.internal.aad.s.d(this.f7878f == null, "Another CameraUpdate is already in progress.");
        com.google.android.libraries.navigation.internal.aad.t.c(abVar, "CameraUpdate must not be null.");
        com.google.android.libraries.navigation.internal.aad.t.a(i7 == -1 || i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid duration: "));
        if (i7 == 0 && gVar != null) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.aad.t.a(z6, "Callback supplied with instantaneous camera movement");
        com.google.android.libraries.navigation.internal.aad.s.k(hwVar, "UsageLog must not be null.");
        this.f7878f = gVar;
        try {
            abVar.a(this, i7, hwVar);
        } finally {
            this.f7878f = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void u(float f7, int i7) {
        com.google.android.libraries.navigation.internal.aad.t.a(i7 == -1 || i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid duration: "));
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new p(this, f7, i7));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        CameraPosition cameraPositionC = c();
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionC);
        builder.zoom(cameraPositionC.zoom + f7);
        B("CAMERA_UPDATE_ZOOM_BY", builder.build(), y(i7), 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void v(float f7, int i7, int i8, int i9) {
        com.google.android.libraries.navigation.internal.aad.t.a(i9 == -1 || i9 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i9, "Invalid duration: "));
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new r(this, f7, i7, i8, i9));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        be beVar = this.f7882j;
        ac acVarN = beVar.n();
        CameraPosition cameraPositionE = beVar.e(c(), f7, new ac(((double) i7) - acVarN.f7661a, ((double) i8) - acVarN.f7662b), this.f7875c);
        com.google.android.libraries.navigation.internal.aad.s.a(true, "Unable to zoom around an invalid location on the screen.");
        B("CAMERA_UPDATE_ZOOM_BY_FIXING", cameraPositionE, y(i9), 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void w(float f7, int i7) {
        com.google.android.libraries.navigation.internal.aad.t.a(i7 == -1 || i7 >= 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid duration: "));
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new q(this, f7, i7));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        CameraPosition.Builder builder = CameraPosition.builder(c());
        builder.zoom(f7);
        B("CAMERA_UPDATE_ZOOM_TO", builder.build(), y(i7), 3);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void x(float f7) {
        if (f7 == 0.0f) {
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.a(true, com.google.android.libraries.navigation.internal.b.b.b(-1, "Invalid duration: "));
        int i7 = true != com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().z() ? 3 : 2;
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7881i.d(new o(this, f7, i7));
            return;
        }
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7877e, "Camera moved during a cancellation");
        com.google.android.libraries.navigation.internal.aad.s.d(this.f7878f == null, "zoomByCumulative() is not a CameraUpdate.");
        CameraPosition cameraPositionC = c();
        float fB = this.f7882j.b();
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionC);
        builder.zoom(fB + f7);
        E(builder.build(), y(-1), true, i7);
    }

    public final CameraPosition z(LatLngBounds latLngBounds, int i7, int i8, int i9) {
        int i10 = i9 + i9;
        int i11 = i7 - i10;
        int i12 = i8 - i10;
        boolean z6 = true;
        if (i11 <= 0 && i12 <= 0) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.aad.s.d(z6, "View size is too small after padding is applied.");
        if (!com.google.android.libraries.navigation.internal.aeo.d.g()) {
            return new CameraPosition(this.f7876d.c(latLngBounds).a(), (float) this.f7876d.b(latLngBounds, i11, i12, this.f7882j.f7787a), 0.0f, 0.0f);
        }
        f fVar = new f(this, latLngBounds, i11, i12);
        this.f7881i.d(fVar);
        return fVar.f7828a;
    }
}
