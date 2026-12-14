package com.google.android.libraries.navigation.internal.aaf;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.FeatureLayerOptions;
import com.google.android.gms.maps.model.FollowMyLocationOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapColorScheme;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.geocoding.v5.GeocodingCriteria;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class cl extends com.google.android.libraries.navigation.internal.lq.j implements com.google.android.libraries.navigation.internal.lq.cp, cr {
    private final dn A;
    private final eb B;
    private final View C;
    private final fy D;
    private final Executor E;
    private final Context F;
    private final Cif G;
    private final boolean H;
    private final CameraPosition I;

    @NonNull
    private final cx J;
    private final m L;
    private final dv M;

    @Nullable
    private final eo N;
    private final bo P;
    private final dz Q;
    private com.google.android.libraries.navigation.internal.lq.cp S;
    private ck T;
    private boolean W;
    private boolean X;
    private boolean Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ac f6411a;
    private ArrayList aa;
    private boolean ab;
    private final bl ac;

    @Nullable
    private final com.google.android.libraries.navigation.internal.aak.af ag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ec f6412b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fh f6414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ig f6415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aa f6416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aad.z f6417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hw f6418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gy f6419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6420j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6423m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6425o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Float f6426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Float f6427q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LatLngBounds f6428r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lq.v f6429s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final bv f6430t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final af f6431u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final z f6432v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final fc f6433w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final cz f6434x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final fp f6435y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final fr f6436z;
    private final cd af = new cd(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f6413c = false;
    private int R = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @MapColorScheme
    public int f6421k = 0;
    private fn U = fn.f6704a;
    private fl V = fl.f6703a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6424n = true;
    private boolean Z = false;
    private boolean ad = false;
    private final com.google.android.libraries.navigation.internal.lq.v ae = new cg(this);

    @Nullable
    private final at K = null;

    @Nullable
    private final bm O = null;

    @VisibleForTesting
    public cl(m mVar, View view, ec ecVar, z zVar, fc fcVar, dn dnVar, fh fhVar, fr frVar, fp fpVar, ac acVar, af afVar, ig igVar, aa aaVar, eb ebVar, com.google.android.libraries.navigation.internal.aad.z zVar2, hw hwVar, fy fyVar, @Nullable com.google.android.libraries.navigation.internal.aak.af afVar2, gy gyVar, cz czVar, Executor executor, Context context, Cif cif, boolean z6, boolean z7, CameraPosition cameraPosition, @NonNull cx cxVar, @Nullable at atVar, @Nullable bv bvVar, bl blVar, dv dvVar, @Nullable eo eoVar, @Nullable bm bmVar, bo boVar, dz dzVar) {
        this.L = mVar;
        this.C = view;
        this.f6412b = ecVar;
        this.f6432v = zVar;
        this.f6433w = fcVar;
        this.A = dnVar;
        this.f6414d = fhVar;
        this.f6436z = frVar;
        this.f6435y = fpVar;
        this.f6411a = acVar;
        this.f6431u = afVar;
        this.f6415e = igVar;
        this.f6416f = aaVar;
        this.B = ebVar;
        this.f6417g = zVar2;
        this.f6418h = hwVar;
        this.D = fyVar;
        this.ag = afVar2;
        this.f6419i = gyVar;
        this.f6434x = czVar;
        this.E = executor;
        this.F = context;
        this.G = cif;
        this.f6420j = z6;
        this.H = z7;
        this.I = cameraPosition;
        this.J = cxVar;
        this.f6430t = bvVar;
        this.ac = blVar;
        this.M = dvVar;
        this.N = eoVar;
        this.P = boVar;
        this.Q = dzVar;
    }

    public static cl ax(GoogleMapOptions googleMapOptions, boolean z6, be beVar, m mVar) {
        return ay(googleMapOptions, z6, beVar, mVar, cn.f6437a, mVar.f7004h);
    }

    public static cl ay(GoogleMapOptions googleMapOptions, boolean z6, be beVar, m mVar, cm cmVar, gk gkVar) {
        String str;
        eo eoVar;
        Object obj;
        dv dvVar;
        cl clVar;
        boolean z7;
        boolean z8;
        try {
            com.google.android.libraries.navigation.internal.aad.s.k(googleMapOptions, "GoogleMapOptions");
            com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
            com.google.android.libraries.navigation.internal.aad.s.k(mVar, "AppEnvironment");
            com.google.android.libraries.navigation.internal.aad.s.k(gkVar, "RendererFactory");
            Context context = beVar.f6308a;
            com.google.android.libraries.navigation.internal.ya.br brVar = mVar.f6997a.f6303b;
            Cif cif = mVar.f6998b;
            boolean z9 = googleMapOptions.getLiteMode() != null && googleMapOptions.getLiteMode().booleanValue();
            if (z9) {
                str = "L";
            } else {
                str = "P";
                com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.lq.ct.f28468a, 4);
            }
            String str2 = str;
            gx gxVar = mVar.f7002f;
            ExecutorService executorService = mVar.f7007k;
            dz dzVar = new dz(new com.google.android.libraries.navigation.internal.mc.b());
            hw hwVarB = hw.b(context, cif, str2, mVar.f7009m, dzVar);
            final fy fyVar = new fy(mVar.f7006j, gxVar, executorService, fy.f6725a, cif, context, mVar.f7008l);
            if (fyVar.f6727c.a() != null) {
                fyVar.f6732h = fyVar.f6730f.g().toEpochMilli();
                if (com.google.android.libraries.navigation.internal.aeo.ak.c()) {
                    fyVar.f6729e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.fu
                        @Override // java.lang.Runnable
                        public final void run() {
                            fy fyVar2 = fyVar;
                            synchronized (fyVar2.f6734j) {
                                try {
                                    if (fyVar2.f6739o == 1) {
                                        fyVar2.f6735k = fyVar2.f6732h;
                                        SharedPreferences sharedPreferences = fyVar2.f6726b.getSharedPreferences("com.google.maps.api.android.lib6.ul.PREFERENCES_FILE", 0);
                                        if (sharedPreferences.getBoolean("isCachedStartupMarker", false)) {
                                            fyVar2.f6739o = 2;
                                        } else {
                                            fyVar2.f6739o = 3;
                                            sharedPreferences.edit().putBoolean("isCachedStartupMarker", true).commit();
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                }
            }
            com.google.android.libraries.navigation.internal.vg.d dVarB = mVar.f7008l.b(com.google.android.libraries.navigation.internal.aav.b.MAP_READY, dzVar.a());
            com.google.android.libraries.navigation.internal.vg.d dVarB2 = mVar.f7008l.b(com.google.android.libraries.navigation.internal.aav.b.STYLED_MAP_READY, dzVar.a());
            dc.a(beVar, mVar);
            ig igVar = new ig(beVar, str2, com.google.android.libraries.navigation.internal.aad.e.f6091a, !com.google.android.libraries.navigation.internal.aad.e.f6098h);
            by byVar = new by(beVar, hwVarB);
            int i7 = ep.f6600f;
            Context contextI = beVar.i();
            ep epVar = new ep(new LinearLayout(contextI), new ImageView(contextI), new ImageView(contextI), beVar, byVar, z9);
            cx cxVar = new cx(hwVarB);
            aa aaVar = new aa(beVar, epVar);
            bl blVar = new bl(beVar);
            z zVar = new z(beVar);
            eb ebVar = new eb(com.google.android.libraries.navigation.internal.aad.ah.a());
            d dVar = (googleMapOptions.getAmbientEnabled() != null && googleMapOptions.getAmbientEnabled().booleanValue() && (com.google.android.libraries.navigation.internal.aad.e.f6098h || com.google.android.libraries.navigation.internal.aad.e.f6099i)) ? new d(new c(context)) : null;
            if (dVar != null) {
                hwVarB.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_AMBIENT_STYLING);
            }
            boolean z10 = googleMapOptions.getUseViewLifecycleInFragment() != null && googleMapOptions.getUseViewLifecycleInFragment().booleanValue();
            Executors.newScheduledThreadPool(10, com.google.android.libraries.navigation.internal.aad.ah.f("gmi"));
            af afVar = new af();
            String mapId = googleMapOptions.getMapId();
            ec ecVarA = gkVar.a(str2, beVar, mVar, mapId != null ? mapId : "", googleMapOptions.getBackgroundColor(), googleMapOptions.getMapColorScheme(), igVar.f6980a, aaVar, z6, igVar.f6981b, ebVar, byVar, hwVarB, fyVar, com.google.android.libraries.navigation.internal.aad.e.f6098h, dVar, afVar, com.google.android.libraries.navigation.internal.aad.e.f6092b, cxVar, blVar);
            if (!com.google.android.libraries.navigation.internal.aeo.ab.c() || z9) {
                eoVar = null;
            } else {
                final eo eoVar2 = new eo(mapId, gxVar, mVar.f6999c, mVar, beVar, ecVarA, hwVarB, dzVar);
                mVar.f7005i.f(eoVar2.hashCode(), new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ca
                    @Override // java.lang.Runnable
                    public final void run() {
                        eoVar2.d();
                    }
                });
                eoVar = eoVar2;
            }
            if (eoVar != null) {
                dv dvVar2 = new dv(eoVar.f6589e, null);
                eoVar.f6587c.add(dvVar2);
                dvVar = dvVar2;
                obj = null;
            } else {
                obj = null;
                dv dvVar3 = new dv(!com.google.android.libraries.navigation.internal.ya.aq.c(mapId) ? en.TIER_PREMIUM : en.TIER_BASIC, null);
                com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().a();
                dvVar = dvVar3;
            }
            if (com.google.android.libraries.navigation.internal.ya.aq.c(mapId)) {
                dvVar.f6542b = "Capabilities unavailable without a Map ID.";
            }
            View viewB = ecVarA.b();
            if ((viewB instanceof SurfaceView) && googleMapOptions.getZOrderOnTop() != null) {
                ((SurfaceView) viewB).setZOrderOnTop(googleMapOptions.getZOrderOnTop().booleanValue());
            }
            viewB.setContentDescription(beVar.n(com.google.android.gms.maps.am.f3368d));
            ac acVarC = ecVarA.c();
            CameraPosition camera = googleMapOptions.getCamera() != null ? googleMapOptions.getCamera() : ac.f6223a;
            fb fbVarF = ecVarA.f();
            com.google.android.libraries.navigation.internal.aad.z zVar2 = com.google.android.libraries.navigation.internal.aad.z.f6127a;
            LinearLayout linearLayout = new LinearLayout(beVar.f6308a);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            linearLayout.setOrientation(1);
            linearLayout.setBackgroundDrawable(beVar.l(com.google.android.gms.maps.al.f3361t));
            Context contextI2 = beVar.i();
            float fC = beVar.c() * 14.0f;
            TextView textView = new TextView(contextI2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            textView.setLayoutParams(layoutParams);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView.setEllipsize(truncateAt);
            textView.setMaxLines(1);
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView.setTextSize(0, fC);
            textView.setTypeface(null, 1);
            TextView textView2 = new TextView(contextI2);
            textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            textView2.setEllipsize(truncateAt);
            textView2.setMaxLines(1);
            textView2.setTextColor(-7829368);
            textView2.setTextSize(0, fC);
            cy cyVar = new cy(contextI2, textView, textView2);
            cyVar.addView(textView);
            cyVar.addView(textView2);
            cyVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            cyVar.setOrientation(1);
            cz czVar = new cz(zVar2, linearLayout, cyVar);
            fc fcVar = new fc(fbVarF, czVar, zVar, zVar2, hwVarB, aaVar.f6220j, ecVarA, acVarC);
            dvVar.d(fcVar);
            try {
                fcVar.aG(dvVar);
                final bo boVar = new bo(dvVar, ecVarA, hwVarB, gxVar, mapId);
                dvVar.d(boVar);
                mVar.f7005i.f(boVar.hashCode(), new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.cb
                    @Override // java.lang.Runnable
                    public final void run() {
                        boVar.b();
                    }
                });
                acVarC.f(fcVar);
                fr frVarH = ecVarA.h();
                fp fpVar = new fp(zVar2, hwVarB);
                dv dvVar4 = dvVar;
                eo eoVar3 = eoVar;
                dn dnVarD = cmVar.d(context, cif);
                fj fjVarG = ecVarA.g();
                bq bqVarD = ecVarA.d();
                fh fhVarF = cmVar.f(beVar, acVarC, aaVar.f6218h, fjVarG, dnVarD, hwVarB, brVar, bqVarD);
                bv bvVarC = cmVar.c(afVar, ecVarA.c(), bqVarD, fhVarF);
                ecVarA.A(bvVarC);
                com.google.android.libraries.navigation.internal.aak.af afVarU = ecVarA.U();
                gy gyVarI = ecVarA.i();
                com.google.android.libraries.navigation.internal.aeo.d.p();
                cj cjVar = new cj(fyVar, dVarB, epVar, mVar, dVarB2, ecVarA);
                synchronized (ebVar) {
                    try {
                        ebVar.f6564d = cjVar;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                ebVar.a();
                FrameLayout frameLayout = new FrameLayout(beVar.i());
                frameLayout.addView(viewB);
                frameLayout.addView(igVar.f6980a);
                frameLayout.addView(aaVar.f6216f);
                frameLayout.addView(blVar.f6333a);
                frameLayout.setTag("GoogleMapView");
                ecVarA.L(new cf(fcVar, ecVarA));
                cl clVar2 = new cl(mVar, frameLayout, ecVarA, zVar, fcVar, dnVarD, fhVarF, frVarH, fpVar, acVarC, afVar, igVar, aaVar, ebVar, zVar2, hwVarB, fyVar, afVarU, gyVarI, czVar, com.google.android.libraries.navigation.internal.aad.ah.a(), context, cif, z9, z10, camera, cxVar, null, bvVarC, blVar, dvVar4, eoVar3, null, boVar, dzVar);
                if (googleMapOptions.getCompassEnabled() != null) {
                    clVar = clVar2;
                    clVar.aO(googleMapOptions.getCompassEnabled().booleanValue());
                    z7 = true;
                } else {
                    clVar = clVar2;
                    z7 = true;
                    clVar.bj(!com.google.android.libraries.navigation.internal.aad.e.f6098h);
                }
                if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
                    z8 = false;
                    clVar.f6424n = false;
                } else {
                    z8 = false;
                }
                if (!clVar.f6420j) {
                    clVar.bi(z7);
                    clVar.bm(com.google.android.libraries.navigation.internal.aad.e.f6098h ^ z7);
                }
                if (googleMapOptions.getZoomControlsEnabled() != null) {
                    clVar.aZ(googleMapOptions.getZoomControlsEnabled().booleanValue());
                } else {
                    clVar.bf(z8);
                }
                if (googleMapOptions.getMapType() != -1) {
                    clVar.G(googleMapOptions.getMapType());
                }
                if (com.google.android.libraries.navigation.internal.aeo.p.c() && googleMapOptions.getMapColorScheme() != 0) {
                    clVar.F(googleMapOptions.getMapColorScheme());
                }
                boolean z11 = clVar.f6420j ^ z7;
                if (googleMapOptions.getZoomGesturesEnabled() != null) {
                    clVar.ba(googleMapOptions.getZoomGesturesEnabled().booleanValue());
                } else {
                    clVar.aE(z11);
                }
                if (googleMapOptions.getScrollGesturesEnabled() != null) {
                    clVar.aW(googleMapOptions.getScrollGesturesEnabled().booleanValue());
                } else {
                    clVar.aC(z11);
                }
                if (googleMapOptions.getScrollGesturesEnabledDuringRotateOrZoom() != null) {
                    clVar.aX(googleMapOptions.getScrollGesturesEnabledDuringRotateOrZoom().booleanValue());
                } else {
                    clVar.be(z11);
                }
                if (googleMapOptions.getTiltGesturesEnabled() != null) {
                    clVar.aY(googleMapOptions.getTiltGesturesEnabled().booleanValue());
                } else {
                    clVar.aD(z11);
                }
                if (googleMapOptions.getRotateGesturesEnabled() != null) {
                    clVar.aV(googleMapOptions.getRotateGesturesEnabled().booleanValue());
                } else {
                    clVar.aB(z11);
                }
                if (googleMapOptions.getMapToolbarEnabled() != null) {
                    clVar.aQ(googleMapOptions.getMapToolbarEnabled().booleanValue());
                } else if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
                    clVar.bd(z8);
                } else if (clVar.f6420j) {
                    clVar.bd(z7);
                } else {
                    clVar.bd(z7);
                }
                clVar.aA(z7);
                if (googleMapOptions.getMinZoomPreference() != null) {
                    clVar.I(googleMapOptions.getMinZoomPreference().floatValue());
                }
                if (googleMapOptions.getMaxZoomPreference() != null) {
                    clVar.H(googleMapOptions.getMaxZoomPreference().floatValue());
                }
                if (googleMapOptions.getLatLngBoundsForCameraTarget() != null) {
                    clVar.E(googleMapOptions.getLatLngBoundsForCameraTarget());
                }
                boolean z12 = (googleMapOptions.getMapId() == null || googleMapOptions.getMapId().isEmpty()) ? z8 : z7;
                clVar.ab = z12;
                if (z12) {
                    clVar.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_MAPID);
                }
                clVar.ac.f6333a.setVisibility(8);
                clVar.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_CREATED);
                if (clVar.f6420j) {
                    clVar.L.f6999c.b(com.google.android.libraries.navigation.internal.aeg.d.BASE_MAP_CREATE_STATIC, googleMapOptions.getMapId(), clVar.Q);
                } else if (!com.google.android.libraries.navigation.internal.aeo.ab.c()) {
                    clVar.L.f6999c.b(!clVar.ab ? com.google.android.libraries.navigation.internal.aeg.d.BASE_MAP_CREATE_DYNAMIC : com.google.android.libraries.navigation.internal.aeg.d.PREMIUM_MAP_LOAD, googleMapOptions.getMapId(), clVar.Q);
                }
                com.google.android.libraries.navigation.internal.aeo.d.p();
                return clVar;
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } catch (Throwable th3) {
            bi.c(th3);
            if (th3 instanceof RuntimeException) {
                throw ((RuntimeException) th3);
            }
            if (th3 instanceof Error) {
                throw ((Error) th3);
            }
            throw new RuntimeException(th3);
        }
    }

    private final void bd(boolean z6) {
        ep epVar = this.f6416f.f6220j;
        if (z6 == epVar.f6603b) {
            return;
        }
        epVar.f6603b = z6;
        if (!z6) {
            epVar.f6602a.setVisibility(8);
        }
        epVar.d();
        if (z6) {
            this.f6411a.f(epVar);
        } else {
            this.f6411a.o(epVar);
        }
    }

    private final void be(boolean z6) {
        this.f6412b.x(z6);
    }

    private final void bf(boolean z6) {
        boolean z7 = z6 & (!this.f6420j);
        if (this.f6422l != z7) {
            this.f6422l = z7;
            ih ihVar = this.f6416f.f6217g;
            if (z7) {
                ck ckVar = new ck(this.f6411a, ihVar);
                this.T = ckVar;
                ckVar.a(h());
                this.f6411a.f(this.T);
                ihVar.f6989d = this.af;
            } else {
                ihVar.f6989d = null;
                this.f6411a.o(this.T);
                this.T = null;
            }
            ihVar.f6988c.setVisibility(true != z7 ? 8 : 0);
        }
    }

    private final void bg() {
        this.L.a();
        this.A.c();
        this.f6412b.q();
    }

    private final void bh() {
        this.L.b();
        this.f6412b.r();
        this.A.d();
    }

    private final void bi(boolean z6) {
        this.Y = this.f6412b.R(z6);
    }

    private final void bj(boolean z6) {
        boolean z7;
        if (this.f6423m == z6) {
            return;
        }
        this.f6423m = z6;
        aa aaVar = this.f6416f;
        ac acVar = this.f6411a;
        av avVar = aaVar.f6221k;
        CameraPosition cameraPositionC = acVar.c();
        avVar.f6287d = z6;
        if (z6) {
            avVar.setVisibility(4);
            avVar.a(cameraPositionC);
            avVar.setOnClickListener(new ci(this));
            this.f6411a.f(avVar);
            z7 = true;
        } else {
            avVar.clearAnimation();
            avVar.setVisibility(8);
            this.f6411a.o(avVar);
            avVar.setOnClickListener(null);
            z7 = false;
        }
        this.V.a(z7);
    }

    private final void bk(LatLngBounds latLngBounds) {
        if (com.google.android.libraries.navigation.internal.aad.r.a(this.f6428r, latLngBounds)) {
            return;
        }
        if (am()) {
            com.google.android.libraries.navigation.internal.aad.p.a(6, "Can not set LatLng bounds when camera is in follow mode. Use GoogleMap.moveCamera or GoogleMap.animateCamera to exit follow mode.", new Object[0]);
        } else {
            this.f6412b.B(latLngBounds);
            this.f6428r = latLngBounds;
        }
    }

    private final void bl(int i7, int i8, int i9, int i10) {
        if (i7 < 0) {
            i7 = 0;
        }
        Integer[] numArr = new Integer[4];
        numArr[0] = Integer.valueOf(i7);
        if (i8 < 0) {
            i8 = 0;
        }
        numArr[1] = Integer.valueOf(i8);
        if (i9 < 0) {
            i9 = 0;
        }
        numArr[2] = Integer.valueOf(i9);
        if (i10 < 0) {
            i10 = 0;
        }
        numArr[3] = Integer.valueOf(i10);
        ArrayList arrayList = new ArrayList(Arrays.asList(numArr));
        if (com.google.android.libraries.navigation.internal.aad.r.a(this.aa, arrayList)) {
            return;
        }
        this.aa = arrayList;
        this.f6411a.r(i7, i8, i9, i10);
        this.f6416f.f6216f.setPadding(i7, i8, i9, i10);
        this.f6415e.f6980a.setPadding(i7, i8, i9, i10);
        this.U.a(i7, i8, i9, i10);
    }

    private final boolean bm(boolean z6) {
        int i7 = this.R;
        boolean z7 = i7 == 0 || i7 == 1;
        this.X = z6;
        boolean zS = this.f6412b.S(z6 && z7);
        this.f6425o = zS;
        de deVar = this.f6416f.f6219i;
        dm dmVar = deVar.f6499a;
        if (zS) {
            if (this.f6424n) {
                deVar.f6500b.setVisibility(0);
            }
            dmVar.d(this.ag);
            this.J.f6480c = dmVar;
        } else {
            deVar.f6500b.setVisibility(8);
            dmVar.d(null);
            this.J.f6480c = null;
        }
        return this.X;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void A() {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_ZOOM_DEVELOPER_RESET);
            this.f6412b.u();
            this.f6426p = null;
            this.f6427q = null;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void B(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_SET_BUILDINGS_ENABLED : com.google.android.libraries.navigation.internal.aav.b.MAP_SET_BUILDINGS_DISABLED);
            bi(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void C(String str) {
        try {
            this.f6417g.a();
            this.f6412b.b().setContentDescription(str);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void D(com.google.android.libraries.navigation.internal.lq.m mVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MARKER_SET_INFO_CONTENTS_ADAPTER);
            cz czVar = this.f6434x;
            czVar.f6487a.a();
            czVar.f6488b = mVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void E(LatLngBounds latLngBounds) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_LAT_LNG_DEVELOPER_CLAMP);
            bk(latLngBounds);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void F(@MapColorScheme int i7) {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.p.c()) {
                this.f6417g.a();
                this.f6421k = i7;
                this.f6412b.C(i7);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void G(int i7) {
        int i8;
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MAP_TYPE);
            if (i7 == 1) {
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MAP_TYPE_NORMAL);
            } else if (i7 == 2) {
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MAP_TYPE_SATELLITE);
            } else if (i7 == 3) {
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MAP_TYPE_TERRAIN);
            } else if (i7 != 4) {
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MAP_TYPE_NONE);
            } else {
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MAP_TYPE_HYBRID);
            }
            this.f6412b.E(i7);
            ig igVar = this.f6415e;
            TextView textView = igVar.f6981b;
            int i9 = 8;
            if (igVar.f6982c && i7 != 0) {
                i9 = 0;
            }
            textView.setVisibility(i9);
            this.R = i7;
            this.f6415e.a(bb());
            if (an()) {
                bm(true);
            }
            if (!an() || (i8 = this.R) == 0 || i8 == 1) {
                return;
            }
            com.google.android.libraries.navigation.internal.aad.p.a(5, "Deprecation warning: Indoor is no longer supported on satellite, hybrid and terrain map types. isIndoorEnabled() continues to return the value that has been set via setIndoorEnabled(). By default, setIndoorEnabled is 'true'.", new Object[0]);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void H(float f7) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_ZOOM_DEVELOPER_MAXIMUM);
            aR(f7);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void I(float f7) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_ZOOM_DEVELOPER_MINIMUM);
            aS(f7);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void J(boolean z6) {
        try {
            this.f6417g.a();
            if (!z6) {
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MY_LOCATION_DISABLED);
                this.f6414d.b();
                return;
            }
            if (this.f6414d.j() && this.G != null) {
                PackageManager packageManager = this.F.getPackageManager();
                String packageName = this.F.getPackageName();
                if (packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", packageName) != 0 && packageManager.checkPermission("android.permission.ACCESS_COARSE_LOCATION", packageName) != 0) {
                    throw new SecurityException("my location requires permission ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION");
                }
            }
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_MY_LOCATION_ENABLED);
            this.f6414d.c();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void K(@Nullable com.google.android.libraries.navigation.internal.lq.u uVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_CAMERA_CHANGE_LISTENER);
            this.f6411a.q(uVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void L(@Nullable com.google.android.libraries.navigation.internal.lq.x xVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_CAMERA_IDLE_LISTENER);
            if (this.f6420j) {
                com.google.android.libraries.navigation.internal.aad.p.e("setOnCameraIdleListener");
            } else {
                this.f6431u.b(xVar);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void M(@Nullable com.google.android.libraries.navigation.internal.lq.z zVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_CAMERA_MOVE_CANCELED_LISTENER);
            if (this.f6420j) {
                com.google.android.libraries.navigation.internal.aad.p.e("setOnCameraMoveCanceledListener");
            } else {
                this.f6431u.c(zVar);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void N(@Nullable com.google.android.libraries.navigation.internal.lq.ab abVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_CAMERA_MOVE_LISTENER);
            if (this.f6420j) {
                com.google.android.libraries.navigation.internal.aad.p.e("setOnCameraMoveListener");
            } else {
                this.f6431u.d(abVar);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void O(@Nullable com.google.android.libraries.navigation.internal.lq.ad adVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_CAMERA_MOVE_STARTED_LISTENER);
            if (this.f6420j) {
                com.google.android.libraries.navigation.internal.aad.p.e("setOnCameraMoveStartedListener");
            } else {
                this.f6431u.e(adVar);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void P(com.google.android.libraries.navigation.internal.lq.af afVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_CIRCLE_CLICK_LISTENER);
            this.f6435y.c(afVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void Q(@Nullable com.google.android.libraries.navigation.internal.lq.v vVar) {
        this.f6417g.a();
        this.f6429s = vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void R(@Nullable com.google.android.libraries.navigation.internal.lq.ah ahVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_GROUND_OVERLAY_CLICK_LISTENER);
            if (this.f6420j) {
                com.google.android.libraries.navigation.internal.aad.p.b("Ground overlays");
            }
            this.f6435y.d(ahVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void S(@Nullable com.google.android.libraries.navigation.internal.lq.aj ajVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_INDOOR_LISTENER);
            this.J.f6481d = ajVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void T(@Nullable com.google.android.libraries.navigation.internal.lq.al alVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_BUBBLE_CLICK_LISTENER);
            this.f6433w.k(alVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void U(@Nullable com.google.android.libraries.navigation.internal.lq.an anVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_BUBBLE_CLOSE_LISTENER);
            this.f6433w.l(anVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void V(@Nullable com.google.android.libraries.navigation.internal.lq.ap apVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_BUBBLE_LONG_CLICK_LISTENER);
            this.f6433w.m(apVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void W(@Nullable com.google.android.libraries.navigation.internal.lq.av avVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MAP_CLICK_LISTENER);
            this.f6412b.I(avVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void X(com.google.android.libraries.navigation.internal.lq.ax axVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MAP_IDLE_LISTENER);
            eb ebVar = this.B;
            synchronized (ebVar) {
                ebVar.f6563c = axVar;
            }
            ebVar.a();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void Y(@Nullable com.google.android.libraries.navigation.internal.lq.az azVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MAP_LONG_CLICK_LISTENER);
            this.f6412b.J(azVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void Z(@Nullable com.google.android.libraries.navigation.internal.lq.bd bdVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MARKER_CLICK_LISTENER);
            this.f6433w.i(bdVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final float a() {
        try {
            this.f6417g.a();
            ac acVar = this.f6411a;
            return acVar.a(acVar.c().target);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    public final void aA(boolean z6) {
        boolean z7 = this.f6420j;
        fh fhVar = this.f6414d;
        boolean z8 = z6 & (!z7);
        if (fhVar.f6693g == z8) {
            return;
        }
        fhVar.f6693g = z8;
        fhVar.h();
    }

    public final void aB(boolean z6) {
        this.f6412b.v(z6);
    }

    public final void aC(boolean z6) {
        this.f6412b.w(z6);
    }

    public final void aD(boolean z6) {
        this.f6412b.y(z6);
    }

    public final void aE(boolean z6) {
        this.f6412b.z(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aF() {
        try {
            this.f6417g.a();
            if (com.google.android.libraries.navigation.internal.aad.e.f6099i) {
                this.f6412b.W();
            }
            if (com.google.android.libraries.navigation.internal.aeo.p.c() && this.f6421k == 2) {
                this.f6412b.C(2);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aG(Bundle bundle) {
        CameraPosition cameraPosition;
        Bundle bundle2;
        com.google.android.libraries.navigation.internal.lq.v vVar;
        try {
            if (com.google.android.libraries.navigation.internal.aeo.ak.c()) {
                final fy fyVar = this.D;
                final long epochMilli = fyVar.f6730f.g().toEpochMilli();
                fyVar.f6729e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.fx
                    @Override // java.lang.Runnable
                    public final void run() {
                        fy fyVar2 = fyVar;
                        com.google.android.libraries.navigation.internal.vg.e eVar = fyVar2.f6734j;
                        long j7 = epochMilli;
                        synchronized (eVar) {
                            try {
                                if (fyVar2.f6739o == 1) {
                                    fyVar2.f6735k = j7;
                                    fyVar2.f6739o = 4;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
            }
            this.f6413c = false;
            Bundle bundleA = com.google.android.libraries.navigation.internal.lq.cq.a(bundle);
            if (bundleA != null) {
                cameraPosition = (CameraPosition) bundleA.getParcelable("camera");
                bundle2 = bundleA.getBundle("indoor_state");
                bk((LatLngBounds) bundleA.getParcelable("lat_lng_bounds"));
                com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().F();
                bj(bundleA.getBoolean("compass_enabled", true));
                ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("paddings");
                if (integerArrayList != null && integerArrayList.size() == 4) {
                    bl(integerArrayList.get(0).intValue(), integerArrayList.get(1).intValue(), integerArrayList.get(2).intValue(), integerArrayList.get(3).intValue());
                }
                if (bundleA.containsKey("min_zoom_preference")) {
                    aS(bundleA.getFloat("min_zoom_preference"));
                }
                if (bundleA.containsKey("max_zoom_preference")) {
                    aR(bundleA.getFloat("max_zoom_preference"));
                }
            } else {
                cameraPosition = null;
                bundle2 = null;
            }
            if (cameraPosition == null) {
                cameraPosition = this.I;
            }
            this.f6411a.i(cameraPosition, 0);
            if (bundle2 != null && this.ag != null) {
                HashMap map = new HashMap();
                for (String str : bundle2.keySet()) {
                    map.put(str, Integer.valueOf(bundle2.getInt(str)));
                }
                this.ag.f7256a.g(map);
            }
            bv bvVar = this.f6430t;
            if (bvVar != null) {
                com.google.android.libraries.navigation.internal.lq.v vVar2 = this.ae;
                bs bsVar = bvVar.f6379e;
                bsVar.f6364b = vVar2;
                if (bsVar.f6363a.g() && (vVar = bsVar.f6364b) != null) {
                    try {
                        vVar.a();
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
            }
            if (com.google.android.libraries.navigation.internal.aeo.ak.c()) {
                final fy fyVar2 = this.D;
                final long epochMilli2 = fyVar2.f6730f.g().toEpochMilli() - fyVar2.f6735k;
                fyVar2.f6729e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.fw
                    @Override // java.lang.Runnable
                    public final void run() {
                        fy fyVar3 = fyVar2;
                        synchronized (fyVar3.f6734j) {
                            try {
                                int i7 = fyVar3.f6739o;
                                if (i7 != 1) {
                                    if (!fyVar3.f6736l) {
                                        int i8 = i7 - 1;
                                        if (i7 == 0) {
                                            throw null;
                                        }
                                        long j7 = epochMilli2;
                                        if (i8 == 1) {
                                            fyVar3.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_COLD_START_WITH_CACHES_TO_INITIAL_DISPLAY, (int) j7);
                                        } else if (i8 == 2) {
                                            fyVar3.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_COLD_START_WITHOUT_CACHES_TO_INITIAL_DISPLAY, (int) j7);
                                        } else if (i8 == 3) {
                                            fyVar3.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_WARM_START_TO_INITIAL_DISPLAY, (int) j7);
                                        } else if (i8 == 4) {
                                            fyVar3.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_HOT_START_TO_INITIAL_DISPLAY, (int) j7);
                                        }
                                        fyVar3.f6736l = true;
                                    }
                                    fyVar3.a();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aH() {
        try {
            this.f6413c = true;
            this.f6414d.b();
            this.f6411a.q(null);
            af afVar = this.f6431u;
            afVar.e(null);
            afVar.d(null);
            afVar.c(null);
            afVar.b(null);
            afVar.f6237k.clear();
            this.f6435y.c(null);
            this.f6435y.d(null);
            this.f6435y.f(null);
            this.f6435y.e(null);
            this.f6433w.i(null);
            this.f6433w.j(null);
            this.f6433w.k(null);
            this.f6433w.m(null);
            this.f6433w.l(null);
            z(this.f6433w);
            this.f6412b.I(null);
            this.f6412b.J(null);
            this.f6412b.K(null);
            this.J.f6481d = null;
            fh fhVar = this.f6414d;
            fhVar.f6694h = null;
            fhVar.f6695i = null;
            fhVar.g(null);
            aa aaVar = this.f6416f;
            aaVar.f6221k.setOnClickListener(null);
            aaVar.f6218h.a(null);
            aaVar.f6217g.f6989d = null;
            this.f6411a.n();
            this.f6412b.o();
            eo eoVar = this.N;
            if (eoVar != null) {
                du duVar = eoVar.f6590f;
                if (duVar != null) {
                    duVar.f(eoVar);
                }
                eoVar.a();
                eoVar.f6587c.clear();
                this.L.f7005i.c(this.N.hashCode());
            }
            bo boVar = this.P;
            if (boVar != null) {
                this.L.f7005i.c(boVar.hashCode());
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aI() {
        try {
            this.f6412b.p();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aJ() {
        try {
            if (this.ad) {
                return;
            }
            bg();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aK() {
        try {
            if (this.ad) {
                return;
            }
            bh();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    @SuppressLint({"RestrictedApi"})
    public final void aL(Bundle bundle) {
        try {
            Bundle bundleB = com.google.android.libraries.navigation.internal.lq.cq.b(bundle);
            bundleB.putParcelable("camera", this.f6411a.c());
            com.google.android.libraries.navigation.internal.aak.af afVar = this.ag;
            if (afVar != null) {
                Map mapC = afVar.f7256a.c();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapC.entrySet()) {
                    bundle2.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                }
                bundleB.putBundle("indoor_state", bundle2);
            }
            bundleB.putParcelable("lat_lng_bounds", this.f6428r);
            bundleB.putIntegerArrayList("paddings", this.aa);
            bundleB.putBoolean("compass_enabled", this.f6423m);
            Float f7 = this.f6426p;
            if (f7 != null) {
                bundleB.putFloat("min_zoom_preference", f7.floatValue());
            }
            Float f8 = this.f6427q;
            if (f8 != null) {
                bundleB.putFloat("max_zoom_preference", f8.floatValue());
            }
            com.google.android.libraries.navigation.internal.lq.cq.e(bundle, bundleB);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aM() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.ak.c()) {
                final fy fyVar = this.D;
                final long epochMilli = fyVar.f6730f.g().toEpochMilli();
                fyVar.f6729e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.fs
                    @Override // java.lang.Runnable
                    public final void run() {
                        fy fyVar2 = fyVar;
                        com.google.android.libraries.navigation.internal.vg.e eVar = fyVar2.f6734j;
                        long j7 = epochMilli;
                        synchronized (eVar) {
                            try {
                                if (fyVar2.f6739o == 1) {
                                    fyVar2.f6735k = j7;
                                    fyVar2.f6739o = 5;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                });
            }
            this.ad = true;
            bh();
            this.f6412b.s();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final void aN() {
        try {
            if (this.ad) {
                this.ad = false;
                bg();
            }
            this.f6412b.t();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aO(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_COMPASS : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_COMPASS);
            bj(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aP() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.p.c()) {
                this.f6417g.a();
                if (this.R == 3) {
                    if (aw().C()) {
                        this.f6412b.C(1);
                    } else {
                        this.f6412b.C(0);
                    }
                }
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aQ(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_MAP_TOOLBAR : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_MAP_TOOLBAR);
            if (!com.google.android.libraries.navigation.internal.aad.e.f6098h) {
                bd(z6);
            } else if (z6) {
                com.google.android.libraries.navigation.internal.aad.p.a(4, "The toolbar cannot be enabled on this device.", new Object[0]);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aR(float f7) {
        if (am()) {
            com.google.android.libraries.navigation.internal.aad.p.a(6, "Can not set zoom preference when camera is in follow mode. Use GoogleMap.moveCamera or GoogleMap.animateCamera to exit follow mode.", new Object[0]);
        } else {
            this.f6412b.F(f7);
            this.f6427q = Float.valueOf(f7);
        }
    }

    public final void aS(float f7) {
        if (am()) {
            com.google.android.libraries.navigation.internal.aad.p.a(6, "Can not set zoom preference when camera is in follow mode. Use GoogleMap.moveCamera or GoogleMap.animateCamera to exit follow mode.", new Object[0]);
        } else {
            this.f6412b.G(f7);
            this.f6426p = Float.valueOf(f7);
        }
    }

    public final void aT(@Nullable fl flVar) {
        this.f6417g.a();
        if (flVar == null) {
            this.V = fl.f6703a;
        } else {
            this.V = flVar;
        }
    }

    public final void aU(@Nullable fn fnVar) {
        try {
            this.f6417g.a();
            if (fnVar == null) {
                this.U = fn.f6704a;
            } else {
                this.U = fnVar;
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aV(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_ROTATE : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_ROTATE);
            aB(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aW(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_SCROLL : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_SCROLL);
            aC(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aX(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_SCROLL_DURING_ROTATE_OR_ZOOM : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_SCROLL_DURING_ROTATE_OR_ZOOM);
            be(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aY(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_TILT : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_TILT);
            aD(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void aZ(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_ZOOM_CONTROLS : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_ZOOM_CONTROLS);
            bf(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void aa(@Nullable com.google.android.libraries.navigation.internal.lq.bf bfVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MARKER_DRAG_LISTENER);
            this.f6433w.j(bfVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void ab(@Nullable com.google.android.libraries.navigation.internal.lq.bh bhVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MY_LOCATION_BUTTON_CLICK_LISTENER);
            this.f6414d.f6695i = bhVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    @Deprecated
    public final void ac(@Nullable com.google.android.libraries.navigation.internal.lq.bj bjVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MY_LOCATION_CHANGE_LISTENER);
            this.f6414d.f6694h = bjVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void ad(@Nullable com.google.android.libraries.navigation.internal.lq.bl blVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MY_LOCATION_CLICK_LISTENER);
            this.f6414d.g(blVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void ae(@Nullable com.google.android.libraries.navigation.internal.lq.bn bnVar) {
        try {
            this.f6417g.a();
            this.f6412b.K(bnVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void af(com.google.android.libraries.navigation.internal.lq.bp bpVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_POLYGON_CLICK_LISTENER);
            this.f6435y.e(bpVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void ag(com.google.android.libraries.navigation.internal.lq.br brVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_POLYLINE_CLICK_LISTENER);
            this.f6435y.f(brVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void ah(int i7, int i8, int i9, int i10) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_VISIBLE_REGION);
            bl(i7, i8, i9, i10);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void ai(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_SET_TRAFFIC_ENABLED : com.google.android.libraries.navigation.internal.aav.b.MAP_SET_TRAFFIC_DISABLED);
            this.W = this.f6412b.T(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void aj(final com.google.android.libraries.navigation.internal.lq.ch chVar, com.google.android.libraries.navigation.internal.lg.l lVar) {
        Object objA;
        if (lVar != null) {
            try {
                objA = com.google.android.libraries.navigation.internal.lg.n.a(lVar);
            } catch (Throwable th) {
                bi.a(th);
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (!(th instanceof Error)) {
                    throw new RuntimeException(th);
                }
                throw ((Error) th);
            }
        } else {
            objA = null;
        }
        final Bitmap bitmap = (Bitmap) objA;
        this.f6418h.c(bitmap == null ? com.google.android.libraries.navigation.internal.aav.b.MAP_SNAPSHOT : com.google.android.libraries.navigation.internal.aav.b.MAP_SNAPSHOT_ALLOCATED_BITMAP);
        new Thread(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.bz
            @Override // java.lang.Runnable
            public final void run() {
                this.f6385a.f6419i.c(bitmap, chVar);
            }
        }, "androidmapsapi-".concat("Snapshot")).start();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void ak() {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_STOP_ANIMATION);
            this.f6411a.s();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final boolean al() {
        try {
            this.f6417g.a();
            return this.Y;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final boolean am() {
        this.f6417g.a();
        return this.f6430t.b();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final boolean an() {
        try {
            this.f6417g.a();
            return this.X;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final boolean ao() {
        try {
            this.f6417g.a();
            return this.f6414d.f6692f;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final boolean ap() {
        try {
            this.f6417g.a();
            return this.W;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final boolean aq(boolean z6) {
        int i7;
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_INDOOR : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_INDOOR);
            if (z6 && (i7 = this.R) != 0 && i7 != 1) {
                com.google.android.libraries.navigation.internal.aad.p.a(5, "Deprecation warning: Indoor is no longer supported on satellite, hybrid and terrain map types. isIndoorEnabled() continues to return the value that has been set via setIndoorEnabled(). By default, setIndoorEnabled is 'true'.", new Object[0]);
            }
            return bm(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:314:0x058e A[Catch: all -> 0x001e, IllegalArgumentException -> 0x0249, ei -> 0x024d, JSONException -> 0x0251, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0251, blocks: (B:17:0x0040, B:18:0x0046, B:20:0x004c, B:312:0x0588, B:314:0x058e, B:24:0x0057, B:27:0x0078, B:185:0x0341, B:186:0x035a, B:187:0x0365, B:142:0x0243, B:149:0x0255, B:150:0x025d, B:151:0x0265, B:152:0x026d, B:153:0x0275, B:154:0x027d, B:155:0x0285, B:156:0x028b, B:157:0x0293, B:158:0x029b, B:159:0x02a3, B:160:0x02ab, B:161:0x02b3, B:162:0x02bb, B:163:0x02c1, B:164:0x02c9, B:165:0x02d1, B:166:0x02d9, B:167:0x02e1, B:168:0x02e6, B:169:0x02ed, B:170:0x02f4, B:171:0x02fb, B:172:0x0302, B:173:0x0309, B:174:0x030e, B:175:0x0313, B:176:0x0318, B:177:0x031d, B:178:0x0322, B:179:0x0327, B:180:0x032c, B:181:0x0331, B:182:0x0336, B:183:0x033b, B:188:0x0366, B:190:0x0372, B:233:0x0404, B:235:0x040a, B:236:0x0414, B:237:0x041f, B:238:0x0420, B:309:0x057b, B:311:0x0581, B:242:0x0433, B:244:0x0439, B:307:0x056a, B:247:0x0445, B:249:0x044b, B:251:0x0451, B:290:0x04e2, B:292:0x04e8, B:294:0x04ee, B:296:0x0502, B:298:0x050a, B:300:0x0512, B:302:0x051a, B:303:0x053f, B:304:0x055d, B:305:0x055e, B:306:0x0569, B:308:0x0575), top: B:339:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:352:0x0593 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final boolean ar(@Nullable MapStyleOptions mapStyleOptions) {
        String string;
        JSONArray jSONArray;
        String string2;
        Iterator<String> itKeys;
        String str;
        String string3;
        int i7;
        String str2;
        int i8;
        Integer numValueOf;
        try {
            this.f6417g.a();
            int i9 = 5;
            int i10 = 0;
            if (this.ab) {
                com.google.android.libraries.navigation.internal.aad.p.a(5, "Map style can't be used for maps with a mapId", new Object[0]);
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_STYLE_WITH_MAP_ID);
                return false;
            }
            int i11 = 1;
            if (mapStyleOptions == null) {
                this.Z = false;
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_STYLE_NULL);
                string = null;
            } else {
                try {
                    String str3 = mapStyleOptions.f3512a;
                    if (com.google.android.libraries.navigation.internal.aad.x.a(str3)) {
                        throw new IllegalArgumentException("JSON parsing error");
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    try {
                        JSONArray jSONArray2 = new JSONArray(str3);
                        int i12 = 0;
                        while (i12 < jSONArray2.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i12);
                            if (jSONObjectOptJSONObject == null) {
                                jSONArray = jSONArray2;
                            } else {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                String strOptString = jSONObjectOptJSONObject.optString("featureType");
                                if (!com.google.android.libraries.navigation.internal.aad.x.a(strOptString)) {
                                    String lowerCase = strOptString.toLowerCase(Locale.getDefault());
                                    switch (lowerCase.hashCode()) {
                                        case -1682541355:
                                            i8 = !lowerCase.equals("landscape.man_made.building") ? -1 : 30;
                                            break;
                                        case -1599092746:
                                            i8 = !lowerCase.equals("transit.station.airport") ? -1 : 26;
                                            break;
                                        case -1505418170:
                                            i8 = !lowerCase.equals("road.highway.controlled_access") ? -1 : 18;
                                            break;
                                        case -1194651664:
                                            i8 = !lowerCase.equals("administrative.province") ? -1 : 3;
                                            break;
                                        case -1133118147:
                                            i8 = !lowerCase.equals("landscape.natural.terrain") ? -1 : 34;
                                            break;
                                        case -1097682670:
                                            i8 = !lowerCase.equals("road.arterial") ? -1 : 19;
                                            break;
                                        case -1067059757:
                                            i8 = !lowerCase.equals("transit") ? -1 : 21;
                                            break;
                                        case -1031736595:
                                            i8 = !lowerCase.equals("poi.medical") ? -1 : 11;
                                            break;
                                        case -180405499:
                                            i8 = !lowerCase.equals("transit.station.ferry") ? -1 : 27;
                                            break;
                                        case -157230378:
                                            i8 = !lowerCase.equals("administrative.country") ? -1 : 2;
                                            break;
                                        case -134269141:
                                            i8 = !lowerCase.equals("transit.station.bus") ? -1 : 25;
                                            break;
                                        case 96673:
                                            i8 = !lowerCase.equals("all") ? -1 : i10;
                                            break;
                                        case 111178:
                                            i8 = !lowerCase.equals(GeocodingCriteria.TYPE_POI) ? -1 : 7;
                                            break;
                                        case 3505952:
                                            i8 = !lowerCase.equals("road") ? -1 : 16;
                                            break;
                                        case 112903447:
                                            i8 = !lowerCase.equals("water") ? -1 : 35;
                                            break;
                                        case 133081159:
                                            i8 = !lowerCase.equals("transit.station.rail") ? -1 : 24;
                                            break;
                                        case 250467976:
                                            i8 = !lowerCase.equals("landscape.man_made.business_corridor") ? -1 : 31;
                                            break;
                                        case 275318680:
                                            i8 = !lowerCase.equals("poi.school") ? -1 : 10;
                                            break;
                                        case 406898958:
                                            i8 = !lowerCase.equals("poi.park") ? -1 : 15;
                                            break;
                                        case 442327069:
                                            i8 = !lowerCase.equals("administrative.land_parcel") ? -1 : 6;
                                            break;
                                        case 684338196:
                                            i8 = !lowerCase.equals("poi.sports_complex") ? -1 : 14;
                                            break;
                                        case 794909067:
                                            i8 = !lowerCase.equals("poi.attraction") ? -1 : 12;
                                            break;
                                        case 886349615:
                                            i8 = !lowerCase.equals("transit.line") ? -1 : 22;
                                            break;
                                        case 1017964746:
                                            i8 = !lowerCase.equals("poi.place_of_worship") ? -1 : 13;
                                            break;
                                        case 1097815061:
                                            i8 = !lowerCase.equals("poi.government") ? -1 : 9;
                                            break;
                                        case 1239794868:
                                            i8 = !lowerCase.equals("landscape.natural.landcover") ? -1 : 33;
                                            break;
                                        case 1255702830:
                                            i8 = !lowerCase.equals("administrative") ? -1 : i11;
                                            break;
                                        case 1353986038:
                                            i8 = !lowerCase.equals("landscape.natural") ? -1 : 32;
                                            break;
                                        case 1383809709:
                                            i8 = !lowerCase.equals("landscape.man_made") ? -1 : 29;
                                            break;
                                        case 1430647483:
                                            i8 = !lowerCase.equals(EasyDriveProp.LANDSCAPE) ? -1 : 28;
                                            break;
                                        case 1474027839:
                                            i8 = !lowerCase.equals("road.highway") ? -1 : 17;
                                            break;
                                        case 1693639203:
                                            i8 = !lowerCase.equals("administrative.locality") ? -1 : 4;
                                            break;
                                        case 1708944334:
                                            i8 = !lowerCase.equals("administrative.neighborhood") ? -1 : i9;
                                            break;
                                        case 1833333533:
                                            i8 = !lowerCase.equals("road.local") ? -1 : 20;
                                            break;
                                        case 2003469337:
                                            i8 = !lowerCase.equals("transit.station") ? -1 : 23;
                                            break;
                                        case 2129785572:
                                            i8 = !lowerCase.equals("poi.business") ? -1 : 8;
                                            break;
                                        default:
                                            i8 = -1;
                                            break;
                                    }
                                    switch (i8) {
                                        case 0:
                                            numValueOf = Integer.valueOf(i10);
                                            break;
                                        case 1:
                                            numValueOf = Integer.valueOf(i11);
                                            break;
                                        case 2:
                                            numValueOf = 17;
                                            break;
                                        case 3:
                                            numValueOf = 18;
                                            break;
                                        case 4:
                                            numValueOf = 19;
                                            break;
                                        case 5:
                                            numValueOf = 20;
                                            break;
                                        case 6:
                                            numValueOf = 21;
                                            break;
                                        case 7:
                                            numValueOf = 2;
                                            break;
                                        case 8:
                                            numValueOf = 33;
                                            break;
                                        case 9:
                                            numValueOf = 34;
                                            break;
                                        case 10:
                                            numValueOf = 35;
                                            break;
                                        case 11:
                                            numValueOf = 36;
                                            break;
                                        case 12:
                                            numValueOf = 37;
                                            break;
                                        case 13:
                                            numValueOf = 38;
                                            break;
                                        case 14:
                                            numValueOf = 39;
                                            break;
                                        case 15:
                                            numValueOf = 40;
                                            break;
                                        case 16:
                                            numValueOf = 3;
                                            break;
                                        case 17:
                                            numValueOf = 49;
                                            break;
                                        case 18:
                                            numValueOf = 785;
                                            break;
                                        case 19:
                                            numValueOf = 50;
                                            break;
                                        case 20:
                                            numValueOf = 51;
                                            break;
                                        case 21:
                                            numValueOf = 4;
                                            break;
                                        case 22:
                                            numValueOf = 65;
                                            break;
                                        case 23:
                                            numValueOf = 66;
                                            break;
                                        case 24:
                                            numValueOf = 1057;
                                            break;
                                        case 25:
                                            numValueOf = 1058;
                                            break;
                                        case 26:
                                            numValueOf = 1059;
                                            break;
                                        case 27:
                                            numValueOf = 1060;
                                            break;
                                        case 28:
                                            numValueOf = Integer.valueOf(i9);
                                            break;
                                        case 29:
                                            numValueOf = 81;
                                            break;
                                        case 30:
                                            numValueOf = 1297;
                                            break;
                                        case 31:
                                            numValueOf = 1299;
                                            break;
                                        case 32:
                                            numValueOf = 82;
                                            break;
                                        case 33:
                                            numValueOf = 1313;
                                            break;
                                        case 34:
                                            numValueOf = 1314;
                                            break;
                                        case 35:
                                            numValueOf = 6;
                                            break;
                                        default:
                                            numValueOf = null;
                                            break;
                                    }
                                    if (numValueOf == null) {
                                        throw new ei("Unknown feature type: ".concat(strOptString));
                                    }
                                    ej.a(stringBuffer2, "s.t:" + numValueOf.intValue(), "|");
                                }
                                String strOptString2 = jSONObjectOptJSONObject.optString("elementType");
                                if (!com.google.android.libraries.navigation.internal.aad.x.a(strOptString2)) {
                                    String lowerCase2 = strOptString2.toLowerCase(Locale.getDefault());
                                    switch (lowerCase2.hashCode()) {
                                        case -2097308289:
                                            i7 = !lowerCase2.equals("geometry.fill") ? -1 : 3;
                                            break;
                                        case -1936384395:
                                            i7 = !lowerCase2.equals("labels.text.fill") ? -1 : 8;
                                            break;
                                        case -1110417409:
                                            i7 = !lowerCase2.equals("labels") ? -1 : 4;
                                            break;
                                        case -791081164:
                                            i7 = !lowerCase2.equals("geometry.stroke") ? -1 : 2;
                                            break;
                                        case -762041686:
                                            i7 = !lowerCase2.equals("labels.text.stroke") ? -1 : 7;
                                            break;
                                        case 96673:
                                            i7 = !lowerCase2.equals("all") ? -1 : i10;
                                            break;
                                        case 913325320:
                                            i7 = !lowerCase2.equals("labels.icon") ? -1 : i9;
                                            break;
                                        case 913655228:
                                            i7 = !lowerCase2.equals("labels.text") ? -1 : 6;
                                            break;
                                        case 1846020210:
                                            i7 = !lowerCase2.equals("geometry") ? -1 : i11;
                                            break;
                                        default:
                                            i7 = -1;
                                            break;
                                    }
                                    switch (i7) {
                                        case 0:
                                            str2 = "";
                                            break;
                                        case 1:
                                            str2 = "g";
                                            break;
                                        case 2:
                                            str2 = "g.s";
                                            break;
                                        case 3:
                                            str2 = "g.f";
                                            break;
                                        case 4:
                                            str2 = "l";
                                            break;
                                        case 5:
                                            str2 = "l.i";
                                            break;
                                        case 6:
                                            str2 = "l.t";
                                            break;
                                        case 7:
                                            str2 = "l.t.s";
                                            break;
                                        case 8:
                                            str2 = "l.t.f";
                                            break;
                                        default:
                                            str2 = null;
                                            break;
                                    }
                                    if (str2 == null) {
                                        throw new ei("Unknown element type: ".concat(strOptString2));
                                    }
                                    if (!str2.isEmpty()) {
                                        ej.a(stringBuffer2, "s.e:".concat(str2), "|");
                                    }
                                }
                                JSONArray jSONArray3 = jSONObjectOptJSONObject.getJSONArray("stylers");
                                StringBuffer stringBuffer3 = new StringBuffer();
                                if (jSONArray3 == null) {
                                    jSONArray = jSONArray2;
                                    string2 = null;
                                } else {
                                    int i13 = i10;
                                    while (i13 < jSONArray3.length()) {
                                        JSONObject jSONObjectOptJSONObject2 = jSONArray3.optJSONObject(i13);
                                        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                String strOptString3 = jSONObjectOptJSONObject2.optString(next);
                                                JSONArray jSONArray4 = jSONArray2;
                                                switch (next.toLowerCase(Locale.getDefault())) {
                                                    case "hue":
                                                        str = com.umeng.analytics.pro.bc.aM;
                                                        break;
                                                    case "saturation":
                                                        str = com.umeng.analytics.pro.bc.aH;
                                                        break;
                                                    case "lightness":
                                                        str = "l";
                                                        break;
                                                    case "gamma":
                                                        str = "g";
                                                        break;
                                                    case "invert_lightness":
                                                        str = "il";
                                                        break;
                                                    case "visibility":
                                                        str = com.umeng.analytics.pro.bc.aK;
                                                        break;
                                                    case "color":
                                                        str = com.umeng.analytics.pro.bc.aL;
                                                        break;
                                                    case "weight":
                                                        str = "w";
                                                        break;
                                                    default:
                                                        str = null;
                                                        break;
                                                }
                                                if (com.google.android.libraries.navigation.internal.aad.x.a(str)) {
                                                    throw new ei("Unknown styler key: ".concat(next));
                                                }
                                                if (!com.google.android.libraries.navigation.internal.aad.x.a(strOptString3)) {
                                                    JSONArray jSONArray5 = jSONArray3;
                                                    String lowerCase3 = strOptString3.trim().toLowerCase(Locale.getDefault());
                                                    if (!lowerCase3.isEmpty() && !lowerCase3.equals("{}") && !lowerCase3.equals(BuildConfig.TRAVIS) && !lowerCase3.equals(DirectionsCriteria.OVERVIEW_FALSE)) {
                                                        ej.a(stringBuffer3, "p." + str + ":" + strOptString3, "|");
                                                        jSONArray2 = jSONArray4;
                                                        jSONArray3 = jSONArray5;
                                                    }
                                                }
                                                throw new ei("Empty or null style value for " + next + ": " + strOptString3);
                                            }
                                        }
                                        i13++;
                                        jSONArray2 = jSONArray2;
                                        jSONArray3 = jSONArray3;
                                    }
                                    jSONArray = jSONArray2;
                                    string2 = stringBuffer3.toString();
                                }
                                if (!com.google.android.libraries.navigation.internal.aad.x.a(string2)) {
                                    ej.a(stringBuffer2, string2, "|");
                                    string3 = stringBuffer2.toString();
                                }
                                if (!com.google.android.libraries.navigation.internal.aad.x.a(string3)) {
                                    ej.a(stringBuffer, string3, ",");
                                }
                                i12++;
                                jSONArray2 = jSONArray;
                                i9 = 5;
                                i10 = 0;
                                i11 = 1;
                            }
                            string3 = null;
                            if (!com.google.android.libraries.navigation.internal.aad.x.a(string3)) {
                                ej.a(stringBuffer, string3, ",");
                            }
                            i12++;
                            jSONArray2 = jSONArray;
                            i9 = 5;
                            i10 = 0;
                            i11 = 1;
                        }
                        string = stringBuffer.toString();
                        this.Z = true;
                        this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_STYLE);
                    } catch (JSONException e7) {
                        throw new IllegalArgumentException("JSON parsing error", e7);
                    }
                } catch (ei e8) {
                    com.google.android.libraries.navigation.internal.aad.p.c("InvalidStyleException: " + e8.getMessage());
                    this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_STYLE_INVALID_STYLE);
                    return false;
                } catch (IllegalArgumentException e9) {
                    com.google.android.libraries.navigation.internal.aad.p.c("Map style parsing failed: " + String.valueOf(e9.getCause()));
                    this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_STYLE_ILLEGAL_ARGUMENT);
                    return false;
                }
            }
            this.f6412b.D(string);
            this.f6415e.a(bb());
            return true;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cp
    public final void as(boolean z6) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cp
    public final void at(boolean z6) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cp
    public final boolean au() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final View av() {
        try {
            return this.C;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Nullable
    public final com.google.android.libraries.navigation.internal.no.i aw() {
        this.f6417g.a();
        return this.f6412b.e().d();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    /* JADX INFO: renamed from: az, reason: merged with bridge method [inline-methods] */
    public final dv m() {
        try {
            this.f6417g.a();
            this.M.e();
            return this.M;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final float b() {
        try {
            this.f6417g.a();
            return this.f6411a.b();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    public final void ba(boolean z6) {
        try {
            this.f6417g.a();
            this.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_ZOOM : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_ZOOM);
            aE(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @VisibleForTesting
    final boolean bb() {
        com.google.android.libraries.navigation.internal.aeo.d.p();
        int i7 = this.R;
        if (i7 == 4 || i7 == 2) {
            return true;
        }
        return this.Z && i7 == 1;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cr
    public final boolean bc() {
        try {
            return this.H;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    @MapColorScheme
    public final int c() {
        try {
            this.f6417g.a();
            return this.f6421k;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final int d() {
        try {
            this.f6417g.a();
            return this.R;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    @Deprecated
    public final Location e() {
        try {
            this.f6417g.a();
            fh fhVar = this.f6414d;
            com.google.android.libraries.navigation.internal.aad.t.b(fhVar.f6692f, "MyLocation layer not enabled");
            return fhVar.f6691e;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lq.cf f() {
        try {
            this.f6417g.a();
            return new ge(this.f6418h, this.f6411a.e());
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lq.cp g() {
        try {
            this.f6417g.a();
            if (this.S == null) {
                this.S = new ch(this);
            }
            return this.S;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final CameraPosition h() {
        try {
            this.f6417g.a();
            return this.f6411a.c();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lr.d i(CircleOptions circleOptions) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ADD_CIRCLE);
            au auVar = new au(circleOptions, this.f6435y, this.f6418h, this.f6417g);
            auVar.f6265a = this.f6436z.f(auVar);
            this.f6435y.a(auVar);
            return auVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    @Nullable
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.lr.f j(FeatureLayerOptions featureLayerOptions) throws RemoteException {
        try {
            this.f6417g.a();
            bo boVar = this.P;
            String featureType = featureLayerOptions.getFeatureType();
            if (!boVar.f6349a.containsKey(featureType)) {
                boVar.f6349a.put(featureType, new bn(featureLayerOptions, boVar.f6352d, boVar.f6351c, boVar.f6350b, boVar.f6353e));
            }
            return (bn) boVar.f6349a.get(featureType);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lr.h k(GroundOverlayOptions groundOverlayOptions) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ADD_GROUND_OVERLAY);
            cq cqVar = new cq(groundOverlayOptions, this.f6435y, this.f6432v, this.f6418h, this.f6417g);
            cqVar.f6447b = this.f6436z.e(cqVar);
            this.f6435y.a(cqVar);
            return cqVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    @Nullable
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.lr.j l() throws RemoteException {
        com.google.android.libraries.navigation.internal.aak.ac acVarC;
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.INDOOR_GET_FOCUSED_BUILDING);
            com.google.android.libraries.navigation.internal.aak.af afVar = this.ag;
            if (afVar == null || (acVarC = afVar.c()) == null) {
                return null;
            }
            return new cs(this.ag, acVarC, this.f6418h);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lr.p n(MarkerOptions markerOptions) {
        try {
            com.google.android.libraries.navigation.internal.vg.e eVar = this.L.f7008l;
            this.f6417g.a();
            if (markerOptions.f3516c == 1) {
                com.google.android.libraries.navigation.internal.aeo.ak.d();
                this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ADD_ADVANCED_MARKER);
                ew ewVarC = this.f6433w.c(markerOptions);
                com.google.android.libraries.navigation.internal.aeo.ak.d();
                return ewVarC;
            }
            com.google.android.libraries.navigation.internal.aeo.ak.d();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ADD_MARKER);
            ew ewVarC2 = this.f6433w.c(markerOptions);
            com.google.android.libraries.navigation.internal.aeo.ak.d();
            return ewVarC2;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lr.t o(PolygonOptions polygonOptions) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ADD_POLYGON);
            ga gaVar = new ga(polygonOptions, this.f6435y, this.f6418h, this.f6417g);
            com.google.android.libraries.navigation.internal.aad.r.a(this.f6412b.j(), "P");
            com.google.android.libraries.navigation.internal.aeo.d.q();
            gaVar.f6744a = this.f6436z.g(gaVar);
            this.f6435y.a(gaVar);
            return gaVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lr.v p(PolylineOptions polylineOptions) {
        try {
            this.f6417g.a();
            if (com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().c()) {
                com.google.android.libraries.navigation.internal.aad.t.c(polylineOptions, "PolygonOptions is null.");
                Iterator<LatLng> it = polylineOptions.getPoints().iterator();
                while (it.hasNext()) {
                    com.google.android.libraries.navigation.internal.aad.t.c(it.next(), "Developer error message cannot be null.");
                }
            }
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ADD_POLYLINE);
            gc gcVar = new gc(polylineOptions, this.f6435y, this.f6432v, this.f6418h, this.f6417g);
            gcVar.f6769a = this.f6436z.h(gcVar);
            this.f6435y.a(gcVar);
            return gcVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final com.google.android.libraries.navigation.internal.lr.z q(TileOverlayOptions tileOverlayOptions) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ADD_TILE_OVERLAY);
            hr hrVar = new hr(tileOverlayOptions, this.f6435y, this.f6418h, this.f6417g);
            hrVar.f6934b = this.f6436z.i(hrVar);
            this.f6435y.a(hrVar);
            return hrVar;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void r(com.google.android.libraries.navigation.internal.lq.at atVar) {
        try {
            this.f6417g.a();
            m().d(atVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void s(com.google.android.libraries.navigation.internal.lg.l lVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ANIMATE_CAMERA);
            this.f6411a.t((ab) com.google.android.libraries.navigation.internal.lg.n.a(lVar), -1, null, this.f6418h);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void t(com.google.android.libraries.navigation.internal.lg.l lVar, com.google.android.libraries.navigation.internal.lq.g gVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ANIMATE_CAMERA_WITH_CALLBACK);
            this.f6411a.t((ab) com.google.android.libraries.navigation.internal.lg.n.a(lVar), -1, gVar, this.f6418h);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void u(com.google.android.libraries.navigation.internal.lg.l lVar, int i7, com.google.android.libraries.navigation.internal.lq.g gVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_ANIMATE_CAMERA_WITH_CALLBACK_AND_CUSTOM_DURATION);
            ab abVar = (ab) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
            com.google.android.libraries.navigation.internal.aad.s.a(i7 > 0, "durationMs must be positive");
            this.f6411a.t(abVar, i7, gVar, this.f6418h);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void v() {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_CLEAR);
            fc fcVar = this.f6433w;
            fcVar.f6668e.a();
            Iterator it = fcVar.f6665b.keySet().iterator();
            while (it.hasNext()) {
                ((ew) it.next()).T();
            }
            fcVar.f6665b.clear();
            fcVar.f6667d.clear();
            fp fpVar = this.f6435y;
            Iterator it2 = fpVar.f6705a.iterator();
            while (it2.hasNext()) {
                ((fo) it2.next()).G();
            }
            fpVar.f6705a.clear();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void w(com.google.android.libraries.navigation.internal.aef.db dbVar, FollowMyLocationOptions followMyLocationOptions) {
        this.f6417g.a();
        com.google.android.libraries.navigation.internal.aad.s.k(this.f6430t, "FollowMyLocationManager method is null.");
        this.f6430t.a(dbVar, followMyLocationOptions);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void x(final com.google.android.libraries.navigation.internal.lq.bb bbVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_SET_ON_MAP_READY_CALLBACK);
            this.E.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.cc
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.libraries.navigation.internal.lq.bb bbVar2 = bbVar;
                    cl clVar = this.f6391a;
                    if (clVar.f6413c) {
                        return;
                    }
                    try {
                        bbVar2.a(clVar);
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
            });
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void y(com.google.android.libraries.navigation.internal.lg.l lVar) {
        try {
            this.f6417g.a();
            this.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.MAP_MOVE_CAMERA);
            this.f6411a.t((ab) com.google.android.libraries.navigation.internal.lg.n.a(lVar), 0, null, this.f6418h);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.k
    public final void z(com.google.android.libraries.navigation.internal.lq.at atVar) {
        try {
            this.f6417g.a();
            m().f6543c.remove(atVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }
}
