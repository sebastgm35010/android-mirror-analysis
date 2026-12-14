package com.carbit.map.sdk.ui.view.search;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.databinding.ViewDataBinding;
import com.blankj.utilcode.util.NetworkUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.http.data.ApiResponse;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.listener.OnItemClickListener;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewSearchResultBinding;
import com.carbit.map.sdk.databinding.ViewSearchResultLandBinding;
import com.carbit.map.sdk.entity.SearchResultAddress;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.ui.adapter.search.SearchResultAdapter;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.CarbitMapSearchEngine;
import com.carbit.map.sdk.utils.ImageUtil;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.sdk.utils.MapSettingUtilKt;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.observable.eventdata.MapLoadedEventData;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.annotation.Annotation;
import com.mapbox.maps.plugin.annotation.AnnotationPluginImplKt;
import com.mapbox.maps.plugin.annotation.generated.OnPointAnnotationClickListener;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotation;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManagerKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import com.mapbox.maps.plugin.delegates.listeners.OnMapLoadedListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001IBe\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0002\u0010\u0011J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0002J\u0016\u00107\u001a\u0002042\f\u00108\u001a\b\u0012\u0004\u0012\u0002090#H\u0002J\u0018\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\bH\u0002J\u0006\u0010>\u001a\u000204J\b\u0010?\u001a\u000204H\u0014J\b\u0010@\u001a\u000204H\u0016J\b\u0010A\u001a\u000204H\u0014J\u0010\u0010B\u001a\u0002042\u0006\u0010C\u001a\u00020DH\u0007J\b\u0010E\u001a\u000204H\u0016J\b\u0010F\u001a\u000204H\u0016J\b\u0010G\u001a\u000204H\u0016J\u0016\u0010H\u001a\u0002042\f\u00108\u001a\b\u0012\u0004\u0012\u0002090#H\u0002R\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/carbit/map/sdk/ui/view/search/SearchResultView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "searchKeyWord", "", "searchMapBox_id", "category", "titleKeyWord", "", "group", "", "land", "isAddAddress", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZ)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getGroup", "()Z", "mAdapter", "Lcom/carbit/map/sdk/ui/adapter/search/SearchResultAdapter;", "mEdgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "mapView", "Lcom/mapbox/maps/MapView;", "onMapLoaderListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnMapLoadedListener;", "pointAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationManager;", "pointAnnotations", "", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotation;", "ratio", "", "getSearchKeyWord", "setSearchKeyWord", "getSearchMapBox_id", "setSearchMapBox_id", "getTitleKeyWord", "()I", "setTitleKeyWord", "(I)V", "viewSearchResultBinding", "Lcom/carbit/map/sdk/databinding/ViewSearchResultBinding;", "viewSearchResultLandBinding", "Lcom/carbit/map/sdk/databinding/ViewSearchResultLandBinding;", "addMarker", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "cameraToResultList", "list", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "drawTextToPoint", "Landroid/graphics/Bitmap;", "bitmap", "text", "init", "onAttachedToWindow", "onDestroy", "onDetachedFromWindow", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onStart", "onStop", "onThemeUpdate", "showResult", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResultView extends CustomView<ViewDataBinding> {

    @NotNull
    private static final String TAG = "SearchResultView";

    @Nullable
    private String category;
    private final boolean group;
    private final boolean isAddAddress;
    private final boolean land;
    private SearchResultAdapter mAdapter;
    private EdgeInsets mEdgeInsets;

    @Nullable
    private MapView mapView;

    @Nullable
    private OnMapLoadedListener onMapLoaderListener;
    private PointAnnotationManager pointAnnotationManager;
    private List<PointAnnotation> pointAnnotations;
    private final double ratio;

    @Nullable
    private String searchKeyWord;

    @Nullable
    private String searchMapBox_id;
    private int titleKeyWord;

    @Nullable
    private ViewSearchResultBinding viewSearchResultBinding;

    @Nullable
    private ViewSearchResultLandBinding viewSearchResultLandBinding;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageType.values().length];
            iArr[MessageType.START_NAVIGATION_FORM_ROUTE.ordinal()] = 1;
            iArr[MessageType.SETTING_GROUP_DESTINATION_SCCUESS.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, int i7) {
        this(context, null, null, null, null, i7, false, false, false, 478, null);
        Intrinsics.j(context, "context");
    }

    private final void addMarker(Point point) {
        CameraAnimationsPlugin camera;
        PointAnnotationManager pointAnnotationManager = this.pointAnnotationManager;
        if (pointAnnotationManager == null) {
            Intrinsics.B("pointAnnotationManager");
            pointAnnotationManager = null;
        }
        PointAnnotationOptions pointAnnotationOptionsWithGeometry = new PointAnnotationOptions().withGeometry(point);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.red_marker);
        Intrinsics.i(bitmapDecodeResource, "decodeResource(\n        …                        )");
        this.pointAnnotations = pointAnnotationManager.create(kotlin.collections.e.e(pointAnnotationOptionsWithGeometry.withIconImage(bitmapDecodeResource).withIconOffset(kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(-9.0d)))));
        MapView mapView = this.mapView;
        if (mapView == null || (camera = CameraAnimationsUtils.getCamera(mapView)) == null) {
            return;
        }
        CameraOptions.Builder builderZoom = new CameraOptions.Builder().center(point).zoom(Double.valueOf(13.0d));
        EdgeInsets edgeInsets = this.mEdgeInsets;
        if (edgeInsets == null) {
            Intrinsics.B("mEdgeInsets");
            edgeInsets = null;
        }
        CameraOptions cameraOptionsBuild = builderZoom.padding(edgeInsets).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().center(point).…\n                .build()");
        CameraAnimationsPlugin.DefaultImpls.flyTo$default(camera, cameraOptionsBuild, null, 2, null);
    }

    private final void cameraToResultList(List<SearchResultItem> list) {
        MapboxMap mapboxMap;
        try {
            MapView mapView = this.mapView;
            if (mapView != null && (mapboxMap = mapView.getMapboxMap()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((SearchResultItem) obj).getCoordinate() != null) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Point coordinate = ((SearchResultItem) it.next()).getCoordinate();
                    Intrinsics.g(coordinate);
                    arrayList2.add(coordinate);
                }
                EdgeInsets edgeInsets = this.mEdgeInsets;
                if (edgeInsets == null) {
                    Intrinsics.B("mEdgeInsets");
                    edgeInsets = null;
                }
                MapExtensionsKt.moveCameraForCoordinates$default(mapboxMap, arrayList2, null, edgeInsets, null, 10, null);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private final Bitmap drawTextToPoint(Bitmap bitmap, String text) {
        Paint paint = new Paint(1);
        paint.setColor(getResources().getColor(R.color.annotation_red));
        paint.setTextSize(getResources().getDimension(R.dimen.sp_10));
        Rect rect = new Rect();
        paint.getTextBounds(text, 0, text.length(), rect);
        return ImageUtil.INSTANCE.drawTextToBitmap(bitmap, text, paint, (bitmap.getWidth() - rect.width()) / 2, getResources().getDimensionPixelSize(R.dimen.dp_14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    public static final void m1630init$lambda0(MapLoadedEventData it) {
        Intrinsics.j(it, "it");
        L.d(TAG, "onMapLoaded");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-3, reason: not valid java name */
    public static final boolean m1631init$lambda3(SearchResultView this$0, PointAnnotation it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        if (!NetworkUtils.isConnected()) {
            XPopupUtil.INSTANCE.showToast(R.string.network_error);
        }
        SearchResultAdapter searchResultAdapter = this$0.mAdapter;
        if (searchResultAdapter == null) {
            Intrinsics.B("mAdapter");
            searchResultAdapter = null;
        }
        for (SearchResultItem searchResultItem : searchResultAdapter.getData()) {
            if (Intrinsics.e(searchResultItem.getCoordinate(), it.getPoint())) {
                EventBus.getDefault().post(new MessageEvent(this$0.getGroup() ? MessageType.SETTING_GROUP_DESTINATION_SCCUESS : MessageType.GO_SEARCH_ROUTE).put(searchResultItem));
                return true;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-4, reason: not valid java name */
    public static final void m1632init$lambda4(SearchResultView this$0, BaseQuickAdapter noName_0, View noName_1, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(noName_1, "$noName_1");
        if (!NetworkUtils.isConnected()) {
            XPopupUtil.INSTANCE.showToast(R.string.network_error);
            return;
        }
        SearchResultAdapter searchResultAdapter = this$0.mAdapter;
        SearchResultAdapter searchResultAdapter2 = null;
        if (searchResultAdapter == null) {
            Intrinsics.B("mAdapter");
            searchResultAdapter = null;
        }
        SearchResultItem item = searchResultAdapter.getItem(i7);
        if (this$0.isAddAddress) {
            SearchResultAddress address = item.getAddress();
            if (TextUtils.isEmpty(address == null ? null : address.getAddress())) {
                XPopupUtil.INSTANCE.showToast(R.string.sdk_add_place_error_none_addrsss);
                return;
            }
        }
        if (this$0.isAddAddress) {
            EventBus.getDefault().post(new MessageEvent(MessageType.SEARCH_ADD_HOME_COMPANY_ADDRESS_RESULT).put(item));
            this$0.finish();
            return;
        }
        EventBus eventBus = EventBus.getDefault();
        MessageEvent messageEvent = new MessageEvent(this$0.getGroup() ? MessageType.SETTING_GROUP_DESTINATION_SCCUESS : MessageType.GO_SEARCH_ROUTE);
        SearchResultAdapter searchResultAdapter3 = this$0.mAdapter;
        if (searchResultAdapter3 == null) {
            Intrinsics.B("mAdapter");
        } else {
            searchResultAdapter2 = searchResultAdapter3;
        }
        eventBus.post(messageEvent.put(searchResultAdapter2.getItem(i7)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-6$lambda-5, reason: not valid java name */
    public static final void m1633init$lambda6$lambda5(SearchResultView this$0, MapView it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "$it");
        this$0.mEdgeInsets = new EdgeInsets(((double) it.getHeight()) / this$0.ratio, ((double) it.getWidth()) / this$0.ratio, ((double) it.getHeight()) / this$0.ratio, ((double) it.getWidth()) / this$0.ratio);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showResult(List<SearchResultItem> list) {
        int i7 = 0;
        int i8 = 0;
        for (Object obj : list) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.f.u();
            }
            ((SearchResultItem) obj).setIndex(i8);
            i8 = i9;
        }
        if (list.isEmpty()) {
            XPopupUtil.INSTANCE.showToast(R.string.search_no_result);
            finish();
            return;
        }
        SearchResultAdapter searchResultAdapter = this.mAdapter;
        SearchResultAdapter searchResultAdapter2 = null;
        if (searchResultAdapter == null) {
            Intrinsics.B("mAdapter");
            searchResultAdapter = null;
        }
        searchResultAdapter.setData$com_carbit_library(CollectionsKt___CollectionsKt.U0(list));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((SearchResultItem) obj2).getCoordinate() != null) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, 10));
        for (Object obj3 : arrayList) {
            int i10 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            PointAnnotationOptions pointAnnotationOptions = new PointAnnotationOptions();
            Point coordinate = ((SearchResultItem) obj3).getCoordinate();
            Intrinsics.g(coordinate);
            PointAnnotationOptions pointAnnotationOptionsWithGeometry = pointAnnotationOptions.withGeometry(coordinate);
            ImageUtil imageUtil = ImageUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.i(context, "context");
            Drawable poiDrawable = imageUtil.getPoiDrawable(context, i10);
            Intrinsics.g(poiDrawable);
            arrayList2.add(pointAnnotationOptionsWithGeometry.withIconImage(DrawableKt.toBitmap$default(poiDrawable, 0, 0, null, 7, null)));
            i7 = i10;
        }
        PointAnnotationManager pointAnnotationManager = this.pointAnnotationManager;
        if (pointAnnotationManager == null) {
            Intrinsics.B("pointAnnotationManager");
            pointAnnotationManager = null;
        }
        this.pointAnnotations = pointAnnotationManager.create(arrayList2);
        cameraToResultList(list);
        SearchResultAdapter searchResultAdapter3 = this.mAdapter;
        if (searchResultAdapter3 == null) {
            Intrinsics.B("mAdapter");
        } else {
            searchResultAdapter2 = searchResultAdapter3;
        }
        searchResultAdapter2.notifyDataSetChanged();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    public final boolean getGroup() {
        return this.group;
    }

    @Nullable
    public final String getSearchKeyWord() {
        return this.searchKeyWord;
    }

    @Nullable
    public final String getSearchMapBox_id() {
        return this.searchMapBox_id;
    }

    public final int getTitleKeyWord() {
        return this.titleKeyWord;
    }

    public final void init() {
        MapboxMap mapboxMap;
        MapboxMap mapboxMap2;
        MapboxMap mapboxMap3;
        ViewSearchResultBinding viewSearchResultBinding = this.viewSearchResultBinding;
        if (viewSearchResultBinding != null) {
            viewSearchResultBinding.setSearchTitle(this.titleKeyWord != 0 ? getContext().getString(this.titleKeyWord) : this.searchKeyWord);
        }
        ViewSearchResultLandBinding viewSearchResultLandBinding = this.viewSearchResultLandBinding;
        if (viewSearchResultLandBinding != null) {
            viewSearchResultLandBinding.setSearchTitle(this.titleKeyWord != 0 ? getContext().getString(this.titleKeyWord) : this.searchKeyWord);
        }
        ViewSearchResultBinding viewSearchResultBinding2 = this.viewSearchResultBinding;
        if (viewSearchResultBinding2 != null) {
            viewSearchResultBinding2.setDetailVisiable(Boolean.FALSE);
        }
        ViewSearchResultLandBinding viewSearchResultLandBinding2 = this.viewSearchResultLandBinding;
        if (viewSearchResultLandBinding2 != null) {
            viewSearchResultLandBinding2.setDetailVisiable(Boolean.FALSE);
        }
        ViewSearchResultBinding viewSearchResultBinding3 = this.viewSearchResultBinding;
        SearchResultAdapter searchResultAdapter = null;
        MapView mapView = viewSearchResultBinding3 == null ? null : viewSearchResultBinding3.mapView;
        if (mapView == null) {
            ViewSearchResultLandBinding viewSearchResultLandBinding3 = this.viewSearchResultLandBinding;
            mapView = viewSearchResultLandBinding3 == null ? null : viewSearchResultLandBinding3.mapView;
        }
        this.mapView = mapView;
        if (mapView != null) {
            MapSettingUtilKt.initPreviewSettings(mapView);
        }
        MapView mapView2 = this.mapView;
        if (mapView2 != null && (mapboxMap3 = mapView2.getMapboxMap()) != null) {
            Context context = getContext();
            Intrinsics.i(context, "context");
            MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
            MapSettingUtilKt.loadMyStyle(mapboxMap3, context, mapSettingUtil.getMapStyle(), false, mapSettingUtil.getSkinType(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView.init.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Style) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull Style it) {
                    String searchKeyWord;
                    MapboxMap mapboxMap4;
                    Intrinsics.j(it, "it");
                    Unit unit = null;
                    final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
                    MapView mapView3 = SearchResultView.this.mapView;
                    if (mapView3 != null && (mapboxMap4 = mapView3.getMapboxMap()) != null) {
                        MapExtensionsKt.switchTraffic(mapboxMap4, Boolean.valueOf(MapSettingUtil.INSTANCE.getTrafficSwitch()));
                    }
                    PointAnnotationManager pointAnnotationManager = SearchResultView.this.pointAnnotationManager;
                    if (pointAnnotationManager == null) {
                        Intrinsics.B("pointAnnotationManager");
                        pointAnnotationManager = null;
                    }
                    pointAnnotationManager.deleteAll();
                    SearchResultAdapter searchResultAdapter2 = SearchResultView.this.mAdapter;
                    if (searchResultAdapter2 == null) {
                        Intrinsics.B("mAdapter");
                        searchResultAdapter2 = null;
                    }
                    searchResultAdapter2.getData().clear();
                    L.d(SearchResultView.TAG, "init: searchKeyWord: " + ((Object) SearchResultView.this.getSearchKeyWord()) + ", searchMapBox_id: " + ((Object) SearchResultView.this.getSearchMapBox_id()) + " category: " + ((Object) SearchResultView.this.getCategory()));
                    SearchResultView.this.getSearchKeyWord();
                    String searchMapBox_id = SearchResultView.this.getSearchMapBox_id();
                    if (searchMapBox_id != null) {
                        final SearchResultView searchResultView = SearchResultView.this;
                        CarbitMapSearchEngine.INSTANCE.queryRetrieveSuggest(searchMapBox_id, new Function1<List<? extends SearchResultItem>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView$init$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((List<SearchResultItem>) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@Nullable List<SearchResultItem> list) {
                                XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                List<SearchResultItem> list2 = list;
                                if (list2 != null && !list2.isEmpty()) {
                                    searchResultView.showResult(list);
                                } else {
                                    xPopupUtil.showToast(R.string.search_no_result);
                                    searchResultView.finish();
                                }
                            }
                        }, new Function1<ApiResponse<Object>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView$init$1$2$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((ApiResponse<Object>) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@Nullable ApiResponse<Object> apiResponse) {
                                XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                if (apiResponse != null) {
                                    String str = apiResponse.message;
                                    Intrinsics.i(str, "error.message");
                                    XPopupUtil.showToast$default(xPopupUtil, str, 0L, 2, null);
                                }
                                searchResultView.finish();
                            }
                        });
                        unit = Unit.f48771a;
                    }
                    if (unit == null && (searchKeyWord = SearchResultView.this.getSearchKeyWord()) != null) {
                        final SearchResultView searchResultView2 = SearchResultView.this;
                        CarbitMapSearchEngine.INSTANCE.queryForward(searchKeyWord, new Function1<List<? extends SearchResultItem>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView$init$1$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((List<SearchResultItem>) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@Nullable List<SearchResultItem> list) {
                                XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                List<SearchResultItem> list2 = list;
                                if (list2 != null && !list2.isEmpty()) {
                                    searchResultView2.showResult(list);
                                } else {
                                    xPopupUtil.showToast(R.string.search_no_result);
                                    searchResultView2.finish();
                                }
                            }
                        }, new Function1<ApiResponse<Object>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView$init$1$3$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((ApiResponse<Object>) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@Nullable ApiResponse<Object> apiResponse) {
                                XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                if (apiResponse != null) {
                                    String str = apiResponse.message;
                                    Intrinsics.i(str, "error.message");
                                    XPopupUtil.showToast$default(xPopupUtil, str, 0L, 2, null);
                                }
                                searchResultView2.finish();
                            }
                        });
                    }
                    String category = SearchResultView.this.getCategory();
                    if (category == null) {
                        return;
                    }
                    final SearchResultView searchResultView3 = SearchResultView.this;
                    CarbitMapSearchEngine.queryForCategory$default(CarbitMapSearchEngine.INSTANCE, category, new Function1<List<? extends SearchResultItem>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView$init$1$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((List<SearchResultItem>) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@Nullable List<SearchResultItem> list) {
                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                            xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                            List<SearchResultItem> list2 = list;
                            if (list2 != null && !list2.isEmpty()) {
                                searchResultView3.showResult(list);
                            } else {
                                xPopupUtil.showToast(R.string.search_no_result);
                                searchResultView3.finish();
                            }
                        }
                    }, new Function1<ApiResponse<Object>, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView$init$1$4$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((ApiResponse<Object>) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@Nullable ApiResponse<Object> apiResponse) {
                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                            xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                            if (apiResponse != null) {
                                String str = apiResponse.message;
                                Intrinsics.i(str, "error.message");
                                XPopupUtil.showToast$default(xPopupUtil, str, 0L, 2, null);
                            }
                            searchResultView3.finish();
                        }
                    }, 0, 8, null);
                }
            });
        }
        MapView mapView3 = this.mapView;
        if (mapView3 != null && (mapboxMap2 = mapView3.getMapboxMap()) != null) {
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(CarbitMapSDK.INSTANCE.getLocationPoint()).zoom(Double.valueOf(12.0d)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().center(CarbitM…Point).zoom(12.0).build()");
            mapboxMap2.setCamera(cameraOptionsBuild);
        }
        SearchResultAdapter searchResultAdapter2 = new SearchResultAdapter();
        this.mAdapter = searchResultAdapter2;
        ViewSearchResultBinding viewSearchResultBinding4 = this.viewSearchResultBinding;
        if (viewSearchResultBinding4 != null) {
            viewSearchResultBinding4.setAdapter(searchResultAdapter2);
        }
        ViewSearchResultLandBinding viewSearchResultLandBinding4 = this.viewSearchResultLandBinding;
        if (viewSearchResultLandBinding4 != null) {
            SearchResultAdapter searchResultAdapter3 = this.mAdapter;
            if (searchResultAdapter3 == null) {
                Intrinsics.B("mAdapter");
                searchResultAdapter3 = null;
            }
            viewSearchResultLandBinding4.setAdapter(searchResultAdapter3);
        }
        MapView mapView4 = this.mapView;
        if (mapView4 != null && (mapboxMap = mapView4.getMapboxMap()) != null) {
            mapboxMap.addOnMapLoadedListener(new OnMapLoadedListener() { // from class: com.carbit.map.sdk.ui.view.search.h
                @Override // com.mapbox.maps.plugin.delegates.listeners.OnMapLoadedListener
                public final void onMapLoaded(MapLoadedEventData mapLoadedEventData) {
                    SearchResultView.m1630init$lambda0(mapLoadedEventData);
                }
            });
        }
        MapView mapView5 = this.mapView;
        if (mapView5 != null) {
            this.pointAnnotationManager = PointAnnotationManagerKt.createPointAnnotationManager$default(AnnotationPluginImplKt.getAnnotations(mapView5), null, 1, null);
        }
        PointAnnotationManager pointAnnotationManager = this.pointAnnotationManager;
        if (pointAnnotationManager == null) {
            Intrinsics.B("pointAnnotationManager");
            pointAnnotationManager = null;
        }
        pointAnnotationManager.addClickListener(new OnPointAnnotationClickListener() { // from class: com.carbit.map.sdk.ui.view.search.i
            @Override // com.mapbox.maps.plugin.annotation.OnAnnotationClickListener
            public final boolean onAnnotationClick(Annotation annotation) {
                return SearchResultView.m1631init$lambda3(this.f2111a, (PointAnnotation) annotation);
            }
        });
        SearchResultAdapter searchResultAdapter4 = this.mAdapter;
        if (searchResultAdapter4 == null) {
            Intrinsics.B("mAdapter");
        } else {
            searchResultAdapter = searchResultAdapter4;
        }
        searchResultAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.carbit.map.sdk.ui.view.search.j
            @Override // com.carbit.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                SearchResultView.m1632init$lambda4(this.f2113a, baseQuickAdapter, view, i7);
            }
        });
        final MapView mapView6 = this.mapView;
        if (mapView6 == null) {
            return;
        }
        mapView6.post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.search.k
            @Override // java.lang.Runnable
            public final void run() {
                SearchResultView.m1633init$lambda6$lambda5(this.f2114b, mapView6);
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        EventBus.getDefault().register(this);
        super.onAttachedToWindow();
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
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) {
        Intrinsics.j(event, "event");
        int i7 = WhenMappings.$EnumSwitchMapping$0[event.getType().ordinal()];
        if (i7 == 1 || i7 == 2) {
            finish();
        }
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStart() {
        super.onStart();
        MapView mapView = this.mapView;
        if (mapView == null) {
            return;
        }
        mapView.onStart();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStop() {
        super.onStop();
        MapView mapView = this.mapView;
        if (mapView == null) {
            return;
        }
        mapView.onStop();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        MapView mapView = this.mapView;
        MapboxMap mapboxMap = mapView == null ? null : mapView.getMapboxMap();
        if (mapboxMap == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapSettingUtil.getMapStyle(), false, mapSettingUtil.getSkinType(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.search.SearchResultView.onThemeUpdate.1
            public final void invoke(@NotNull Style it) {
                Intrinsics.j(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }
        });
    }

    public final void setCategory(@Nullable String str) {
        this.category = str;
    }

    public final void setSearchKeyWord(@Nullable String str) {
        this.searchKeyWord = str;
    }

    public final void setSearchMapBox_id(@Nullable String str) {
        this.searchMapBox_id = str;
    }

    public final void setTitleKeyWord(int i7) {
        this.titleKeyWord = i7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, null, null, null, i7, false, false, false, 476, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, int i7) {
        this(context, attributeSet, str, null, null, i7, false, false, false, 472, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, int i7) {
        this(context, attributeSet, str, str2, null, i7, false, false, false, 464, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, @Nullable String str3, int i7) {
        this(context, attributeSet, str, str2, str3, i7, false, false, false, 448, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, @Nullable String str3, int i7, boolean z6) {
        this(context, attributeSet, str, str2, str3, i7, z6, false, false, 384, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, @Nullable String str3, int i7, boolean z6, boolean z7) {
        this(context, attributeSet, str, str2, str3, i7, z6, z7, false, 256, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ SearchResultView(Context context, AttributeSet attributeSet, String str, String str2, String str3, int i7, boolean z6, boolean z7, boolean z8, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? null : attributeSet, (i8 & 4) != 0 ? null : str, (i8 & 8) != 0 ? null : str2, (i8 & 16) != 0 ? null : str3, i7, (i8 & 64) != 0 ? false : z6, (i8 & 128) != 0 ? true : z7, (i8 & 256) != 0 ? false : z8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchResultView(@NotNull Context context, @Nullable AttributeSet attributeSet, @Nullable String str, @Nullable String str2, @Nullable String str3, int i7, boolean z6, boolean z7, boolean z8) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        this.searchKeyWord = str;
        this.searchMapBox_id = str2;
        this.category = str3;
        this.titleKeyWord = i7;
        this.group = z6;
        this.land = z7;
        this.isAddAddress = z8;
        this.ratio = 10.0d;
        inflate(z7 ? R.layout.view_search_result_land : R.layout.view_search_result);
        if (z7) {
            this.viewSearchResultLandBinding = (ViewSearchResultLandBinding) getMBinding();
        } else {
            this.viewSearchResultBinding = (ViewSearchResultBinding) getMBinding();
        }
        init();
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(getMBinding().getRoot().findViewById(R.id.toolbar), 0);
        }
    }
}
