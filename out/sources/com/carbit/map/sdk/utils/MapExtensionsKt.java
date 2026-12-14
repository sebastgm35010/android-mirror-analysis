package com.carbit.map.sdk.utils;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.blankj.utilcode.util.Utils;
import com.carbit.http.data.interceptor.CarbitInterceptor;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.enums.LayerIconType;
import com.carbit.map.server.MapResourceUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.QueryFeaturesCallback;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.ScreenBox;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.localization.StyleInterfaceExtensionKt;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.FillExtrusionLayer;
import com.mapbox.maps.extension.style.layers.generated.LineLayer;
import com.mapbox.maps.extension.style.layers.generated.LineLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.LineLayerKt;
import com.mapbox.maps.extension.style.layers.generated.RasterLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.RasterLayerKt;
import com.mapbox.maps.extension.style.layers.generated.SkyLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.SkyLayerKt;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayer;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayerKt;
import com.mapbox.maps.extension.style.layers.properties.generated.IconRotationAlignment;
import com.mapbox.maps.extension.style.layers.properties.generated.LineCap;
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin;
import com.mapbox.maps.extension.style.layers.properties.generated.SkyType;
import com.mapbox.maps.extension.style.layers.properties.generated.SymbolPlacement;
import com.mapbox.maps.extension.style.layers.properties.generated.TextAnchor;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.sources.SourceUtils;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSourceKt;
import com.mapbox.maps.extension.style.sources.generated.RasterDemSource;
import com.mapbox.maps.extension.style.sources.generated.RasterDemSourceKt;
import com.mapbox.maps.extension.style.sources.generated.VectorSource;
import com.mapbox.maps.extension.style.sources.generated.VectorSourceKt;
import com.mapbox.maps.extension.style.terrain.generated.Terrain;
import com.mapbox.maps.extension.style.terrain.generated.TerrainUtils;
import com.mapbox.maps.plugin.LocationPuck2D;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.animation.MapAnimationOptions;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentConstants;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentUtils;
import com.mapbox.navigation.ui.utils.internal.extensions.DrawableExKt;
import com.umeng.analytics.pro.bc;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)\u001a\u0016\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010,2\u0006\u0010-\u001a\u00020*\u001a$\u0010.\u001a\u00020/*\u0002002\u0006\u0010-\u001a\u00020*2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020/\u0018\u000102\u001a6\u00103\u001a\u00020/*\u0002002\u0006\u00104\u001a\u0002052\u0006\u0010-\u001a\u00020*2\b\b\u0002\u00106\u001a\u0002072\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020/\u0018\u000102\u001a\u0012\u00108\u001a\u00020/*\u0002092\u0006\u00104\u001a\u000205\u001a\"\u0010:\u001a\u00020/*\u0002092\u0006\u00104\u001a\u0002052\u0006\u0010;\u001a\u00020\u00012\u0006\u0010<\u001a\u00020=\u001a\n\u0010>\u001a\u00020/*\u000209\u001aI\u0010?\u001a\u00020/*\u0002002\u0006\u00104\u001a\u0002052\u0006\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020B2%\b\u0002\u0010C\u001a\u001f\u0012\u0013\u0012\u001109¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020/\u0018\u00010D\u001a\u0012\u0010H\u001a\u00020/*\u0002092\u0006\u00104\u001a\u000205\u001aA\u0010I\u001a\u00020/*\u0002002\u0006\u00104\u001a\u0002052\u0006\u0010J\u001a\u00020B2%\b\u0002\u0010C\u001a\u001f\u0012\u0013\u0012\u001109¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020/\u0018\u00010D\u001a\u0012\u0010K\u001a\u00020/*\u0002092\u0006\u00104\u001a\u000205\u001aG\u0010L\u001a\u00020/*\u0002002\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N0,2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\n\b\u0002\u0010O\u001a\u0004\u0018\u00010P2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020/\u0018\u000102¢\u0006\u0002\u0010Q\u001aZ\u0010R\u001a\u00020/*\u0002002\u0006\u0010S\u001a\u00020N2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010,26\u0010U\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(W\u0012\u0013\u0012\u00110*¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020/0V\u001a\n\u0010X\u001a\u00020/*\u000209\u001a\n\u0010Y\u001a\u00020/*\u000209\u001a\n\u0010Z\u001a\u00020/*\u000209\u001a\n\u0010[\u001a\u00020/*\u000209\u001a\n\u0010\\\u001a\u00020/*\u000209\u001a\n\u0010]\u001a\u00020/*\u000209\u001a\n\u0010^\u001a\u00020/*\u000209\u001a\n\u0010_\u001a\u00020/*\u000209\u001a\n\u0010`\u001a\u00020/*\u000209\u001a\n\u0010a\u001a\u00020/*\u00020b\u001a\n\u0010c\u001a\u00020/*\u00020b\u001a\n\u0010d\u001a\u00020/*\u000209\u001a\n\u0010e\u001a\u00020/*\u000209\u001a\n\u0010f\u001a\u00020/*\u000209\u001a\n\u0010g\u001a\u00020/*\u000209\u001a\u001c\u0010h\u001a\u00020/*\u0002092\u0006\u0010S\u001a\u00020N2\b\b\u0002\u0010i\u001a\u00020B\u001a\u0018\u0010j\u001a\u00020/*\u0002092\f\u0010k\u001a\b\u0012\u0004\u0012\u00020N0)\u001a \u0010l\u001a\u00020/*\u0002092\u0006\u00104\u001a\u0002052\f\u0010m\u001a\b\u0012\u0004\u0012\u00020*0,\u001a,\u0010n\u001a\u00020/*\u0002092\f\u0010m\u001a\b\u0012\u0004\u0012\u00020*0,2\b\b\u0002\u0010o\u001a\u00020B2\b\b\u0002\u0010p\u001a\u000207\u001a\u0018\u0010q\u001a\u00020/*\u0002092\f\u0010m\u001a\b\u0012\u0004\u0012\u00020*0,\u001a,\u0010r\u001a\u00020/*\u0002092\f\u0010m\u001a\b\u0012\u0004\u0012\u00020*0,2\b\b\u0002\u0010o\u001a\u00020B2\b\b\u0002\u0010p\u001a\u000207\u001a\u0012\u0010s\u001a\u00020/*\u0002092\u0006\u0010t\u001a\u00020\u0001\u001a\u0012\u0010u\u001a\u00020/*\u0002092\u0006\u0010v\u001a\u00020w\u001a\u0012\u0010u\u001a\u00020/*\u0002092\u0006\u0010x\u001a\u00020\u0001\u001a\u0018\u0010u\u001a\u00020/*\u0002092\f\u0010m\u001a\b\u0012\u0004\u0012\u00020*0,\u001a\n\u0010y\u001a\u00020/*\u000209\u001a\n\u0010z\u001a\u00020/*\u000209\u001a\u0012\u0010{\u001a\u00020/*\u0002002\u0006\u0010A\u001a\u00020B\u001a\u0019\u0010|\u001a\u00020/*\u0002002\b\u0010}\u001a\u0004\u0018\u00010B¢\u0006\u0002\u0010~\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u007f"}, d2 = {"BUILDING_3D_LAYER", "", "BUILDING_LAYER", "CUSTOM_POINT_LABEL_LAYER", "CUSTOM_POINT_LAYER", "CUSTOM_TRACK_LABEL_LAYER", "CUSTOM_TRACK_LINE_LAYER", "CUSTOM_TRACK_LINE_STORKE_LAYER", "DESTINATION_IMAGE_ID", "DESTINATION_LAYER", "DESTINATION_SOURCE", "MEMBER_AVATAR_LAYER", "MEMBER_DISTANCE_LAYER", "MEMBER_FOLLOW_LAYER", "MEMBER_FOLLOW_SOURCE", "MEMBER_LABEL_LAYER", "MEMBER_LAYER", "MEMBER_SOURCE", "ORIGIN_IMAGE_ID", "POINT_SOURCE", "ROAD_LABEL", "ROUTES_SOURCE", "SKY_LAYER", "TAG", MapExtensionsKt.TERRAIN_SOURCE, "TRACKING_LINE_LAYER", "TRACKING_LINE_STROKE_LAYER", "TRACKING_SOURCE", "TRACK_DESTINATION_IMAGE_ID", "TRACK_LINE_LAYER", "TRACK_LINE_STROKE_LAYER", "TRACK_POINT_LAYER", "TRACK_POINT_SOURCE", "TRACK_SOURCE", "TRAIL_LABEL_LAYER", "TRAIL_LINE2_LAYER", "TRAIL_LINE_LAYER", "TRAIL_LINE_STROKE_LAYER", "TRAIL_SOURCE", "TRAIL_SOURCE_LAYER", "getGeojsonFeatures", "", "Lcom/mapbox/geojson/Feature;", "getOriginAndDestinationFeature", "", "feature", "cameraForPoint", "", "Lcom/mapbox/maps/MapboxMap;", "doNext", "Lkotlin/Function0;", "cameraForTrack", "context", "Landroid/content/Context;", "padding", "", "loadAvatarDefaultImages", "Lcom/mapbox/maps/Style;", "loadAvatarImages", HttpConstants.AVATAR, "bitmap", "Landroid/graphics/Bitmap;", "loadGeojson", "loadMyStyleUri", "styleUri", "is3d", "", "onStyleLoaded", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", TtmlNode.TAG_STYLE, "loadPointImages", "loadStyle", "isOffline", "loadTrackDefaultImages", "moveCameraForCoordinates", "coordinates", "Lcom/mapbox/geojson/Point;", "edgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "(Lcom/mapbox/maps/MapboxMap;Ljava/util/List;Ljava/lang/Double;Lcom/mapbox/maps/EdgeInsets;Lkotlin/jvm/functions/Function0;)V", "onMapClick", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "layerIds", "callback", "Lkotlin/Function2;", "source", "removeBuilding", "removeDefaultTrackRoute", "removeDestination", "removeFollowMemberRoute", "removeMembers", "removePoints", "removeTrackRoutes", "removeTrackingRoute", "removeTrailRoute", "setDefaultLocationType", "Lcom/mapbox/maps/MapView;", "setGroupLocationType", "setupBuildings", "setupSky", "setupTerrain", "setupWeather", "showDestination", "select", "showFollowMemberRoute", PlaceTypes.ROUTE, "showMembers", "features", "showPoints", "visableOnAnyZoom", "opacity", "showTrackOriginAndDestinationPoint", "showTrackRoutes", "showTrackingRoute", "geojson", "showTrail", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "url", "showTrailOffline", "showTrailOnline", "switch3dMode", "switchTraffic", "isTrafficOn", "(Lcom/mapbox/maps/MapboxMap;Ljava/lang/Boolean;)V", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapExtensionsKt {

    @NotNull
    public static final String BUILDING_3D_LAYER = "building-3d";

    @NotNull
    public static final String BUILDING_LAYER = "building";

    @NotNull
    public static final String CUSTOM_POINT_LABEL_LAYER = "custom-point-label";

    @NotNull
    public static final String CUSTOM_POINT_LAYER = "custom-point";

    @NotNull
    public static final String CUSTOM_TRACK_LABEL_LAYER = "custom-track-lable";

    @NotNull
    public static final String CUSTOM_TRACK_LINE_LAYER = "custom-track-line";

    @NotNull
    public static final String CUSTOM_TRACK_LINE_STORKE_LAYER = "custom-track-line-stroke";

    @NotNull
    public static final String DESTINATION_IMAGE_ID = "ic_destination";

    @NotNull
    public static final String DESTINATION_LAYER = "destination-layer";

    @NotNull
    public static final String DESTINATION_SOURCE = "destination_source";

    @NotNull
    public static final String MEMBER_AVATAR_LAYER = "member-avatar-layer";

    @NotNull
    public static final String MEMBER_DISTANCE_LAYER = "member-distance";

    @NotNull
    public static final String MEMBER_FOLLOW_LAYER = "member-follow";

    @NotNull
    public static final String MEMBER_FOLLOW_SOURCE = "member_line_source";

    @NotNull
    public static final String MEMBER_LABEL_LAYER = "member-lable";

    @NotNull
    public static final String MEMBER_LAYER = "member-layer";

    @NotNull
    public static final String MEMBER_SOURCE = "member_source";

    @NotNull
    public static final String ORIGIN_IMAGE_ID = "ic_origin";

    @NotNull
    public static final String POINT_SOURCE = "point_source";

    @NotNull
    public static final String ROAD_LABEL = "road-label";

    @NotNull
    public static final String ROUTES_SOURCE = "routes";

    @NotNull
    public static final String SKY_LAYER = "sky";

    @NotNull
    public static final String TAG = "MapExtensions";

    @NotNull
    public static final String TERRAIN_SOURCE = "TERRAIN_SOURCE";

    @NotNull
    public static final String TRACKING_LINE_LAYER = "tracking-line";

    @NotNull
    public static final String TRACKING_LINE_STROKE_LAYER = "tracking-line-stroke";

    @NotNull
    public static final String TRACKING_SOURCE = "tracking_source";

    @NotNull
    public static final String TRACK_DESTINATION_IMAGE_ID = "ic_track_destination";

    @NotNull
    public static final String TRACK_LINE_LAYER = "track-line";

    @NotNull
    public static final String TRACK_LINE_STROKE_LAYER = "track-line-stroke";

    @NotNull
    public static final String TRACK_POINT_LAYER = "track-point";

    @NotNull
    public static final String TRACK_POINT_SOURCE = "track_point_source";

    @NotNull
    public static final String TRACK_SOURCE = "track_source";

    @NotNull
    public static final String TRAIL_LABEL_LAYER = "trail-label";

    @NotNull
    public static final String TRAIL_LINE2_LAYER = "trail-line2";

    @NotNull
    public static final String TRAIL_LINE_LAYER = "trail-line";

    @NotNull
    public static final String TRAIL_LINE_STROKE_LAYER = "trail-line-stroke";

    @NotNull
    public static final String TRAIL_SOURCE = "trail_source";

    @NotNull
    public static final String TRAIL_SOURCE_LAYER = "trail";

    public static final void cameraForPoint(@NotNull MapboxMap mapboxMap, @NotNull Feature feature, @Nullable final Function0<Unit> function0) {
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(feature, "feature");
        CameraOptions.Builder builder = new CameraOptions.Builder();
        Geometry geometry = feature.geometry();
        if (geometry == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.Point");
        }
        CameraOptions cameraOptions = builder.center((Point) geometry).zoom(Double.valueOf(14.0d)).build();
        if (function0 == null) {
            Intrinsics.i(cameraOptions, "cameraOptions");
            mapboxMap.setCamera(cameraOptions);
        } else {
            Intrinsics.i(cameraOptions, "cameraOptions");
            CameraAnimationsUtils.easeTo(mapboxMap, cameraOptions, new MapAnimationOptions.Builder().duration(200L).animatorListener(new Animator.AnimatorListener() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.cameraForPoint.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@Nullable Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@Nullable Animator animator) {
                    function0.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@Nullable Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@Nullable Animator animator) {
                }
            }).build());
        }
    }

    public static /* synthetic */ void cameraForPoint$default(MapboxMap mapboxMap, Feature feature, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function0 = null;
        }
        cameraForPoint(mapboxMap, feature, function0);
    }

    public static final void cameraForTrack(@NotNull MapboxMap mapboxMap, @NotNull Context context, @NotNull Feature feature, double d7, @Nullable Function0<Unit> function0) {
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(feature, "feature");
        Geometry geometry = feature.geometry();
        if (geometry == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.LineString");
        }
        List<Point> listCoordinates = ((LineString) geometry).coordinates();
        Intrinsics.i(listCoordinates, "feature.geometry() as LineString).coordinates()");
        moveCameraForCoordinates(mapboxMap, listCoordinates, Double.valueOf(d7), null, function0);
    }

    public static /* synthetic */ void cameraForTrack$default(MapboxMap mapboxMap, Context context, Feature feature, double d7, Function0 function0, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            d7 = context.getResources().getDimension(R.dimen.dp_40);
        }
        double d8 = d7;
        if ((i7 & 8) != 0) {
            function0 = null;
        }
        cameraForTrack(mapboxMap, context, feature, d8, function0);
    }

    @Nullable
    public static final List<Feature> getGeojsonFeatures() {
        File[] fileArr;
        File[] fileArrListFiles = new File(MapResourceUtil.getGeojsonFolder$default(MapResourceUtil.INSTANCE, null, 1, null)).listFiles();
        int i7 = 0;
        if (fileArrListFiles == null) {
            fileArr = null;
        } else {
            ArrayList arrayList = new ArrayList();
            int length = fileArrListFiles.length;
            int i8 = 0;
            while (i8 < length) {
                File file = fileArrListFiles[i8];
                i8++;
                String name = file.getName();
                Intrinsics.i(name, "it.name");
                if (m.u(name, ".geojson", false, 2, null)) {
                    arrayList.add(file);
                }
            }
            Object[] array = arrayList.toArray(new File[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            fileArr = (File[]) array;
        }
        if (fileArr == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(fileArr.length);
        int length2 = fileArr.length;
        while (i7 < length2) {
            File it = fileArr[i7];
            i7++;
            Intrinsics.i(it, "it");
            String strC = kotlin.io.c.c(it, null, 1, null);
            L.d(TAG, strC);
            arrayList2.add(Feature.fromJson(strC));
        }
        return CollectionsKt___CollectionsKt.U0(arrayList2);
    }

    @Nullable
    public static final List<Feature> getOriginAndDestinationFeature(@NotNull Feature feature) {
        Intrinsics.j(feature, "feature");
        if (!(feature.geometry() instanceof LineString)) {
            return null;
        }
        Geometry geometry = feature.geometry();
        if (geometry == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.LineString");
        }
        List<Point> listCoordinates = ((LineString) geometry).coordinates();
        Intrinsics.i(listCoordinates, "feature.geometry() as LineString).coordinates()");
        Feature featureFromGeometry = Feature.fromGeometry((Geometry) CollectionsKt___CollectionsKt.g0(listCoordinates));
        featureFromGeometry.addStringProperty("image", ORIGIN_IMAGE_ID);
        Feature featureFromGeometry2 = Feature.fromGeometry((Geometry) CollectionsKt___CollectionsKt.r0(listCoordinates));
        featureFromGeometry2.addStringProperty("image", TRACK_DESTINATION_IMAGE_ID);
        return kotlin.collections.f.n(featureFromGeometry, featureFromGeometry2);
    }

    public static final void loadAvatarDefaultImages(@NotNull Style style, @NotNull Context context) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(context, "context");
        Resources resources = context.getResources();
        ImageUtil imageUtil = ImageUtil.INSTANCE;
        Drawable memberDrawable$default = ImageUtil.getMemberDrawable$default(imageUtil, context, 0, 2, null);
        if (memberDrawable$default != null) {
            style.addImage("member_bg", DrawableExKt.getBitmap(memberDrawable$default));
        }
        Drawable drawable = resources.getDrawable(R.drawable.ic_avatar_default);
        Intrinsics.i(drawable, "resources.getDrawable(R.…awable.ic_avatar_default)");
        style.addImage("member_avatar_default", ImageUtilKt.reSize(DrawableExKt.getBitmap(drawable), resources.getDimensionPixelOffset(R.dimen.dp_22), resources.getDimensionPixelOffset(R.dimen.dp_22)));
        Drawable destinationDrawable = imageUtil.getDestinationDrawable(context);
        if (destinationDrawable == null) {
            return;
        }
        style.addImage(DESTINATION_IMAGE_ID, DrawableExKt.getBitmap(destinationDrawable));
    }

    public static final void loadAvatarImages(@NotNull Style style, @NotNull Context context, @NotNull String avatar, @NotNull Bitmap bitmap) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(avatar, "avatar");
        Intrinsics.j(bitmap, "bitmap");
        L.d(TAG, Intrinsics.s("loadAvatarImages:", avatar));
        Resources resources = context.getResources();
        style.addImage(avatar, ImageUtilKt.reSize(bitmap, resources.getDimensionPixelOffset(R.dimen.dp_22), resources.getDimensionPixelOffset(R.dimen.dp_22)));
    }

    public static final void loadGeojson(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        List<Feature> geojsonFeatures = getGeojsonFeatures();
        if (geojsonFeatures != null) {
            showTrail(style, geojsonFeatures);
        }
    }

    public static final void loadMyStyleUri(@NotNull final MapboxMap mapboxMap, @NotNull final Context context, @NotNull String styleUri, final boolean z6, @Nullable final Function1<? super Style, Unit> function1) {
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(styleUri, "styleUri");
        mapboxMap.loadStyleUri(styleUri, new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.utils.f
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapExtensionsKt.m1757loadMyStyleUri$lambda2(mapboxMap, z6, context, function1, style);
            }
        });
    }

    public static /* synthetic */ void loadMyStyleUri$default(MapboxMap mapboxMap, Context context, String str, boolean z6, Function1 function1, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            function1 = null;
        }
        loadMyStyleUri(mapboxMap, context, str, z6, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadMyStyleUri$lambda-2, reason: not valid java name */
    public static final void m1757loadMyStyleUri$lambda2(MapboxMap this_loadMyStyleUri, boolean z6, Context context, Function1 function1, Style it) {
        Intrinsics.j(this_loadMyStyleUri, "$this_loadMyStyleUri");
        Intrinsics.j(context, "$context");
        Intrinsics.j(it, "it");
        Locale locale = Utils.getApp().getResources().getConfiguration().locale;
        Intrinsics.i(locale, "locale");
        StyleInterfaceExtensionKt.localizeLabels$default(it, locale, null, 2, null);
        switch3dMode(this_loadMyStyleUri, z6);
        loadPointImages(it, context);
        loadTrackDefaultImages(it, context);
        if (function1 == null) {
            return;
        }
        function1.invoke(it);
    }

    public static final void loadPointImages(@NotNull Style style, @NotNull Context context) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(context, "context");
        LayerColorType[] layerColorTypeArrValues = LayerColorType.values();
        int length = layerColorTypeArrValues.length;
        int i7 = 0;
        while (i7 < length) {
            LayerColorType layerColorType = layerColorTypeArrValues[i7];
            int i8 = i7 + 1;
            LayerIconType[] layerIconTypeArrValues = LayerIconType.values();
            int length2 = layerIconTypeArrValues.length;
            int i9 = 0;
            while (i9 < length2) {
                LayerIconType layerIconType = layerIconTypeArrValues[i9];
                int i10 = i9 + 1;
                int i11 = length2;
                Drawable pointDrawable$default = ImageUtil.getPointDrawable$default(ImageUtil.INSTANCE, context, layerColorType, layerIconType, 0, false, 24, null);
                if (pointDrawable$default != null) {
                    style.addImage(Intrinsics.s(layerColorType.name(), layerIconType.name()), DrawableExKt.getBitmap(pointDrawable$default));
                }
                i9 = i10;
                length2 = i11;
            }
            i7 = i8;
        }
    }

    public static final void loadStyle(@NotNull MapboxMap mapboxMap, @NotNull Context context, boolean z6, @Nullable Function1<? super Style, Unit> function1) throws Throwable {
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(context, "context");
        if (z6) {
            MapSettingUtilKt.loadOfflineStyle$default(mapboxMap, context, null, function1, 2, null);
        } else {
            MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
            MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapSettingUtil.getMapStyle(), false, mapSettingUtil.getSkinType(), function1);
        }
    }

    public static /* synthetic */ void loadStyle$default(MapboxMap mapboxMap, Context context, boolean z6, Function1 function1, int i7, Object obj) throws Throwable {
        if ((i7 & 4) != 0) {
            function1 = null;
        }
        loadStyle(mapboxMap, context, z6, function1);
    }

    public static final void loadTrackDefaultImages(@NotNull Style style, @NotNull Context context) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(context, "context");
        ImageUtil imageUtil = ImageUtil.INSTANCE;
        Drawable originDrawable = imageUtil.getOriginDrawable(context);
        if (originDrawable != null) {
            style.addImage(ORIGIN_IMAGE_ID, DrawableExKt.getBitmap(originDrawable));
        }
        Drawable flagDrawable = imageUtil.getFlagDrawable(context);
        if (flagDrawable == null) {
            return;
        }
        style.addImage(TRACK_DESTINATION_IMAGE_ID, DrawableExKt.getBitmap(flagDrawable));
    }

    public static final void moveCameraForCoordinates(@NotNull MapboxMap mapboxMap, @NotNull List<Point> coordinates, @Nullable Double d7, @Nullable EdgeInsets edgeInsets, @Nullable final Function0<Unit> function0) {
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(coordinates, "coordinates");
        EdgeInsets edgeInsets2 = (edgeInsets != null || d7 == null) ? edgeInsets : new EdgeInsets(d7.doubleValue(), d7.doubleValue(), d7.doubleValue(), d7.doubleValue());
        try {
            CameraOptions cameraOptionsCameraForCoordinates$default = edgeInsets2 == null ? MapCameraManagerDelegate.DefaultImpls.cameraForCoordinates$default(mapboxMap, coordinates, null, null, null, 14, null) : MapCameraManagerDelegate.DefaultImpls.cameraForCoordinates$default(mapboxMap, coordinates, edgeInsets2, null, null, 12, null);
            StringBuilder sb = new StringBuilder();
            sb.append("form:");
            sb.append(((Point) CollectionsKt___CollectionsKt.g0(coordinates)).coordinates());
            sb.append(' ');
            sb.append(((Point) CollectionsKt___CollectionsKt.r0(coordinates)).coordinates());
            sb.append(" camera:");
            Point center = cameraOptionsCameraForCoordinates$default.getCenter();
            sb.append(center == null ? null : center.coordinates());
            sb.append(" zoom:");
            sb.append(cameraOptionsCameraForCoordinates$default.getZoom());
            L.d(TAG, sb.toString());
            if (function0 == null) {
                mapboxMap.setCamera(cameraOptionsCameraForCoordinates$default);
            } else {
                CameraAnimationsUtils.easeTo(mapboxMap, cameraOptionsCameraForCoordinates$default, new MapAnimationOptions.Builder().duration(200L).animatorListener(new Animator.AnimatorListener() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.moveCameraForCoordinates.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(@Nullable Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(@Nullable Animator animator) {
                        function0.invoke();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(@Nullable Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(@Nullable Animator animator) {
                    }
                }).build());
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public static /* synthetic */ void moveCameraForCoordinates$default(MapboxMap mapboxMap, List list, Double d7, EdgeInsets edgeInsets, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            d7 = null;
        }
        if ((i7 & 4) != 0) {
            edgeInsets = null;
        }
        if ((i7 & 8) != 0) {
            function0 = null;
        }
        moveCameraForCoordinates(mapboxMap, list, d7, edgeInsets, function0);
    }

    public static final void onMapClick(@NotNull MapboxMap mapboxMap, @NotNull Point point, @Nullable List<String> list, @NotNull final Function2<? super String, ? super Feature, Unit> callback) {
        Intrinsics.j(mapboxMap, "<this>");
        Intrinsics.j(point, "point");
        Intrinsics.j(callback, "callback");
        L.d("queryRenderedFeatures", Intrinsics.s("click ", point.toJson()));
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap.pixelForCoordinate(point);
        double d7 = 25;
        mapboxMap.queryRenderedFeatures(new RenderedQueryGeometry(new ScreenBox(new ScreenCoordinate(screenCoordinatePixelForCoordinate.getX() - d7, screenCoordinatePixelForCoordinate.getY() - d7), new ScreenCoordinate(screenCoordinatePixelForCoordinate.getX() + d7, screenCoordinatePixelForCoordinate.getY() + d7))), new RenderedQueryOptions(list, null), new QueryFeaturesCallback() { // from class: com.carbit.map.sdk.utils.d
            @Override // com.mapbox.maps.QueryFeaturesCallback
            public final void run(Expected expected) {
                MapExtensionsKt.m1758onMapClick$lambda7(callback, expected);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMapClick$lambda-7, reason: not valid java name */
    public static final void m1758onMapClick$lambda7(Function2 callback, Expected expected) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(expected, "expected");
        try {
            Object value = expected.getValue();
            Intrinsics.g(value);
            Intrinsics.i(value, "expected.value!!");
            List list = (List) value;
            List list2 = list.isEmpty() ^ true ? list : null;
            if (list2 == null) {
                return;
            }
            int i7 = 0;
            for (Object obj : list2) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.f.u();
                }
                QueriedFeature queriedFeature = (QueriedFeature) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(i8);
                sb.append(".source:");
                sb.append(queriedFeature.getSource());
                sb.append(" sourceLayer:");
                sb.append((Object) queriedFeature.getSourceLayer());
                sb.append(" type:");
                Geometry geometry = queriedFeature.getFeature().geometry();
                sb.append((Object) (geometry == null ? null : geometry.type()));
                sb.append(" properties:");
                sb.append(queriedFeature.getFeature().properties());
                L.d("queryRenderedFeatures", sb.toString());
                i7 = i8;
            }
            QueriedFeature queriedFeature2 = (QueriedFeature) CollectionsKt___CollectionsKt.g0(list);
            Feature feature = queriedFeature2.getFeature();
            Intrinsics.i(feature, "queriedFeature.feature");
            String source = queriedFeature2.getSource();
            Intrinsics.i(source, "queriedFeature.source");
            callback.invoke(source, feature);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public static final void removeBuilding(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(BUILDING_LAYER)) {
            style.removeStyleLayer(BUILDING_LAYER);
        }
        if (style.styleLayerExists(BUILDING_3D_LAYER)) {
            style.removeStyleLayer(BUILDING_3D_LAYER);
        }
    }

    public static final void removeDefaultTrackRoute(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(TRACK_LINE_LAYER)) {
            style.removeStyleLayer(TRACK_LINE_LAYER);
        }
        if (style.styleLayerExists(TRACK_LINE_STROKE_LAYER)) {
            style.removeStyleLayer(TRACK_LINE_STROKE_LAYER);
        }
    }

    public static final void removeDestination(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(DESTINATION_LAYER)) {
            style.removeStyleLayer(DESTINATION_LAYER);
        }
        if (style.styleSourceExists(DESTINATION_SOURCE)) {
            style.removeStyleSource(DESTINATION_SOURCE);
        }
    }

    public static final void removeFollowMemberRoute(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(MEMBER_FOLLOW_LAYER)) {
            style.removeStyleLayer(MEMBER_FOLLOW_LAYER);
        }
        if (style.styleSourceExists(MEMBER_FOLLOW_SOURCE)) {
            style.removeStyleSource(MEMBER_FOLLOW_SOURCE);
        }
    }

    public static final void removeMembers(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(MEMBER_LAYER)) {
            style.removeStyleLayer(MEMBER_LAYER);
        }
        if (style.styleLayerExists(MEMBER_AVATAR_LAYER)) {
            style.removeStyleLayer(MEMBER_AVATAR_LAYER);
        }
        if (style.styleLayerExists(MEMBER_LABEL_LAYER)) {
            style.removeStyleLayer(MEMBER_LABEL_LAYER);
        }
        if (style.styleLayerExists(MEMBER_DISTANCE_LAYER)) {
            style.removeStyleLayer(MEMBER_DISTANCE_LAYER);
        }
        if (style.styleSourceExists(MEMBER_SOURCE)) {
            style.removeStyleSource(MEMBER_SOURCE);
        }
    }

    public static final void removePoints(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(CUSTOM_POINT_LAYER)) {
            style.removeStyleLayer(CUSTOM_POINT_LAYER);
        }
        if (style.styleLayerExists(CUSTOM_POINT_LABEL_LAYER)) {
            style.removeStyleLayer(CUSTOM_POINT_LABEL_LAYER);
        }
        if (style.styleSourceExists(POINT_SOURCE)) {
            style.removeStyleSource(POINT_SOURCE);
        }
    }

    public static final void removeTrackRoutes(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(CUSTOM_TRACK_LINE_LAYER)) {
            style.removeStyleLayer(CUSTOM_TRACK_LINE_LAYER);
        }
        if (style.styleLayerExists(CUSTOM_TRACK_LABEL_LAYER)) {
            style.removeStyleLayer(CUSTOM_TRACK_LABEL_LAYER);
        }
        if (style.styleSourceExists(TRACK_SOURCE)) {
            style.removeStyleSource(TRACK_SOURCE);
        }
        if (style.styleLayerExists(TRACK_POINT_LAYER)) {
            style.removeStyleLayer(TRACK_POINT_LAYER);
        }
        if (style.styleSourceExists(TRACK_POINT_SOURCE)) {
            style.removeStyleSource(TRACK_POINT_SOURCE);
        }
    }

    public static final void removeTrackingRoute(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(TRACKING_LINE_LAYER)) {
            style.removeStyleLayer(TRACKING_LINE_LAYER);
        }
        if (style.styleLayerExists(TRACKING_LINE_STROKE_LAYER)) {
            style.removeStyleLayer(TRACKING_LINE_STROKE_LAYER);
        }
        if (style.styleSourceExists(TRACKING_SOURCE)) {
            style.removeStyleSource(TRACKING_SOURCE);
        }
    }

    public static final void removeTrailRoute(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        if (style.styleLayerExists(TRAIL_LINE_LAYER)) {
            style.removeStyleLayer(TRAIL_LINE_LAYER);
        }
        if (style.styleLayerExists(TRAIL_LINE_STROKE_LAYER)) {
            style.removeStyleLayer(TRAIL_LINE_STROKE_LAYER);
        }
        if (style.styleLayerExists(TRAIL_LABEL_LAYER)) {
            style.removeStyleLayer(TRAIL_LABEL_LAYER);
        }
        if (style.styleLayerExists(TRAIL_LINE_STROKE_LAYER)) {
            style.removeStyleLayer(TRAIL_LINE_STROKE_LAYER);
        }
    }

    public static final void setDefaultLocationType(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "<this>");
        int dimensionPixelSize = mapView.getContext().getResources().getDimensionPixelSize(R.dimen.dp_75);
        LocationComponentPlugin locationComponent = LocationComponentUtils.getLocationComponent(mapView);
        ImageUtil imageUtil = ImageUtil.INSTANCE;
        Context context = mapView.getContext();
        Intrinsics.i(context, "context");
        locationComponent.setLocationPuck(new LocationPuck2D(null, imageUtil.getVectorDrawable(context, R.drawable.navigation_puck_icon, dimensionPixelSize, dimensionPixelSize), null, null, 0.0f, 29, null));
    }

    public static final void setGroupLocationType(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "<this>");
        LocationComponentPlugin locationComponent = LocationComponentUtils.getLocationComponent(mapView);
        ImageUtil imageUtil = ImageUtil.INSTANCE;
        Context context = mapView.getContext();
        Intrinsics.i(context, "context");
        locationComponent.setLocationPuck(new LocationPuck2D(null, ImageUtil.getLocationDrawable$default(imageUtil, context, LayerColorType.BLUE, 0, 4, null), null, null, 0.0f, 29, null));
    }

    public static final void setupBuildings(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        FillExtrusionLayer fillExtrusionLayer = new FillExtrusionLayer(BUILDING_3D_LAYER, "composite");
        fillExtrusionLayer.sourceLayer(BUILDING_LAYER);
        Expression.Companion companion = Expression.INSTANCE;
        fillExtrusionLayer.filter(companion.eq(companion.get("extrude"), companion.literal("true")));
        fillExtrusionLayer.minZoom(14.0d);
        fillExtrusionLayer.fillExtrusionOpacity(0.6d);
        fillExtrusionLayer.fillExtrusionColor(Color.parseColor("#aaaaaa"));
        fillExtrusionLayer.fillExtrusionHeight(companion.get("height"));
        fillExtrusionLayer.fillExtrusionBase(companion.get("min_height"));
        LayerUtils.addLayer(style, fillExtrusionLayer);
    }

    public static final void setupSky(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        LayerUtils.addLayer(style, SkyLayerKt.skyLayer(SKY_LAYER, new Function1<SkyLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$setupSky$skyLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SkyLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SkyLayerDsl skyLayer) {
                Intrinsics.j(skyLayer, "$this$skyLayer");
                skyLayer.skyType(SkyType.ATMOSPHERE);
                skyLayer.skyAtmosphereSun(kotlin.collections.f.n(Double.valueOf(-50.0d), Double.valueOf(90.2d)));
            }
        }));
    }

    public static final void setupTerrain(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        SourceUtils.addSource(style, RasterDemSourceKt.rasterDemSource(TERRAIN_SOURCE, new Function1<RasterDemSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$setupTerrain$terrainSource$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RasterDemSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull RasterDemSource.Builder rasterDemSource) {
                Intrinsics.j(rasterDemSource, "$this$rasterDemSource");
                rasterDemSource.url("mapbox://mapbox.mapbox-terrain-dem-v1");
                rasterDemSource.tileSize(514L);
            }
        }));
        TerrainUtils.setTerrain(style, new Terrain(TERRAIN_SOURCE).exaggeration(1.5d));
    }

    public static final void setupWeather(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        final String str = "29244201b19a4508a44201b19ad508c1";
        SourceUtils.addSource(style, RasterDemSourceKt.rasterDemSource("twcRadar", new Function1<RasterDemSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$setupWeather$weatherSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RasterDemSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull RasterDemSource.Builder rasterDemSource) {
                Intrinsics.j(rasterDemSource, "$this$rasterDemSource");
                rasterDemSource.tiles(kotlin.collections.e.e(Intrinsics.s("https://api.weather.com/v3/TileServer/tile/radar?xyz={x}:{y}:{z}&apiKey=", str)));
                rasterDemSource.tileSize(256L);
            }
        }));
        LayerUtils.addLayer(style, RasterLayerKt.rasterLayer("radar", "twcRadar", new Function1<RasterLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$setupWeather$layer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RasterLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull RasterLayerDsl rasterLayer) {
                Intrinsics.j(rasterLayer, "$this$rasterLayer");
                rasterLayer.rasterOpacity(0.5d);
            }
        }));
    }

    public static final void showDestination(@NotNull Style style, @NotNull Point point, boolean z6) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(point, "point");
        L.d(TAG, "showDestination");
        Feature featureFromGeometry = Feature.fromGeometry(point);
        featureFromGeometry.addNumberProperty("size", Double.valueOf(z6 ? 1.5d : 1.0d));
        final FeatureCollection featureCollection = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.q(featureFromGeometry));
        if (!style.styleSourceExists(DESTINATION_SOURCE)) {
            SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(DESTINATION_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showDestination.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GeoJsonSource.Builder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                    Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                    FeatureCollection featureCollection2 = featureCollection;
                    Intrinsics.i(featureCollection2, "featureCollection");
                    GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollection2, null, 2, null);
                }
            }));
            SymbolLayer symbolLayer = SymbolLayerKt.symbolLayer(DESTINATION_LAYER, DESTINATION_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showDestination$pointLayer$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SymbolLayerDsl) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull SymbolLayerDsl symbolLayer2) {
                    Intrinsics.j(symbolLayer2, "$this$symbolLayer");
                    symbolLayer2.iconImage(MapExtensionsKt.DESTINATION_IMAGE_ID);
                    symbolLayer2.iconSize(ExpressionDslKt.number(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showDestination$pointLayer$1$size$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Expression.ExpressionBuilder) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Expression.ExpressionBuilder number) {
                            Intrinsics.j(number, "$this$number");
                            number.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showDestination$pointLayer$1$size$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Expression.ExpressionBuilder) obj);
                                    return Unit.f48771a;
                                }

                                public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                    Intrinsics.j(get, "$this$get");
                                    get.literal("size");
                                }
                            });
                        }
                    }));
                    symbolLayer2.iconAllowOverlap(true);
                }
            });
            if (style.styleLayerExists(LocationComponentConstants.LOCATION_INDICATOR_LAYER)) {
                LayerUtils.addLayerBelow(style, symbolLayer, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
                return;
            } else {
                LayerUtils.addLayer(style, symbolLayer);
                return;
            }
        }
        Source source = SourceUtils.getSource(style, DESTINATION_SOURCE);
        if (!(source instanceof GeoJsonSource)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + DESTINATION_SOURCE + " is not requested type in getSourceAs.");
            source = null;
        }
        Intrinsics.g(source);
        Intrinsics.i(featureCollection, "featureCollection");
        GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollection, null, 2, null);
    }

    public static /* synthetic */ void showDestination$default(Style style, Point point, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        showDestination(style, point, z6);
    }

    public static final void showFollowMemberRoute(@NotNull Style style, @NotNull List<Point> route) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(route, "route");
        if (route.size() < 2) {
            return;
        }
        final FeatureCollection featureCollection = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.q(Feature.fromGeometry(LineString.fromLngLats(route))));
        if (!style.styleSourceExists(MEMBER_FOLLOW_SOURCE)) {
            SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(MEMBER_FOLLOW_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showFollowMemberRoute.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GeoJsonSource.Builder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                    Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                    FeatureCollection featureCollection2 = featureCollection;
                    Intrinsics.i(featureCollection2, "featureCollection");
                    GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollection2, null, 2, null);
                }
            }));
            ExpressionDslKt.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showFollowMemberRoute$gradient$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Expression.InterpolatorBuilder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                    Intrinsics.j(interpolate, "$this$interpolate");
                    interpolate.linear();
                    interpolate.lineProgress();
                    interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showFollowMemberRoute$gradient$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Expression.ExpressionBuilder) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                            Intrinsics.j(stop, "$this$stop");
                            stop.literal(0.0d);
                            stop.rgba(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showFollowMemberRoute.gradient.1.1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Expression.ExpressionBuilder) obj);
                                    return Unit.f48771a;
                                }

                                public final void invoke(@NotNull Expression.ExpressionBuilder rgba) {
                                    Intrinsics.j(rgba, "$this$rgba");
                                    rgba.literal(110.0d);
                                    rgba.literal(66.0d);
                                    rgba.literal(234.0d);
                                    rgba.literal(1.0d);
                                }
                            });
                        }
                    });
                    interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showFollowMemberRoute$gradient$1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Expression.ExpressionBuilder) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                            Intrinsics.j(stop, "$this$stop");
                            stop.literal(1.0d);
                            stop.rgba(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showFollowMemberRoute.gradient.1.2.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Expression.ExpressionBuilder) obj);
                                    return Unit.f48771a;
                                }

                                public final void invoke(@NotNull Expression.ExpressionBuilder rgba) {
                                    Intrinsics.j(rgba, "$this$rgba");
                                    rgba.literal(234.0d);
                                    rgba.literal(66.0d);
                                    rgba.literal(178.0d);
                                    rgba.literal(0.3d);
                                }
                            });
                        }
                    });
                }
            });
            LineLayer lineLayerLineJoin = new LineLayer(MEMBER_FOLLOW_LAYER, MEMBER_FOLLOW_SOURCE).lineColor(Color.parseColor("#9E5DDC")).lineDasharray(kotlin.collections.f.n(Double.valueOf(1.5d), Double.valueOf(1.5d))).lineWidth(4.0d).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND);
            if (style.styleLayerExists(TRACKING_LINE_LAYER)) {
                LayerUtils.addLayerBelow(style, lineLayerLineJoin, TRACKING_LINE_LAYER);
                return;
            } else {
                LayerUtils.addLayerBelow(style, lineLayerLineJoin, MEMBER_LAYER);
                return;
            }
        }
        Source source = SourceUtils.getSource(style, MEMBER_FOLLOW_SOURCE);
        if (!(source instanceof GeoJsonSource)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + MEMBER_FOLLOW_SOURCE + " is not requested type in getSourceAs.");
            source = null;
        }
        Intrinsics.g(source);
        Intrinsics.i(featureCollection, "featureCollection");
        GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollection, null, 2, null);
    }

    public static final void showMembers(@NotNull Style style, @NotNull Context context, @NotNull final List<Feature> features) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(features, "features");
        L.d(TAG, Intrinsics.s("showMembers  count:", Integer.valueOf(features.size())));
        if (style.styleSourceExists(MEMBER_SOURCE)) {
            Source source = SourceUtils.getSource(style, MEMBER_SOURCE);
            if (!(source instanceof GeoJsonSource)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + MEMBER_SOURCE + " is not requested type in getSourceAs.");
                source = null;
            }
            Intrinsics.g(source);
            FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(features);
            Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
            GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollectionFromFeatures, null, 2, null);
            return;
        }
        SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(MEMBER_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showMembers.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GeoJsonSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                FeatureCollection featureCollectionFromFeatures2 = FeatureCollection.fromFeatures(features);
                Intrinsics.i(featureCollectionFromFeatures2, "fromFeatures(features)");
                GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollectionFromFeatures2, null, 2, null);
            }
        }));
        SymbolLayer symbolLayer = SymbolLayerKt.symbolLayer(MEMBER_LAYER, MEMBER_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$pointLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SymbolLayerDsl symbolLayer2) {
                Intrinsics.j(symbolLayer2, "$this$symbolLayer");
                Expression expressionNumber = ExpressionDslKt.number(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$pointLayer$1$bearing$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder number) {
                        Intrinsics.j(number, "$this$number");
                        number.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$pointLayer$1$bearing$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("bearing");
                            }
                        });
                    }
                });
                Expression expressionNumber2 = ExpressionDslKt.number(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$pointLayer$1$size$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder number) {
                        Intrinsics.j(number, "$this$number");
                        number.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$pointLayer$1$size$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("size");
                            }
                        });
                    }
                });
                symbolLayer2.iconImage("member_bg");
                symbolLayer2.iconSize(expressionNumber2);
                symbolLayer2.iconAllowOverlap(true);
                symbolLayer2.iconRotate(expressionNumber);
                symbolLayer2.iconRotationAlignment(IconRotationAlignment.MAP);
            }
        });
        SymbolLayer symbolLayer2 = SymbolLayerKt.symbolLayer(MEMBER_AVATAR_LAYER, MEMBER_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$avatarLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SymbolLayerDsl symbolLayer3) {
                Intrinsics.j(symbolLayer3, "$this$symbolLayer");
                Expression expressionString = ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$avatarLayer$1$imageId$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                        Intrinsics.j(string, "$this$string");
                        string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$avatarLayer$1$imageId$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal(HttpConstants.AVATAR);
                            }
                        });
                    }
                });
                Expression expressionNumber = ExpressionDslKt.number(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$avatarLayer$1$size$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder number) {
                        Intrinsics.j(number, "$this$number");
                        number.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$avatarLayer$1$size$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("size");
                            }
                        });
                    }
                });
                symbolLayer3.iconImage(expressionString);
                symbolLayer3.iconSize(expressionNumber);
                symbolLayer3.iconAllowOverlap(true);
                symbolLayer3.iconRotationAlignment(IconRotationAlignment.MAP);
            }
        });
        final double d7 = 2.5d;
        final double d8 = 12.0d;
        SymbolLayer symbolLayer3 = SymbolLayerKt.symbolLayer(MEMBER_LABEL_LAYER, MEMBER_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$textLayer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SymbolLayerDsl symbolLayer4) {
                Intrinsics.j(symbolLayer4, "$this$symbolLayer");
                symbolLayer4.textField(ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$textLayer$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                        Intrinsics.j(string, "$this$string");
                        string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showMembers.textLayer.1.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("nickName");
                            }
                        });
                    }
                }));
                symbolLayer4.symbolPlacement(SymbolPlacement.POINT);
                symbolLayer4.textOffset(kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(-d7)));
                symbolLayer4.textFont(kotlin.collections.e.e("Open Sans Regular"));
                symbolLayer4.textAnchor(TextAnchor.CENTER);
                symbolLayer4.textSize(d8);
                symbolLayer4.textColor(-1);
                symbolLayer4.textHaloColor(Color.parseColor("#776655"));
                symbolLayer4.textHaloWidth(1.0d);
                symbolLayer4.textHaloBlur(0.5d);
                symbolLayer4.textIgnorePlacement(true);
                symbolLayer4.textAllowOverlap(true);
            }
        });
        SymbolLayer symbolLayer4 = SymbolLayerKt.symbolLayer(MEMBER_DISTANCE_LAYER, MEMBER_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$distanceLayer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SymbolLayerDsl symbolLayer5) {
                Intrinsics.j(symbolLayer5, "$this$symbolLayer");
                symbolLayer5.textField(ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showMembers$distanceLayer$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                        Intrinsics.j(string, "$this$string");
                        string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showMembers.distanceLayer.1.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("distance");
                            }
                        });
                    }
                }));
                symbolLayer5.symbolPlacement(SymbolPlacement.POINT);
                symbolLayer5.textOffset(kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(d7)));
                symbolLayer5.textFont(kotlin.collections.e.e("Open Sans Regular"));
                symbolLayer5.textAnchor(TextAnchor.CENTER);
                symbolLayer5.textSize(d8);
                symbolLayer5.textColor(Color.parseColor("#0069E2"));
                symbolLayer5.textHaloColor(-1);
                symbolLayer5.textHaloWidth(1.0d);
                symbolLayer5.textHaloBlur(0.5d);
                symbolLayer5.textIgnorePlacement(true);
                symbolLayer5.textAllowOverlap(true);
            }
        });
        if (style.styleLayerExists(LocationComponentConstants.LOCATION_INDICATOR_LAYER)) {
            L.d(TAG, "showMembers  addLayerBelow");
            LayerUtils.addLayerBelow(style, symbolLayer, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
            LayerUtils.addLayerBelow(style, symbolLayer2, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
            LayerUtils.addLayerBelow(style, symbolLayer3, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
            LayerUtils.addLayerBelow(style, symbolLayer4, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
            return;
        }
        L.d(TAG, "showMembers  addLayer");
        LayerUtils.addLayer(style, symbolLayer);
        LayerUtils.addLayer(style, symbolLayer2);
        LayerUtils.addLayer(style, symbolLayer3);
        LayerUtils.addLayer(style, symbolLayer4);
    }

    public static final void showPoints(@NotNull Style style, @NotNull final List<Feature> features, final boolean z6, final double d7) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(features, "features");
        if (!style.styleSourceExists(POINT_SOURCE)) {
            SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(POINT_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showPoints.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GeoJsonSource.Builder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                    Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                    FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(features);
                    Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
                    GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollectionFromFeatures, null, 2, null);
                }
            }));
            SymbolLayer symbolLayer = SymbolLayerKt.symbolLayer(CUSTOM_POINT_LAYER, POINT_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showPoints$pointLayer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SymbolLayerDsl) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull SymbolLayerDsl symbolLayer2) {
                    Intrinsics.j(symbolLayer2, "$this$symbolLayer");
                    if (!z6) {
                        symbolLayer2.minZoom(7.0d);
                    }
                    symbolLayer2.iconImage(ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showPoints$pointLayer$1$imageId$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Expression.ExpressionBuilder) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                            Intrinsics.j(string, "$this$string");
                            string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showPoints$pointLayer$1$imageId$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Expression.ExpressionBuilder) obj);
                                    return Unit.f48771a;
                                }

                                public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                    Intrinsics.j(get, "$this$get");
                                    get.literal("image");
                                }
                            });
                        }
                    }));
                    symbolLayer2.iconAllowOverlap(true);
                    symbolLayer2.iconOpacity(d7);
                }
            });
            SymbolLayer symbolLayer2 = SymbolLayerKt.symbolLayer(CUSTOM_POINT_LABEL_LAYER, POINT_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showPoints$textLayer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SymbolLayerDsl) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull SymbolLayerDsl symbolLayer3) {
                    Intrinsics.j(symbolLayer3, "$this$symbolLayer");
                    if (!z6) {
                        symbolLayer3.minZoom(13.0d);
                    }
                    symbolLayer3.textField(ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showPoints$textLayer$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Expression.ExpressionBuilder) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                            Intrinsics.j(string, "$this$string");
                            string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showPoints.textLayer.1.1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Expression.ExpressionBuilder) obj);
                                    return Unit.f48771a;
                                }

                                public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                    Intrinsics.j(get, "$this$get");
                                    get.literal("name");
                                }
                            });
                        }
                    }));
                    symbolLayer3.symbolPlacement(SymbolPlacement.POINT);
                    symbolLayer3.textOffset(kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(0.5d)));
                    symbolLayer3.textFont(kotlin.collections.e.e("Open Sans Regular"));
                    symbolLayer3.textAnchor(TextAnchor.CENTER);
                    symbolLayer3.textSize(12.0d);
                    symbolLayer3.textColor(-1);
                    symbolLayer3.textHaloColor(Color.parseColor("#776655"));
                    symbolLayer3.textHaloWidth(1.0d);
                    symbolLayer3.textHaloBlur(0.5d);
                    symbolLayer3.textIgnorePlacement(true);
                    symbolLayer3.textAllowOverlap(true);
                }
            });
            if (style.styleLayerExists(LocationComponentConstants.LOCATION_INDICATOR_LAYER)) {
                LayerUtils.addLayerBelow(style, symbolLayer, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
                LayerUtils.addLayerBelow(style, symbolLayer2, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
                return;
            } else {
                LayerUtils.addLayer(style, symbolLayer);
                LayerUtils.addLayer(style, symbolLayer2);
                return;
            }
        }
        Source source = SourceUtils.getSource(style, POINT_SOURCE);
        if (!(source instanceof GeoJsonSource)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + POINT_SOURCE + " is not requested type in getSourceAs.");
            source = null;
        }
        Intrinsics.g(source);
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(features);
        Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
        GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollectionFromFeatures, null, 2, null);
    }

    public static /* synthetic */ void showPoints$default(Style style, List list, boolean z6, double d7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        if ((i7 & 4) != 0) {
            d7 = 1.0d;
        }
        showPoints(style, list, z6, d7);
    }

    public static final void showTrackOriginAndDestinationPoint(@NotNull Style style, @NotNull final List<Feature> features) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(features, "features");
        if (style.styleLayerExists(TRACK_POINT_SOURCE)) {
            style.removeStyleLayer(TRACK_POINT_SOURCE);
        }
        SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(TRACK_POINT_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackOriginAndDestinationPoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GeoJsonSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(features);
                Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
                GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollectionFromFeatures, null, 2, null);
            }
        }));
        LayerUtils.addLayer(style, SymbolLayerKt.symbolLayer(TRACK_POINT_LAYER, TRACK_POINT_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackOriginAndDestinationPoint$pointLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull final SymbolLayerDsl symbolLayer) {
                Intrinsics.j(symbolLayer, "$this$symbolLayer");
                symbolLayer.iconImage(ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackOriginAndDestinationPoint$pointLayer$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                        Intrinsics.j(string, "$this$string");
                        string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackOriginAndDestinationPoint.pointLayer.1.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("image");
                            }
                        });
                        symbolLayer.iconAllowOverlap(true);
                    }
                }));
            }
        }));
    }

    public static final void showTrackRoutes(@NotNull Style style, @NotNull final List<Feature> features, final boolean z6, final double d7) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(features, "features");
        if (style.styleSourceExists(TRACK_SOURCE)) {
            Source source = SourceUtils.getSource(style, TRACK_SOURCE);
            if (!(source instanceof GeoJsonSource)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + TRACK_SOURCE + " is not requested type in getSourceAs.");
                source = null;
            }
            Intrinsics.g(source);
            FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(features);
            Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
            GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollectionFromFeatures, null, 2, null);
            return;
        }
        SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(TRACK_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackRoutes.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GeoJsonSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                FeatureCollection featureCollectionFromFeatures2 = FeatureCollection.fromFeatures(features);
                Intrinsics.i(featureCollectionFromFeatures2, "fromFeatures(features)");
                GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollectionFromFeatures2, null, 2, null);
            }
        }));
        final Expression expressionInterpolate = ExpressionDslKt.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineWidth$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.InterpolatorBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                Intrinsics.j(interpolate, "$this$interpolate");
                interpolate.exponential(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineWidth$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder exponential) {
                        Intrinsics.j(exponential, "$this$exponential");
                        exponential.literal(1.5d);
                    }
                });
                interpolate.zoom();
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineWidth$1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(7.0d);
                        stop.literal(1.0d);
                    }
                });
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineWidth$1.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(18.0d);
                        stop.match(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackRoutes.lineWidth.1.3.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder match) {
                                Intrinsics.j(match, "$this$match");
                                match.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackRoutes.lineWidth.1.3.1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Expression.ExpressionBuilder) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                        Intrinsics.j(get, "$this$get");
                                        get.literal("isFollowed");
                                    }
                                });
                                match.literal(1L);
                                match.literal(30.0d);
                                match.literal(24.0d);
                            }
                        });
                    }
                });
            }
        });
        final Expression expressionMatch = ExpressionDslKt.match(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineColor$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder match) {
                Intrinsics.j(match, "$this$match");
                match.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineColor$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                        Intrinsics.j(get, "$this$get");
                        get.literal("isFollowed");
                    }
                });
                match.literal(1L);
                match.toColor(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineColor$1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder toColor) {
                        Intrinsics.j(toColor, "$this$toColor");
                        toColor.literal("#75FF83");
                    }
                });
                match.toColor(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineColor$1.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder toColor) {
                        Intrinsics.j(toColor, "$this$toColor");
                        toColor.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackRoutes.lineColor.1.3.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("color");
                            }
                        });
                    }
                });
            }
        });
        ExpressionDslKt.toColor(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineStrokeColor$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder toColor) {
                Intrinsics.j(toColor, "$this$toColor");
                toColor.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineStrokeColor$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                        Intrinsics.j(get, "$this$get");
                        get.literal("colorStroke");
                    }
                });
            }
        });
        SymbolLayer symbolLayer = SymbolLayerKt.symbolLayer(CUSTOM_TRACK_LABEL_LAYER, TRACK_SOURCE, new Function1<SymbolLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$textLayer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SymbolLayerDsl symbolLayer2) {
                Intrinsics.j(symbolLayer2, "$this$symbolLayer");
                if (!z6) {
                    symbolLayer2.minZoom(13.0d);
                }
                symbolLayer2.textField(ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$textLayer$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                        Intrinsics.j(string, "$this$string");
                        string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackRoutes.textLayer.1.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("name");
                            }
                        });
                    }
                }));
                symbolLayer2.symbolPlacement(SymbolPlacement.LINE);
                symbolLayer2.textFont(kotlin.collections.e.e("Open Sans Regular"));
                symbolLayer2.textAnchor(TextAnchor.CENTER);
                symbolLayer2.textSize(12.0d);
                symbolLayer2.textColor(-1);
                symbolLayer2.textHaloColor(Color.parseColor("#776655"));
                symbolLayer2.textHaloWidth(1.0d);
                symbolLayer2.textHaloBlur(0.5d);
                symbolLayer2.textIgnorePlacement(true);
                symbolLayer2.textAllowOverlap(true);
            }
        });
        LineLayer lineLayer = LineLayerKt.lineLayer(CUSTOM_TRACK_LINE_LAYER, TRACK_SOURCE, new Function1<LineLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineLayer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LineLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull LineLayerDsl lineLayer2) {
                Intrinsics.j(lineLayer2, "$this$lineLayer");
                if (!z6) {
                    lineLayer2.minZoom(7.0d);
                }
                lineLayer2.lineColor(expressionMatch);
                lineLayer2.lineWidth(expressionInterpolate);
                lineLayer2.lineCap(LineCap.ROUND);
                lineLayer2.lineJoin(LineJoin.ROUND);
                lineLayer2.lineOpacity(d7);
            }
        });
        LineLayer lineLayer2 = LineLayerKt.lineLayer(CUSTOM_TRACK_LINE_STORKE_LAYER, TRACK_SOURCE, new Function1<LineLayerDsl, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineStrokeLayer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LineLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull LineLayerDsl lineLayer3) {
                Intrinsics.j(lineLayer3, "$this$lineLayer");
                if (!z6) {
                    lineLayer3.minZoom(7.0d);
                }
                lineLayer3.filter(ExpressionDslKt.match(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrackRoutes$lineStrokeLayer$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder match) {
                        Intrinsics.j(match, "$this$match");
                        match.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackRoutes.lineStrokeLayer.1.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal("isFollowed");
                            }
                        });
                        match.literal(1L);
                        match.literal(true);
                        match.literal(false);
                    }
                }));
                lineLayer3.lineColor("#2B6F1D");
                lineLayer3.lineGapWidth(expressionInterpolate);
                lineLayer3.lineWidth(2.0d);
                lineLayer3.lineCap(LineCap.ROUND);
                lineLayer3.lineJoin(LineJoin.ROUND);
            }
        });
        if (style.styleLayerExists("road-label")) {
            if (!z6) {
                LayerUtils.addLayerBelow(style, lineLayer2, "road-label");
            }
            LayerUtils.addLayerBelow(style, lineLayer, "road-label");
            LayerUtils.addLayerBelow(style, symbolLayer, "road-label");
            return;
        }
        if (style.styleLayerExists(MEMBER_LAYER)) {
            if (!z6) {
                LayerUtils.addLayerBelow(style, lineLayer2, MEMBER_LAYER);
            }
            LayerUtils.addLayerBelow(style, lineLayer, MEMBER_LAYER);
            LayerUtils.addLayerBelow(style, symbolLayer, MEMBER_LAYER);
            return;
        }
        if (style.styleLayerExists(LocationComponentConstants.LOCATION_INDICATOR_LAYER)) {
            if (!z6) {
                LayerUtils.addLayerBelow(style, lineLayer2, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
            }
            LayerUtils.addLayerBelow(style, lineLayer, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
            LayerUtils.addLayerBelow(style, symbolLayer, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
            return;
        }
        if (!z6) {
            LayerUtils.addLayer(style, lineLayer2);
        }
        LayerUtils.addLayer(style, lineLayer);
        LayerUtils.addLayer(style, symbolLayer);
    }

    public static /* synthetic */ void showTrackRoutes$default(Style style, List list, boolean z6, double d7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        if ((i7 & 4) != 0) {
            d7 = 1.0d;
        }
        showTrackRoutes(style, list, z6, d7);
    }

    public static final void showTrackingRoute(@NotNull Style style, @NotNull final String geojson) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(geojson, "geojson");
        if (style.styleSourceExists(TRACKING_SOURCE)) {
            Source source = SourceUtils.getSource(style, TRACKING_SOURCE);
            if (!(source instanceof GeoJsonSource)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + TRACKING_SOURCE + " is not requested type in getSourceAs.");
                source = null;
            }
            Intrinsics.g(source);
            FeatureCollection featureCollectionFromFeature = FeatureCollection.fromFeature(Feature.fromJson(geojson));
            Intrinsics.i(featureCollectionFromFeature, "fromFeature(\n           …on(geojson)\n            )");
            GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollectionFromFeature, null, 2, null);
            return;
        }
        SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(TRACKING_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrackingRoute.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GeoJsonSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                FeatureCollection featureCollectionFromFeature2 = FeatureCollection.fromFeature(Feature.fromJson(geojson));
                Intrinsics.i(featureCollectionFromFeature2, "fromFeature(\n           …eojson)\n                )");
                GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollectionFromFeature2, null, 2, null);
            }
        }));
        LineLayer lineLayerLineWidth = new LineLayer(TRACKING_LINE_LAYER, TRACKING_SOURCE).lineColor(Utils.getApp().getResources().getColor(R.color.route_line_select)).lineDasharray(kotlin.collections.f.n(Double.valueOf(1.5d), Double.valueOf(1.5d))).lineWidth(4.0d);
        LineCap lineCap = LineCap.ROUND;
        LineLayer lineLayerLineCap = lineLayerLineWidth.lineCap(lineCap);
        LineJoin lineJoin = LineJoin.ROUND;
        LineLayer lineLayerLineJoin = lineLayerLineCap.lineJoin(lineJoin);
        new LineLayer(TRACKING_LINE_STROKE_LAYER, TRACKING_SOURCE).lineColor(ColorUtils.blendARGB(Utils.getApp().getResources().getColor(R.color.route_line_select), ViewCompat.MEASURED_STATE_MASK, 0.2f)).lineGapWidth(4.0d).lineWidth(1.0d).lineCap(lineCap).lineJoin(lineJoin);
        if (style.styleLayerExists("road-label")) {
            LayerUtils.addLayerBelow(style, lineLayerLineJoin, "road-label");
            return;
        }
        if (style.styleLayerExists(MEMBER_LAYER)) {
            LayerUtils.addLayerBelow(style, lineLayerLineJoin, MEMBER_LAYER);
        } else if (style.styleLayerExists(LocationComponentConstants.LOCATION_INDICATOR_LAYER)) {
            LayerUtils.addLayerBelow(style, lineLayerLineJoin, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
        } else {
            LayerUtils.addLayer(style, lineLayerLineJoin);
        }
    }

    public static final void showTrail(@NotNull Style style, @NotNull final String url) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(url, "url");
        if (style.styleSourceExists(ROUTES_SOURCE)) {
            return;
        }
        SourceUtils.addSource(style, VectorSourceKt.vectorSource(ROUTES_SOURCE, new Function1<VectorSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((VectorSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull VectorSource.Builder vectorSource) {
                Intrinsics.j(vectorSource, "$this$vectorSource");
                vectorSource.tiles(kotlin.collections.e.e(url));
            }
        }));
        Expression expressionMatch = ExpressionDslKt.match(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$lineColor$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder match) {
                Intrinsics.j(match, "$this$match");
                match.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$lineColor$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                        Intrinsics.j(get, "$this$get");
                        get.literal("max");
                    }
                });
                match.literal(bc.aN);
                match.literal("#D6473E");
                match.literal("#5DB73D");
            }
        });
        LineLayer lineLayerLineJoin = new LineLayer(TRAIL_LINE_LAYER, ROUTES_SOURCE).sourceLayer(TRAIL_SOURCE_LAYER).lineColor(expressionMatch).lineWidth(ExpressionDslKt.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$lineWidth$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.InterpolatorBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                Intrinsics.j(interpolate, "$this$interpolate");
                interpolate.exponential(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$lineWidth$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder exponential) {
                        Intrinsics.j(exponential, "$this$exponential");
                        exponential.literal(1.5d);
                    }
                });
                interpolate.zoom();
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$lineWidth$1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(7.0d);
                        stop.match(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrail.lineWidth.1.2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder match) {
                                Intrinsics.j(match, "$this$match");
                                match.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrail.lineWidth.1.2.1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Expression.ExpressionBuilder) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                        Intrinsics.j(get, "$this$get");
                                        get.literal("max");
                                    }
                                });
                                match.literal(bc.aN);
                                match.literal(1.0d);
                                match.literal(1.0d);
                            }
                        });
                    }
                });
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$lineWidth$1.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(18.0d);
                        stop.match(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrail.lineWidth.1.3.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder match) {
                                Intrinsics.j(match, "$this$match");
                                match.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrail.lineWidth.1.3.1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Expression.ExpressionBuilder) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                        Intrinsics.j(get, "$this$get");
                                        get.literal("max");
                                    }
                                });
                                match.literal(bc.aN);
                                match.literal(30.0d);
                                match.literal(30.0d);
                            }
                        });
                    }
                });
            }
        })).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND);
        SymbolLayer symbolLayerTextAllowOverlap = new SymbolLayer(TRAIL_LABEL_LAYER, ROUTES_SOURCE).sourceLayer(TRAIL_SOURCE_LAYER).textField(ExpressionDslKt.string(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$textLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder string) {
                Intrinsics.j(string, "$this$string");
                string.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt$showTrail$textLayer$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                        Intrinsics.j(get, "$this$get");
                        get.literal("name");
                    }
                });
            }
        })).symbolPlacement(SymbolPlacement.LINE).textFont(kotlin.collections.e.e("Open Sans Regular")).textAnchor(TextAnchor.CENTER).textSize(12.0d).textColor(-1).textHaloColor(Color.parseColor("#776655")).textHaloWidth(1.0d).textHaloBlur(0.5d).textIgnorePlacement(true).textAllowOverlap(true);
        LayerUtils.addLayer(style, lineLayerLineJoin);
        LayerUtils.addLayer(style, symbolLayerTextAllowOverlap);
    }

    public static final void showTrailOffline(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        showTrail(style, "http://localhost:3650/api/tiles/routes/{z}/{x}/{y}");
    }

    public static final void showTrailOnline(@NotNull Style style) {
        Intrinsics.j(style, "<this>");
        showTrail(style, Intrinsics.s(CarbitInterceptor.trackBaseUrl, "tiles/routes/{z}/{x}/{y}"));
    }

    public static final void switch3dMode(@NotNull final MapboxMap mapboxMap, final boolean z6) {
        Intrinsics.j(mapboxMap, "<this>");
        mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.utils.e
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapExtensionsKt.m1759switch3dMode$lambda3(z6, mapboxMap, style);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: switch3dMode$lambda-3, reason: not valid java name */
    public static final void m1759switch3dMode$lambda3(boolean z6, MapboxMap this_switch3dMode, Style it) {
        Intrinsics.j(this_switch3dMode, "$this_switch3dMode");
        Intrinsics.j(it, "it");
        if (z6) {
            if (!it.styleSourceExists(TERRAIN_SOURCE) && CarbitMapSDK.INSTANCE.getSupportDem3D()) {
                setupTerrain(it);
            }
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().pitch(Double.valueOf(80.0d)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().pitch(80.0).build()");
            CameraAnimationsUtils.easeTo$default(this_switch3dMode, cameraOptionsBuild, null, 2, null);
        } else {
            if (it.styleSourceExists(TERRAIN_SOURCE)) {
                it.removeStyleSource(TERRAIN_SOURCE);
            }
            TerrainUtils.removeTerrain(it);
            CameraOptions cameraOptionsBuild2 = new CameraOptions.Builder().pitch(Double.valueOf(0.0d)).build();
            Intrinsics.i(cameraOptionsBuild2, "Builder().pitch(0.0).build()");
            CameraAnimationsUtils.easeTo$default(this_switch3dMode, cameraOptionsBuild2, null, 2, null);
        }
        L.d(TAG, "style is: " + it.getStyleURI() + ", 3d mode is: " + z6);
    }

    public static final void switchTraffic(@NotNull MapboxMap mapboxMap, @Nullable Boolean bool) {
        Layer layer;
        Intrinsics.j(mapboxMap, "<this>");
        Style style = mapboxMap.getStyle();
        if (style == null || (layer = LayerUtils.getLayer(style, com.umeng.analytics.pro.f.F)) == null) {
            return;
        }
        layer.visibility(Intrinsics.e(bool, Boolean.TRUE) ? Visibility.VISIBLE : Visibility.NONE);
    }

    public static final void showTrail(@NotNull Style style, @NotNull List<Feature> features) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(features, "features");
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(features);
        Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
        showTrail(style, featureCollectionFromFeatures);
    }

    public static final void showTrail(@NotNull Style style, @NotNull final FeatureCollection featureCollection) {
        Intrinsics.j(style, "<this>");
        Intrinsics.j(featureCollection, "featureCollection");
        if (!style.styleSourceExists(TRAIL_SOURCE)) {
            SourceUtils.addSource(style, GeoJsonSourceKt.geoJsonSource(TRAIL_SOURCE, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.utils.MapExtensionsKt.showTrail.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GeoJsonSource.Builder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                    Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                    GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollection, null, 2, null);
                }
            }));
            LineLayer lineLayerLineJoin = new LineLayer(TRAIL_LINE2_LAYER, TRAIL_SOURCE).lineColor(Utils.getApp().getResources().getColor(R.color.primary_color)).lineWidth(4.0d).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND);
            if (style.styleLayerExists(LocationComponentConstants.LOCATION_INDICATOR_LAYER)) {
                LayerUtils.addLayerBelow(style, lineLayerLineJoin, LocationComponentConstants.LOCATION_INDICATOR_LAYER);
                return;
            } else {
                LayerUtils.addLayer(style, lineLayerLineJoin);
                return;
            }
        }
        Source source = SourceUtils.getSource(style, TRAIL_SOURCE);
        if (!(source instanceof GeoJsonSource)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + TRAIL_SOURCE + " is not requested type in getSourceAs.");
            source = null;
        }
        Intrinsics.g(source);
        GeoJsonSource.featureCollection$default((GeoJsonSource) source, featureCollection, null, 2, null);
    }
}
