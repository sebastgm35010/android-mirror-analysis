package com.google.android.libraries.navigation;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import androidx.fragment.app.Fragment;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.internal.wf.dq;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SupportNavigationFragment extends Fragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NavigationView f5687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.we.a f5688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private GoogleMapOptions f5689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f5690j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Boolean f5694n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wf.ai f5683c = new com.google.android.libraries.navigation.internal.wf.ai();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dq f5684d = new dq();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ve.h f5685e = new com.google.android.libraries.navigation.internal.ve.h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tf.j f5686f = new com.google.android.libraries.navigation.internal.tf.j(com.google.android.libraries.navigation.internal.uv.c.f37796a);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f5691k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Collection f5692l = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5681a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5682b = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f5693m = new ArrayList();

    private final void a(com.google.android.libraries.navigation.internal.ys.p pVar) {
        com.google.android.libraries.navigation.internal.we.a aVar = this.f5688h;
        if (aVar != null) {
            aVar.b(pVar);
        } else {
            this.f5691k.add(pVar);
        }
    }

    public static SupportNavigationFragment newInstance() {
        try {
            return new SupportNavigationFragment();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void addOnNavigationUiChangedListener(OnNavigationUiChangedListener onNavigationUiChangedListener) throws Throwable {
        try {
            NavigationView navigationView = this.f5687g;
            if (navigationView == null) {
                this.f5693m.add(onNavigationUiChangedListener);
            } else {
                navigationView.addOnNavigationUiChangedListener(onNavigationUiChangedListener);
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
    public void addOnNightModeChangedListener(NavigationView.OnNightModeChangedListener onNightModeChangedListener) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            a(com.google.android.libraries.navigation.internal.ys.p.Cn);
            if (this.f5681a.isEmpty() && onNightModeChangedListener != null) {
                this.f5686f.c(new com.google.android.libraries.navigation.internal.wf.y(new NavigationView.OnNightModeChangedListener() { // from class: com.google.android.libraries.navigation.av
                    @Override // com.google.android.libraries.navigation.NavigationView.OnNightModeChangedListener
                    public final void onNightModeChanged(NightModeChangedEvent nightModeChangedEvent) {
                        Iterator it = this.f5736a.f5681a.iterator();
                        while (it.hasNext()) {
                            ((NavigationView.OnNightModeChangedListener) it.next()).onNightModeChanged(nightModeChangedEvent);
                        }
                    }
                }));
            }
            this.f5681a.add(onNightModeChangedListener);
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
    public void addOnRecenterButtonClickedListener(NavigationView.OnRecenterButtonClickedListener onRecenterButtonClickedListener) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            a(com.google.android.libraries.navigation.internal.ys.p.Co);
            if (this.f5682b.isEmpty() && onRecenterButtonClickedListener != null) {
                this.f5684d.N(new NavigationView.OnRecenterButtonClickedListener() { // from class: com.google.android.libraries.navigation.aw
                    @Override // com.google.android.libraries.navigation.NavigationView.OnRecenterButtonClickedListener
                    public final void onRecenterButtonClick() {
                        Iterator it = this.f5737a.f5682b.iterator();
                        while (it.hasNext()) {
                            ((NavigationView.OnRecenterButtonClickedListener) it.next()).onRecenterButtonClick();
                        }
                    }
                });
            }
            this.f5682b.add(onRecenterButtonClickedListener);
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
    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) throws Throwable {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.G);
            NavigationView navigationView = this.f5687g;
            if (navigationView != null) {
                navigationView.getMapAsync(onMapReadyCallback);
            } else {
                this.f5692l.add(onMapReadyCallback);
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

    public boolean isNavigationUiEnabled() {
        try {
            NavigationView navigationView = this.f5687g;
            return navigationView != null && navigationView.isNavigationUiEnabled();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
            this.f5687g.onConfigurationChanged(configuration);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        try {
            super.onCreateView(layoutInflater, viewGroup, bundle);
            if (this.f5688h == null) {
                this.f5688h = NavApiEnvironmentManager.getOrCreate(getActivity().getApplication()).bk();
                Iterator it = this.f5691k.iterator();
                while (it.hasNext()) {
                    this.f5688h.b((com.google.android.libraries.navigation.internal.ys.p) it.next());
                }
                this.f5691k.clear();
            }
            this.f5688h.b(com.google.android.libraries.navigation.internal.ys.p.aS);
            Bundle arguments = getArguments();
            if (arguments != null && arguments.getParcelable("MapOptions") != null) {
                this.f5689i = (GoogleMapOptions) arguments.getParcelable("MapOptions");
            }
            if (this.f5687g == null) {
                NavigationView navigationView = new NavigationView(getActivity(), null, 0, this.f5683c, this.f5684d, this.f5685e, this.f5686f, this.f5689i);
                this.f5687g = navigationView;
                navigationView.onCreate(bundle);
                Boolean bool = this.f5690j;
                if (bool != null) {
                    setTripProgressBarEnabled(bool.booleanValue());
                }
                Iterator it2 = this.f5692l.iterator();
                while (it2.hasNext()) {
                    this.f5687g.getMapAsync((OnMapReadyCallback) it2.next());
                }
                this.f5692l.clear();
                Iterator it3 = this.f5693m.iterator();
                while (it3.hasNext()) {
                    this.f5687g.addOnNavigationUiChangedListener((OnNavigationUiChangedListener) it3.next());
                }
                this.f5693m.clear();
                Boolean bool2 = this.f5694n;
                if (bool2 != null) {
                    this.f5687g.setNavigationUiEnabled(bool2.booleanValue());
                    this.f5694n = null;
                }
            }
            return this.f5687g;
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        try {
            super.onDestroy();
            NavigationView navigationView = this.f5687g;
            if (navigationView != null) {
                navigationView.onDestroy();
                this.f5687g = null;
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        try {
            super.onDestroyView();
            GoogleMapOptions googleMapOptions = this.f5689i;
            if (googleMapOptions == null || googleMapOptions.getUseViewLifecycleInFragment() == null || !this.f5689i.getUseViewLifecycleInFragment().booleanValue()) {
                return;
            }
            this.f5687g.onDestroy();
            this.f5687g = null;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"NewApi"})
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) throws Throwable {
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
            try {
                super.onInflate(activity, attributeSet, bundle);
                this.f5689i = GoogleMapOptions.createFromAttributes(activity, attributeSet);
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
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

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        try {
            super.onLowMemory();
            NavigationView navigationView = this.f5687g;
            if (navigationView != null) {
                navigationView.onTrimMemory(80);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        try {
            super.onPause();
            this.f5687g.onPause();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        try {
            super.onResume();
            this.f5687g.onResume();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
            NavigationView navigationView = this.f5687g;
            if (navigationView != null) {
                navigationView.onSaveInstanceState(bundle);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        try {
            super.onStart();
            this.f5687g.onStart();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        try {
            super.onStop();
            this.f5687g.onStop();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void removeOnNavigationUiChangedListener(OnNavigationUiChangedListener onNavigationUiChangedListener) throws Throwable {
        try {
            NavigationView navigationView = this.f5687g;
            if (navigationView == null) {
                this.f5693m.remove(onNavigationUiChangedListener);
            } else {
                navigationView.removeOnNavigationUiChangedListener(onNavigationUiChangedListener);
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
    public void removeOnNightModeChangedListener(NavigationView.OnNightModeChangedListener onNightModeChangedListener) {
        try {
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            a(com.google.android.libraries.navigation.internal.ys.p.Q);
            this.f5681a.remove(onNightModeChangedListener);
            if (this.f5681a.isEmpty()) {
                this.f5686f.c(null);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void removeOnRecenterButtonClickedListener(NavigationView.OnRecenterButtonClickedListener onRecenterButtonClickedListener) {
        try {
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            a(com.google.android.libraries.navigation.internal.ys.p.R);
            this.f5682b.remove(onRecenterButtonClickedListener);
            if (this.f5682b.isEmpty()) {
                this.f5684d.N(null);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void setCalloutInfoDisplayModeOverride(NavigationCalloutDisplayMode navigationCalloutDisplayMode) {
        try {
            this.f5687g.setCalloutInfoDisplayModeOverride(navigationCalloutDisplayMode);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void setCalloutInfoFormatOverride(RouteCalloutInfoFormat routeCalloutInfoFormat) {
        try {
            this.f5687g.setCalloutInfoFormatOverride(routeCalloutInfoFormat);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setCustomControl(View view, CustomControlPosition customControlPosition) {
        try {
            this.f5687g.setCustomControl(view, customControlPosition);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setEtaCardEnabled(boolean z6) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.U);
            this.f5684d.L(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void setForceNightMode(int i7) {
        try {
            this.f5686f.b(com.google.android.libraries.navigation.internal.wf.z.a(i7));
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setHeaderEnabled(boolean z6) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.W);
            this.f5684d.M(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setNavigationUiEnabled(boolean z6) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            NavigationView navigationView = this.f5687g;
            if (navigationView == null) {
                this.f5694n = Boolean.valueOf(z6);
            } else {
                navigationView.setNavigationUiEnabled(z6);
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
    public void setRecenterButtonEnabled(boolean z6) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.X);
            this.f5684d.P(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setSpeedLimitIconEnabled(boolean z6) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.Y);
            this.f5684d.R(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setSpeedometerEnabled(boolean z6) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.Z);
            this.f5684d.S(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setSpeedometerUiOptions(SpeedometerUiOptions speedometerUiOptions) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.aa);
            this.f5684d.T(speedometerUiOptions);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setStylingOptions(StylingOptions stylingOptions) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.ab);
            this.f5684d.U(stylingOptions.f5680a);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setTrafficIncidentCardsEnabled(boolean z6) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.ac);
            this.f5685e.a(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setTrafficPromptsEnabled(boolean z6) {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.ad);
            this.f5684d.W(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setTripProgressBarEnabled(boolean z6) throws Throwable {
        try {
            a(com.google.android.libraries.navigation.internal.ys.p.ae);
            NavigationView navigationView = this.f5687g;
            if (navigationView == null) {
                this.f5690j = Boolean.valueOf(z6);
            } else {
                navigationView.setTripProgressBarEnabled(z6);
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
    public void showRouteOverview() {
        try {
            this.f5687g.showRouteOverview();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static SupportNavigationFragment newInstance(GoogleMapOptions googleMapOptions) {
        try {
            SupportNavigationFragment supportNavigationFragment = new SupportNavigationFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("MapOptions", googleMapOptions);
            supportNavigationFragment.setArguments(bundle);
            return supportNavigationFragment;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
