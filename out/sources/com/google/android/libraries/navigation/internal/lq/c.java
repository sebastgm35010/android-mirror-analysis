package com.google.android.libraries.navigation.internal.lq;

import android.app.Activity;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import com.google.android.libraries.navigation.internal.aaf.dw;
import com.google.android.libraries.navigation.internal.aaf.dx;
import com.google.android.libraries.navigation.internal.aaf.er;
import com.google.android.libraries.navigation.internal.aaf.ha;
import com.google.android.libraries.navigation.internal.aaf.hb;
import com.google.android.libraries.navigation.internal.aaf.hk;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final b f28459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f28460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Cif f28461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aaf.m f28462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f28463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f28464f;

    public c() {
        b bVar = b.f28458a;
        this.f28464f = true;
        this.f28459a = bVar;
        this.f28460b = false;
        this.f28461c = null;
        this.f28462d = null;
        this.f28463e = null;
    }

    private final Resources h(Context context) {
        return ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 3 ? context.getResources() : this.f28463e;
    }

    private final com.google.android.libraries.navigation.internal.aaf.m i(com.google.android.libraries.navigation.internal.aaf.be beVar) {
        try {
            com.google.android.libraries.navigation.internal.aad.p.a(4, "Google Play services package version: " + beVar.f6308a.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode, new Object[0]);
            if (this.f28462d == null) {
                Context context = beVar.f6308a;
                Cif cif = this.f28461c;
                ct ctVar = ct.f28469b;
                com.google.android.libraries.navigation.internal.vy.b bVar = new com.google.android.libraries.navigation.internal.vy.b(context);
                com.google.android.libraries.navigation.internal.aaf.i iVar = com.google.android.libraries.navigation.internal.aaf.i.f6968a;
                ExecutorService executorService = com.google.android.libraries.navigation.internal.aad.ah.f6073a;
                this.f28462d = com.google.android.libraries.navigation.internal.aaf.m.c(context, cif, ctVar, iVar, null, bVar);
            }
            return this.f28462d;
        } catch (PackageManager.NameNotFoundException e7) {
            throw new IllegalStateException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.i
    public final e a() {
        return new com.google.android.libraries.navigation.internal.aaf.ar();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.i
    public final q b(com.google.android.libraries.navigation.internal.lg.l lVar) {
        com.google.android.libraries.navigation.internal.aad.s.d(this.f28460b, "CreatorImpl not initialized properly.");
        Activity activity = (Activity) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
        com.google.android.libraries.navigation.internal.aaf.be beVar = new com.google.android.libraries.navigation.internal.aaf.be(activity, h(activity));
        return new dx(new dw(beVar.p(), beVar, i(beVar)), beVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.i
    public final s c(com.google.android.libraries.navigation.internal.lg.l lVar, GoogleMapOptions googleMapOptions) {
        com.google.android.libraries.navigation.internal.aad.s.d(this.f28460b, "CreatorImpl not initialized properly.");
        Context context = (Context) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
        com.google.android.libraries.navigation.internal.aaf.be beVar = new com.google.android.libraries.navigation.internal.aaf.be(context, h(context));
        return new er(googleMapOptions, beVar, i(beVar));
    }

    @Override // com.google.android.libraries.navigation.internal.lq.i
    public final cl d(com.google.android.libraries.navigation.internal.lg.l lVar) {
        com.google.android.libraries.navigation.internal.aad.s.d(this.f28460b, "CreatorImpl not initialized properly.");
        com.google.android.libraries.navigation.internal.aaf.be beVar = new com.google.android.libraries.navigation.internal.aaf.be((Activity) com.google.android.libraries.navigation.internal.lg.n.a(lVar), this.f28463e);
        return new hb(new ha(beVar.p(), beVar, i(beVar)), beVar, Build.VERSION.SDK_INT);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.i
    public final cn e(com.google.android.libraries.navigation.internal.lg.l lVar, StreetViewPanoramaOptions streetViewPanoramaOptions) {
        com.google.android.libraries.navigation.internal.aad.s.d(this.f28460b, "CreatorImpl not initialized properly.");
        com.google.android.libraries.navigation.internal.aaf.be beVar = new com.google.android.libraries.navigation.internal.aaf.be((Context) com.google.android.libraries.navigation.internal.lg.n.a(lVar), this.f28463e);
        return new hk(streetViewPanoramaOptions, beVar, i(beVar));
    }

    @Override // com.google.android.libraries.navigation.internal.lq.i
    public final com.google.android.libraries.navigation.internal.lr.b f() {
        return new com.google.android.libraries.navigation.internal.aaf.n();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.i
    public final void g(com.google.android.libraries.navigation.internal.lg.l lVar, int i7) {
        com.google.android.libraries.navigation.internal.aad.p.a(4, com.google.android.libraries.navigation.internal.b.b.b(0, "Google Play services client version: "), new Object[0]);
        this.f28463e = (Resources) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
        this.f28461c = new Cif(0);
        MapsInitializer.a(this);
        this.f28460b = true;
    }
}
