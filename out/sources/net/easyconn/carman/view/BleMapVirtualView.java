package net.easyconn.carman.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.common.view.TimeView;
import net.easyconn.carman.google.map.view.GoogleBleNaviVirtualView;
import net.easyconn.carman.google.map.view.GoogleMapbleView;
import net.easyconn.carman.mirror.MirrorPalaceGridView;
import net.easyconn.carman.mirror.PalaceGridItemGoogleMap;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapThemeModeUtils;

/* JADX INFO: loaded from: classes8.dex */
public class BleMapVirtualView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GoogleMapbleView f57820b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private GoogleBleNaviVirtualView f57821f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Context f57822g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private CarbitMapView f57823h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private LifecycleView f57824i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Handler f57825j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TimeView f57826k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final Runnable f57827l0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BleMapVirtualView.this.f57821f0 != null) {
                BleMapVirtualView.this.f57821f0.clickFollowMyLocation();
            }
            if (BleMapVirtualView.this.f57820b != null) {
                BleMapVirtualView.this.f57820b.changeTopDown(1);
            }
            BleMapVirtualView.this.f57825j0.postDelayed(this, 3000L);
        }
    }

    public BleMapVirtualView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        GoogleMapbleView googleMapbleView = this.f57820b;
        if (googleMapbleView != null) {
            googleMapbleView.changeMyLocation();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        net.easyconn.carman.common.base.f.b().a();
        setMeasuredDimension(200, 200);
    }

    public void s() throws Throwable {
        removeAllViews();
        GoogleBleNaviVirtualView googleBleNaviVirtualView = this.f57821f0;
        if (googleBleNaviVirtualView != null) {
            googleBleNaviVirtualView.onPause();
            this.f57821f0.onStop();
            this.f57821f0.onDestroy();
            this.f57821f0 = null;
        }
        if (this.f57826k0 != null) {
            this.f57826k0 = null;
        }
        GoogleMapbleView googleMapbleView = this.f57820b;
        if (googleMapbleView != null) {
            googleMapbleView.onPause();
            this.f57820b.onStop();
            this.f57820b.onDestroy();
            this.f57820b = null;
        }
        CarbitMapView carbitMapView = this.f57823h0;
        if (carbitMapView != null) {
            carbitMapView.onPause();
            this.f57823h0.onStop();
            this.f57823h0.onDestroy();
            this.f57823h0 = null;
        }
        Handler handler = this.f57825j0;
        if (handler != null) {
            handler.removeCallbacks(this.f57827l0);
        }
    }

    public void u() throws Throwable {
        L.d("BleMapVirtualView", "showMap: ");
        if ((!MapHelper.isGoogleMap() && MirrorPalaceGridView.d0()) || !PalaceGridItemGoogleMap.isShowGoogleMaps()) {
            L.d("BleMapVirtualView", "showMap: MapBox");
            if (this.f57823h0 != null) {
                return;
            }
            Resources resources = getResources();
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            resources.getConfiguration().uiMode = MapThemeModeUtils.get().isNight() ? 32 : 16;
            resources.updateConfiguration(configuration, displayMetrics);
            CarbitMapView carbitMapView = new CarbitMapView(this.f57822g0, null, true, true);
            this.f57823h0 = carbitMapView;
            carbitMapView.setShowZoomWidget(false);
            this.f57823h0.checkOnlineNavigationMode(null);
            this.f57823h0.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            GoogleMapbleView googleMapbleView = this.f57820b;
            if (googleMapbleView != null) {
                googleMapbleView.onPause();
                this.f57820b.onStop();
            }
            GoogleBleNaviVirtualView googleBleNaviVirtualView = this.f57821f0;
            if (googleBleNaviVirtualView != null) {
                googleBleNaviVirtualView.onPause();
                this.f57821f0.onStop();
            }
            removeAllViews();
            addView(this.f57823h0, new ConstraintLayout.LayoutParams(-1, -1));
            CarbitMapView carbitMapView2 = this.f57823h0;
            if (carbitMapView2 != null) {
                carbitMapView2.onStart();
            }
            GoogleMapbleView googleMapbleView2 = this.f57820b;
            if (googleMapbleView2 != null) {
                googleMapbleView2.onDestroy();
            }
            Handler handler = this.f57825j0;
            if (handler != null) {
                handler.removeCallbacks(this.f57827l0);
            }
            GoogleBleNaviVirtualView googleBleNaviVirtualView2 = this.f57821f0;
            if (googleBleNaviVirtualView2 != null) {
                googleBleNaviVirtualView2.onDestroy();
            }
            this.f57821f0 = null;
            this.f57820b = null;
            return;
        }
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            L.d("BleMapVirtualView", "showMap: googleBleNaviVirtualView");
            if (!f3.b.j().n()) {
                L.d("BleMapVirtualView", "showMap: googleMapVirtualView");
                if (this.f57820b != null) {
                    L.d("BleMapVirtualView", "showMap: googleMapVirtualView != null");
                    return;
                }
                GoogleMapbleView googleMapbleView3 = new GoogleMapbleView(this.f57822g0);
                this.f57820b = googleMapbleView3;
                googleMapbleView3.postDelayed(new Runnable() { // from class: net.easyconn.carman.view.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58191b.t();
                    }
                }, 3000L);
                this.f57820b.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                GoogleBleNaviVirtualView googleBleNaviVirtualView3 = this.f57821f0;
                if (googleBleNaviVirtualView3 != null) {
                    googleBleNaviVirtualView3.onPause();
                    this.f57821f0.onStop();
                }
                CarbitMapView carbitMapView3 = this.f57823h0;
                if (carbitMapView3 != null) {
                    carbitMapView3.onPause();
                    this.f57823h0.onStop();
                }
                removeAllViews();
                addView(this.f57820b, new ConstraintLayout.LayoutParams(-1, -1));
                GoogleMapbleView googleMapbleView4 = this.f57820b;
                if (googleMapbleView4 != null) {
                    googleMapbleView4.onCreate(null);
                    this.f57820b.onResume();
                }
                GoogleBleNaviVirtualView googleBleNaviVirtualView4 = this.f57821f0;
                if (googleBleNaviVirtualView4 != null) {
                    googleBleNaviVirtualView4.onDestroy();
                    this.f57821f0 = null;
                }
                CarbitMapView carbitMapView4 = this.f57823h0;
                if (carbitMapView4 != null) {
                    carbitMapView4.onDestroy();
                }
                this.f57823h0 = null;
                return;
            }
            if (this.f57821f0 != null) {
                L.d("BleMapVirtualView", "showMap: googleBleNaviVirtualView != null");
                return;
            }
            q2.h0.F().B();
            this.f57821f0 = new GoogleBleNaviVirtualView(this.f57822g0);
            GoogleMapbleView googleMapbleView5 = this.f57820b;
            if (googleMapbleView5 != null) {
                googleMapbleView5.onPause();
                this.f57820b.onStop();
            }
            CarbitMapView carbitMapView5 = this.f57823h0;
            if (carbitMapView5 != null) {
                carbitMapView5.onPause();
                this.f57823h0.onStop();
            }
            removeAllViews();
            addView(this.f57821f0, new ConstraintLayout.LayoutParams(-1, -1));
            TimeView timeView = new TimeView(getContext());
            this.f57826k0 = timeView;
            addView(timeView);
            this.f57826k0.setVisibility(8);
            GoogleBleNaviVirtualView googleBleNaviVirtualView5 = this.f57821f0;
            if (googleBleNaviVirtualView5 != null) {
                googleBleNaviVirtualView5.onCreate(null);
                this.f57821f0.onStart();
                this.f57821f0.onResume();
            }
            GoogleMapbleView googleMapbleView6 = this.f57820b;
            if (googleMapbleView6 != null) {
                googleMapbleView6.onDestroy();
                this.f57820b = null;
            }
            CarbitMapView carbitMapView6 = this.f57823h0;
            if (carbitMapView6 != null) {
                carbitMapView6.onDestroy();
            }
            this.f57823h0 = null;
        }
    }

    public BleMapVirtualView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a aVar = new a();
        this.f57827l0 = aVar;
        this.f57822g0 = context;
        LifecycleView lifecycleView = new LifecycleView(context);
        this.f57824i0 = lifecycleView;
        ViewTreeLifecycleOwner.set(this, lifecycleView);
        Handler handler = new Handler(Looper.getMainLooper());
        this.f57825j0 = handler;
        handler.post(aVar);
    }
}
