package com.google.android.gms.maps;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.lq.cq;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class ba implements com.google.android.libraries.navigation.internal.lg.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.lq.q f3430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Fragment f3431b;

    public ba(Fragment fragment, com.google.android.libraries.navigation.internal.lq.q qVar) {
        this.f3430a = qVar;
        com.google.android.libraries.navigation.internal.kz.ba.j(fragment);
        this.f3431b = fragment;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            com.google.android.libraries.navigation.internal.lq.q qVar = this.f3430a;
            com.google.android.libraries.navigation.internal.lg.n nVar = new com.google.android.libraries.navigation.internal.lg.n(layoutInflater);
            new com.google.android.libraries.navigation.internal.lg.n(viewGroup);
            com.google.android.libraries.navigation.internal.lg.l lVarL = qVar.l(nVar, bundle2);
            cq.d(bundle2, bundle);
            return (View) com.google.android.libraries.navigation.internal.lg.n.a(lVarL);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void b(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            Bundle arguments = this.f3431b.getArguments();
            if (arguments != null && arguments.containsKey("MapOptions")) {
                cq.f(bundle2, "MapOptions", arguments.getParcelable("MapOptions"));
            }
            this.f3430a.c(bundle2);
            cq.d(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void c() {
        try {
            this.f3430a.d();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void d() {
        try {
            this.f3430a.e();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void e(Activity activity, Bundle bundle, Bundle bundle2) {
        GoogleMapOptions googleMapOptions = (GoogleMapOptions) bundle.getParcelable("MapOptions");
        try {
            Bundle bundle3 = new Bundle();
            cq.d(bundle2, bundle3);
            com.google.android.libraries.navigation.internal.lq.q qVar = this.f3430a;
            new com.google.android.libraries.navigation.internal.lg.n(activity);
            qVar.m(googleMapOptions);
            cq.d(bundle3, bundle2);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void f() {
        try {
            this.f3430a.f();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void g() {
        try {
            this.f3430a.g();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void h() {
        try {
            this.f3430a.h();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void i(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            this.f3430a.i(bundle2);
            cq.d(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void j() {
        try {
            this.f3430a.j();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void k() {
        try {
            this.f3430a.k();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void l(OnMapReadyCallback onMapReadyCallback) {
        try {
            this.f3430a.a(new az(onMapReadyCallback));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
