package com.google.android.gms.maps;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.lq.cq;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class ag implements com.google.android.libraries.navigation.internal.lg.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f3317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lq.s f3318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f3319c;

    public ag(ViewGroup viewGroup, com.google.android.libraries.navigation.internal.lq.s sVar) {
        this.f3318b = sVar;
        com.google.android.libraries.navigation.internal.kz.ba.j(viewGroup);
        this.f3317a = viewGroup;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        throw new UnsupportedOperationException("onCreateView not allowed on MapViewDelegate");
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void b(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            this.f3318b.c(bundle2);
            cq.d(bundle2, bundle);
            this.f3319c = (View) com.google.android.libraries.navigation.internal.lg.n.a(this.f3318b.a());
            this.f3317a.removeAllViews();
            this.f3317a.addView(this.f3319c);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void c() {
        try {
            this.f3318b.d();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void d() {
        throw new UnsupportedOperationException("onDestroyView not allowed on MapViewDelegate");
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void e(Activity activity, Bundle bundle, Bundle bundle2) {
        throw new UnsupportedOperationException("onInflate not allowed on MapViewDelegate");
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void f() {
        try {
            this.f3318b.e();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void g() {
        try {
            this.f3318b.f();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void h() {
        try {
            this.f3318b.g();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void i(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            this.f3318b.h(bundle2);
            cq.d(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void j() {
        try {
            this.f3318b.i();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void k() {
        try {
            this.f3318b.j();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void l(OnMapReadyCallback onMapReadyCallback) {
        try {
            this.f3318b.b(new af(onMapReadyCallback));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
