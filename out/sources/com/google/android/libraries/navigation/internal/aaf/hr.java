package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.TileProvider;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class hr extends com.google.android.libraries.navigation.internal.lr.y implements fo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final TileOverlayOptions f6931d = new TileOverlayOptions();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicInteger f6932e = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6933a = String.format(Locale.getDefault(), "to%d", Integer.valueOf(f6932e.getAndIncrement()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public hq f6934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TileProvider f6935c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final fp f6936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final hw f6937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6943m;

    public hr(TileOverlayOptions tileOverlayOptions, fp fpVar, hw hwVar, com.google.android.libraries.navigation.internal.aad.z zVar) {
        this.f6936f = fpVar;
        this.f6937g = hwVar;
        this.f6938h = zVar;
        com.google.android.libraries.navigation.internal.aad.s.a(tileOverlayOptions.getTileProvider() != null, "TileOverlayOptions must specify a TileProvider");
        this.f6935c = tileOverlayOptions.getTileProvider();
        this.f6939i = tileOverlayOptions.isVisible();
        this.f6940j = tileOverlayOptions.getZIndex();
        this.f6941k = tileOverlayOptions.getFadeIn();
        this.f6942l = tileOverlayOptions.getTransparency();
        this.f6943m = false;
        boolean zIsVisible = tileOverlayOptions.isVisible();
        TileOverlayOptions tileOverlayOptions2 = f6931d;
        if (zIsVisible != tileOverlayOptions2.isVisible()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_VISIBILITY);
        }
        if (tileOverlayOptions.getZIndex() != tileOverlayOptions2.getZIndex()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_Z_INDEX);
        }
        if (tileOverlayOptions.getFadeIn() != tileOverlayOptions2.getFadeIn()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_FADE);
        }
        if (tileOverlayOptions.getTransparency() != tileOverlayOptions2.getTransparency()) {
            hwVar.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_TRANSPARENCY);
        }
    }

    private final void r(int i7) {
        synchronized (this) {
            try {
                if (this.f6943m) {
                    return;
                }
                hq hqVar = this.f6934b;
                if (hqVar != null) {
                    com.google.android.libraries.navigation.internal.aak.dr drVar = (com.google.android.libraries.navigation.internal.aak.dr) hqVar;
                    drVar.f7523c.a();
                    com.google.android.libraries.navigation.internal.ow.dj djVar = drVar.f7526f;
                    if (djVar == null) {
                        return;
                    }
                    if (i7 == 0) {
                        hr hrVar = drVar.f7522b;
                        djVar.f30600a.J = hrVar.p();
                    } else if (i7 == 1) {
                        drVar.b();
                    } else if (i7 == 2) {
                        drVar.a();
                    } else if (drVar.f7522b.q()) {
                        drVar.f7526f.a(drVar.f7522b.n());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fo
    public final void G() {
        synchronized (this) {
            try {
                if (this.f6943m) {
                    return;
                }
                this.f6943m = true;
                hq hqVar = this.f6934b;
                if (hqVar != null) {
                    com.google.android.libraries.navigation.internal.aak.dr drVar = (com.google.android.libraries.navigation.internal.aak.dr) hqVar;
                    drVar.f7523c.a();
                    if (drVar.f7526f == null) {
                        return;
                    }
                    com.google.android.libraries.navigation.internal.nu.ah ahVarC = drVar.f7521a.c();
                    com.google.android.libraries.navigation.internal.ow.dj djVar = drVar.f7526f;
                    if (djVar != null) {
                        ((com.google.android.libraries.navigation.internal.ow.dl) ahVarC).f30606a.n(djVar.f30600a);
                    }
                    drVar.f7526f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final synchronized float a() {
        this.f6938h.a();
        return this.f6942l;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final synchronized float b() {
        this.f6938h.a();
        return o();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final int c() {
        return hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final String d() {
        return this.f6933a;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final void e() {
        this.f6938h.a();
        this.f6937g.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_CLEAR_CACHE);
        hq hqVar = this.f6934b;
        if (hqVar != null) {
            com.google.android.libraries.navigation.internal.aak.dr drVar = (com.google.android.libraries.navigation.internal.aak.dr) hqVar;
            drVar.f7523c.a();
            com.google.android.libraries.navigation.internal.ow.dj djVar = drVar.f7526f;
            if (djVar == null) {
                return;
            }
            djVar.f30600a.v();
            djVar.f30601b.F();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final void f() {
        this.f6938h.a();
        this.f6937g.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_REMOVE);
        G();
        this.f6936f.b(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final void g(boolean z6) {
        this.f6938h.a();
        this.f6937g.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_FADE);
        synchronized (this) {
            this.f6941k = z6;
        }
        r(0);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final void h(float f7) {
        this.f6938h.a();
        this.f6937g.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_TRANSPARENCY);
        boolean z6 = false;
        if (f7 >= 0.0f && f7 <= 1.0f) {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.aad.s.a(z6, "Transparency must be in the range [0..1]");
        synchronized (this) {
            this.f6942l = f7;
        }
        r(3);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final void i(boolean z6) {
        this.f6938h.a();
        this.f6937g.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_VISIBILITY);
        synchronized (this) {
            this.f6939i = z6;
        }
        r(2);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final void j(float f7) {
        this.f6938h.a();
        this.f6937g.c(com.google.android.libraries.navigation.internal.aav.b.TILE_OVERLAY_Z_INDEX);
        synchronized (this) {
            this.f6940j = f7;
        }
        r(1);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final boolean k(com.google.android.libraries.navigation.internal.lr.z zVar) {
        return equals(zVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final synchronized boolean l() {
        this.f6938h.a();
        return p();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.z
    public final synchronized boolean m() {
        this.f6938h.a();
        return q();
    }

    public final synchronized float n() {
        return 1.0f - this.f6942l;
    }

    public final synchronized float o() {
        return this.f6940j;
    }

    public final synchronized boolean p() {
        return this.f6941k;
    }

    public final synchronized boolean q() {
        return this.f6939i;
    }

    public final synchronized String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF;
        ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("id", this.f6933a);
        return ajVarF.e("visible", this.f6939i).b("zIndex", this.f6940j).e("fadeIn", this.f6941k).toString();
    }
}
