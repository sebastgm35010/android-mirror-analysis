package com.google.android.libraries.navigation.internal.aak;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.ew;

/* JADX INFO: loaded from: classes4.dex */
public final class co implements com.google.android.libraries.navigation.internal.aal.at {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f7387f = "co";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aal.be f7388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aal.bl f7390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public ew f7391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7392e;

    public co(@NonNull com.google.android.libraries.navigation.internal.aal.be beVar) {
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        this.f7392e = false;
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "uiThreadWorldModelState");
        this.f7388a = beVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f7389b = zVar;
        this.f7390c = null;
        this.f7391d = null;
    }

    @Nullable
    public static final LatLng e(com.google.android.libraries.navigation.internal.aal.aw awVar, double d7, double d8) {
        com.google.android.libraries.navigation.internal.aad.ak akVarG = awVar.g();
        LatLng latLngE = awVar.e(((float) d7) - (akVarG.getWidth() / 2.0f), (((float) d8) - (akVarG.getHeight() / 2.0f)) - 70.0f, false);
        if (latLngE == null && com.google.android.libraries.navigation.internal.aad.p.f(f7387f, 3)) {
            return null;
        }
        return latLngE;
    }

    private final void f(@NonNull ew ewVar, double d7, double d8) {
        cm cmVar = new cm(this, d7, d8);
        this.f7390c.d(cmVar);
        LatLng latLng = cmVar.f7380a;
        if (latLng != null) {
            ewVar.U(latLng);
        }
    }

    public final void a(@NonNull ew ewVar, double d7, double d8) {
        com.google.android.libraries.navigation.internal.aal.be beVar = this.f7388a;
        if (beVar == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.aad.ak akVarK = beVar.k();
        LatLng latLngH = beVar.h(((float) d7) - (akVarK.getWidth() / 2.0f), (((float) d8) - (akVarK.getHeight() / 2.0f)) - 70.0f, false);
        if (latLngH != null) {
            ewVar.U(latLngH);
        } else if (com.google.android.libraries.navigation.internal.aad.p.f(f7387f, 3)) {
            String.valueOf(this.f7388a);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aal.at
    public final boolean b(double d7, double d8) {
        this.f7389b.a();
        if (this.f7391d == null) {
            return false;
        }
        if (this.f7392e) {
            if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
                f(this.f7391d, d7, d8);
            } else {
                a(this.f7391d, d7, d8);
            }
        }
        ew ewVar = this.f7391d;
        ewVar.f6631b.e(ewVar);
        this.f7391d = null;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.at
    public final boolean c(double d7, double d8) {
        this.f7389b.a();
        if (this.f7391d == null) {
            return false;
        }
        this.f7392e = true;
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            f(this.f7391d, d7, d8);
        } else {
            a(this.f7391d, d7, d8);
        }
        ew ewVar = this.f7391d;
        com.google.android.libraries.navigation.internal.lq.bf bfVar = ewVar.f6631b.f6669f;
        if (bfVar != null) {
            try {
                ((com.google.android.gms.maps.a) bfVar).f3307a.onMarkerDrag(new Marker(ewVar));
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.at
    public final void d() {
        this.f7389b.a();
        ew ewVar = this.f7391d;
        if (ewVar == null) {
            return;
        }
        ewVar.f6631b.e(ewVar);
        this.f7391d = null;
    }

    public co(@NonNull com.google.android.libraries.navigation.internal.aal.bl blVar) {
        this.f7392e = false;
        this.f7390c = blVar;
        this.f7388a = null;
        this.f7389b = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        this.f7391d = null;
    }
}
