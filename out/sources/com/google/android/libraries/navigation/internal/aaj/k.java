package com.google.android.libraries.navigation.internal.aaj;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.bt;
import com.google.android.libraries.navigation.internal.aaf.hw;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.aaf.ac {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f7155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f7156c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7163j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraPosition f7157d = z(new CameraPosition(new LatLng(0.0d, 0.0d), 3.0f, 0.0f, 0.0f));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArrayList f7159f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.u f7158e = null;

    public k(l lVar, float f7) {
        this.f7155b = lVar;
        this.f7156c = Math.max(1.0d, Math.floor(f7));
    }

    private final void A(CameraPosition cameraPosition) {
        this.f7157d = z(cameraPosition);
        this.f7155b.f7166c.b();
        Iterator it = this.f7159f.iterator();
        while (it.hasNext()) {
            try {
                ((com.google.android.libraries.navigation.internal.lq.u) it.next()).a(this.f7157d);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        com.google.android.libraries.navigation.internal.lq.u uVar = this.f7158e;
        if (uVar != null) {
            try {
                uVar.a(this.f7157d);
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    private static CameraPosition z(CameraPosition cameraPosition) {
        if (cameraPosition.tilt != 0.0f || cameraPosition.bearing != 0.0f) {
            com.google.android.libraries.navigation.internal.aad.p.b("Non zero bearing and tilt");
        }
        float f7 = cameraPosition.zoom;
        if (f7 != Math.round(f7)) {
            com.google.android.libraries.navigation.internal.aad.p.b("Non integer zooms");
        }
        return new CameraPosition(cameraPosition.target, Math.round(Math.max(0.0f, Math.min(22.0f, cameraPosition.zoom))), 0.0f, 0.0f);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final float a(LatLng latLng) {
        return 22.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final float b() {
        return 0.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final CameraPosition c() {
        return this.f7157d;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final CameraPosition d(LatLngBounds latLngBounds) {
        l lVar = this.f7155b;
        int width = lVar.getWidth();
        int height = lVar.getHeight();
        latLngBounds.getCenter();
        LatLng latLng = latLngBounds.southwest;
        double d7 = this.f7156c;
        double d8 = 22.0d;
        z zVarF = aa.f(latLng, 22.0d, d7);
        z zVarF2 = aa.f(latLngBounds.northeast, 22.0d, d7);
        if (latLngBounds.southwest.longitude > latLngBounds.northeast.longitude) {
            zVarF2 = new z(zVarF2.f7234a + ((long) ((int) aa.d(22.0d, d7))), zVarF2.f7235b);
        }
        long j7 = zVarF.f7234a;
        long j8 = zVarF.f7235b;
        long j9 = zVarF2.f7234a - j7;
        long j10 = j8 - zVarF2.f7235b;
        while (true) {
            if (j9 <= width && j10 <= height) {
                return new CameraPosition(latLngBounds.getCenter(), (float) d8, 0.0f, 0.0f);
            }
            d8 -= 1.0d;
            j9 >>= 1;
            j10 >>= 1;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void f(com.google.android.libraries.navigation.internal.lq.u uVar) {
        this.f7159f.add(uVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void g(bt btVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void h(CameraPosition cameraPosition, int i7) {
        A(cameraPosition);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void i(CameraPosition cameraPosition, int i7) {
        A(cameraPosition);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void j(LatLng latLng, int i7) {
        CameraPosition cameraPosition = this.f7157d;
        A(new CameraPosition(latLng, cameraPosition.zoom, cameraPosition.tilt, cameraPosition.bearing));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void k(LatLngBounds latLngBounds, int i7, int i8) {
        A(d(latLngBounds));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void l(LatLngBounds latLngBounds, int i7, int i8, int i9, int i10) {
        com.google.android.libraries.navigation.internal.aad.p.e("newLatLngBounds with size");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void m(LatLng latLng, float f7, int i7) {
        CameraPosition cameraPosition = this.f7157d;
        A(new CameraPosition(latLng, f7, cameraPosition.tilt, cameraPosition.bearing));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void n() {
        this.f7159f.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void o(com.google.android.libraries.navigation.internal.lq.u uVar) {
        this.f7159f.remove(uVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void p(float f7, float f8, int i7) {
        com.google.android.libraries.navigation.internal.aad.p.e("scrollBy");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void q(@Nullable com.google.android.libraries.navigation.internal.lq.u uVar) {
        this.f7158e = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void r(int i7, int i8, int i9, int i10) {
        this.f7160g = i7;
        this.f7161h = i8;
        this.f7162i = i9;
        this.f7163j = i10;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void s() {
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0006 A[PHI: r4
  0x0006: PHI (r4v1 int) = (r4v0 int), (r4v5 int) binds: [B:3:0x0001, B:5:0x0004] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void t(com.google.android.libraries.navigation.internal.aaf.ab abVar, int i7, com.google.android.libraries.navigation.internal.lq.g gVar, hw hwVar) {
        int i8;
        boolean z6;
        if (i7 == 0) {
            i7 = 0;
            z6 = false;
            if (gVar == null) {
                i8 = i7;
                z6 = true;
            } else {
                i8 = 0;
            }
        } else {
            i8 = i7;
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.aad.s.a(z6, "Callback supplied with instantaneous camera movement");
        com.google.android.libraries.navigation.internal.aad.s.d(true, "Camera moved during a cancellation");
        abVar.a(this, i8, hwVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void u(float f7, int i7) {
        CameraPosition cameraPosition = this.f7157d;
        A(new CameraPosition(cameraPosition.target, cameraPosition.zoom + f7, cameraPosition.tilt, cameraPosition.bearing));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void v(float f7, int i7, int i8, int i9) {
        com.google.android.libraries.navigation.internal.aad.p.e("zoomBy with focus");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void w(float f7, int i7) {
        CameraPosition cameraPosition = this.f7157d;
        A(new CameraPosition(cameraPosition.target, f7, cameraPosition.tilt, cameraPosition.bearing));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    public final void x(float f7) {
        com.google.android.libraries.navigation.internal.aad.p.e("zoomByCumulative");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ac
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final aa e() {
        l lVar = this.f7155b;
        return new aa(this.f7157d, lVar.getWidth(), lVar.getHeight(), this.f7156c, this.f7160g, this.f7161h, this.f7162i, this.f7163j);
    }
}
