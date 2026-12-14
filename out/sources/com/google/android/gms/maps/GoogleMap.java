package com.google.android.gms.maps;

import android.graphics.Bitmap;
import android.location.Location;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.UiThread;
import com.google.android.gms.maps.model.AdvancedMarker;
import com.google.android.gms.maps.model.AdvancedMarkerOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.FeatureLayer;
import com.google.android.gms.maps.model.FeatureLayerOptions;
import com.google.android.gms.maps.model.FeatureType;
import com.google.android.gms.maps.model.FollowMyLocationOptions;
import com.google.android.gms.maps.model.GroundOverlay;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.IndoorBuilding;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapCapabilities;
import com.google.android.gms.maps.model.MapColorScheme;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.TileOverlay;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.libraries.navigation.internal.aef.db;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class GoogleMap {
    public static final String DEMO_MAP_ID = "demo_map_id";
    public static final int MAP_TYPE_HYBRID = 4;
    public static final int MAP_TYPE_NONE = 0;
    public static final int MAP_TYPE_NORMAL = 1;
    public static final int MAP_TYPE_SATELLITE = 2;

    @Deprecated
    public static final int MAP_TYPE_TERRAIN = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final db[] f3258a = {db.CAMERA_3D, db.CAMERA_2D_NORTH_UP, db.CAMERA_2D_HEADING_UP};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lq.k f3259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MapCapabilities f3260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f3261d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f3262e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UiSettings f3263f;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface CameraPerspective {
        public static final int TILTED = 0;
        public static final int TOP_DOWN_HEADING_UP = 2;
        public static final int TOP_DOWN_NORTH_UP = 1;
    }

    public interface CancelableCallback {
        void onCancel();

        void onFinish();
    }

    public interface InfoWindowAdapter {
        @Nullable
        View getInfoContents(@NonNull Marker marker);

        @Nullable
        View getInfoWindow(@NonNull Marker marker);
    }

    @Deprecated
    public interface OnCameraChangeListener {
        void onCameraChange(CameraPosition cameraPosition);
    }

    public interface OnCameraFollowLocationCallback {
        void onCameraStartedFollowingLocation();

        void onCameraStoppedFollowingLocation();
    }

    public interface OnCameraIdleListener {
        void onCameraIdle();
    }

    public interface OnCameraMoveCanceledListener {
        void onCameraMoveCanceled();
    }

    public interface OnCameraMoveListener {
        void onCameraMove();
    }

    public interface OnCameraMoveStartedListener {
        public static final int REASON_API_ANIMATION = 2;
        public static final int REASON_DEVELOPER_ANIMATION = 3;
        public static final int REASON_GESTURE = 1;

        void onCameraMoveStarted(int i7);
    }

    public interface OnCircleClickListener {
        void onCircleClick(Circle circle);
    }

    public interface OnGroundOverlayClickListener {
        void onGroundOverlayClick(GroundOverlay groundOverlay);
    }

    public interface OnIndoorStateChangeListener {
        void onIndoorBuildingFocused();

        void onIndoorLevelActivated(IndoorBuilding indoorBuilding);
    }

    public interface OnInfoWindowClickListener {
        void onInfoWindowClick(Marker marker);
    }

    public interface OnInfoWindowCloseListener {
        void onInfoWindowClose(Marker marker);
    }

    public interface OnInfoWindowLongClickListener {
        void onInfoWindowLongClick(Marker marker);
    }

    public interface OnMapCapabilitiesChangedListener {
        void onMapCapabilitiesChanged(MapCapabilities mapCapabilities);
    }

    public interface OnMapClickListener {
        void onMapClick(LatLng latLng);
    }

    public interface OnMapLoadedCallback {
        void onMapLoaded();
    }

    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng latLng);
    }

    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker marker);
    }

    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker marker);

        void onMarkerDragEnd(Marker marker);

        void onMarkerDragStart(Marker marker);
    }

    public interface OnMyLocationButtonClickListener {
        boolean onMyLocationButtonClick();
    }

    @Deprecated
    public interface OnMyLocationChangeListener {
        void onMyLocationChange(Location location);
    }

    public interface OnMyLocationClickListener {
        void onMyLocationClick(@NonNull Location location);
    }

    public interface OnPoiClickListener {
        void onPoiClick(PointOfInterest pointOfInterest);
    }

    public interface OnPolygonClickListener {
        void onPolygonClick(Polygon polygon);
    }

    public interface OnPolylineClickListener {
        void onPolylineClick(Polyline polyline);
    }

    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap bitmap);
    }

    public GoogleMap(com.google.android.libraries.navigation.internal.lq.k kVar) {
        com.google.android.libraries.navigation.internal.kz.ba.j(kVar);
        this.f3259b = kVar;
    }

    public final Circle addCircle(CircleOptions circleOptions) {
        try {
            return new Circle(this.f3259b.i(circleOptions));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Nullable
    public final GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) {
        try {
            return new GroundOverlay(this.f3259b.k(groundOverlayOptions));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Nullable
    public final Marker addMarker(MarkerOptions markerOptions) {
        if (markerOptions instanceof AdvancedMarkerOptions) {
            markerOptions.f3516c = 1;
        }
        try {
            com.google.android.libraries.navigation.internal.lr.p pVarN = this.f3259b.n(markerOptions);
            return markerOptions.f3516c == 1 ? new AdvancedMarker(pVarN) : new Marker(pVarN);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void addOnMapCapabilitiesChangedListener(OnMapCapabilitiesChangedListener onMapCapabilitiesChangedListener) {
        try {
            r rVar = new r(onMapCapabilitiesChangedListener);
            this.f3261d.put(onMapCapabilitiesChangedListener, rVar);
            this.f3259b.r(rVar);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final Polygon addPolygon(PolygonOptions polygonOptions) {
        try {
            return new Polygon(this.f3259b.o(polygonOptions));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final Polyline addPolyline(PolylineOptions polylineOptions) {
        try {
            return new Polyline(this.f3259b.p(polylineOptions));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Nullable
    public final TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) {
        try {
            return new TileOverlay(this.f3259b.q(tileOverlayOptions));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void animateCamera(CameraUpdate cameraUpdate) {
        try {
            this.f3259b.s(cameraUpdate.f3256a);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void clear() {
        try {
            this.f3259b.v();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @UiThread
    public void followMyLocation(@CameraPerspective int i7) {
        if (i7 >= 0) {
            db[] dbVarArr = f3258a;
            int length = dbVarArr.length;
            if (i7 < 3) {
                try {
                    this.f3259b.w(dbVarArr[i7], null);
                    return;
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                }
            }
        }
        throw new IllegalArgumentException("Invalid perspective");
    }

    public final CameraPosition getCameraPosition() {
        try {
            CameraPosition cameraPositionH = this.f3259b.h();
            return new CameraPosition(cameraPositionH.target, cameraPositionH.zoom, cameraPositionH.tilt, cameraPositionH.bearing);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public FeatureLayer getFeatureLayer(FeatureLayerOptions featureLayerOptions) {
        String featureType = featureLayerOptions.getFeatureType();
        String datasetId = featureLayerOptions.getDatasetId();
        boolean zEquals = featureType.equals(FeatureType.DATASET);
        FeatureLayer featureLayer = zEquals ? (FeatureLayer) this.f3262e.get(datasetId) : (FeatureLayer) this.f3262e.get(featureType);
        if (featureLayer == null) {
            try {
                featureLayer = new FeatureLayer(this.f3259b.j(featureLayerOptions));
                if (zEquals) {
                    this.f3262e.put(datasetId, featureLayer);
                } else {
                    this.f3262e.put(featureType, featureLayer);
                }
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        return featureLayer;
    }

    @Nullable
    public IndoorBuilding getFocusedBuilding() {
        try {
            com.google.android.libraries.navigation.internal.lr.j jVarL = this.f3259b.l();
            if (jVarL != null) {
                return new IndoorBuilding(jVarL);
            }
            return null;
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public MapCapabilities getMapCapabilities() {
        if (this.f3260c == null) {
            try {
                this.f3260c = new MapCapabilities(this.f3259b.m());
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        return this.f3260c;
    }

    @MapColorScheme
    public int getMapColorScheme() {
        try {
            return this.f3259b.c();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final int getMapType() {
        try {
            return this.f3259b.d();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final float getMaxZoomLevel() {
        try {
            return this.f3259b.a();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final float getMinZoomLevel() {
        try {
            return this.f3259b.b();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Deprecated
    public final Location getMyLocation() {
        try {
            return new Location(this.f3259b.e());
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final Projection getProjection() {
        try {
            return new Projection(this.f3259b.f());
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final UiSettings getUiSettings() {
        if (this.f3263f == null) {
            try {
                this.f3263f = new UiSettings(this.f3259b.g());
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
        return this.f3263f;
    }

    public final boolean isBuildingsEnabled() {
        try {
            return this.f3259b.al();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @UiThread
    public boolean isCameraFollowingMyLocation() {
        try {
            return this.f3259b.am();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final boolean isIndoorEnabled() {
        try {
            return this.f3259b.an();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final boolean isMyLocationEnabled() {
        try {
            return this.f3259b.ao();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final boolean isTrafficEnabled() {
        try {
            return this.f3259b.ap();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void moveCamera(CameraUpdate cameraUpdate) {
        try {
            this.f3259b.y(cameraUpdate.f3256a);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void removeOnMapCapabilitiesChangedListener(OnMapCapabilitiesChangedListener onMapCapabilitiesChangedListener) {
        try {
            if (this.f3261d.containsKey(onMapCapabilitiesChangedListener)) {
                this.f3259b.z((com.google.android.libraries.navigation.internal.lq.at) this.f3261d.get(onMapCapabilitiesChangedListener));
                this.f3261d.remove(onMapCapabilitiesChangedListener);
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void resetMinMaxZoomPreference() {
        try {
            this.f3259b.A();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setBuildingsEnabled(boolean z6) {
        try {
            this.f3259b.B(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setContentDescription(String str) {
        try {
            this.f3259b.C(str);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final boolean setIndoorEnabled(boolean z6) {
        try {
            return this.f3259b.aq(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter) {
        if (infoWindowAdapter == null) {
            try {
                this.f3259b.D(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.D(new e(infoWindowAdapter));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public void setLatLngBoundsForCameraTarget(LatLngBounds latLngBounds) {
        try {
            this.f3259b.E(latLngBounds);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setLocationSource(LocationSource locationSource) {
    }

    public void setMapColorScheme(@MapColorScheme int i7) {
        try {
            this.f3259b.F(i7);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean setMapStyle(@Nullable MapStyleOptions mapStyleOptions) {
        try {
            return this.f3259b.ar(mapStyleOptions);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setMapType(int i7) {
        try {
            this.f3259b.G(i7);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setMaxZoomPreference(float f7) {
        try {
            this.f3259b.H(f7);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setMinZoomPreference(float f7) {
        try {
            this.f3259b.I(f7);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final void setMyLocationEnabled(boolean z6) {
        try {
            this.f3259b.J(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Deprecated
    public final void setOnCameraChangeListener(@Nullable OnCameraChangeListener onCameraChangeListener) {
        if (onCameraChangeListener == null) {
            try {
                this.f3259b.K(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.K(new s(onCameraChangeListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnCameraIdleListener(@Nullable OnCameraIdleListener onCameraIdleListener) {
        if (onCameraIdleListener == null) {
            try {
                this.f3259b.L(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.L(new w(onCameraIdleListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnCameraMoveCanceledListener(@Nullable OnCameraMoveCanceledListener onCameraMoveCanceledListener) {
        if (onCameraMoveCanceledListener == null) {
            try {
                this.f3259b.M(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.M(new v(onCameraMoveCanceledListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnCameraMoveListener(@Nullable OnCameraMoveListener onCameraMoveListener) {
        try {
            if (onCameraMoveListener == null) {
                this.f3259b.N(null);
            } else {
                this.f3259b.N(new u(onCameraMoveListener));
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setOnCameraMoveStartedListener(@Nullable OnCameraMoveStartedListener onCameraMoveStartedListener) {
        try {
            if (onCameraMoveStartedListener == null) {
                this.f3259b.O(null);
            } else {
                this.f3259b.O(new t(onCameraMoveStartedListener));
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setOnCircleClickListener(OnCircleClickListener onCircleClickListener) {
        if (onCircleClickListener == null) {
            try {
                this.f3259b.P(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.P(new l(onCircleClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    @UiThread
    public final void setOnFollowMyLocationCallback(@Nullable OnCameraFollowLocationCallback onCameraFollowLocationCallback) {
        if (onCameraFollowLocationCallback == null) {
            try {
                this.f3259b.Q(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.Q(new q(onCameraFollowLocationCallback));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnGroundOverlayClickListener(OnGroundOverlayClickListener onGroundOverlayClickListener) {
        if (onGroundOverlayClickListener == null) {
            try {
                this.f3259b.R(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.R(new j(onGroundOverlayClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnIndoorStateChangeListener(OnIndoorStateChangeListener onIndoorStateChangeListener) {
        if (onIndoorStateChangeListener == null) {
            try {
                this.f3259b.S(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.S(new k(onIndoorStateChangeListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnInfoWindowClickListener(@Nullable OnInfoWindowClickListener onInfoWindowClickListener) {
        if (onInfoWindowClickListener == null) {
            try {
                this.f3259b.T(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.T(new b(onInfoWindowClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnInfoWindowCloseListener(@Nullable OnInfoWindowCloseListener onInfoWindowCloseListener) {
        if (onInfoWindowCloseListener == null) {
            try {
                this.f3259b.U(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.U(new d(onInfoWindowCloseListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnInfoWindowLongClickListener(@Nullable OnInfoWindowLongClickListener onInfoWindowLongClickListener) {
        if (onInfoWindowLongClickListener == null) {
            try {
                this.f3259b.V(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.V(new c(onInfoWindowLongClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnMapClickListener(@Nullable OnMapClickListener onMapClickListener) {
        if (onMapClickListener == null) {
            try {
                this.f3259b.W(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.W(new x(onMapClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public void setOnMapLoadedCallback(OnMapLoadedCallback onMapLoadedCallback) {
        if (onMapLoadedCallback == null) {
            try {
                this.f3259b.X(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.X(new i(onMapLoadedCallback));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnMapLongClickListener(@Nullable OnMapLongClickListener onMapLongClickListener) {
        if (onMapLongClickListener == null) {
            try {
                this.f3259b.Y(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.Y(new y(onMapLongClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnMarkerClickListener(@Nullable OnMarkerClickListener onMarkerClickListener) {
        if (onMarkerClickListener == null) {
            try {
                this.f3259b.Z(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.Z(new z(onMarkerClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnMarkerDragListener(@Nullable OnMarkerDragListener onMarkerDragListener) {
        if (onMarkerDragListener == null) {
            try {
                this.f3259b.aa(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.aa(new a(onMarkerDragListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnMyLocationButtonClickListener(@Nullable OnMyLocationButtonClickListener onMyLocationButtonClickListener) {
        if (onMyLocationButtonClickListener == null) {
            try {
                this.f3259b.ab(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.ab(new g(onMyLocationButtonClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    @Deprecated
    public final void setOnMyLocationChangeListener(@Nullable OnMyLocationChangeListener onMyLocationChangeListener) {
        if (onMyLocationChangeListener == null) {
            try {
                this.f3259b.ac(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.ac(new f(onMyLocationChangeListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnMyLocationClickListener(@Nullable OnMyLocationClickListener onMyLocationClickListener) {
        if (onMyLocationClickListener == null) {
            try {
                this.f3259b.ad(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.ad(new h(onMyLocationClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnPoiClickListener(OnPoiClickListener onPoiClickListener) {
        if (onPoiClickListener == null) {
            try {
                this.f3259b.ae(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.ae(new p(onPoiClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnPolygonClickListener(OnPolygonClickListener onPolygonClickListener) {
        if (onPolygonClickListener == null) {
            try {
                this.f3259b.af(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.af(new m(onPolygonClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener onPolylineClickListener) {
        if (onPolylineClickListener == null) {
            try {
                this.f3259b.ag(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3259b.ag(new n(onPolylineClickListener));
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }

    public final void setPadding(int i7, int i8, int i9, int i10) {
        try {
            this.f3259b.ah(i7, i8, i9, i10);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void setTrafficEnabled(boolean z6) {
        try {
            this.f3259b.ai(z6);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void snapshot(SnapshotReadyCallback snapshotReadyCallback) {
        snapshot(snapshotReadyCallback, null);
    }

    public final void stopAnimation() {
        try {
            this.f3259b.ak();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void snapshot(SnapshotReadyCallback snapshotReadyCallback, Bitmap bitmap) {
        try {
            this.f3259b.aj(new o(snapshotReadyCallback), bitmap != null ? new com.google.android.libraries.navigation.internal.lg.n(bitmap) : null);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void animateCamera(CameraUpdate cameraUpdate, int i7, CancelableCallback cancelableCallback) {
        try {
            this.f3259b.u(cameraUpdate.f3256a, i7, cancelableCallback == null ? null : new aa(cancelableCallback));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @UiThread
    public void followMyLocation(@CameraPerspective int i7, @NonNull FollowMyLocationOptions followMyLocationOptions) {
        if (i7 >= 0) {
            db[] dbVarArr = f3258a;
            int length = dbVarArr.length;
            if (i7 < 3) {
                try {
                    this.f3259b.w(dbVarArr[i7], followMyLocationOptions);
                    return;
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                }
            }
        }
        throw new IllegalArgumentException("Invalid perspective");
    }

    public final void animateCamera(CameraUpdate cameraUpdate, CancelableCallback cancelableCallback) {
        try {
            this.f3259b.t(cameraUpdate.f3256a, cancelableCallback == null ? null : new aa(cancelableCallback));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
