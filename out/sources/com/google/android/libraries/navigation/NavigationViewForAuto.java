package com.google.android.libraries.navigation;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.internal.wf.dq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigationViewForAuto extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NavigationView f5638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f5639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.we.a f5640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5641d;

    public NavigationViewForAuto(Context context) {
        this(context, (AttributeSet) null, (GoogleMapOptions) null);
    }

    private final synchronized void b(com.google.android.libraries.navigation.internal.ys.p pVar) {
        com.google.android.libraries.navigation.internal.we.a aVar = this.f5640c;
        if (aVar != null) {
            aVar.a(pVar);
        } else {
            this.f5641d.add(pVar);
        }
    }

    final synchronized void a(com.google.android.libraries.navigation.internal.we.a aVar) {
        try {
            if (this.f5640c == null && aVar != null) {
                this.f5640c = aVar;
                Iterator it = this.f5641d.iterator();
                while (it.hasNext()) {
                    aVar.a((com.google.android.libraries.navigation.internal.ys.p) it.next());
                }
                this.f5641d.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) throws Throwable {
        try {
            if (!this.f5639b.booleanValue()) {
                throw new UnsupportedOperationException("Adding child views is not supported.");
            }
            super.addView(view);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        try {
            this.f5638a.getMapAsync(onMapReadyCallback);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // android.view.View
    @UiThread
    public void onConfigurationChanged(Configuration configuration) {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.Cp);
            this.f5638a.onConfigurationChanged(configuration);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onCreate(Bundle bundle) throws Throwable {
        try {
            a(NavApiEnvironmentManager.getOrCreate(com.google.android.libraries.navigation.internal.aad.b.a(getContext())).bk());
            b(com.google.android.libraries.navigation.internal.ys.p.Cq);
            this.f5638a.onCreate(bundle);
            this.f5638a.setHeaderEnabled(false);
            this.f5638a.setRecenterButtonEnabled(false);
            this.f5638a.setEtaCardEnabled(false);
            this.f5638a.setSpeedometerEnabled(false);
            NavigationView navigationView = this.f5638a;
            try {
                this.f5639b = Boolean.TRUE;
                addView(navigationView);
            } finally {
                this.f5639b = Boolean.FALSE;
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onDestroy() {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.Cr);
            this.f5638a.onDestroy();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onPause() {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.Cs);
            this.f5638a.onPause();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onResume() {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.Ct);
            this.f5638a.onResume();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onSaveInstanceState(Bundle bundle) {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.Cu);
            this.f5638a.onSaveInstanceState(bundle);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onStart() {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.Cv);
            this.f5638a.onStart();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void onStop() {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.E);
            this.f5638a.onStop();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void onTrimMemory(int i7) {
        try {
            b(com.google.android.libraries.navigation.internal.ys.p.F);
            this.f5638a.onTrimMemory(i7);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public NavigationViewForAuto(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationViewForAuto(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, null);
    }

    public NavigationViewForAuto(Context context, AttributeSet attributeSet, int i7, GoogleMapOptions googleMapOptions) {
        super(context, attributeSet, i7);
        this.f5639b = Boolean.FALSE;
        this.f5641d = new ArrayList();
        dq dqVar = new dq(true);
        GoogleMapOptions googleMapOptions2 = googleMapOptions == null ? new GoogleMapOptions() : googleMapOptions;
        googleMapOptions2.compassEnabled(false);
        this.f5638a = new NavigationView(context, attributeSet, i7, new com.google.android.libraries.navigation.internal.wf.ai(), dqVar, new com.google.android.libraries.navigation.internal.ve.h(), new com.google.android.libraries.navigation.internal.tf.j(com.google.android.libraries.navigation.internal.uv.c.f37796a), googleMapOptions2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7) throws Throwable {
        try {
            if (this.f5639b.booleanValue()) {
                super.addView(view, i7);
                return;
            }
            throw new UnsupportedOperationException("Adding child views is not supported.");
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public NavigationViewForAuto(Context context, AttributeSet attributeSet, GoogleMapOptions googleMapOptions) {
        this(context, attributeSet, 0, googleMapOptions);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, int i8) throws Throwable {
        try {
            if (this.f5639b.booleanValue()) {
                super.addView(view, i7, i8);
                return;
            }
            throw new UnsupportedOperationException("Adding child views is not supported.");
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public NavigationViewForAuto(Context context, GoogleMapOptions googleMapOptions) {
        this(context, (AttributeSet) null, googleMapOptions);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) throws Throwable {
        try {
            if (this.f5639b.booleanValue()) {
                super.addView(view, i7, layoutParams);
                return;
            }
            throw new UnsupportedOperationException("Adding child views is not supported.");
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        try {
            if (this.f5639b.booleanValue()) {
                super.addView(view, layoutParams);
                return;
            }
            throw new UnsupportedOperationException("Adding child views is not supported.");
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }
}
