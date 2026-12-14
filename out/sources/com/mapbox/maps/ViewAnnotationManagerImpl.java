package com.mapbox.maps;

import android.graphics.Rect;
import android.os.Looper;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.AnyThread;
import androidx.annotation.LayoutRes;
import androidx.annotation.VisibleForTesting;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.extension.style.layers.properties.generated.ProjectionName;
import com.mapbox.maps.extension.style.projection.generated.StyleProjectionUtils;
import com.mapbox.maps.renderer.MapboxRenderThread;
import com.mapbox.maps.viewannotation.OnViewAnnotationUpdatedListener;
import com.mapbox.maps.viewannotation.ViewAnnotation;
import com.mapbox.maps.viewannotation.ViewAnnotationManager;
import com.mapbox.maps.viewannotation.ViewAnnotationUpdateMode;
import com.mapbox.maps.viewannotation.ViewAnnotationVisibility;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 p2\u00020\u00012\u00020\u0002:\u0001pB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020'H\u0016J\u0018\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000fH\u0016J\u001a\u0010.\u001a\u00020\u000e2\b\b\u0001\u00101\u001a\u0002022\u0006\u00100\u001a\u00020\u000fH\u0016J6\u0010.\u001a\u00020,2\b\b\u0001\u00101\u001a\u0002022\u0006\u00100\u001a\u00020\u000f2\u0006\u00103\u001a\u0002042\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020,06H\u0016J)\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0001¢\u0006\u0004\b>\u0010?J;\u0010@\u001a\u0004\u0018\u00010A2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e2\b\u0010B\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010=2\b\u0010E\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0002\u0010FJ\u0010\u0010G\u001a\u00020,2\u0006\u00100\u001a\u00020\u000fH\u0002J\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u001e2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001eH\u0002J\u0006\u0010K\u001a\u00020,J \u0010L\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0M2\u0006\u0010N\u001a\u00020\nH\u0002J,\u0010O\u001a\u0004\u0018\u0001HP\"\u0006\b\u0000\u0010P\u0018\u00012\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002HP0RH\u0082\b¢\u0006\u0002\u0010SJ\u0012\u0010T\u001a\u0004\u0018\u00010\u000e2\u0006\u0010N\u001a\u00020\nH\u0016J\u0012\u0010U\u001a\u0004\u0018\u00010\u000f2\u0006\u0010N\u001a\u00020\nH\u0016J\u0012\u0010V\u001a\u0004\u0018\u00010\u000f2\u0006\u0010/\u001a\u00020\u000eH\u0016J\u0019\u0010W\u001a\u0004\u0018\u00010;2\b\u00109\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0002\bXJ\b\u0010Y\u001a\u00020ZH\u0017J\u0016\u0010[\u001a\u00020,2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001f0$H\u0017J\u0016\u0010]\u001a\u00020,2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0018\u0010_\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000fH\u0002J\u0018\u0010a\u001a\u00020,2\u0006\u0010b\u001a\u00020\n2\u0006\u0010c\u001a\u00020\u000bH\u0002J\b\u0010d\u001a\u00020,H\u0016J\u0010\u0010e\u001a\u00020,2\u0006\u0010-\u001a\u00020'H\u0016J\u0010\u0010f\u001a\u00020g2\u0006\u0010/\u001a\u00020\u000eH\u0016J\u0010\u0010h\u001a\u00020,2\u0006\u0010i\u001a\u00020ZH\u0017J\u0018\u0010j\u001a\u00020g2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000fH\u0016J\u0018\u0010k\u001a\u00020,2\u0006\u0010c\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020mH\u0002J\u0010\u0010n\u001a\u00020,2\u0006\u00100\u001a\u00020\u000fH\u0002J\f\u0010o\u001a\u00020I*\u00020\u000fH\u0002R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010*¨\u0006q"}, d2 = {"Lcom/mapbox/maps/ViewAnnotationManagerImpl;", "Lcom/mapbox/maps/viewannotation/ViewAnnotationManager;", "Lcom/mapbox/maps/ViewAnnotationPositionsUpdateListener;", "mapView", "Lcom/mapbox/maps/MapView;", "viewAnnotationsLayout", "Landroid/widget/FrameLayout;", "(Lcom/mapbox/maps/MapView;Landroid/widget/FrameLayout;)V", "annotationMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/mapbox/maps/viewannotation/ViewAnnotation;", "annotations", "", "Landroid/view/View;", "Lcom/mapbox/maps/ViewAnnotationOptions;", "getAnnotations", "()Ljava/util/Map;", "currentlyDrawnViewIdSet", "", "idLookupMap", "getIdLookupMap$sdk_publicRelease$annotations", "()V", "getIdLookupMap$sdk_publicRelease", "()Ljava/util/concurrent/ConcurrentHashMap;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "pixelRatio", "", "positionDescriptorCurrentList", "", "Lcom/mapbox/maps/ViewAnnotationPositionDescriptor;", "renderThread", "Lcom/mapbox/maps/renderer/MapboxRenderThread;", "unpositionedViews", "updatedPositionsList", "", "viewUpdatedListenerSet", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/viewannotation/OnViewAnnotationUpdatedListener;", "getViewUpdatedListenerSet$sdk_publicRelease$annotations", "getViewUpdatedListenerSet$sdk_publicRelease", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "addOnViewAnnotationUpdatedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addViewAnnotation", "view", "options", "resId", "", "asyncInflater", "Landroidx/asynclayoutinflater/view/AsyncLayoutInflater;", "asyncInflateCallback", "Lkotlin/Function1;", "calculateCoordinateBoundForAnnotation", "Lcom/mapbox/maps/CoordinateBounds;", "viewAnnotationOptions", "annotationFrame", "Landroid/graphics/Rect;", "zoom", "", "calculateCoordinateBoundForAnnotation$sdk_publicRelease", "(Lcom/mapbox/maps/ViewAnnotationOptions;Landroid/graphics/Rect;Ljava/lang/Double;)Lcom/mapbox/maps/CoordinateBounds;", "cameraForAnnotations", "Lcom/mapbox/maps/CameraOptions;", "edgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "bearing", "pitch", "(Ljava/util/List;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "checkAssociatedFeatureIdUniqueness", "coordinatesFromAnnotations", "Lcom/mapbox/geojson/Point;", "annotationOptions", "destroy", "findByFeatureId", "Lkotlin/Pair;", "featureId", "getValue", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "expected", "Lcom/mapbox/bindgen/Expected;", "(Lcom/mapbox/bindgen/Expected;)Ljava/lang/Object;", "getViewAnnotationByFeatureId", "getViewAnnotationOptionsByFeatureId", "getViewAnnotationOptionsByView", "getViewAnnotationOptionsFrame", "getViewAnnotationOptionsFrame$sdk_publicRelease", "getViewAnnotationUpdateMode", "Lcom/mapbox/maps/viewannotation/ViewAnnotationUpdateMode;", "onViewAnnotationPositionsUpdate", "positions", "positionAnnotationViews", "positionDescriptorUpdatedList", "prepareViewAnnotation", "inflatedView", "remove", "internalId", "annotation", "removeAllViewAnnotations", "removeOnViewAnnotationUpdatedListener", "removeViewAnnotation", "", "setViewAnnotationUpdateMode", "mode", "updateViewAnnotation", "updateVisibilityAndNotifyUpdateListeners", "currentVisibility", "Lcom/mapbox/maps/viewannotation/ViewAnnotationVisibility;", "validateOptions", "coordinate", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ViewAnnotationManagerImpl implements ViewAnnotationManager, ViewAnnotationPositionsUpdateListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXCEPTION_TEXT_ASSOCIATED_FEATURE_ID_ALREADY_EXISTS = "View annotation with associatedFeatureId=%s already exists!";

    @NotNull
    public static final String EXCEPTION_TEXT_GEOMETRY_IS_NULL = "Geometry can not be null!";
    private static final int MAX_ADJUST_BOUNDS_COUNTER = 2;

    @NotNull
    private static final String TAG = "ViewAnnotationImpl";

    @NotNull
    private final ConcurrentHashMap<String, ViewAnnotation> annotationMap;

    @NotNull
    private final Set<String> currentlyDrawnViewIdSet;

    @NotNull
    private final ConcurrentHashMap<View, String> idLookupMap;

    @NotNull
    private final MapboxMap mapboxMap;
    private final float pixelRatio;

    @NotNull
    private List<ViewAnnotationPositionDescriptor> positionDescriptorCurrentList;

    @NotNull
    private final MapboxRenderThread renderThread;

    @NotNull
    private final Set<View> unpositionedViews;

    @NotNull
    private volatile List<ViewAnnotationPositionDescriptor> updatedPositionsList;

    @NotNull
    private final FrameLayout viewAnnotationsLayout;

    @NotNull
    private final CopyOnWriteArraySet<OnViewAnnotationUpdatedListener> viewUpdatedListenerSet;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0002\b\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/maps/ViewAnnotationManagerImpl$Companion;", "", "()V", "EXCEPTION_TEXT_ASSOCIATED_FEATURE_ID_ALREADY_EXISTS", "", "EXCEPTION_TEXT_GEOMETRY_IS_NULL", "MAX_ADJUST_BOUNDS_COUNTER", "", "TAG", "needToReorderZ", "", "positionDescriptorCurrentList", "", "Lcom/mapbox/maps/ViewAnnotationPositionDescriptor;", "positionDescriptorUpdatedList", "needToReorderZ$sdk_publicRelease", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting(otherwise = 2)
        public final boolean needToReorderZ$sdk_publicRelease(@NotNull List<ViewAnnotationPositionDescriptor> positionDescriptorCurrentList, @NotNull List<ViewAnnotationPositionDescriptor> positionDescriptorUpdatedList) {
            Intrinsics.j(positionDescriptorCurrentList, "positionDescriptorCurrentList");
            Intrinsics.j(positionDescriptorUpdatedList, "positionDescriptorUpdatedList");
            if (positionDescriptorCurrentList.size() < positionDescriptorUpdatedList.size()) {
                return true;
            }
            if (!positionDescriptorCurrentList.isEmpty() && !positionDescriptorUpdatedList.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i7 = 0;
                int i8 = 0;
                while (i7 < positionDescriptorCurrentList.size() && i8 < positionDescriptorUpdatedList.size()) {
                    if (Intrinsics.e(positionDescriptorCurrentList.get(i7).getIdentifier(), positionDescriptorUpdatedList.get(i8).getIdentifier())) {
                        i7++;
                        i8++;
                    } else {
                        if (linkedHashSet.contains(positionDescriptorUpdatedList.get(i8).getIdentifier())) {
                            return true;
                        }
                        while (i7 < positionDescriptorCurrentList.size() && !Intrinsics.e(positionDescriptorCurrentList.get(i7).getIdentifier(), positionDescriptorUpdatedList.get(i8).getIdentifier())) {
                            String identifier = positionDescriptorCurrentList.get(i7).getIdentifier();
                            Intrinsics.i(identifier, "positionDescriptorCurren…[currentIndex].identifier");
                            linkedHashSet.add(identifier);
                            i7++;
                        }
                    }
                }
                while (i8 < positionDescriptorUpdatedList.size()) {
                    if (linkedHashSet.contains(positionDescriptorUpdatedList.get(i8).getIdentifier())) {
                        return true;
                    }
                    i8++;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewAnnotationAnchor.values().length];
            iArr[ViewAnnotationAnchor.TOP.ordinal()] = 1;
            iArr[ViewAnnotationAnchor.TOP_LEFT.ordinal()] = 2;
            iArr[ViewAnnotationAnchor.TOP_RIGHT.ordinal()] = 3;
            iArr[ViewAnnotationAnchor.BOTTOM.ordinal()] = 4;
            iArr[ViewAnnotationAnchor.BOTTOM_LEFT.ordinal()] = 5;
            iArr[ViewAnnotationAnchor.BOTTOM_RIGHT.ordinal()] = 6;
            iArr[ViewAnnotationAnchor.LEFT.ordinal()] = 7;
            iArr[ViewAnnotationAnchor.RIGHT.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ViewAnnotationManagerImpl(@NotNull MapView mapView, @NotNull FrameLayout viewAnnotationsLayout) {
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(viewAnnotationsLayout, "viewAnnotationsLayout");
        this.viewAnnotationsLayout = viewAnnotationsLayout;
        MapboxMap mapboxMap = mapView.getMapboxMap();
        this.mapboxMap = mapboxMap;
        this.renderThread = mapView.getMapController$sdk_publicRelease().getRenderer().getRenderThread$sdk_publicRelease();
        this.pixelRatio = mapView.getResources().getDisplayMetrics().density;
        viewAnnotationsLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        mapView.addView(viewAnnotationsLayout, 1);
        mapView.requestDisallowInterceptTouchEvent(false);
        mapboxMap.setViewAnnotationPositionsUpdateListener$sdk_publicRelease(this);
        this.annotationMap = new ConcurrentHashMap<>();
        this.idLookupMap = new ConcurrentHashMap<>();
        this.currentlyDrawnViewIdSet = new LinkedHashSet();
        this.unpositionedViews = new LinkedHashSet();
        this.viewUpdatedListenerSet = new CopyOnWriteArraySet<>();
        this.updatedPositionsList = new ArrayList();
        this.positionDescriptorCurrentList = kotlin.collections.f.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addViewAnnotation$lambda-0, reason: not valid java name */
    public static final void m1837addViewAnnotation$lambda0(Function1 asyncInflateCallback, ViewAnnotationManagerImpl this$0, ViewAnnotationOptions options, View view, int i7, ViewGroup viewGroup) {
        Intrinsics.j(asyncInflateCallback, "$asyncInflateCallback");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(options, "$options");
        Intrinsics.j(view, "view");
        asyncInflateCallback.invoke(this$0.prepareViewAnnotation(view, options));
    }

    private final void checkAssociatedFeatureIdUniqueness(ViewAnnotationOptions options) {
        String associatedFeatureId = options.getAssociatedFeatureId();
        if (associatedFeatureId == null || ((View) findByFeatureId(associatedFeatureId).getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()) == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
        String str = String.format(EXCEPTION_TEXT_ASSOCIATED_FEATURE_ID_ALREADY_EXISTS, Arrays.copyOf(new Object[]{associatedFeatureId}, 1));
        Intrinsics.i(str, "java.lang.String.format(format, *args)");
        throw new MapboxViewAnnotationException(str);
    }

    private final Point coordinate(ViewAnnotationOptions viewAnnotationOptions) {
        Geometry geometry = viewAnnotationOptions.getGeometry();
        if (geometry != null) {
            return (Point) geometry;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.Point");
    }

    private final List<Point> coordinatesFromAnnotations(List<ViewAnnotationOptions> annotationOptions) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = annotationOptions.iterator();
        while (it.hasNext()) {
            Geometry geometry = ((ViewAnnotationOptions) it.next()).getGeometry();
            if (geometry != null) {
                arrayList.add((Point) geometry);
            }
        }
        return arrayList;
    }

    private final Pair<View, ViewAnnotationOptions> findByFeatureId(String featureId) {
        for (java.util.Map.Entry<String, ViewAnnotation> entry : this.annotationMap.entrySet()) {
            String key = entry.getKey();
            ViewAnnotation value = entry.getValue();
            Expected<String, ViewAnnotationOptions> viewAnnotationOptions$sdk_publicRelease = this.mapboxMap.getViewAnnotationOptions$sdk_publicRelease(key);
            if (viewAnnotationOptions$sdk_publicRelease.isError()) {
                throw new MapboxViewAnnotationException(viewAnnotationOptions$sdk_publicRelease.getError());
            }
            ViewAnnotationOptions value2 = viewAnnotationOptions$sdk_publicRelease.getValue();
            if (value2 != null && Intrinsics.e(value2.getAssociatedFeatureId(), featureId)) {
                return TuplesKt.a(value.getView(), value2);
            }
        }
        return TuplesKt.a(null, null);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getIdLookupMap$sdk_publicRelease$annotations() {
    }

    private final /* synthetic */ <V> V getValue(Expected<String, V> expected) {
        if (expected.isError()) {
            throw new MapboxViewAnnotationException(expected.getError());
        }
        return expected.getValue();
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getViewUpdatedListenerSet$sdk_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewAnnotationPositionsUpdate$lambda-12, reason: not valid java name */
    public static final void m1838onViewAnnotationPositionsUpdate$lambda12(ViewAnnotationManagerImpl this$0, List immutablePositionListCopy, long j7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(immutablePositionListCopy, "$immutablePositionListCopy");
        this$0.positionAnnotationViews(immutablePositionListCopy);
    }

    private final void positionAnnotationViews(List<ViewAnnotationPositionDescriptor> positionDescriptorUpdatedList) {
        boolean zNeedToReorderZ$sdk_publicRelease = INSTANCE.needToReorderZ$sdk_publicRelease(this.positionDescriptorCurrentList, positionDescriptorUpdatedList);
        this.positionDescriptorCurrentList = positionDescriptorUpdatedList;
        boolean z6 = positionDescriptorUpdatedList.size() == 1 && (positionDescriptorUpdatedList.get(0).getWidth() == -2 || positionDescriptorUpdatedList.get(0).getHeight() == -2);
        if (!z6) {
            for (String str : this.currentlyDrawnViewIdSet) {
                Iterator<ViewAnnotationPositionDescriptor> it = positionDescriptorUpdatedList.iterator();
                int i7 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (!Intrinsics.e(it.next().getIdentifier(), str)) {
                            i7++;
                        } else if (i7 == -1) {
                        }
                    }
                    ViewAnnotation viewAnnotation = this.annotationMap.get(str);
                    if (viewAnnotation != null && viewAnnotation.getView().getVisibility() == 0) {
                        this.viewAnnotationsLayout.removeView(viewAnnotation.getView());
                        updateVisibilityAndNotifyUpdateListeners(viewAnnotation, ViewAnnotationVisibility.INVISIBLE);
                    }
                }
            }
        }
        List<ViewAnnotationPositionDescriptor> list = positionDescriptorUpdatedList;
        for (ViewAnnotationPositionDescriptor viewAnnotationPositionDescriptor : list) {
            ViewAnnotation viewAnnotation2 = this.annotationMap.get(viewAnnotationPositionDescriptor.getIdentifier());
            if (viewAnnotation2 != null) {
                View view = viewAnnotation2.getView();
                view.setTranslationX((float) viewAnnotationPositionDescriptor.getLeftTopCoordinate().getX());
                view.setTranslationY((float) viewAnnotationPositionDescriptor.getLeftTopCoordinate().getY());
                FrameLayout.LayoutParams viewLayoutParams = viewAnnotation2.getViewLayoutParams();
                int measuredWidth = viewAnnotation2.getMeasuredWidth();
                ViewAnnotation.Companion companion = ViewAnnotation.INSTANCE;
                if (measuredWidth == companion.getUSER_FIXED_DIMENSION$sdk_publicRelease()) {
                    viewLayoutParams.width = viewAnnotationPositionDescriptor.getWidth();
                }
                if (viewAnnotation2.getMeasuredHeight() == companion.getUSER_FIXED_DIMENSION$sdk_publicRelease()) {
                    viewLayoutParams.height = viewAnnotationPositionDescriptor.getHeight();
                }
                if (!this.currentlyDrawnViewIdSet.contains(viewAnnotationPositionDescriptor.getIdentifier()) && this.viewAnnotationsLayout.indexOfChild(viewAnnotation2.getView()) == -1) {
                    this.viewAnnotationsLayout.addView(viewAnnotation2.getView(), viewAnnotation2.getViewLayoutParams());
                    updateVisibilityAndNotifyUpdateListeners(viewAnnotation2, viewAnnotation2.getView().getVisibility() == 0 ? ViewAnnotationVisibility.VISIBLE_AND_POSITIONED : ViewAnnotationVisibility.INVISIBLE);
                }
                if (!getViewUpdatedListenerSet$sdk_publicRelease().isEmpty()) {
                    for (OnViewAnnotationUpdatedListener onViewAnnotationUpdatedListener : getViewUpdatedListenerSet$sdk_publicRelease()) {
                        if (viewAnnotationPositionDescriptor.getWidth() > 0 && viewAnnotationPositionDescriptor.getHeight() > 0) {
                            View view2 = viewAnnotation2.getView();
                            ScreenCoordinate leftTopCoordinate = viewAnnotationPositionDescriptor.getLeftTopCoordinate();
                            Intrinsics.i(leftTopCoordinate, "descriptor.leftTopCoordinate");
                            onViewAnnotationUpdatedListener.onViewAnnotationPositionUpdated(view2, leftTopCoordinate, viewAnnotationPositionDescriptor.getWidth(), viewAnnotationPositionDescriptor.getHeight());
                        }
                    }
                }
                if (this.unpositionedViews.remove(viewAnnotation2.getView())) {
                    viewAnnotation2.getView().setVisibility(0);
                    updateVisibilityAndNotifyUpdateListeners(viewAnnotation2, ViewAnnotationVisibility.VISIBLE_AND_POSITIONED);
                }
                if (zNeedToReorderZ$sdk_publicRelease) {
                    viewAnnotation2.getView().bringToFront();
                }
            }
        }
        if (z6) {
            return;
        }
        this.currentlyDrawnViewIdSet.clear();
        for (ViewAnnotationPositionDescriptor viewAnnotationPositionDescriptor2 : list) {
            Set<String> set = this.currentlyDrawnViewIdSet;
            String identifier = viewAnnotationPositionDescriptor2.getIdentifier();
            Intrinsics.i(identifier, "it.identifier");
            set.add(identifier);
        }
    }

    private final View prepareViewAnnotation(final View inflatedView, ViewAnnotationOptions options) {
        checkAssociatedFeatureIdUniqueness(options);
        ViewGroup.LayoutParams layoutParams = inflatedView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        ViewAnnotationOptions.Builder builder = options.toBuilder();
        Integer width = options.getWidth();
        if (width == null) {
            width = Integer.valueOf(layoutParams2.width);
        }
        ViewAnnotationOptions.Builder builderWidth = builder.width(width);
        Integer height = options.getHeight();
        if (height == null) {
            height = Integer.valueOf(layoutParams2.height);
        }
        ViewAnnotationOptions updatedOptions = builderWidth.height(height).build();
        final ViewAnnotation viewAnnotation = new ViewAnnotation(inflatedView, null, options.getVisible() == null, ViewAnnotationVisibility.INITIAL, layoutParams2, options.getWidth() != null ? ViewAnnotation.INSTANCE.getUSER_FIXED_DIMENSION$sdk_publicRelease() : layoutParams2.width, options.getHeight() != null ? ViewAnnotation.INSTANCE.getUSER_FIXED_DIMENSION$sdk_publicRelease() : layoutParams2.height, 2, null);
        final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mapbox.maps.s
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewAnnotationManagerImpl.m1839prepareViewAnnotation$lambda14(viewAnnotation, inflatedView, this);
            }
        };
        final ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.mapbox.maps.t
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                ViewAnnotationManagerImpl.m1840prepareViewAnnotation$lambda15(viewAnnotation, inflatedView, this);
            }
        };
        viewAnnotation.setAttachStateListener(new View.OnAttachStateChangeListener() { // from class: com.mapbox.maps.ViewAnnotationManagerImpl.prepareViewAnnotation.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View v6) {
                Intrinsics.j(v6, "v");
                inflatedView.getViewTreeObserver().addOnDrawListener(onDrawListener);
                inflatedView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View v6) {
                Intrinsics.j(v6, "v");
                inflatedView.getViewTreeObserver().removeOnDrawListener(onDrawListener);
                inflatedView.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        });
        inflatedView.addOnAttachStateChangeListener(viewAnnotation.getAttachStateListener());
        this.annotationMap.put(viewAnnotation.getId(), viewAnnotation);
        this.idLookupMap.put(inflatedView, viewAnnotation.getId());
        MapboxMap mapboxMap = this.mapboxMap;
        String id = viewAnnotation.getId();
        Intrinsics.i(updatedOptions, "updatedOptions");
        Expected<String, None> expectedAddViewAnnotation$sdk_publicRelease = mapboxMap.addViewAnnotation$sdk_publicRelease(id, updatedOptions);
        if (expectedAddViewAnnotation$sdk_publicRelease.isError()) {
            throw new MapboxViewAnnotationException(expectedAddViewAnnotation$sdk_publicRelease.getError());
        }
        expectedAddViewAnnotation$sdk_publicRelease.getValue();
        return inflatedView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: prepareViewAnnotation$lambda-14, reason: not valid java name */
    public static final void m1839prepareViewAnnotation$lambda14(ViewAnnotation viewAnnotation, View inflatedView, ViewAnnotationManagerImpl this$0) {
        Intrinsics.j(viewAnnotation, "$viewAnnotation");
        Intrinsics.j(inflatedView, "$inflatedView");
        Intrinsics.j(this$0, "this$0");
        int measuredWidth = viewAnnotation.getMeasuredWidth();
        ViewAnnotation.Companion companion = ViewAnnotation.INSTANCE;
        if (measuredWidth != companion.getUSER_FIXED_DIMENSION$sdk_publicRelease() && inflatedView.getMeasuredWidth() > 0 && inflatedView.getMeasuredWidth() != viewAnnotation.getMeasuredWidth()) {
            viewAnnotation.setMeasuredWidth(inflatedView.getMeasuredWidth());
            MapboxMap mapboxMap = this$0.mapboxMap;
            String id = viewAnnotation.getId();
            ViewAnnotationOptions viewAnnotationOptionsBuild = new ViewAnnotationOptions.Builder().width(Integer.valueOf(inflatedView.getMeasuredWidth())).build();
            Intrinsics.i(viewAnnotationOptionsBuild, "Builder()\n              …h)\n              .build()");
            Expected<String, None> expectedUpdateViewAnnotation$sdk_publicRelease = mapboxMap.updateViewAnnotation$sdk_publicRelease(id, viewAnnotationOptionsBuild);
            if (expectedUpdateViewAnnotation$sdk_publicRelease.isError()) {
                throw new MapboxViewAnnotationException(expectedUpdateViewAnnotation$sdk_publicRelease.getError());
            }
            expectedUpdateViewAnnotation$sdk_publicRelease.getValue();
        }
        if (viewAnnotation.getMeasuredHeight() == companion.getUSER_FIXED_DIMENSION$sdk_publicRelease() || inflatedView.getMeasuredHeight() <= 0 || inflatedView.getMeasuredHeight() == viewAnnotation.getMeasuredHeight()) {
            return;
        }
        viewAnnotation.setMeasuredHeight(inflatedView.getMeasuredHeight());
        MapboxMap mapboxMap2 = this$0.mapboxMap;
        String id2 = viewAnnotation.getId();
        ViewAnnotationOptions viewAnnotationOptionsBuild2 = new ViewAnnotationOptions.Builder().height(Integer.valueOf(inflatedView.getMeasuredHeight())).build();
        Intrinsics.i(viewAnnotationOptionsBuild2, "Builder()\n              …t)\n              .build()");
        Expected<String, None> expectedUpdateViewAnnotation$sdk_publicRelease2 = mapboxMap2.updateViewAnnotation$sdk_publicRelease(id2, viewAnnotationOptionsBuild2);
        if (expectedUpdateViewAnnotation$sdk_publicRelease2.isError()) {
            throw new MapboxViewAnnotationException(expectedUpdateViewAnnotation$sdk_publicRelease2.getError());
        }
        expectedUpdateViewAnnotation$sdk_publicRelease2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: prepareViewAnnotation$lambda-15, reason: not valid java name */
    public static final void m1840prepareViewAnnotation$lambda15(ViewAnnotation viewAnnotation, View inflatedView, ViewAnnotationManagerImpl this$0) {
        Intrinsics.j(viewAnnotation, "$viewAnnotation");
        Intrinsics.j(inflatedView, "$inflatedView");
        Intrinsics.j(this$0, "this$0");
        if (viewAnnotation.getHandleVisibilityAutomatically()) {
            boolean z6 = inflatedView.getVisibility() == 0;
            if (z6 && viewAnnotation.isVisible()) {
                return;
            }
            if (z6 || viewAnnotation.getVisibility() != ViewAnnotationVisibility.INVISIBLE) {
                if (z6 || viewAnnotation.getVisibility() != ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED) {
                    if (z6) {
                        this$0.unpositionedViews.add(inflatedView);
                        inflatedView.setVisibility(4);
                    }
                    this$0.updateVisibilityAndNotifyUpdateListeners(viewAnnotation, z6 ? ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED : ViewAnnotationVisibility.INVISIBLE);
                    Expected<String, ViewAnnotationOptions> viewAnnotationOptions$sdk_publicRelease = this$0.mapboxMap.getViewAnnotationOptions$sdk_publicRelease(viewAnnotation.getId());
                    if (viewAnnotationOptions$sdk_publicRelease.isError()) {
                        throw new MapboxViewAnnotationException(viewAnnotationOptions$sdk_publicRelease.getError());
                    }
                    ViewAnnotationOptions value = viewAnnotationOptions$sdk_publicRelease.getValue();
                    if (value != null && Intrinsics.e(value.getVisible(), Boolean.valueOf(z6))) {
                        return;
                    }
                    MapboxMap mapboxMap = this$0.mapboxMap;
                    String id = viewAnnotation.getId();
                    ViewAnnotationOptions viewAnnotationOptionsBuild = new ViewAnnotationOptions.Builder().visible(Boolean.valueOf(z6)).build();
                    Intrinsics.i(viewAnnotationOptionsBuild, "Builder()\n              …\n                .build()");
                    Expected<String, None> expectedUpdateViewAnnotation$sdk_publicRelease = mapboxMap.updateViewAnnotation$sdk_publicRelease(id, viewAnnotationOptionsBuild);
                    if (expectedUpdateViewAnnotation$sdk_publicRelease.isError()) {
                        throw new MapboxViewAnnotationException(expectedUpdateViewAnnotation$sdk_publicRelease.getError());
                    }
                    expectedUpdateViewAnnotation$sdk_publicRelease.getValue();
                }
            }
        }
    }

    private final void remove(String internalId, ViewAnnotation annotation) {
        this.viewAnnotationsLayout.removeView(annotation.getView());
        updateVisibilityAndNotifyUpdateListeners(annotation, ViewAnnotationVisibility.INVISIBLE);
        View.OnAttachStateChangeListener attachStateListener = annotation.getAttachStateListener();
        if (attachStateListener != null) {
            attachStateListener.onViewDetachedFromWindow(annotation.getView());
        }
        annotation.getView().removeOnAttachStateChangeListener(annotation.getAttachStateListener());
        annotation.setAttachStateListener(null);
        Expected<String, None> expectedRemoveViewAnnotation$sdk_publicRelease = this.mapboxMap.removeViewAnnotation$sdk_publicRelease(internalId);
        if (expectedRemoveViewAnnotation$sdk_publicRelease.isError()) {
            throw new MapboxViewAnnotationException(expectedRemoveViewAnnotation$sdk_publicRelease.getError());
        }
        expectedRemoveViewAnnotation$sdk_publicRelease.getValue();
    }

    private final void updateVisibilityAndNotifyUpdateListeners(ViewAnnotation annotation, ViewAnnotationVisibility currentVisibility) {
        if (annotation.getVisibility() != currentVisibility) {
            if (annotation.getVisibility() == ViewAnnotationVisibility.INITIAL && currentVisibility == ViewAnnotationVisibility.INVISIBLE) {
                return;
            }
            boolean zIsVisible = annotation.isVisible();
            boolean z6 = currentVisibility == ViewAnnotationVisibility.VISIBLE_AND_POSITIONED || currentVisibility == ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED;
            annotation.setVisibility(currentVisibility);
            if (!(!this.viewUpdatedListenerSet.isEmpty()) || z6 == zIsVisible) {
                return;
            }
            Iterator<T> it = this.viewUpdatedListenerSet.iterator();
            while (it.hasNext()) {
                ((OnViewAnnotationUpdatedListener) it.next()).onViewAnnotationVisibilityUpdated(annotation.getView(), z6);
            }
        }
    }

    private final void validateOptions(ViewAnnotationOptions options) {
        if (options.getGeometry() == null) {
            throw new IllegalArgumentException(EXCEPTION_TEXT_GEOMETRY_IS_NULL);
        }
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void addOnViewAnnotationUpdatedListener(@NotNull OnViewAnnotationUpdatedListener listener) {
        Intrinsics.j(listener, "listener");
        this.viewUpdatedListenerSet.add(listener);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void addViewAnnotation(@LayoutRes int resId, @NotNull final ViewAnnotationOptions options, @NotNull AsyncLayoutInflater asyncInflater, @NotNull final Function1<? super View, Unit> asyncInflateCallback) {
        Intrinsics.j(options, "options");
        Intrinsics.j(asyncInflater, "asyncInflater");
        Intrinsics.j(asyncInflateCallback, "asyncInflateCallback");
        validateOptions(options);
        asyncInflater.inflate(resId, this.viewAnnotationsLayout, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: com.mapbox.maps.u
            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i7, ViewGroup viewGroup) {
                ViewAnnotationManagerImpl.m1837addViewAnnotation$lambda0(asyncInflateCallback, this, options, view, i7, viewGroup);
            }
        });
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final CoordinateBounds calculateCoordinateBoundForAnnotation$sdk_publicRelease(@NotNull ViewAnnotationOptions viewAnnotationOptions, @NotNull Rect annotationFrame, @Nullable Double zoom) {
        Intrinsics.j(viewAnnotationOptions, "viewAnnotationOptions");
        Intrinsics.j(annotationFrame, "annotationFrame");
        double metersPerPixelAtLatitude = zoom == null ? this.mapboxMap.getMetersPerPixelAtLatitude(coordinate(viewAnnotationOptions).latitude()) : this.mapboxMap.getMetersPerPixelAtLatitude(coordinate(viewAnnotationOptions).latitude(), zoom.doubleValue());
        ProjectedMeters projectedMetersProjectedMetersForCoordinate = this.mapboxMap.projectedMetersForCoordinate(coordinate(viewAnnotationOptions));
        double d7 = metersPerPixelAtLatitude / ((double) this.pixelRatio);
        double northing = projectedMetersProjectedMetersForCoordinate.getNorthing() + (((double) Math.abs(annotationFrame.top)) * d7);
        double easting = projectedMetersProjectedMetersForCoordinate.getEasting() + (((double) Math.abs(annotationFrame.right)) * d7);
        double northing2 = projectedMetersProjectedMetersForCoordinate.getNorthing() - (((double) Math.abs(annotationFrame.bottom)) * d7);
        double easting2 = projectedMetersProjectedMetersForCoordinate.getEasting() - (((double) Math.abs(annotationFrame.left)) * d7);
        ProjectedMeters projectedMeters = new ProjectedMeters(northing, easting);
        return new CoordinateBounds(this.mapboxMap.coordinateForProjectedMeters(new ProjectedMeters(northing2, easting2)), this.mapboxMap.coordinateForProjectedMeters(projectedMeters));
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @Nullable
    public CameraOptions cameraForAnnotations(@NotNull List<? extends View> annotations, @Nullable EdgeInsets edgeInsets, @Nullable Double bearing, @Nullable Double pitch) {
        com.mapbox.maps.extension.style.projection.generated.Projection projection;
        Intrinsics.j(annotations, "annotations");
        Style style = this.mapboxMap.getStyle();
        if (((style == null || (projection = StyleProjectionUtils.getProjection(style)) == null) ? null : projection.getName()) == ProjectionName.GLOBE || annotations.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (View view : annotations) {
            ViewAnnotationOptions viewAnnotationOptionsByView = view.getVisibility() == 0 ? getViewAnnotationOptionsByView(view) : null;
            if (viewAnnotationOptionsByView != null) {
                arrayList.add(viewAnnotationOptionsByView);
            }
        }
        ArrayList<ViewAnnotationOptions> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (true ^ Intrinsics.e(((ViewAnnotationOptions) obj).getVisible(), Boolean.FALSE)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        CameraOptions cameraOptionsCameraForCoordinates = this.mapboxMap.cameraForCoordinates(coordinatesFromAnnotations(arrayList2), new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d), bearing, pitch);
        int i7 = 0;
        Pair pair = null;
        Pair pair2 = null;
        Pair pair3 = null;
        Pair pair4 = null;
        int i8 = 0;
        int i9 = 1;
        while (i8 == 0 && i9 <= 2) {
            Double zoom = cameraOptionsCameraForCoordinates.getZoom();
            i9++;
            Pair pair5 = pair4;
            Pair pair6 = pair3;
            Pair pair7 = pair2;
            Pair pair8 = pair;
            int i10 = 1;
            for (ViewAnnotationOptions viewAnnotationOptions : arrayList2) {
                Rect viewAnnotationOptionsFrame$sdk_publicRelease = getViewAnnotationOptionsFrame$sdk_publicRelease(viewAnnotationOptions);
                if (viewAnnotationOptionsFrame$sdk_publicRelease == null) {
                    viewAnnotationOptionsFrame$sdk_publicRelease = new Rect(i7, i7, i7, i7);
                }
                CoordinateBounds coordinateBoundsCalculateCoordinateBoundForAnnotation$sdk_publicRelease = calculateCoordinateBoundForAnnotation$sdk_publicRelease(viewAnnotationOptions, viewAnnotationOptionsFrame$sdk_publicRelease, zoom);
                if (pair8 == null || calculateCoordinateBoundForAnnotation$sdk_publicRelease((ViewAnnotationOptions) pair8.h(), viewAnnotationOptionsFrame$sdk_publicRelease, zoom).north() < coordinateBoundsCalculateCoordinateBoundForAnnotation$sdk_publicRelease.north()) {
                    pair8 = new Pair(viewAnnotationOptions, viewAnnotationOptionsFrame$sdk_publicRelease);
                    i10 = i7;
                }
                if (pair7 == null || calculateCoordinateBoundForAnnotation$sdk_publicRelease((ViewAnnotationOptions) pair7.h(), viewAnnotationOptionsFrame$sdk_publicRelease, zoom).east() < coordinateBoundsCalculateCoordinateBoundForAnnotation$sdk_publicRelease.east()) {
                    pair7 = new Pair(viewAnnotationOptions, viewAnnotationOptionsFrame$sdk_publicRelease);
                    i10 = i7;
                }
                if (pair5 == null || calculateCoordinateBoundForAnnotation$sdk_publicRelease((ViewAnnotationOptions) pair5.h(), viewAnnotationOptionsFrame$sdk_publicRelease, zoom).south() > coordinateBoundsCalculateCoordinateBoundForAnnotation$sdk_publicRelease.south()) {
                    pair5 = new Pair(viewAnnotationOptions, viewAnnotationOptionsFrame$sdk_publicRelease);
                    i10 = i7;
                }
                if (pair6 == null || calculateCoordinateBoundForAnnotation$sdk_publicRelease((ViewAnnotationOptions) pair6.h(), viewAnnotationOptionsFrame$sdk_publicRelease, zoom).west() > coordinateBoundsCalculateCoordinateBoundForAnnotation$sdk_publicRelease.west()) {
                    pair6 = new Pair(viewAnnotationOptions, viewAnnotationOptionsFrame$sdk_publicRelease);
                    i10 = i7;
                }
            }
            if (pair8 == null || pair7 == null || pair5 == null || pair6 == null) {
                MapboxLogger.logW(TAG, "ViewAnnotation options framing is null. Returning null camera option");
                return null;
            }
            CoordinateBounds coordinateBounds = new CoordinateBounds(Point.fromLngLat(coordinate((ViewAnnotationOptions) pair6.h()).longitude(), coordinate((ViewAnnotationOptions) pair5.h()).latitude()), Point.fromLngLat(coordinate((ViewAnnotationOptions) pair7.h()).longitude(), coordinate((ViewAnnotationOptions) pair8.h()).latitude()));
            double dDoubleValue = (edgeInsets == null ? 0 : Double.valueOf(edgeInsets.getTop())).doubleValue();
            Rect rect = (Rect) pair8.i();
            double dAbs = dDoubleValue + Math.abs((rect == null ? Double.valueOf(0.0d) : Integer.valueOf(rect.top)).doubleValue());
            double dDoubleValue2 = (edgeInsets == null ? 0 : Double.valueOf(edgeInsets.getLeft())).doubleValue();
            ArrayList arrayList3 = arrayList2;
            Rect rect2 = (Rect) pair6.i();
            double dAbs2 = dDoubleValue2 + Math.abs((rect2 == null ? Double.valueOf(0.0d) : Integer.valueOf(rect2.left)).doubleValue());
            double dDoubleValue3 = (edgeInsets == null ? 0 : Double.valueOf(edgeInsets.getBottom())).doubleValue();
            Rect rect3 = (Rect) pair5.i();
            double dAbs3 = dDoubleValue3 + Math.abs((rect3 == null ? Double.valueOf(0.0d) : Integer.valueOf(rect3.bottom)).doubleValue());
            double dDoubleValue4 = (edgeInsets == null ? 0 : Double.valueOf(edgeInsets.getRight())).doubleValue();
            Rect rect4 = (Rect) pair7.i();
            cameraOptionsCameraForCoordinates = this.mapboxMap.cameraForCoordinateBounds(coordinateBounds, new EdgeInsets(dAbs, dAbs2, dAbs3, dDoubleValue4 + Math.abs((rect4 == null ? Double.valueOf(0.0d) : Integer.valueOf(rect4.right)).doubleValue())), bearing, pitch);
            i8 = i10;
            pair = pair8;
            pair2 = pair7;
            pair3 = pair6;
            pair4 = pair5;
            arrayList2 = arrayList3;
            i7 = 0;
        }
        return cameraOptionsCameraForCoordinates;
    }

    public final void destroy() {
        this.mapboxMap.setViewAnnotationPositionsUpdateListener$sdk_publicRelease(null);
        this.viewUpdatedListenerSet.clear();
        removeAllViewAnnotations();
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @NotNull
    public java.util.Map<View, ViewAnnotationOptions> getAnnotations() {
        HashMap map = new HashMap();
        Iterator<java.util.Map.Entry<View, String>> it = getIdLookupMap$sdk_publicRelease().entrySet().iterator();
        while (it.hasNext()) {
            View key = it.next().getKey();
            ViewAnnotationOptions viewAnnotationOptionsByView = getViewAnnotationOptionsByView(key);
            if (viewAnnotationOptionsByView != null) {
                map.put(key, viewAnnotationOptionsByView);
            }
        }
        return map;
    }

    @NotNull
    public final ConcurrentHashMap<View, String> getIdLookupMap$sdk_publicRelease() {
        return this.idLookupMap;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @Nullable
    public View getViewAnnotationByFeatureId(@NotNull String featureId) {
        Intrinsics.j(featureId, "featureId");
        return (View) findByFeatureId(featureId).getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @Nullable
    public ViewAnnotationOptions getViewAnnotationOptionsByFeatureId(@NotNull String featureId) {
        Intrinsics.j(featureId, "featureId");
        return (ViewAnnotationOptions) findByFeatureId(featureId).getSecond();
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @Nullable
    public ViewAnnotationOptions getViewAnnotationOptionsByView(@NotNull View view) {
        Intrinsics.j(view, "view");
        String str = this.idLookupMap.get(view);
        if (str == null) {
            return null;
        }
        Expected<String, ViewAnnotationOptions> viewAnnotationOptions$sdk_publicRelease = this.mapboxMap.getViewAnnotationOptions$sdk_publicRelease(str);
        if (viewAnnotationOptions$sdk_publicRelease.isError()) {
            throw new MapboxViewAnnotationException(viewAnnotationOptions$sdk_publicRelease.getError());
        }
        return viewAnnotationOptions$sdk_publicRelease.getValue();
    }

    @VisibleForTesting(otherwise = 2)
    @Nullable
    public final Rect getViewAnnotationOptionsFrame$sdk_publicRelease(@Nullable ViewAnnotationOptions viewAnnotationOptions) {
        int iIntValue;
        int iIntValue2;
        if (viewAnnotationOptions == null || viewAnnotationOptions.getWidth() == null || viewAnnotationOptions.getHeight() == null) {
            return null;
        }
        Integer width = viewAnnotationOptions.getWidth();
        Intrinsics.g(width);
        Intrinsics.i(width, "options.width!!");
        if (width.intValue() > 0) {
            Integer width2 = viewAnnotationOptions.getWidth();
            Intrinsics.g(width2);
            iIntValue = (int) (((double) width2.intValue()) * 0.5d);
        } else {
            iIntValue = 0;
        }
        Integer height = viewAnnotationOptions.getHeight();
        Intrinsics.g(height);
        Intrinsics.i(height, "options.height!!");
        if (height.intValue() > 0) {
            Integer height2 = viewAnnotationOptions.getHeight();
            Intrinsics.g(height2);
            iIntValue2 = (int) (((double) height2.intValue()) * 0.5d);
        } else {
            iIntValue2 = 0;
        }
        int i7 = -iIntValue;
        int i8 = -iIntValue2;
        Rect rect = new Rect(i7, i8, iIntValue, iIntValue2);
        ViewAnnotationAnchor anchor = viewAnnotationOptions.getAnchor();
        if (anchor == null) {
            anchor = ViewAnnotationAnchor.CENTER;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[anchor.ordinal()]) {
            case 1:
                rect.offset(0, iIntValue2);
                break;
            case 2:
                rect.offset(iIntValue, iIntValue2);
                break;
            case 3:
                rect.offset(i7, iIntValue2);
                break;
            case 4:
                rect.offset(0, i8);
                break;
            case 5:
                rect.offset(iIntValue, i8);
                break;
            case 6:
                rect.offset(i7, i8);
                break;
            case 7:
                rect.offset(iIntValue, 0);
                break;
            case 8:
                rect.offset(i7, 0);
                break;
            default:
                rect.offset(0, 0);
                break;
        }
        Integer offsetX = viewAnnotationOptions.getOffsetX();
        if (offsetX == null) {
            offsetX = 0;
        }
        int iIntValue3 = offsetX.intValue();
        Integer offsetY = viewAnnotationOptions.getOffsetY();
        if (offsetY == null) {
            offsetY = 0;
        }
        rect.offset(iIntValue3, offsetY.intValue());
        return rect;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @AnyThread
    @NotNull
    public ViewAnnotationUpdateMode getViewAnnotationUpdateMode() {
        return this.renderThread.getViewAnnotationMode();
    }

    @NotNull
    public final CopyOnWriteArraySet<OnViewAnnotationUpdatedListener> getViewUpdatedListenerSet$sdk_publicRelease() {
        return this.viewUpdatedListenerSet;
    }

    @Override // com.mapbox.maps.ViewAnnotationPositionsUpdateListener
    @AnyThread
    public void onViewAnnotationPositionsUpdate(@NotNull List<ViewAnnotationPositionDescriptor> positions) {
        Intrinsics.j(positions, "positions");
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            final List<ViewAnnotationPositionDescriptor> list = this.updatedPositionsList;
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.mapbox.maps.v
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j7) {
                    ViewAnnotationManagerImpl.m1838onViewAnnotationPositionsUpdate$lambda12(this.f45184b, list, j7);
                }
            });
        } else {
            this.renderThread.setNeedViewAnnotationSync$sdk_publicRelease(true);
            this.updatedPositionsList = positions;
        }
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void removeAllViewAnnotations() {
        for (java.util.Map.Entry<String, ViewAnnotation> entry : this.annotationMap.entrySet()) {
            remove(entry.getKey(), entry.getValue());
        }
        this.currentlyDrawnViewIdSet.clear();
        this.annotationMap.clear();
        this.idLookupMap.clear();
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void removeOnViewAnnotationUpdatedListener(@NotNull OnViewAnnotationUpdatedListener listener) {
        Intrinsics.j(listener, "listener");
        this.viewUpdatedListenerSet.remove(listener);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public boolean removeViewAnnotation(@NotNull View view) {
        ViewAnnotation viewAnnotationRemove;
        Intrinsics.j(view, "view");
        String strRemove = this.idLookupMap.remove(view);
        if (strRemove == null || (viewAnnotationRemove = this.annotationMap.remove(strRemove)) == null) {
            return false;
        }
        this.currentlyDrawnViewIdSet.remove(strRemove);
        remove(strRemove, viewAnnotationRemove);
        return true;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @AnyThread
    public void setViewAnnotationUpdateMode(@NotNull ViewAnnotationUpdateMode mode) {
        Intrinsics.j(mode, "mode");
        this.renderThread.setViewAnnotationMode$sdk_publicRelease(mode);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public boolean updateViewAnnotation(@NotNull View view, @NotNull ViewAnnotationOptions options) {
        Intrinsics.j(view, "view");
        Intrinsics.j(options, "options");
        String str = this.idLookupMap.get(view);
        if (str == null) {
            return false;
        }
        checkAssociatedFeatureIdUniqueness(options);
        ViewAnnotation viewAnnotation = this.annotationMap.get(str);
        if (viewAnnotation == null) {
            return false;
        }
        viewAnnotation.setHandleVisibilityAutomatically(options.getVisible() == null);
        if (options.getWidth() != null) {
            viewAnnotation.setMeasuredWidth(ViewAnnotation.INSTANCE.getUSER_FIXED_DIMENSION$sdk_publicRelease());
        }
        if (options.getHeight() != null) {
            viewAnnotation.setMeasuredHeight(ViewAnnotation.INSTANCE.getUSER_FIXED_DIMENSION$sdk_publicRelease());
        }
        Expected<String, None> expectedUpdateViewAnnotation$sdk_publicRelease = this.mapboxMap.updateViewAnnotation$sdk_publicRelease(str, options);
        if (expectedUpdateViewAnnotation$sdk_publicRelease.isError()) {
            throw new MapboxViewAnnotationException(expectedUpdateViewAnnotation$sdk_publicRelease.getError());
        }
        expectedUpdateViewAnnotation$sdk_publicRelease.getValue();
        return true;
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    @NotNull
    public View addViewAnnotation(@LayoutRes int resId, @NotNull ViewAnnotationOptions options) {
        Intrinsics.j(options, "options");
        validateOptions(options);
        View view = LayoutInflater.from(this.viewAnnotationsLayout.getContext()).inflate(resId, (ViewGroup) this.viewAnnotationsLayout, false);
        Intrinsics.i(view, "view");
        return prepareViewAnnotation(view, options);
    }

    @Override // com.mapbox.maps.viewannotation.ViewAnnotationManager
    public void addViewAnnotation(@NotNull View view, @NotNull ViewAnnotationOptions options) {
        Intrinsics.j(view, "view");
        Intrinsics.j(options, "options");
        if (!this.idLookupMap.containsKey(view)) {
            validateOptions(options);
            prepareViewAnnotation(view, options);
        } else {
            throw new MapboxViewAnnotationException("Trying to add view annotation that was already added before! Please consider deleting annotation view (" + view + ") beforehand.");
        }
    }

    public /* synthetic */ ViewAnnotationManagerImpl(MapView mapView, FrameLayout frameLayout, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapView, (i7 & 2) != 0 ? new FrameLayout(mapView.getContext()) : frameLayout);
    }
}
