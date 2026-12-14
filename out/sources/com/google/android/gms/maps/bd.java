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
import com.google.android.libraries.navigation.internal.lq.cl;
import com.google.android.libraries.navigation.internal.lq.cq;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class bd implements com.google.android.libraries.navigation.internal.lg.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f3437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cl f3438b;

    public bd(Fragment fragment, cl clVar) {
        this.f3438b = clVar;
        com.google.android.libraries.navigation.internal.kz.ba.j(fragment);
        this.f3437a = fragment;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            cl clVar = this.f3438b;
            com.google.android.libraries.navigation.internal.lg.n nVar = new com.google.android.libraries.navigation.internal.lg.n(layoutInflater);
            new com.google.android.libraries.navigation.internal.lg.n(viewGroup);
            com.google.android.libraries.navigation.internal.lg.l lVarJ = clVar.j(nVar, bundle2);
            cq.d(bundle2, bundle);
            return (View) com.google.android.libraries.navigation.internal.lg.n.a(lVarJ);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void b(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            Bundle arguments = this.f3437a.getArguments();
            if (arguments != null && arguments.containsKey("StreetViewPanoramaOptions")) {
                cq.f(bundle2, "StreetViewPanoramaOptions", arguments.getParcelable("StreetViewPanoramaOptions"));
            }
            this.f3438b.b(bundle2);
            cq.d(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void c() {
        try {
            this.f3438b.c();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void d() {
        try {
            this.f3438b.d();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void e(Activity activity, Bundle bundle, Bundle bundle2) {
        try {
            Bundle bundle3 = new Bundle();
            cq.d(bundle2, bundle3);
            cl clVar = this.f3438b;
            new com.google.android.libraries.navigation.internal.lg.n(activity);
            clVar.k();
            cq.d(bundle3, bundle2);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void f() {
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void g() {
        try {
            this.f3438b.e();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void h() {
        try {
            this.f3438b.f();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void i(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            this.f3438b.g(bundle2);
            cq.d(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void j() {
        try {
            this.f3438b.h();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void k() {
        try {
            this.f3438b.i();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void l(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
        try {
            this.f3438b.a(new bc(onStreetViewPanoramaReadyCallback));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
