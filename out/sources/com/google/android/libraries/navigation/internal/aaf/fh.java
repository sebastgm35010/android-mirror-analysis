package com.google.android.libraries.navigation.internal.aaf;

import android.location.Location;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fh extends com.google.android.libraries.navigation.internal.lq.aq implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ac f6687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final be f6689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final fj f6690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Location f6691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.bj f6694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.bh f6695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lq.o f6696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ff f6697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lq.o f6698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final hw f6699m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.bl f6700n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f6701o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final bq f6702p;

    public fh(@NonNull be beVar, @NonNull ac acVar, @NonNull ff ffVar, @NonNull fj fjVar, @NonNull com.google.android.libraries.navigation.internal.lq.o oVar, @NonNull hw hwVar, @NonNull com.google.android.libraries.navigation.internal.ya.br brVar, @Nullable bq bqVar) {
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "ContextManager");
        this.f6689c = beVar;
        com.google.android.libraries.navigation.internal.aad.s.k(acVar, "CameraManager");
        this.f6687a = acVar;
        com.google.android.libraries.navigation.internal.aad.s.k(ffVar, "MyLocationButton");
        this.f6697k = ffVar;
        com.google.android.libraries.navigation.internal.aad.s.k(fjVar, "MyLocationRenderer");
        this.f6690d = fjVar;
        this.f6696j = oVar;
        this.f6698l = oVar;
        this.f6699m = hwVar;
        this.f6693g = true;
        com.google.android.libraries.navigation.internal.aad.s.k(brVar, "DRD");
        this.f6701o = brVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "UiThreadChecker");
        this.f6688b = zVar;
        this.f6700n = null;
        this.f6702p = bqVar;
    }

    private final float k(LatLng latLng, float f7) {
        float f8 = this.f6687a.c().zoom;
        if (f8 <= 10.0f) {
            f8 = 15.0f;
        }
        double d7 = f7;
        double d8 = d7 + d7;
        float f9 = this.f6687a.d(bw.f(latLng, 0.5d, 0.5d, bw.i(d8), bw.a(latLng, d8))).zoom;
        return f9 == -1.0f ? f8 : Math.min(f8, f9);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.ar
    public final void a(com.google.android.libraries.navigation.internal.lg.l lVar) {
        f((Location) com.google.android.libraries.navigation.internal.lg.n.a(lVar));
    }

    public void b() {
        this.f6688b.a();
        if (this.f6692f) {
            this.f6692f = false;
            h();
            try {
                this.f6698l.b();
                this.f6690d.a();
                this.f6690d.g(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
    }

    public void c() {
        this.f6688b.a();
        if (this.f6692f) {
            return;
        }
        this.f6692f = true;
        this.f6690d.b();
        this.f6690d.g(this);
        try {
            this.f6698l.a(this);
            h();
            Location location = this.f6691e;
            if (location != null) {
                f(location);
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public abstract void d(boolean z6);

    public abstract void e(boolean z6);

    public final void f(Location location) {
        this.f6690d.h(location);
        if (this.f6694h != null) {
            Location location2 = new Location(location);
            try {
                ((com.google.android.gms.maps.f) this.f6694h).f3446a.onMyLocationChange((Location) com.google.android.libraries.navigation.internal.lg.n.a(new com.google.android.libraries.navigation.internal.lg.n(location2)));
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        this.f6691e = location;
        this.f6702p.d(k(new LatLng(location.getLatitude(), location.getLongitude()), location.getAccuracy()));
        this.f6702p.c(location);
    }

    public final void g(@Nullable com.google.android.libraries.navigation.internal.lq.bl blVar) {
        this.f6688b.a();
        this.f6700n = blVar;
        this.f6690d.e(blVar != null);
    }

    public final void h() {
        boolean z6 = this.f6693g && this.f6692f;
        this.f6697k.f6684a.setVisibility(true != z6 ? 8 : 0);
        this.f6697k.a(true != z6 ? null : this);
    }

    public final boolean i() {
        this.f6688b.a();
        if (this.f6691e == null || this.f6700n == null) {
            return false;
        }
        this.f6699m.c(com.google.android.libraries.navigation.internal.aav.b.MY_LOCATION_CLICK_WITH_LISTENER);
        try {
            com.google.android.libraries.navigation.internal.lq.bl blVar = this.f6700n;
            ((com.google.android.gms.maps.h) blVar).f3448a.onMyLocationClick(this.f6691e);
            return true;
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final boolean j() {
        return this.f6698l == this.f6696j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(final View view) {
        Location location;
        this.f6699m.c(com.google.android.libraries.navigation.internal.aav.b.MY_LOCATION_BUTTON_CLICK);
        com.google.android.libraries.navigation.internal.lq.bh bhVar = this.f6695i;
        if (bhVar != null) {
            try {
                if (((com.google.android.gms.maps.g) bhVar).f3447a.onMyLocationButtonClick()) {
                    return;
                }
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        com.google.android.libraries.navigation.internal.aad.s.d(this.f6692f, "MyLocation layer not enabled");
        Location location2 = this.f6691e;
        if (location2 != null) {
            LatLng latLng = new LatLng(location2.getLatitude(), this.f6691e.getLongitude());
            float fK = k(latLng, this.f6691e.getAccuracy());
            CameraPosition.Builder builder = CameraPosition.builder(this.f6687a.c());
            builder.target(latLng);
            builder.zoom(fK);
            this.f6687a.i(builder.build(), -1);
        }
        if (!b.a(this.f6689c.f6308a) || (location = this.f6691e) == null) {
            return;
        }
        LatLng latLng2 = new LatLng(location.getLatitude(), this.f6691e.getLongitude());
        gn gnVar = new gn(latLng2, k(latLng2, this.f6691e.getAccuracy()));
        gnVar.f6812b = new gl() { // from class: com.google.android.libraries.navigation.internal.aaf.fg
            @Override // com.google.android.libraries.navigation.internal.aaf.gl
            public final void a(gn gnVar2) {
                if (gnVar2.k() > 0) {
                    View view2 = view;
                    fh fhVar = this.f6685a;
                    gm gmVarL = gnVar2.l();
                    view2.announceForAccessibility(fhVar.f6689c.n(com.google.android.gms.maps.am.f3373i) + ": " + gmVarL.a());
                }
            }
        };
        ((com.google.android.libraries.navigation.internal.aae.q) this.f6701o.a()).j(gnVar);
    }
}
