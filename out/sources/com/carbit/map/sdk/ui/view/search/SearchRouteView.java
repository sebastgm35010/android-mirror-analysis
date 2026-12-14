package com.carbit.map.sdk.ui.view.search;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.databinding.ViewDataBinding;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.StringUtils;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.business.RoutePresenter;
import com.carbit.map.sdk.databinding.ViewSearchRouteBinding;
import com.carbit.map.sdk.databinding.ViewSearchRouteLandBinding;
import com.carbit.map.sdk.db.controller.SearchFavoriteController;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.entity.SearchRouteItem;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.search.SearchRouteAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.ImageUtil;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.sdk.utils.MapSettingUtilKt;
import com.carbit.map.sdk.utils.TrackUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.JsonObject;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.LayerPosition;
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
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.LineLayer;
import com.mapbox.maps.extension.style.layers.properties.generated.LineCap;
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin;
import com.mapbox.maps.extension.style.sources.SourceUtils;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSourceKt;
import com.mapbox.maps.plugin.annotation.AnnotationConfig;
import com.mapbox.maps.plugin.annotation.AnnotationPlugin;
import com.mapbox.maps.plugin.annotation.AnnotationPluginImplKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManagerKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import com.mapbox.maps.plugin.gestures.GesturesUtils;
import com.mapbox.maps.plugin.gestures.OnMapClickListener;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentUtils;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.s1;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001JB-\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010.\u001a\u00020/H\u0002J\u0016\u00100\u001a\u00020/2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001802H\u0002J\b\u00103\u001a\u00020/H\u0002J\u0012\u00104\u001a\u00020/2\b\u00105\u001a\u0004\u0018\u000106H\u0002J\u0010\u00107\u001a\u00020/2\u0006\u00105\u001a\u000206H\u0002J\u0006\u00108\u001a\u00020/J\b\u00109\u001a\u00020/H\u0002J\b\u0010:\u001a\u00020/H\u0014J\b\u0010;\u001a\u00020/H\u0016J\b\u0010<\u001a\u00020/H\u0014J\u0010\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u000206H\u0016J\b\u0010?\u001a\u00020/H\u0016J\b\u0010@\u001a\u00020/H\u0016J\b\u0010A\u001a\u00020/H\u0016J\u0010\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020DH\u0002J\u0018\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u0002062\u0006\u0010G\u001a\u000206H\u0002J\u0012\u0010H\u001a\u00020/2\b\u0010I\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/carbit/map/sdk/ui/view/search/SearchRouteView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Landroidx/databinding/ViewDataBinding;", "Lcom/mapbox/maps/plugin/gestures/OnMapClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "searchResult", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "land", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/entity/SearchResultItem;Z)V", "adapter", "Lcom/carbit/map/sdk/ui/adapter/search/SearchRouteAdapter;", "currentRouteType", "", "mEdgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "mRouteLayerIdList", "Ljava/util/ArrayList;", "", "mRouteMap", "Ljava/util/HashMap;", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "mSelectRoute", "mTopLayerId", "mapView", "Lcom/mapbox/maps/MapView;", "onIndicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "pointAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationManager;", "preRouteLength", "ratio", "", "getSearchResult", "()Lcom/carbit/map/sdk/entity/SearchResultItem;", "setSearchResult", "(Lcom/carbit/map/sdk/entity/SearchResultItem;)V", "startNavi", "Landroid/widget/TextView;", "viewSearchRouteBinding", "Lcom/carbit/map/sdk/databinding/ViewSearchRouteBinding;", "viewSearchRouteLandBinding", "Lcom/carbit/map/sdk/databinding/ViewSearchRouteLandBinding;", "checkTracking", "", "drawRoute", MapExtensionsKt.ROUTES_SOURCE, "", "goNavigation", "handleRoute", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "Lcom/mapbox/geojson/Point;", "handleRoutePointData", "init", "initRouter", "onAttachedToWindow", "onDestroy", "onDetachedFromWindow", "onMapClick", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "onStart", "onStop", "onThemeUpdate", "removePreRoute", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "requestDirectionRoute", "originPoint", "destinationPoint", "selectRoute", "id", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchRouteView extends CustomView<ViewDataBinding> implements OnMapClickListener {

    @NotNull
    private static final String MARKER_LAYER_ID = "marker-layer-id";
    private static final int MAX_ROUTE_DISTANCE = 3000000;

    @NotNull
    private static final String ROUTE_LAYER_ID = "route-layer-id-";

    @NotNull
    private static final String ROUTE_SOURCE_ID = "route-source-id-";

    @NotNull
    private static final String STROKE_SUFFIX = "-stroke";

    @NotNull
    private static final String TAG = "SearchRouteView";

    @NotNull
    private final SearchRouteAdapter adapter;
    private int currentRouteType;

    @Nullable
    private EdgeInsets mEdgeInsets;

    @NotNull
    private final ArrayList<String> mRouteLayerIdList;

    @NotNull
    private final HashMap<String, DirectionsRoute> mRouteMap;

    @Nullable
    private DirectionsRoute mSelectRoute;

    @Nullable
    private String mTopLayerId;

    @Nullable
    private MapView mapView;

    @NotNull
    private final OnIndicatorPositionChangedListener onIndicatorPositionChangedListener;

    @Nullable
    private PointAnnotationManager pointAnnotationManager;
    private int preRouteLength;
    private final double ratio;

    @NotNull
    private SearchResultItem searchResult;

    @Nullable
    private TextView startNavi;

    @Nullable
    private ViewSearchRouteBinding viewSearchRouteBinding;

    @Nullable
    private ViewSearchRouteLandBinding viewSearchRouteLandBinding;

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.search.SearchRouteView$onThemeUpdate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.search.SearchRouteView$onThemeUpdate$1", f = "SearchRouteView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05171 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        C05171(Continuation<? super C05171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SearchRouteView.this.new C05171(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            MapView mapView = SearchRouteView.this.mapView;
            final MapboxMap mapboxMap = mapView == null ? null : mapView.getMapboxMap();
            if (mapboxMap != null) {
                Context context = SearchRouteView.this.getContext();
                Intrinsics.i(context, "context");
                MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
                MapStyle mapStyle = mapSettingUtil.getMapStyle();
                SkinType skinType = mapSettingUtil.getSkinType();
                final SearchRouteView searchRouteView = SearchRouteView.this;
                MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapStyle, false, skinType, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchRouteView.onThemeUpdate.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Style) obj2);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Style it) {
                        AnnotationPlugin annotations;
                        Intrinsics.j(it, "it");
                        MapboxMap mapboxMap2 = mapboxMap;
                        if (mapboxMap2 != null) {
                            MapExtensionsKt.switchTraffic(mapboxMap2, Boolean.valueOf(MapSettingUtil.INSTANCE.getTrafficSwitch()));
                        }
                        Context context2 = searchRouteView.getContext();
                        Intrinsics.i(context2, "context");
                        MapExtensionsKt.loadPointImages(it, context2);
                        L.d(SearchRouteView.TAG, "onStyleLoaded:" + it + '}');
                        SearchRouteView searchRouteView2 = searchRouteView;
                        MapView mapView2 = searchRouteView2.mapView;
                        PointAnnotationManager pointAnnotationManagerCreatePointAnnotationManager = null;
                        if (mapView2 != null && (annotations = AnnotationPluginImplKt.getAnnotations(mapView2)) != null) {
                            pointAnnotationManagerCreatePointAnnotationManager = PointAnnotationManagerKt.createPointAnnotationManager(annotations, new AnnotationConfig(null, SearchRouteView.MARKER_LAYER_ID, null, null, 13, null));
                        }
                        searchRouteView2.pointAnnotationManager = pointAnnotationManagerCreatePointAnnotationManager;
                        searchRouteView.initRouter();
                    }
                });
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C05171) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.search.SearchRouteView$requestDirectionRoute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C05181 extends Lambda implements Function0<Unit> {
        final /* synthetic */ LoadingPopupView $loadingDialog;
        final /* synthetic */ SearchRouteView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05181(LoadingPopupView loadingPopupView, SearchRouteView searchRouteView) {
            super(0);
            this.$loadingDialog = loadingPopupView;
            this.this$0 = searchRouteView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m1649invoke$lambda0(SearchRouteView this$0, Style it) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(it, "it");
            this$0.removePreRoute(it);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1650invoke();
            return Unit.f48771a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1650invoke() {
            MapboxMap mapboxMap;
            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
            xPopupUtil.dismissLoadingDialog(this.$loadingDialog);
            TextView textView = this.this$0.startNavi;
            if (textView != null) {
                textView.setEnabled(true);
            }
            TextView textView2 = this.this$0.startNavi;
            if (textView2 != null) {
                textView2.setText(R.string.retry_route);
            }
            xPopupUtil.showToast(R.string.route_failed);
            MapView mapView = this.this$0.mapView;
            if (mapView != null && (mapboxMap = mapView.getMapboxMap()) != null) {
                final SearchRouteView searchRouteView = this.this$0;
                mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.search.z
                    @Override // com.mapbox.maps.Style.OnStyleLoaded
                    public final void onStyleLoaded(Style style) {
                        SearchRouteView.C05181.m1649invoke$lambda0(searchRouteView, style);
                    }
                });
            }
            this.this$0.adapter.getData().clear();
            this.this$0.adapter.notifyDataSetChanged();
            this.this$0.mSelectRoute = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchRouteView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull SearchResultItem searchResult) {
        this(context, attributeSet, searchResult, false, 8, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(searchResult, "searchResult");
    }

    private final void checkTracking() {
        if (TrackUtil.INSTANCE.isTracking()) {
            XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, StringUtils.getString(R.string.finish_track_record), StringUtils.getString(R.string.finish_track_saved), StringUtils.getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchRouteView.checkTracking.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1648invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1648invoke() {
                    TrackUtil.stopTracking$default(TrackUtil.INSTANCE, false, 1, null);
                    SearchRouteView.this.goNavigation();
                }
            }, 32, null);
        } else {
            goNavigation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawRoute(final List<? extends DirectionsRoute> routes) {
        MapboxMap mapboxMap;
        MapView mapView = this.mapView;
        if (mapView == null || (mapboxMap = mapView.getMapboxMap()) == null) {
            return;
        }
        mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.search.n
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                SearchRouteView.m1634drawRoute$lambda22(this.f2117a, routes, style);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawRoute$lambda-22, reason: not valid java name */
    public static final void m1634drawRoute$lambda22(final SearchRouteView this$0, List routes, Style it) {
        String strS;
        String strS2;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routes, "$routes");
        Intrinsics.j(it, "it");
        this$0.removePreRoute(it);
        this$0.mSelectRoute = (DirectionsRoute) CollectionsKt___CollectionsKt.g0(routes);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = routes.iterator();
        int i7 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            DirectionsRoute directionsRoute = (DirectionsRoute) next;
            L.d(TAG, Intrinsics.s("directionsRoute.distance is: ", directionsRoute.distance()));
            Double dDistance = directionsRoute.distance();
            Intrinsics.i(dDistance, "directionsRoute.distance()");
            if (dDistance.doubleValue() > 3000000.0d) {
                XPopupUtil.INSTANCE.showToast(R.string.route_too_long);
                this$0.finish();
                return;
            }
            String strS3 = Intrinsics.s(ROUTE_SOURCE_ID, Integer.valueOf(i7));
            String strS4 = Intrinsics.s(ROUTE_LAYER_ID, Integer.valueOf(i7));
            String str = ROUTE_LAYER_ID + i7 + STROKE_SUFFIX;
            if (MapSettingUtil.INSTANCE.isMetricUnits()) {
                DistanceCalculator distanceCalculator = DistanceCalculator.INSTANCE;
                Double dDistance2 = directionsRoute.distance();
                Intrinsics.i(dDistance2, "directionsRoute.distance()");
                strS = Intrinsics.s(NumberUtilsKt.digits$default(distanceCalculator.mToKm(dDistance2.doubleValue()), 1, 0, 2, (Object) null), this$0.getContext().getString(R.string.distance_unit_km));
            } else {
                DistanceCalculator distanceCalculator2 = DistanceCalculator.INSTANCE;
                Double dDistance3 = directionsRoute.distance();
                Intrinsics.i(dDistance3, "directionsRoute.distance()");
                strS = Intrinsics.s(NumberUtilsKt.digits$default(distanceCalculator2.mToMiles(dDistance3.doubleValue()), 1, 0, 2, (Object) null), this$0.getContext().getString(R.string.distance_unit_mile));
            }
            Double dDuration = directionsRoute.duration();
            Intrinsics.i(dDuration, "directionsRoute.duration()");
            double dDoubleValue = dDuration.doubleValue();
            Iterator it3 = it2;
            L.d(TAG, Intrinsics.s("directionsRoute.duration is: ", Double.valueOf(dDoubleValue)));
            DistanceCalculator distanceCalculator3 = DistanceCalculator.INSTANCE;
            if (distanceCalculator3.isHours(dDoubleValue)) {
                strS2 = distanceCalculator3.getHour(dDoubleValue) + this$0.getContext().getString(R.string.remaining_time_label) + distanceCalculator3.getMinuteForHour(dDoubleValue) + this$0.getContext().getString(R.string.time_unit_minute);
            } else {
                strS2 = Intrinsics.s(distanceCalculator3.getMinute(dDoubleValue), this$0.getContext().getString(R.string.time_unit_minute));
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("index", Integer.valueOf(i7));
            jsonObject.addProperty("distance", strS);
            jsonObject.addProperty("time", strS2);
            String strGeometry = directionsRoute.geometry();
            Intrinsics.g(strGeometry);
            final FeatureCollection featureCollectionFromFeature = FeatureCollection.fromFeature(Feature.fromGeometry(LineString.fromPolyline(strGeometry, 6), jsonObject, strS4));
            int color = i7 == 0 ? ContextCompat.getColor(this$0.getContext(), R.color.route_line_select) : ContextCompat.getColor(this$0.getContext(), R.color.route_line);
            this$0.mRouteLayerIdList.add(strS4);
            this$0.mRouteMap.put(strS4, directionsRoute);
            ArrayList arrayList2 = arrayList;
            LineLayer lineLayerLineWidth = new LineLayer(strS4, strS3).lineColor(color).lineWidth(6.0d);
            LineCap lineCap = LineCap.ROUND;
            LineLayer lineLayerLineCap = lineLayerLineWidth.lineCap(lineCap);
            LineJoin lineJoin = LineJoin.ROUND;
            LineLayer lineLayerLineJoin = lineLayerLineCap.lineJoin(lineJoin);
            LineLayer lineLayerLineColor = new LineLayer(str, strS3).lineColor(ColorUtils.blendARGB(color, ViewCompat.MEASURED_STATE_MASK, 0.2f));
            String str2 = strS;
            LineLayer lineLayerLineJoin2 = lineLayerLineColor.lineBlur(1.0d).lineWidth(1.0d).lineGapWidth(6.0d).lineCap(lineCap).lineJoin(lineJoin);
            if (i7 > 0) {
                int i9 = i7 - 1;
                LayerUtils.addLayerBelow(it, lineLayerLineJoin, Intrinsics.s(ROUTE_LAYER_ID, Integer.valueOf(i9)));
                LayerUtils.addLayerBelow(it, lineLayerLineJoin2, Intrinsics.s(ROUTE_LAYER_ID, Integer.valueOf(i9)));
            } else {
                if (it.styleLayerExists(MARKER_LAYER_ID)) {
                    LayerUtils.addLayerBelow(it, lineLayerLineJoin, MARKER_LAYER_ID);
                    LayerUtils.addLayerBelow(it, lineLayerLineJoin2, MARKER_LAYER_ID);
                } else {
                    LayerUtils.addLayer(it, lineLayerLineJoin);
                    LayerUtils.addLayer(it, lineLayerLineJoin2);
                }
                this$0.mTopLayerId = strS4;
            }
            SourceUtils.addSource(it, GeoJsonSourceKt.geoJsonSource(strS3, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchRouteView$drawRoute$1$1$1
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
                    FeatureCollection featureCollection = featureCollectionFromFeature;
                    Intrinsics.i(featureCollection, "featureCollection");
                    GeoJsonSource.Builder.featureCollection$default(geoJsonSource, featureCollection, null, 2, null);
                }
            }));
            arrayList2.add(new SearchRouteItem(i7, strS4, strS2, str2));
            arrayList = arrayList2;
            i7 = i8;
            it2 = it3;
        }
        this$0.preRouteLength = routes.size();
        this$0.adapter.setSelectIndex(0);
        this$0.adapter.setData$com_carbit_library(arrayList);
        this$0.adapter.notifyDataSetChanged();
        final ArrayList arrayList3 = new ArrayList();
        Iterator it4 = routes.iterator();
        while (it4.hasNext()) {
            String strGeometry2 = ((DirectionsRoute) it4.next()).geometry();
            if (strGeometry2 != null) {
                List<Point> listCoordinates = LineString.fromPolyline(strGeometry2, 6).coordinates();
                Intrinsics.i(listCoordinates, "fromPolyline(geometry, C…RECISION_6).coordinates()");
                arrayList3.addAll(listCoordinates);
            }
        }
        Point coordinate = this$0.getSearchResult().getCoordinate();
        if (coordinate != null) {
            arrayList3.add(coordinate);
        }
        final MapView mapView = this$0.mapView;
        if (mapView == null) {
            return;
        }
        mapView.postDelayed(new Runnable() { // from class: com.carbit.map.sdk.ui.view.search.p
            @Override // java.lang.Runnable
            public final void run() {
                SearchRouteView.m1635drawRoute$lambda22$lambda21$lambda20(this.f2120b, mapView, arrayList3);
            }
        }, 80L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawRoute$lambda-22$lambda-21$lambda-20, reason: not valid java name */
    public static final void m1635drawRoute$lambda22$lambda21$lambda20(SearchRouteView this$0, MapView it, List coordinates) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "$it");
        Intrinsics.j(coordinates, "$coordinates");
        this$0.mEdgeInsets = new EdgeInsets(((double) it.getHeight()) / this$0.ratio, ((double) it.getWidth()) / this$0.ratio, ((double) it.getHeight()) / this$0.ratio, ((double) it.getWidth()) / this$0.ratio);
        MapExtensionsKt.moveCameraForCoordinates$default(it.getMapboxMap(), coordinates, null, this$0.mEdgeInsets, null, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goNavigation() {
        kotlinx.coroutines.k.b(null, new SearchRouteView$goNavigation$1$1(this.searchResult, null), 1, null);
        EventBus eventBus = EventBus.getDefault();
        MessageEvent messageEvent = new MessageEvent(MessageType.START_NAVIGATION_FORM_ROUTE);
        DirectionsRoute directionsRoute = this.mSelectRoute;
        Intrinsics.g(directionsRoute);
        eventBus.post(messageEvent.put(directionsRoute));
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setRequestRouteType(this.currentRouteType);
        SPUtils.getInstance().put(CarbitMapSDK.KEY_REQ_ROUTER_TYPE, carbitMapSDK.getRequestRouteType());
        finish();
    }

    private final void handleRoute(Point destination) {
        if (destination != null) {
            handleRoutePointData(destination);
            return;
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getSearchPointByIdCallback() == null) {
            XPopupUtil.INSTANCE.showToast(R.string.route_failed);
            return;
        }
        Function3<String, Function2<? super Double, ? super Double, Unit>, Function1<? super String, Unit>, Unit> searchPointByIdCallback = carbitMapSDK.getSearchPointByIdCallback();
        Intrinsics.g(searchPointByIdCallback);
        String id = this.searchResult.getId();
        Intrinsics.g(id);
        searchPointByIdCallback.invoke(id, new Function2<Double, Double, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchRouteView.handleRoute.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).doubleValue(), ((Number) obj2).doubleValue());
                return Unit.f48771a;
            }

            public final void invoke(double d7, double d8) {
                SearchRouteView.this.getSearchResult().setCoordinate(Point.fromLngLat(d8, d7));
                SearchRouteView searchRouteView = SearchRouteView.this;
                Point coordinate = searchRouteView.getSearchResult().getCoordinate();
                Intrinsics.g(coordinate);
                searchRouteView.handleRoutePointData(coordinate);
            }
        }, new Function1<String, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchRouteView.handleRoute.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable String str) {
                if (str == null) {
                    return;
                }
                XPopupUtil.showToast$default(XPopupUtil.INSTANCE, str, 0L, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRoutePointData(Point destination) {
        Unit unit;
        MapboxMap mapboxMap;
        MapboxMap mapboxMap2;
        Point locationPoint = CarbitMapSDK.INSTANCE.getLocationPoint();
        if (locationPoint == null) {
            unit = null;
        } else {
            L.d(TAG, "handleRoutePointData, origin: " + locationPoint + ", destination: " + destination);
            MapView mapView = this.mapView;
            if (mapView != null && (mapboxMap2 = mapView.getMapboxMap()) != null) {
                CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf(14.0d)).center(destination).bearing(Double.valueOf(0.0d)).build();
                Intrinsics.i(cameraOptionsBuild, "Builder().zoom(14.0).cen…ion).bearing(0.0).build()");
                mapboxMap2.setCamera(cameraOptionsBuild);
            }
            MapView mapView2 = this.mapView;
            if (mapView2 != null && (mapboxMap = mapView2.getMapboxMap()) != null && mapboxMap.getStyle() != null) {
                PointAnnotationManager pointAnnotationManager = this.pointAnnotationManager;
                if (pointAnnotationManager != null) {
                    pointAnnotationManager.deleteAll();
                }
                PointAnnotationManager pointAnnotationManager2 = this.pointAnnotationManager;
                if (pointAnnotationManager2 != null) {
                    PointAnnotationOptions pointAnnotationOptionsWithGeometry = new PointAnnotationOptions().withGeometry(locationPoint);
                    ImageUtil imageUtil = ImageUtil.INSTANCE;
                    Context context = getContext();
                    Intrinsics.i(context, "context");
                    int i7 = R.drawable.ic_origin;
                    int i8 = R.dimen.dp_16;
                    PointAnnotationOptions pointAnnotationOptionsWithIconImage = pointAnnotationOptionsWithGeometry.withIconImage(imageUtil.getBitmap(context, i7, i8, i8));
                    PointAnnotationOptions pointAnnotationOptionsWithGeometry2 = new PointAnnotationOptions().withGeometry(destination);
                    Context context2 = getContext();
                    Intrinsics.i(context2, "context");
                    pointAnnotationManager2.create(kotlin.collections.f.n(pointAnnotationOptionsWithIconImage, pointAnnotationOptionsWithGeometry2.withIconImage(imageUtil.getBitmap(context2, R.drawable.ic_destination, R.dimen.dp_18, R.dimen.dp_50))));
                }
            }
            requestDirectionRoute(locationPoint, destination);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            L.e(TAG, "location error");
            XPopupUtil.INSTANCE.showToast(R.string.route_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-3, reason: not valid java name */
    public static final void m1636init$lambda3(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        SearchResultItem searchResult = this$0.getSearchResult();
        ViewSearchRouteBinding viewSearchRouteBinding = this$0.viewSearchRouteBinding;
        Boolean isCollected = null;
        Boolean isCollected2 = viewSearchRouteBinding == null ? null : viewSearchRouteBinding.getIsCollected();
        if (isCollected2 == null) {
            ViewSearchRouteLandBinding viewSearchRouteLandBinding = this$0.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding != null) {
                isCollected = viewSearchRouteLandBinding.getIsCollected();
            }
        } else {
            isCollected = isCollected2;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(isCollected, bool)) {
            SearchFavoriteController.INSTANCE.remove(searchResult);
            ViewSearchRouteBinding viewSearchRouteBinding2 = this$0.viewSearchRouteBinding;
            if (viewSearchRouteBinding2 != null) {
                viewSearchRouteBinding2.setIsCollected(Boolean.FALSE);
            }
            ViewSearchRouteLandBinding viewSearchRouteLandBinding2 = this$0.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding2 != null) {
                viewSearchRouteLandBinding2.setIsCollected(Boolean.FALSE);
            }
            XPopupUtil.INSTANCE.showToast(R.string.toast_collect_remove);
        } else {
            SearchFavoriteController.INSTANCE.add(searchResult);
            ViewSearchRouteBinding viewSearchRouteBinding3 = this$0.viewSearchRouteBinding;
            if (viewSearchRouteBinding3 != null) {
                viewSearchRouteBinding3.setIsCollected(bool);
            }
            ViewSearchRouteLandBinding viewSearchRouteLandBinding3 = this$0.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding3 != null) {
                viewSearchRouteLandBinding3.setIsCollected(bool);
            }
            XPopupUtil.INSTANCE.showToast(R.string.toast_collect_success);
        }
        EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_COLLECT_CHANGE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-4, reason: not valid java name */
    public static final void m1637init$lambda4(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.mSelectRoute != null) {
            this$0.checkTracking();
            return;
        }
        TextView textView = this$0.startNavi;
        if (textView != null) {
            textView.setEnabled(false);
        }
        TextView textView2 = this$0.startNavi;
        if (textView2 != null) {
            textView2.setText(R.string.go);
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getLocationPoint() == null || this$0.getSearchResult().getCoordinate() == null) {
            L.e(TAG, "retry, location error");
            XPopupUtil.INSTANCE.showToast(R.string.route_failed);
            return;
        }
        Point locationPoint = carbitMapSDK.getLocationPoint();
        Intrinsics.g(locationPoint);
        Point coordinate = this$0.getSearchResult().getCoordinate();
        Intrinsics.g(coordinate);
        this$0.requestDirectionRoute(locationPoint, coordinate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-5, reason: not valid java name */
    public static final void m1638init$lambda5(SearchRouteView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        this$0.selectRoute(this$0.adapter.getItem(i7).getId());
        this$0.adapter.setSelectIndex(i7);
        this$0.adapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initRouter() {
        LinearLayout linearLayout;
        ImageButton imageButton;
        ImageButton imageButton2;
        ImageButton imageButton3;
        ImageButton imageButton4;
        ImageButton imageButton5;
        ImageButton imageButton6;
        L.d(TAG, "initRouter()");
        if (!CarbitMapSDK.INSTANCE.getRouteTypeEnable()) {
            ViewSearchRouteBinding viewSearchRouteBinding = this.viewSearchRouteBinding;
            linearLayout = viewSearchRouteBinding != null ? viewSearchRouteBinding.llRouterMode : null;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            handleRoute(this.searchResult.getCoordinate());
            return;
        }
        ViewSearchRouteBinding viewSearchRouteBinding2 = this.viewSearchRouteBinding;
        LinearLayout linearLayout2 = viewSearchRouteBinding2 == null ? null : viewSearchRouteBinding2.llRouterMode;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        ViewSearchRouteBinding viewSearchRouteBinding3 = this.viewSearchRouteBinding;
        if (viewSearchRouteBinding3 != null && (imageButton6 = viewSearchRouteBinding3.btnByCar) != null) {
            imageButton6.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1641initRouter$lambda6(this.f2116b, view);
                }
            });
        }
        ViewSearchRouteBinding viewSearchRouteBinding4 = this.viewSearchRouteBinding;
        if (viewSearchRouteBinding4 != null && (imageButton5 = viewSearchRouteBinding4.btnByBike) != null) {
            imageButton5.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1642initRouter$lambda7(this.f2123b, view);
                }
            });
        }
        ViewSearchRouteBinding viewSearchRouteBinding5 = this.viewSearchRouteBinding;
        if (viewSearchRouteBinding5 != null && (imageButton4 = viewSearchRouteBinding5.btnByWalk) != null) {
            imageButton4.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1643initRouter$lambda8(this.f2124b, view);
                }
            });
        }
        ViewSearchRouteLandBinding viewSearchRouteLandBinding = this.viewSearchRouteLandBinding;
        linearLayout = viewSearchRouteLandBinding != null ? viewSearchRouteLandBinding.llRouterMode : null;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ViewSearchRouteLandBinding viewSearchRouteLandBinding2 = this.viewSearchRouteLandBinding;
        if (viewSearchRouteLandBinding2 != null && (imageButton3 = viewSearchRouteLandBinding2.btnByCar) != null) {
            imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1644initRouter$lambda9(this.f2125b, view);
                }
            });
        }
        ViewSearchRouteLandBinding viewSearchRouteLandBinding3 = this.viewSearchRouteLandBinding;
        if (viewSearchRouteLandBinding3 != null && (imageButton2 = viewSearchRouteLandBinding3.btnByBike) != null) {
            imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1639initRouter$lambda10(this.f2126b, view);
                }
            });
        }
        ViewSearchRouteLandBinding viewSearchRouteLandBinding4 = this.viewSearchRouteLandBinding;
        if (viewSearchRouteLandBinding4 != null && (imageButton = viewSearchRouteLandBinding4.btnByWalk) != null) {
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1640initRouter$lambda11(this.f2127b, view);
                }
            });
        }
        handleRoute(this.searchResult.getCoordinate());
        if (this.currentRouteType == 0) {
            ViewSearchRouteBinding viewSearchRouteBinding6 = this.viewSearchRouteBinding;
            if (viewSearchRouteBinding6 != null) {
                viewSearchRouteBinding6.setSelectByCar(Boolean.TRUE);
            }
            ViewSearchRouteLandBinding viewSearchRouteLandBinding5 = this.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding5 != null) {
                viewSearchRouteLandBinding5.setSelectByCar(Boolean.TRUE);
            }
        }
        if (this.currentRouteType == 2) {
            ViewSearchRouteBinding viewSearchRouteBinding7 = this.viewSearchRouteBinding;
            if (viewSearchRouteBinding7 != null) {
                viewSearchRouteBinding7.setSelectByBike(Boolean.TRUE);
            }
            ViewSearchRouteLandBinding viewSearchRouteLandBinding6 = this.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding6 != null) {
                viewSearchRouteLandBinding6.setSelectByBike(Boolean.TRUE);
            }
        }
        if (this.currentRouteType == 3) {
            ViewSearchRouteBinding viewSearchRouteBinding8 = this.viewSearchRouteBinding;
            if (viewSearchRouteBinding8 != null) {
                viewSearchRouteBinding8.setSelectByWalk(Boolean.TRUE);
            }
            ViewSearchRouteLandBinding viewSearchRouteLandBinding7 = this.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding7 == null) {
                return;
            }
            viewSearchRouteLandBinding7.setSelectByWalk(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initRouter$lambda-10, reason: not valid java name */
    public static final void m1639initRouter$lambda10(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ViewSearchRouteLandBinding viewSearchRouteLandBinding = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding);
        Boolean bool = Boolean.FALSE;
        viewSearchRouteLandBinding.setSelectByCar(bool);
        ViewSearchRouteLandBinding viewSearchRouteLandBinding2 = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding2);
        viewSearchRouteLandBinding2.setSelectByBike(Boolean.TRUE);
        ViewSearchRouteLandBinding viewSearchRouteLandBinding3 = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding3);
        viewSearchRouteLandBinding3.setSelectByWalk(bool);
        this$0.currentRouteType = 2;
        this$0.handleRoute(this$0.getSearchResult().getCoordinate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initRouter$lambda-11, reason: not valid java name */
    public static final void m1640initRouter$lambda11(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ViewSearchRouteLandBinding viewSearchRouteLandBinding = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding);
        Boolean bool = Boolean.FALSE;
        viewSearchRouteLandBinding.setSelectByCar(bool);
        ViewSearchRouteLandBinding viewSearchRouteLandBinding2 = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding2);
        viewSearchRouteLandBinding2.setSelectByBike(bool);
        ViewSearchRouteLandBinding viewSearchRouteLandBinding3 = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding3);
        viewSearchRouteLandBinding3.setSelectByWalk(Boolean.TRUE);
        this$0.currentRouteType = 3;
        this$0.handleRoute(this$0.getSearchResult().getCoordinate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initRouter$lambda-6, reason: not valid java name */
    public static final void m1641initRouter$lambda6(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.currentRouteType == 0) {
            return;
        }
        ViewSearchRouteBinding viewSearchRouteBinding = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding);
        viewSearchRouteBinding.setSelectByCar(Boolean.TRUE);
        ViewSearchRouteBinding viewSearchRouteBinding2 = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding2);
        Boolean bool = Boolean.FALSE;
        viewSearchRouteBinding2.setSelectByBike(bool);
        ViewSearchRouteBinding viewSearchRouteBinding3 = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding3);
        viewSearchRouteBinding3.setSelectByWalk(bool);
        this$0.currentRouteType = 0;
        this$0.handleRoute(this$0.getSearchResult().getCoordinate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initRouter$lambda-7, reason: not valid java name */
    public static final void m1642initRouter$lambda7(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.currentRouteType == 2) {
            return;
        }
        ViewSearchRouteBinding viewSearchRouteBinding = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding);
        Boolean bool = Boolean.FALSE;
        viewSearchRouteBinding.setSelectByCar(bool);
        ViewSearchRouteBinding viewSearchRouteBinding2 = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding2);
        viewSearchRouteBinding2.setSelectByBike(Boolean.TRUE);
        ViewSearchRouteBinding viewSearchRouteBinding3 = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding3);
        viewSearchRouteBinding3.setSelectByWalk(bool);
        this$0.currentRouteType = 2;
        this$0.handleRoute(this$0.getSearchResult().getCoordinate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initRouter$lambda-8, reason: not valid java name */
    public static final void m1643initRouter$lambda8(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.currentRouteType == 3) {
            return;
        }
        ViewSearchRouteBinding viewSearchRouteBinding = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding);
        Boolean bool = Boolean.FALSE;
        viewSearchRouteBinding.setSelectByCar(bool);
        ViewSearchRouteBinding viewSearchRouteBinding2 = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding2);
        viewSearchRouteBinding2.setSelectByBike(bool);
        ViewSearchRouteBinding viewSearchRouteBinding3 = this$0.viewSearchRouteBinding;
        Intrinsics.g(viewSearchRouteBinding3);
        viewSearchRouteBinding3.setSelectByWalk(Boolean.TRUE);
        this$0.currentRouteType = 3;
        this$0.handleRoute(this$0.getSearchResult().getCoordinate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initRouter$lambda-9, reason: not valid java name */
    public static final void m1644initRouter$lambda9(SearchRouteView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        ViewSearchRouteLandBinding viewSearchRouteLandBinding = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding);
        viewSearchRouteLandBinding.setSelectByCar(Boolean.TRUE);
        ViewSearchRouteLandBinding viewSearchRouteLandBinding2 = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding2);
        Boolean bool = Boolean.FALSE;
        viewSearchRouteLandBinding2.setSelectByBike(bool);
        ViewSearchRouteLandBinding viewSearchRouteLandBinding3 = this$0.viewSearchRouteLandBinding;
        Intrinsics.g(viewSearchRouteLandBinding3);
        viewSearchRouteLandBinding3.setSelectByWalk(bool);
        this$0.currentRouteType = 0;
        this$0.handleRoute(this$0.getSearchResult().getCoordinate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMapClick$lambda-24, reason: not valid java name */
    public static final void m1646onMapClick$lambda24(SearchRouteView this$0, Expected it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        List list = (List) it.getValue();
        if (list == null) {
            return;
        }
        if (list.isEmpty()) {
            L.w(TAG, "list is empty");
            return;
        }
        this$0.selectRoute(((QueriedFeature) CollectionsKt___CollectionsKt.g0(list)).getFeature().id());
        this$0.adapter.setSelectIndex(((QueriedFeature) CollectionsKt___CollectionsKt.g0(list)).getFeature().getNumberProperty("index").intValue());
        this$0.adapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removePreRoute(Style style) {
        int i7 = this.preRouteLength;
        if (i7 > 0) {
            if (i7 >= 0) {
                int i8 = 0;
                while (true) {
                    int i9 = i8 + 1;
                    style.removeStyleLayer(Intrinsics.s(ROUTE_LAYER_ID, Integer.valueOf(i8)));
                    style.removeStyleLayer(ROUTE_LAYER_ID + i8 + STROKE_SUFFIX);
                    style.removeStyleSource(Intrinsics.s(ROUTE_SOURCE_ID, Integer.valueOf(i8)));
                    if (i8 == i7) {
                        break;
                    } else {
                        i8 = i9;
                    }
                }
            }
            this.preRouteLength = 0;
        }
    }

    private final void requestDirectionRoute(Point originPoint, Point destinationPoint) {
        final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
        RoutePresenter.INSTANCE.requestRoutes(originPoint, destinationPoint, this.currentRouteType, new C05181(loadingPopupViewShowLoadingDialog$default, this), new Function1<List<? extends DirectionsRoute>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchRouteView.requestDirectionRoute.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends DirectionsRoute>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull List<? extends DirectionsRoute> it) {
                Intrinsics.j(it, "it");
                XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                TextView textView = this.startNavi;
                if (textView != null) {
                    textView.setEnabled(true);
                }
                TextView textView2 = this.startNavi;
                if (textView2 != null) {
                    textView2.setText(R.string.go);
                }
                this.drawRoute(it);
            }
        });
    }

    private final void selectRoute(final String id) {
        if (TextUtils.isEmpty(id)) {
            L.e(TAG, "select route id is null");
            return;
        }
        if (this.mapView == null) {
            L.e(TAG, "mapView is null");
            return;
        }
        this.mSelectRoute = this.mRouteMap.get(id);
        MapView mapView = this.mapView;
        Intrinsics.g(mapView);
        MapboxMap mapboxMap = mapView.getMapboxMap();
        for (final String str : this.mRouteLayerIdList) {
            mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.search.v
                @Override // com.mapbox.maps.Style.OnStyleLoaded
                public final void onStyleLoaded(Style style) {
                    SearchRouteView.m1647selectRoute$lambda26$lambda25(str, id, this, style);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: selectRoute$lambda-26$lambda-25, reason: not valid java name */
    public static final void m1647selectRoute$lambda26$lambda25(String layerId, String str, SearchRouteView this$0, Style style) {
        Intrinsics.j(layerId, "$layerId");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "style");
        Layer layer = LayerUtils.getLayer(style, layerId);
        if (!(layer instanceof LineLayer)) {
            layer = null;
        }
        LineLayer lineLayer = (LineLayer) layer;
        if (lineLayer == null) {
            MapboxLogger.logE(LayerUtils.TAG, "Given layerId = " + layerId + " is not requested type in Layer");
            lineLayer = null;
        }
        String strS = Intrinsics.s(layerId, STROKE_SUFFIX);
        Layer layer2 = LayerUtils.getLayer(style, strS);
        if (!(layer2 instanceof LineLayer)) {
            layer2 = null;
        }
        LineLayer lineLayer2 = (LineLayer) layer2;
        if (lineLayer2 == null) {
            MapboxLogger.logE(LayerUtils.TAG, "Given layerId = " + strS + " is not requested type in Layer");
            lineLayer2 = null;
        }
        if (!TextUtils.equals(layerId, str)) {
            int color = this$0.getResources().getColor(R.color.route_line);
            if (lineLayer != null) {
                lineLayer.lineColor(color);
            }
            if (lineLayer2 == null) {
                return;
            }
            lineLayer2.lineColor(ColorUtils.blendARGB(color, ViewCompat.MEASURED_STATE_MASK, 0.2f));
            return;
        }
        LayerPosition layerPosition = new LayerPosition(this$0.mTopLayerId, null, null);
        int color2 = this$0.getResources().getColor(R.color.route_line_select);
        style.moveStyleLayer(layerId, layerPosition);
        style.moveStyleLayer(Intrinsics.s(layerId, STROKE_SUFFIX), layerPosition);
        this$0.mTopLayerId = layerId;
        if (lineLayer != null) {
            lineLayer.lineColor(color2);
        }
        if (lineLayer2 == null) {
            return;
        }
        lineLayer2.lineColor(ColorUtils.blendARGB(color2, ViewCompat.MEASURED_STATE_MASK, 0.2f));
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final SearchResultItem getSearchResult() {
        return this.searchResult;
    }

    public final void init() {
        MapboxMap mapboxMap;
        ViewSearchRouteBinding viewSearchRouteBinding = this.viewSearchRouteBinding;
        TextView textView = null;
        MapView mapView = viewSearchRouteBinding == null ? null : viewSearchRouteBinding.mapView;
        if (mapView == null) {
            ViewSearchRouteLandBinding viewSearchRouteLandBinding = this.viewSearchRouteLandBinding;
            mapView = viewSearchRouteLandBinding == null ? null : viewSearchRouteLandBinding.mapView;
        }
        this.mapView = mapView;
        final MapboxMap mapboxMap2 = mapView == null ? null : mapView.getMapboxMap();
        ViewSearchRouteBinding viewSearchRouteBinding2 = this.viewSearchRouteBinding;
        if (viewSearchRouteBinding2 != null) {
            viewSearchRouteBinding2.setSearchRoute(this.searchResult);
        }
        ViewSearchRouteLandBinding viewSearchRouteLandBinding2 = this.viewSearchRouteLandBinding;
        if (viewSearchRouteLandBinding2 != null) {
            viewSearchRouteLandBinding2.setSearchRoute(this.searchResult);
        }
        String id = this.searchResult.getId();
        if (id != null) {
            ViewSearchRouteBinding viewSearchRouteBinding3 = this.viewSearchRouteBinding;
            if (viewSearchRouteBinding3 != null) {
                viewSearchRouteBinding3.setIsCollected(Boolean.valueOf(SearchFavoriteController.INSTANCE.isCollected(id)));
            }
            ViewSearchRouteLandBinding viewSearchRouteLandBinding3 = this.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding3 != null) {
                viewSearchRouteLandBinding3.setIsCollected(Boolean.valueOf(SearchFavoriteController.INSTANCE.isCollected(id)));
            }
        }
        ViewSearchRouteBinding viewSearchRouteBinding4 = this.viewSearchRouteBinding;
        ToolbarView toolbarView = viewSearchRouteBinding4 == null ? null : viewSearchRouteBinding4.toolbar;
        if (toolbarView == null) {
            ViewSearchRouteLandBinding viewSearchRouteLandBinding4 = this.viewSearchRouteLandBinding;
            toolbarView = viewSearchRouteLandBinding4 == null ? null : viewSearchRouteLandBinding4.toolbar;
        }
        if (viewSearchRouteBinding4 != null) {
            viewSearchRouteBinding4.setShowImgRight(Boolean.valueOf((Intrinsics.e(this.searchResult.getId(), "1") || Intrinsics.e(this.searchResult.getId(), "2")) ? false : true));
        }
        ViewSearchRouteLandBinding viewSearchRouteLandBinding5 = this.viewSearchRouteLandBinding;
        if (viewSearchRouteLandBinding5 != null) {
            viewSearchRouteLandBinding5.setShowImgRight(Boolean.valueOf((Intrinsics.e(this.searchResult.getId(), "1") || Intrinsics.e(this.searchResult.getId(), "2")) ? false : true));
        }
        if (toolbarView != null) {
            toolbarView.setOnBtnImageRightClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1636init$lambda3(this.f2131b, view);
                }
            });
        }
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(toolbarView, 0);
        }
        ViewSearchRouteBinding viewSearchRouteBinding5 = this.viewSearchRouteBinding;
        TextView textView2 = viewSearchRouteBinding5 == null ? null : viewSearchRouteBinding5.startNavi;
        if (textView2 == null) {
            ViewSearchRouteLandBinding viewSearchRouteLandBinding6 = this.viewSearchRouteLandBinding;
            if (viewSearchRouteLandBinding6 != null) {
                textView = viewSearchRouteLandBinding6.startNavi;
            }
        } else {
            textView = textView2;
        }
        this.startNavi = textView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.search.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchRouteView.m1637init$lambda4(this.f2132b, view);
                }
            });
        }
        MapView mapView2 = this.mapView;
        if (mapView2 != null) {
            MapSettingUtilKt.initPreviewSettings(mapView2);
        }
        MapView mapView3 = this.mapView;
        if (mapView3 != null && (mapboxMap = mapView3.getMapboxMap()) != null) {
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().pitch(Double.valueOf(0.0d)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().pitch(0.0).build()");
            mapboxMap.setCamera(cameraOptionsBuild);
        }
        if (mapboxMap2 != null) {
            Context context = getContext();
            Intrinsics.i(context, "context");
            MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
            MapSettingUtilKt.loadMyStyle(mapboxMap2, context, mapSettingUtil.getMapStyle(), false, mapSettingUtil.getSkinType(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchRouteView.init.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Style) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull Style it) {
                    AnnotationPlugin annotations;
                    Intrinsics.j(it, "it");
                    MapboxMap mapboxMap3 = mapboxMap2;
                    if (mapboxMap3 != null) {
                        MapExtensionsKt.switchTraffic(mapboxMap3, Boolean.valueOf(MapSettingUtil.INSTANCE.getTrafficSwitch()));
                    }
                    Context context2 = this.getContext();
                    Intrinsics.i(context2, "context");
                    MapExtensionsKt.loadPointImages(it, context2);
                    L.d(SearchRouteView.TAG, "onStyleLoaded:" + it + '}');
                    SearchRouteView searchRouteView = this;
                    MapView mapView4 = searchRouteView.mapView;
                    PointAnnotationManager pointAnnotationManagerCreatePointAnnotationManager = null;
                    if (mapView4 != null && (annotations = AnnotationPluginImplKt.getAnnotations(mapView4)) != null) {
                        pointAnnotationManagerCreatePointAnnotationManager = PointAnnotationManagerKt.createPointAnnotationManager(annotations, new AnnotationConfig(null, SearchRouteView.MARKER_LAYER_ID, null, null, 13, null));
                    }
                    searchRouteView.pointAnnotationManager = pointAnnotationManagerCreatePointAnnotationManager;
                    this.initRouter();
                }
            });
        }
        if (mapboxMap2 != null) {
            GesturesUtils.addOnMapClickListener(mapboxMap2, this);
        }
        ViewSearchRouteBinding viewSearchRouteBinding6 = this.viewSearchRouteBinding;
        if (viewSearchRouteBinding6 != null) {
            viewSearchRouteBinding6.setAdapter(this.adapter);
        }
        ViewSearchRouteLandBinding viewSearchRouteLandBinding7 = this.viewSearchRouteLandBinding;
        if (viewSearchRouteLandBinding7 != null) {
            viewSearchRouteLandBinding7.setAdapter(this.adapter);
        }
        this.adapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.search.y
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SearchRouteView.m1638init$lambda5(this.f2133a, baseQuickAdapter, view, i7);
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        onStart();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onDestroy() {
        super.onDestroy();
        MapView mapView = this.mapView;
        if (mapView == null) {
            return;
        }
        mapView.onDestroy();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onStop();
    }

    @Override // com.mapbox.maps.plugin.gestures.OnMapClickListener
    public boolean onMapClick(@NotNull Point point) {
        Intrinsics.j(point, "point");
        MapView mapView = this.mapView;
        MapboxMap mapboxMap = mapView == null ? null : mapView.getMapboxMap();
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap != null ? mapboxMap.pixelForCoordinate(point) : null;
        if (screenCoordinatePixelForCoordinate == null) {
            L.e(TAG, "clicked is null");
            return false;
        }
        double d7 = 50;
        mapboxMap.queryRenderedFeatures(new RenderedQueryGeometry(new ScreenBox(new ScreenCoordinate(screenCoordinatePixelForCoordinate.getX() - d7, screenCoordinatePixelForCoordinate.getY() - d7), new ScreenCoordinate(screenCoordinatePixelForCoordinate.getX() + d7, screenCoordinatePixelForCoordinate.getY() + d7))), new RenderedQueryOptions(this.mRouteLayerIdList, ExpressionDslKt.literal(true)), new QueryFeaturesCallback() { // from class: com.carbit.map.sdk.ui.view.search.o
            @Override // com.mapbox.maps.QueryFeaturesCallback
            public final void run(Expected expected) {
                SearchRouteView.m1646onMapClick$lambda24(this.f2119a, expected);
            }
        });
        return false;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStart() {
        LocationComponentPlugin locationComponent;
        super.onStart();
        MapView mapView = this.mapView;
        if (mapView != null) {
            mapView.onStart();
        }
        MapView mapView2 = this.mapView;
        if (mapView2 == null || (locationComponent = LocationComponentUtils.getLocationComponent(mapView2)) == null) {
            return;
        }
        locationComponent.addOnIndicatorPositionChangedListener(this.onIndicatorPositionChangedListener);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStop() {
        LocationComponentPlugin locationComponent;
        super.onStop();
        MapView mapView = this.mapView;
        if (mapView != null) {
            mapView.onStop();
        }
        MapView mapView2 = this.mapView;
        if (mapView2 == null || (locationComponent = LocationComponentUtils.getLocationComponent(mapView2)) == null) {
            return;
        }
        locationComponent.removeOnIndicatorPositionChangedListener(this.onIndicatorPositionChangedListener);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        kotlinx.coroutines.l.d(s1.f53158b, d1.c(), null, new C05171(null), 2, null);
    }

    public final void setSearchResult(@NotNull SearchResultItem searchResultItem) {
        Intrinsics.j(searchResultItem, "<set-?>");
        this.searchResult = searchResultItem;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchRouteView(@NotNull Context context, @NotNull SearchResultItem searchResult) {
        this(context, null, searchResult, false, 10, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(searchResult, "searchResult");
    }

    public /* synthetic */ SearchRouteView(Context context, AttributeSet attributeSet, SearchResultItem searchResultItem, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, searchResultItem, (i7 & 8) != 0 ? true : z6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchRouteView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull SearchResultItem searchResult, boolean z6) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(searchResult, "searchResult");
        this.searchResult = searchResult;
        this.onIndicatorPositionChangedListener = new OnIndicatorPositionChangedListener() { // from class: com.carbit.map.sdk.ui.view.search.m
            @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener
            public final void onIndicatorPositionChanged(Point point) {
                Intrinsics.j(point, "it");
            }
        };
        this.ratio = 10.0d;
        this.mRouteLayerIdList = new ArrayList<>();
        this.mRouteMap = new HashMap<>();
        this.adapter = new SearchRouteAdapter();
        this.currentRouteType = CarbitMapSDK.INSTANCE.getRequestRouteType();
        inflate(z6 ? R.layout.view_search_route_land : R.layout.view_search_route);
        if (z6) {
            this.viewSearchRouteLandBinding = (ViewSearchRouteLandBinding) getMBinding();
        } else {
            this.viewSearchRouteBinding = (ViewSearchRouteBinding) getMBinding();
        }
        init();
    }
}
