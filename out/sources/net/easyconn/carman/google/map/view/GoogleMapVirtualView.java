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
import android.widget.TextView;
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
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.jmdns.impl.constants.DNSConstants;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.view.GoogleMapVirtualView;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class GoogleMapVirtualView extends RelativeLayout implements d3.b {
    private static final String IS_SHOW_DIALOG = "IS_SHOW_DIALOG";
    private static final String TAG = "GoogleMapVirtualView";
    private static final Handler mHandle = new Handler(Looper.getMainLooper());
    private Context context;
    private ConstraintLayout ct_root;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private MapView googleMap;
    private final Handler handler;
    private boolean isCheckPermission;
    private boolean isLocationPermissionGranted;
    private boolean isMoto;
    private ImageView iv_direction;
    private ImageView iv_logo;
    private Location lastKnownLocation;
    private g3.f mGoogleMapPresenter;
    private LocationCallback mLocationCallback;
    private LocationSource.OnLocationChangedListener mLocationListener;
    private GoogleMap map;
    private g onLocationChangeCallback;
    private Runnable runnable;
    private final Runnable runnable2;
    private TextView text_confirm;

    public class a extends LocationCallback {
        public a() {
        }

        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationResult(LocationResult locationResult) {
            if (locationResult == null || GoogleMapVirtualView.this.mLocationListener == null) {
                return;
            }
            GoogleMapVirtualView.this.mLocationListener.onLocationChanged(locationResult.getLastLocation());
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.currentTimeMillis();
            GoogleMapVirtualView.this.text_confirm.setText(new SimpleDateFormat("hh:mm:ss:SSS").format(new Date()));
            GoogleMapVirtualView.mHandle.post(this);
        }
    }

    public class c implements LocationSource.OnLocationChangedListener {
        public c() {
        }

        @Override // com.google.android.gms.maps.LocationSource.OnLocationChangedListener
        public void onLocationChanged(Location location) {
            L.d(GoogleMapVirtualView.TAG, "onLocationChangedOnLocationChangedListener: " + location);
        }
    }

    public class d implements NavigationApi.NavigatorListener {
        public d() {
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onError(int i7) {
            L.d(GoogleMapVirtualView.TAG, "onError: " + i7);
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onNavigatorReady(Navigator navigator) {
            if (navigator == null) {
                L.d(GoogleMapVirtualView.TAG, "onNavigatorReady: navigator is null");
                return;
            }
            if (GoogleMapVirtualView.this.getContext() != null) {
                GoogleMapVirtualView.this.getContext().getSharedPreferences("share_data", 0).edit().putBoolean("KEY_MAP_NAVI_API", true).apply();
            }
            L.d(GoogleMapVirtualView.TAG, "onNavigatorReady: ");
            GoogleMapVirtualView.this.handler.removeCallbacks(GoogleMapVirtualView.this.runnable);
        }
    }

    public GoogleMapVirtualView(Context context) {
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

    private void getMapCallback() {
        getMapAsync(new OnMapReadyCallback() { // from class: i3.s
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                this.f47945a.lambda$getMapCallback$7(googleMap);
            }
        });
    }

    private void getNaviApi(Application application) {
        NavigationApi.getNavigator(application, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMapCallback$5(GoogleMap googleMap, Location location) {
        if (location != null) {
            h3.d.f47791l0 = location.getLongitude();
            h3.d.f47790k0 = location.getLatitude();
            if (h3.d.c() != null && this.isLocationPermissionGranted) {
                this.isLocationPermissionGranted = false;
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(h3.d.c(), 4.0f));
                this.map.followMyLocation(1, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
            }
        }
        L.d(TAG, "onMyLocationChange: " + location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMapCallback$6() {
        L.d(TAG, "onMapLoaded: ");
        this.map.setMyLocationEnabled(true);
        this.map.setMapType(1);
        this.map.followMyLocation(f3.b.f47496s, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
        changeTopDown(f3.b.f47496s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMapCallback$7(final GoogleMap googleMap) {
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            this.isCheckPermission = false;
            return;
        }
        googleMap.setOnMyLocationChangeListener(new GoogleMap.OnMyLocationChangeListener() { // from class: i3.p
            @Override // com.google.android.gms.maps.GoogleMap.OnMyLocationChangeListener
            public final void onMyLocationChange(Location location) {
                this.f47937a.lambda$getMapCallback$5(googleMap, location);
            }
        });
        this.mGoogleMapPresenter.d(googleMap);
        this.map = googleMap;
        googleMap.setOnMapLoadedCallback(new GoogleMap.OnMapLoadedCallback() { // from class: i3.q
            @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
            public final void onMapLoaded() {
                this.f47939a.lambda$getMapCallback$6();
            }
        });
        this.map.getUiSettings().setMyLocationButtonEnabled(false);
        this.map.getUiSettings().setCompassEnabled(false);
        this.map.getUiSettings().setMapToolbarEnabled(false);
        if (h3.d.c() != null) {
            this.isLocationPermissionGranted = false;
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(h3.d.c(), 16.0f));
        }
        L.d(TAG, "onMapReady: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        L.d(TAG, "map:" + this.map);
        if (!(getContext() instanceof Activity)) {
            k.a(this.googleMap, Float.valueOf(1.2f));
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
    public /* synthetic */ void lambda$new$4() {
        b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSafeArea$3(int i7, int i8, int i9, int i10) {
        this.ct_root.setPadding(i7, i8, i9, i10);
    }

    @SuppressLint({"MissingPermission"})
    private void startLocationUpdates() {
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setInterval(1000L);
        locationRequestCreate.setFastestInterval(1000L);
        locationRequestCreate.setPriority(100);
        this.fusedLocationProviderClient.requestLocationUpdates(locationRequestCreate, this.mLocationCallback, Looper.getMainLooper());
    }

    @Override // d3.b
    public void changeFollowMyLocation(int i7) {
        changeTopDown(i7);
    }

    public void changeMyLocation() {
        getMapCallback();
        initializeNavigationApi();
    }

    @SuppressLint({"MissingPermission", "UseCompatLoadingForDrawables"})
    public void changeTopDown(int i7) {
        GoogleMap googleMap;
        ImageView imageView;
        Context context;
        int i8;
        if (this.iv_direction == null || (googleMap = this.map) == null) {
            return;
        }
        if (i7 == 0) {
            googleMap.followMyLocation(1, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
            imageView = this.iv_direction;
            context = getContext();
            i8 = R.drawable.theme_ivi_googlemap_ic_northup;
        } else {
            if (1 != i7) {
                return;
            }
            googleMap.followMyLocation(2, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
            imageView = this.iv_direction;
            context = getContext();
            i8 = R.drawable.theme_ivi_googlemap_ic_compass;
        }
        imageView.setImageDrawable(context.getDrawable(i8));
    }

    @Override // d3.b
    public void getLocationPermission() {
        if (this.isCheckPermission) {
            return;
        }
        getMapCallback();
        initializeNavigationApi();
        this.isCheckPermission = true;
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
        return false;
    }

    public final void onCreate(Bundle bundle) {
        L.d(TAG, "onCreate: ");
        this.googleMap.onCreate(bundle);
        this.googleMap.onStart();
    }

    public final void onDestroy() {
        L.d(TAG, "onDestroy: ");
        this.googleMap.onDestroy();
        f3.b.j().w(this);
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
    }

    public final void onStart() {
        L.d(TAG, "onStart: ");
        this.googleMap.onStart();
    }

    public final void onStop() {
        L.d(TAG, "onStop: ");
        this.googleMap.onStop();
    }

    public void setDirectionVisibility(int i7) {
        ImageView imageView = this.iv_direction;
        if (imageView != null) {
            imageView.setVisibility(i7);
        }
    }

    public void setLogoVisibility(int i7) {
        ImageView imageView = this.iv_logo;
        if (imageView != null) {
            imageView.setVisibility(i7);
        }
    }

    public void setSafeArea(final int i7, final int i8, final int i9, final int i10) {
        ConstraintLayout constraintLayout = this.ct_root;
        if (constraintLayout != null) {
            constraintLayout.post(new Runnable() { // from class: i3.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47940b.lambda$setSafeArea$3(i7, i8, i9, i10);
                }
            });
        }
    }

    public GoogleMapVirtualView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GoogleMapVirtualView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public GoogleMapVirtualView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.isLocationPermissionGranted = true;
        Handler handler = new Handler();
        this.handler = handler;
        b bVar = new b();
        this.runnable2 = bVar;
        this.runnable = new Runnable() { // from class: i3.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f47935b.lambda$new$4();
            }
        };
        this.mLocationListener = new c();
        View.inflate(context, R.layout.google_map_virtual_view, this);
        this.context = context;
        this.googleMap = (MapView) findViewById(R.id.map_view);
        this.iv_logo = (ImageView) findViewById(R.id.iv_logo);
        f3.b.j().d(this);
        TextView textView = (TextView) findViewById(R.id.text_confirm);
        this.text_confirm = textView;
        textView.setVisibility(8);
        this.text_confirm.bringToFront();
        if (b3.a.r().g()) {
            this.text_confirm.setVisibility(0);
            mHandle.post(bVar);
        }
        ViewGroup.LayoutParams layoutParams = this.googleMap.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.googleMap.setLayoutParams(layoutParams);
        this.iv_direction = (ImageView) findViewById(R.id.iv_direction);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.ct_root);
        this.ct_root = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: i3.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoogleMapVirtualView.lambda$new$0(view);
            }
        });
        this.googleMap.postDelayed(new Runnable() { // from class: i3.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f47936b.lambda$new$1();
            }
        }, 10L);
        handler.postDelayed(this.runnable, DNSConstants.SERVICE_INFO_TIMEOUT);
        initializeNavigationApi();
        this.fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
        this.mLocationCallback = new a();
        g gVar = new g();
        this.onLocationChangeCallback = gVar;
        gVar.a(new LocationSource.OnLocationChangedListener() { // from class: i3.o
            @Override // com.google.android.gms.maps.LocationSource.OnLocationChangedListener
            public final void onLocationChanged(Location location) {
                GoogleMapVirtualView.lambda$new$2(location);
            }
        });
        this.mGoogleMapPresenter = new g3.f(context, this.ct_root);
        getMapCallback();
    }
}
