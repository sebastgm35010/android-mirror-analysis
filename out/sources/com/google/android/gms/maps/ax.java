package com.google.android.gms.maps;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.lq.cn;
import com.google.android.libraries.navigation.internal.lq.cq;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class ax implements com.google.android.libraries.navigation.internal.lg.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f3420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cn f3421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f3422c;

    public ax(ViewGroup viewGroup, cn cnVar) {
        this.f3421b = cnVar;
        com.google.android.libraries.navigation.internal.kz.ba.j(viewGroup);
        this.f3420a = viewGroup;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        throw new UnsupportedOperationException("onCreateView not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void b(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            this.f3421b.c(bundle2);
            cq.d(bundle2, bundle);
            this.f3422c = (View) com.google.android.libraries.navigation.internal.lg.n.a(this.f3421b.a());
            this.f3420a.removeAllViews();
            this.f3420a.addView(this.f3422c);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void c() {
        try {
            this.f3421b.d();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void d() {
        throw new UnsupportedOperationException("onDestroyView not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void e(Activity activity, Bundle bundle, Bundle bundle2) {
        throw new UnsupportedOperationException("onInflate not allowed on StreetViewPanoramaViewDelegate");
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void f() {
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void g() {
        try {
            this.f3421b.e();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void h() {
        try {
            this.f3421b.f();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void i(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            cq.d(bundle, bundle2);
            this.f3421b.g(bundle2);
            cq.d(bundle2, bundle);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void j() {
        try {
            this.f3421b.h();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lg.m
    public final void k() {
        try {
            this.f3421b.i();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void l(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
        try {
            this.f3421b.b(new aw(onStreetViewPanoramaReadyCallback));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
