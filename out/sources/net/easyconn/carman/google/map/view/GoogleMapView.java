package net.easyconn.carman.google.map.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.LocationSource;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.FollowMyLocationOptions;
import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.Navigator;
import g3.g;
import h3.k;
import javax.jmdns.impl.constants.DNSConstants;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.view.GoogleMapView;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class GoogleMapView extends RelativeLayout {
    private static final String IS_SHOW_DIALOG = "IS_SHOW_DIALOG";
    private static final String TAG = "GoogleMapView";
    private Context context;
    private ConstraintLayout ct_root;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private MapView googleMap;
    private final Handler handler;
    private boolean isLocationPermissionGranted;
    private boolean isMoto;
    private Location lastKnownLocation;
    private g3.f mGoogleMapPresenter;
    private LocationCallback mLocationCallback;
    private LocationSource.OnLocationChangedListener mLocationListener;
    private GoogleMap map;
    private MirrorFollowRootView mirrorFollowRootView;
    private g onLocationChangeCallback;
    private Runnable runnable;

    public class a extends LocationCallback {
        public a() {
        }

        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationResult(LocationResult locationResult) {
            if (locationResult == null || GoogleMapView.this.mLocationListener == null) {
                return;
            }
            GoogleMapView.this.mLocationListener.onLocationChanged(locationResult.getLastLocation());
        }
    }

    public class b implements LocationSource.OnLocationChangedListener {
        public b() {
        }

        @Override // com.google.android.gms.maps.LocationSource.OnLocationChangedListener
        public void onLocationChanged(Location location) {
            L.d(GoogleMapView.TAG, "onLocationChangedOnLocationChangedListener: " + location);
        }
    }

    public class c implements NavigationApi.NavigatorListener {
        public c() {
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onError(int i7) {
            L.d(GoogleMapView.TAG, "onError: " + i7);
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onNavigatorReady(Navigator navigator) {
            if (navigator == null) {
                L.d(GoogleMapView.TAG, "onNavigatorReady: navigator is null");
                return;
            }
            if (GoogleMapView.this.getContext() != null) {
                GoogleMapView.this.getContext().getSharedPreferences("share_data", 0).edit().putBoolean("KEY_MAP_NAVI_API", true).apply();
            }
            L.d(GoogleMapView.TAG, "onNavigatorReady: ");
            if (GoogleMapView.this.mirrorFollowRootView != null) {
                GoogleMapView.this.mirrorFollowRootView.setNavigator(navigator);
            }
            GoogleMapView.this.handler.removeCallbacks(GoogleMapView.this.runnable);
        }
    }

    public GoogleMapView(Context context) {
        this(context, null);
    }

    private void getAllViews(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt instanceof ViewGroup) {
                getAllViews((ViewGroup) childAt);
            } else if ((childAt instanceof ImageView) && "GoogleWatermark".equals(childAt.getTag())) {
                childAt.setVisibility(8);
                return;
            }
        }
    }

    private void getNaviApi(Application application) {
        NavigationApi.getNavigator(application, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        L.d(TAG, "map:" + this.map);
        if (!(getContext() instanceof Activity)) {
            k.a(this.googleMap, Float.valueOf(1.5f));
        }
        getAllViews(this.googleMap);
        if (this.map == null) {
            return;
        }
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            this.map.followMyLocation(1, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$2(Location location) {
        L.d(TAG, "onLocationChanged: " + location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(GoogleMap googleMap, Location location) {
        if (location != null) {
            h3.d.f47791l0 = location.getLongitude();
            h3.d.f47790k0 = location.getLatitude();
            if (h3.d.c() != null && this.isLocationPermissionGranted) {
                this.isLocationPermissionGranted = false;
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(h3.d.c(), 16.0f));
                this.map.followMyLocation(1, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
            }
        }
        L.d(TAG, "onMyLocationChange: " + location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4() {
        L.d(TAG, "onMapLoaded: ");
        this.mirrorFollowRootView.onMapLoaded();
        this.map.setMyLocationEnabled(true);
        this.map.setMapType(1);
        this.map.followMyLocation(1, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(final GoogleMap googleMap) {
        this.mirrorFollowRootView.setGoogleMap(googleMap);
        googleMap.getUiSettings().setMyLocationButtonEnabled(false);
        googleMap.getUiSettings().setCompassEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            f3.b.j().q();
            googleMap.setOnMyLocationChangeListener(new GoogleMap.OnMyLocationChangeListener() { // from class: i3.j
                @Override // com.google.android.gms.maps.GoogleMap.OnMyLocationChangeListener
                public final void onMyLocationChange(Location location) {
                    this.f47932a.lambda$new$3(googleMap, location);
                }
            });
            this.mGoogleMapPresenter.d(googleMap);
            this.map = googleMap;
            googleMap.setOnMapLoadedCallback(new GoogleMap.OnMapLoadedCallback() { // from class: i3.k
                @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
                public final void onMapLoaded() {
                    this.f47934a.lambda$new$4();
                }
            });
            if (h3.d.c() != null) {
                this.isLocationPermissionGranted = false;
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(h3.d.c(), 16.0f));
            }
            L.d(TAG, "onMapReady: ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$6() {
        b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
    }

    @SuppressLint({"MissingPermission"})
    private void startLocationUpdates() {
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setInterval(1000L);
        locationRequestCreate.setFastestInterval(1000L);
        locationRequestCreate.setPriority(100);
        this.fusedLocationProviderClient.requestLocationUpdates(locationRequestCreate, this.mLocationCallback, Looper.getMainLooper());
    }

    public GoogleMap getMap() {
        return this.map;
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        this.googleMap.getMapAsync(onMapReadyCallback);
    }

    public String getPackageName() {
        return this.context.getPackageName();
    }

    public void initializeNavigationApi() {
        MapsInitializer.initialize(getContext());
        getNaviApi(x.a());
    }

    public boolean onBackPressed() {
        MirrorFollowRootView mirrorFollowRootView = this.mirrorFollowRootView;
        if (mirrorFollowRootView != null) {
            return mirrorFollowRootView.onBackPressed();
        }
        return false;
    }

    public final void onCreate(Bundle bundle) {
        L.d(TAG, "onCreate: ");
        this.googleMap.onCreate(bundle);
        this.googleMap.onStart();
    }

    public final void onDestroy() {
        L.d(TAG, "onDestroy: ");
        this.mirrorFollowRootView.onNavigationDestroy();
        this.googleMap.onDestroy();
        this.mirrorFollowRootView.setGoogleMap(null);
        this.mirrorFollowRootView.setNavigator(null);
        this.mirrorFollowRootView.removeAllViews();
        this.mirrorFollowRootView.onDestroy();
        this.mirrorFollowRootView = null;
        FusedLocationProviderClient fusedLocationProviderClient = this.fusedLocationProviderClient;
        if (fusedLocationProviderClient != null) {
            fusedLocationProviderClient.removeLocationUpdates(this.mLocationCallback);
        }
        g3.f fVar = this.mGoogleMapPresenter;
        if (fVar != null) {
            fVar.c();
            this.mGoogleMapPresenter = null;
        }
    }

    public void onItemClick(int i7) {
        MirrorFollowRootView mirrorFollowRootView = this.mirrorFollowRootView;
        if (mirrorFollowRootView != null) {
            mirrorFollowRootView.onItemClick(i7);
        }
    }

    public final void onLowMemory() {
    }

    public final void onPause() {
        L.d(TAG, "onPause: ");
        this.googleMap.onPause();
    }

    public final void onResume() {
        L.d(TAG, "onResume: ");
        this.googleMap.onResume();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        this.googleMap.onSaveInstanceState(bundle);
    }

    public void onSearchClick() {
        MirrorFollowRootView mirrorFollowRootView = this.mirrorFollowRootView;
        if (mirrorFollowRootView != null) {
            mirrorFollowRootView.onSearchClick();
        }
    }

    public final void onStart() {
        L.d(TAG, "onStart: ");
        this.googleMap.onStart();
    }

    public final void onStop() {
        L.d(TAG, "onStop: ");
        this.googleMap.onStop();
    }

    public void setSafeArea(int i7, int i8, int i9, int i10) {
        ConstraintLayout constraintLayout = this.ct_root;
        if (constraintLayout != null) {
            constraintLayout.setPadding(i7, i8, i9, i10);
        }
    }

    public GoogleMapView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GoogleMapView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public GoogleMapView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.isLocationPermissionGranted = true;
        Handler handler = new Handler();
        this.handler = handler;
        this.runnable = new Runnable() { // from class: i3.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f47920b.lambda$new$6();
            }
        };
        this.mLocationListener = new b();
        View.inflate(context, R.layout.google_map_view, this);
        this.context = context;
        MapView mapView = (MapView) findViewById(R.id.map_view);
        this.googleMap = mapView;
        ViewGroup.LayoutParams layoutParams = mapView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.googleMap.setLayoutParams(layoutParams);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.ct_root);
        this.ct_root = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: i3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoogleMapView.lambda$new$0(view);
            }
        });
        this.googleMap.postDelayed(new Runnable() { // from class: i3.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f47927b.lambda$new$1();
            }
        }, 10L);
        handler.postDelayed(this.runnable, DNSConstants.SERVICE_INFO_TIMEOUT);
        initializeNavigationApi();
        this.fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
        this.mLocationCallback = new a();
        this.mirrorFollowRootView = (MirrorFollowRootView) findViewById(R.id.fl_map_view);
        g gVar = new g();
        this.onLocationChangeCallback = gVar;
        gVar.a(new LocationSource.OnLocationChangedListener() { // from class: i3.h
            @Override // com.google.android.gms.maps.LocationSource.OnLocationChangedListener
            public final void onLocationChanged(Location location) {
                GoogleMapView.lambda$new$2(location);
            }
        });
        this.mGoogleMapPresenter = new g3.f(context, this.ct_root);
        getMapAsync(new OnMapReadyCallback() { // from class: i3.i
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                this.f47931a.lambda$new$5(googleMap);
            }
        });
    }
}
