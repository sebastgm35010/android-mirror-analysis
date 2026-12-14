package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class cq extends com.google.android.libraries.navigation.internal.lr.g implements fo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final GroundOverlayOptions f6443d = new GroundOverlayOptions();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.lg.l f6444e = new com.google.android.libraries.navigation.internal.lg.n(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f6445f = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fp f6446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public cp f6447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aad.z f6448c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final hw f6450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LatLngBounds f6451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private LatLng f6454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6455m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6456n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6457o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private x f6458p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6459q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6460r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6461s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final z f6462t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6463u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f6464v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6465w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6466x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.lg.l f6467y;

    public cq(GroundOverlayOptions groundOverlayOptions, fp fpVar, z zVar, hw hwVar, com.google.android.libraries.navigation.internal.aad.z zVar2) {
        com.google.android.libraries.navigation.internal.aad.s.j(fpVar);
        this.f6446a = fpVar;
        com.google.android.libraries.navigation.internal.aad.s.j(hwVar);
        this.f6450h = hwVar;
        this.f6449g = String.format(Locale.getDefault(), "go%d", Integer.valueOf(f6445f.getAndIncrement()));
        this.f6462t = zVar;
        this.f6448c = zVar2;
        this.f6467y = f6444e;
        com.google.android.libraries.navigation.internal.aad.s.a(groundOverlayOptions.getWidth() >= 0.0f, "line width is negative");
        com.google.android.libraries.navigation.internal.aad.s.a(groundOverlayOptions.getImage() != null, "Options doesn't specify an image");
        this.f6460r = groundOverlayOptions.getAnchorU();
        this.f6461s = groundOverlayOptions.getAnchorV();
        this.f6464v = groundOverlayOptions.isVisible();
        this.f6463u = groundOverlayOptions.getZIndex();
        this.f6459q = groundOverlayOptions.getTransparency();
        this.f6465w = groundOverlayOptions.isClickable();
        x xVar = (x) com.google.android.libraries.navigation.internal.lg.n.a(groundOverlayOptions.getImage().f3454a);
        this.f6458p = xVar;
        zVar.b(xVar);
        Bitmap bitmapA = zVar.a(this.f6458p);
        this.f6456n = bitmapA.getHeight();
        this.f6457o = bitmapA.getWidth();
        com.google.android.libraries.navigation.internal.aad.s.a((groundOverlayOptions.getLocation() == null && groundOverlayOptions.getBounds() == null) ? false : true, "Options doesn't specify a position");
        if (groundOverlayOptions.getBounds() != null) {
            this.f6451i = groundOverlayOptions.getBounds();
            J();
        } else {
            this.f6454l = groundOverlayOptions.getLocation();
            this.f6452j = groundOverlayOptions.getWidth();
            this.f6453k = groundOverlayOptions.getHeight() != -1.0f ? groundOverlayOptions.getHeight() : (this.f6456n / this.f6457o) * this.f6452j;
            K();
        }
        this.f6455m = groundOverlayOptions.getBearing();
        float bearing = groundOverlayOptions.getBearing();
        GroundOverlayOptions groundOverlayOptions2 = f6443d;
        if (bearing != groundOverlayOptions2.getBearing()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_BEARING);
        }
        if (groundOverlayOptions.getTransparency() != groundOverlayOptions2.getTransparency()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_TRANSPARENCY);
        }
        if (groundOverlayOptions.isVisible() != groundOverlayOptions2.isVisible()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_VISIBILITY);
        }
        if (groundOverlayOptions.getZIndex() != groundOverlayOptions2.getZIndex()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_Z_INDEX);
        }
        if (groundOverlayOptions.isClickable() != groundOverlayOptions2.isClickable()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_CLICKABILITY);
        }
    }

    private final synchronized float H(LatLngBounds latLngBounds) {
        return (float) (Math.toRadians(latLngBounds.northeast.latitude - latLngBounds.southwest.latitude) * 6371009.0d);
    }

    private final synchronized float I(LatLngBounds latLngBounds) {
        LatLng latLng;
        double dB;
        latLng = this.f6454l;
        dB = bw.b(latLngBounds.northeast.longitude, latLngBounds.southwest.longitude);
        return (float) (Math.toRadians(dB) * 6371009.0d * Math.cos(Math.toRadians(latLng.latitude)));
    }

    private final synchronized void J() {
        LatLngBounds latLngBounds = this.f6451i;
        LatLng latLng = latLngBounds.northeast;
        double d7 = latLng.latitude;
        LatLng latLng2 = latLngBounds.southwest;
        double d8 = latLng2.latitude;
        double d9 = latLng.longitude;
        double d10 = latLng2.longitude;
        if (d9 < d10) {
            d9 += 360.0d;
        }
        float f7 = this.f6460r;
        float f8 = this.f6461s;
        this.f6454l = new LatLng((((double) (1.0f - f8)) * d7) + (((double) f8) * d8), (((double) (1.0f - f7)) * d10) + (((double) f7) * d9));
        this.f6452j = I(latLngBounds);
        this.f6453k = H(this.f6451i);
    }

    private final synchronized void K() {
        LatLng latLng = this.f6454l;
        this.f6451i = bw.f(latLng, this.f6460r, this.f6461s, bw.i(this.f6453k), bw.a(latLng, this.f6452j));
    }

    private final void L(int i7) {
        synchronized (this) {
            try {
                if (this.f6466x) {
                    return;
                }
                cp cpVar = this.f6447b;
                if (cpVar != null) {
                    com.google.android.libraries.navigation.internal.aak.aa aaVar = (com.google.android.libraries.navigation.internal.aak.aa) cpVar;
                    aaVar.f7243f.a();
                    boolean z6 = aaVar.f7247j;
                    com.google.android.libraries.navigation.internal.aad.s.e(z6, "isInitialized=%s", Boolean.valueOf(z6));
                    if (aaVar.f7248k) {
                        return;
                    }
                    switch (i7) {
                        case 0:
                        case 1:
                        case 4:
                            aaVar.e();
                            aaVar.f7246i.c((com.google.android.libraries.navigation.internal.ace.ao) aaVar.f7245h.v(), com.google.android.libraries.navigation.internal.aak.aa.f7238a, aaVar.d(), aaVar.c());
                            return;
                        case 2:
                        case 3:
                            com.google.android.libraries.navigation.internal.ace.an anVar = aaVar.f7245h;
                            int i8 = ((com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b).f11493i;
                            com.google.android.libraries.navigation.internal.aak.cu cuVar = aaVar.f7242e;
                            com.google.android.libraries.navigation.internal.nu.y yVar = aaVar.f7240c;
                            cq cqVar = aaVar.f7241d;
                            int iA = cuVar.a(yVar, cqVar.C(), cqVar.B());
                            if (!anVar.f15117b.G()) {
                                anVar.x();
                            }
                            com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b;
                            aoVar.f11486b |= 128;
                            aoVar.f11493i = iA;
                            com.google.android.libraries.navigation.internal.aak.v vVar = aaVar.f7246i;
                            int i9 = ((com.google.android.libraries.navigation.internal.ace.ao) aaVar.f7245h.f15117b).f11493i;
                            vVar.f7638b.a();
                            if (vVar.f7639c != null) {
                                vVar.f7639c.b(vVar.f7637a.e().i().c(i9));
                            }
                            aaVar.f7242e.d(aaVar.f7240c, i8);
                            return;
                        case 5:
                        case 6:
                            com.google.android.libraries.navigation.internal.aak.v vVar2 = aaVar.f7246i;
                            float fC = aaVar.c();
                            vVar2.f7638b.a();
                            com.google.android.libraries.navigation.internal.nu.g gVar = vVar2.f7639c;
                            if (gVar != null) {
                                gVar.a(fC);
                                return;
                            }
                            return;
                        default:
                            aaVar.f7246i.e(aaVar.d());
                            return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized float A() {
        return 1.0f - this.f6459q;
    }

    public final synchronized float B() {
        return this.f6463u;
    }

    public final synchronized Bitmap C() {
        return this.f6462t.a(this.f6458p);
    }

    public final synchronized LatLngBounds D() {
        return this.f6451i;
    }

    public final synchronized boolean E() {
        return this.f6465w;
    }

    public final synchronized boolean F() {
        return this.f6464v;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fo
    public final void G() {
        cp cpVar = this.f6447b;
        if (cpVar != null) {
            com.google.android.libraries.navigation.internal.aak.aa aaVar = (com.google.android.libraries.navigation.internal.aak.aa) cpVar;
            aaVar.f7243f.a();
            boolean z6 = aaVar.f7247j;
            com.google.android.libraries.navigation.internal.aad.s.e(z6, "isInitialized=%s", Boolean.valueOf(z6));
            if (!aaVar.f7248k) {
                aaVar.f7246i.a();
                aaVar.f7242e.d(aaVar.f7240c, ((com.google.android.libraries.navigation.internal.ace.ao) aaVar.f7245h.f15117b).f11493i);
                aaVar.f7248k = true;
            }
        }
        synchronized (this) {
            try {
                if (this.f6466x) {
                    return;
                }
                this.f6467y = f6444e;
                this.f6466x = true;
                this.f6462t.c(this.f6458p);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized float a() {
        this.f6448c.a();
        return z();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized float b() {
        this.f6448c.a();
        return this.f6453k;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized float c() {
        this.f6448c.a();
        return this.f6459q;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized float d() {
        this.f6448c.a();
        return this.f6452j;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized float e() {
        this.f6448c.a();
        return B();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final int f() {
        return hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final com.google.android.libraries.navigation.internal.lg.l g() {
        this.f6448c.a();
        return this.f6467y;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized LatLng h() {
        this.f6448c.a();
        return this.f6454l;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized LatLngBounds i() {
        this.f6448c.a();
        return D();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final String j() {
        return this.f6449g;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void k() {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_REMOVE);
        G();
        this.f6446a.b(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void l(float f7) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_BEARING);
        synchronized (this) {
            this.f6455m = f7;
        }
        L(0);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void m(boolean z6) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_CLICKABILITY);
        synchronized (this) {
            this.f6465w = z6;
        }
        L(7);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void n(float f7) {
        o(f7, -1.0f);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void o(float f7, float f8) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_SET_DIMENSIONS);
        synchronized (this) {
            try {
                this.f6452j = f7;
                if (f8 == -1.0f) {
                    f8 = (this.f6456n / this.f6457o) * f7;
                }
                this.f6453k = f8;
                K();
            } catch (Throwable th) {
                throw th;
            }
        }
        L(1);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void p(com.google.android.libraries.navigation.internal.lg.l lVar) {
        this.f6448c.a();
        com.google.android.libraries.navigation.internal.aad.s.k(lVar, "wrappedImageDescriptor");
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_SET_IMAGE);
        synchronized (this) {
            this.f6462t.c(this.f6458p);
            x xVar = (x) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
            this.f6458p = xVar;
            this.f6462t.b(xVar);
            Bitmap bitmapA = this.f6462t.a(this.f6458p);
            this.f6456n = bitmapA.getHeight();
            this.f6457o = bitmapA.getWidth();
        }
        L(2);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void q(LatLng latLng) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_SET_LOCATION);
        synchronized (this) {
            this.f6454l = latLng;
            K();
        }
        L(4);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void r(LatLngBounds latLngBounds) {
        this.f6448c.a();
        synchronized (this) {
            this.f6451i = latLngBounds;
            J();
        }
        L(4);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void s(com.google.android.libraries.navigation.internal.lg.l lVar) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_SET_TAG);
        this.f6467y = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void t(float f7) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_TRANSPARENCY);
        boolean z6 = false;
        if (f7 >= 0.0f && f7 <= 1.0f) {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.aad.s.a(z6, "Transparency must be in the range [0..1]");
        synchronized (this) {
            this.f6459q = f7;
        }
        L(6);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void u(boolean z6) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_VISIBILITY);
        synchronized (this) {
            this.f6464v = z6;
        }
        L(5);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final void v(float f7) {
        this.f6448c.a();
        this.f6450h.c(com.google.android.libraries.navigation.internal.aav.b.GROUND_OVERLAY_Z_INDEX);
        synchronized (this) {
            this.f6463u = f7;
        }
        L(3);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final boolean w(com.google.android.libraries.navigation.internal.lr.h hVar) {
        return equals(hVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized boolean x() {
        this.f6448c.a();
        return E();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.h
    public final synchronized boolean y() {
        this.f6448c.a();
        return F();
    }

    public final synchronized float z() {
        return this.f6455m;
    }
}
