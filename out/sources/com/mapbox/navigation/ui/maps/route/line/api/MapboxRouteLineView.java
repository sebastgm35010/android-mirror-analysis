package com.mapbox.navigation.ui.maps.route.line.api;

import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.ValueUtilsKt;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.sources.SourceUtils;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.maps.plugin.annotation.generated.PolylineAnnotationOptions;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.mapbox.navigation.ui.maps.route.line.model.MapboxRouteLineOptions;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineClearValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineDynamicData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineError;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineFeatureId;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineSourceKey;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineTrimExpressionProvider;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineTrimOffset;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineUpdateValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteSetValue;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0088\u00012\u00020\u0001:\u0002\u0088\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ.\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010#H\u0002J \u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020#H\u0002J$\u0010(\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002J\u0006\u0010)\u001a\u00020\u001fJ(\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001f0+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010&\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010.\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020!J&\u0010/\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001f002\u0006\u0010&\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u000102H\u0002JU\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0+042\u0006\u0010 \u001a\u00020!2\b\u00105\u001a\u0004\u0018\u00010\u00192\u0006\u00106\u001a\u00020-2\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b08H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b9\u0010:J2\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0+042\u0006\u0010 \u001a\u00020!2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u00106\u001a\u00020-H\u0002JA\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0018\u0010>\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b082\u0006\u0010 \u001a\u00020!H\u0002ø\u0001\u0000J\u001c\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0+042\u0006\u0010 \u001a\u00020!H\u0002J$\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0+042\u0006\u0010 \u001a\u00020!2\u0006\u0010A\u001a\u00020\fH\u0002J\u0012\u0010B\u001a\u0004\u0018\u00010\f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010C\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020!J=\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010\f2\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0E04H\u0002ø\u0001\u0000J&\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00190H2\u0006\u0010 \u001a\u00020!H\u0002ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020!JU\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0+042\u0006\u0010 \u001a\u00020!2\b\u00105\u001a\u0004\u0018\u00010\u00192\u0006\u00106\u001a\u00020M2\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b08H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bN\u0010OJ\u000e\u0010P\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010Q\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010R\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010S\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u001b\u0010T\u001a\u00020\u001f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0002\bUJ\u000e\u0010V\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J?\u0010W\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010X\u001a\u00020\u00192\u0018\u0010>\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b08H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bY\u0010ZJ\u0010\u0010[\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\"\u0010\\\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0^J4\u0010\\\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0^2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0007J.\u0010e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0^2\b\u0010c\u001a\u0004\u0018\u00010fH\u0002J\"\u0010g\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020i0^J4\u0010g\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020i0^2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0007J.\u0010j\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020i0^2\b\u0010c\u001a\u0004\u0018\u00010fH\u0002J\"\u0010k\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020m0^J\u0010\u0010n\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010o\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010p\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010q\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010r\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J$\u0010s\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001f002\u0006\u0010&\u001a\u00020\f2\u0006\u0010t\u001a\u00020-H\u0002J(\u0010u\u001a\b\u0012\u0004\u0012\u00020\u001f0+2\u0006\u0010 \u001a\u00020!2\b\u0010v\u001a\u0004\u0018\u0001022\u0006\u0010&\u001a\u00020\fH\u0002J\u0010\u0010w\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J1\u0010x\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010y\u001a\u00020z2\u0012\u0010;\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0{\"\u00020\fH\u0002¢\u0006\u0002\u0010|J&\u0010x\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001f002\u0006\u0010&\u001a\u00020\f2\b\u0010v\u001a\u0004\u0018\u000102H\u0002J4\u0010}\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010A\u001a\u00020\f2\u0006\u0010~\u001a\u00020\u007f2\f\b\u0002\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0003\u0010\u0082\u0001J'\u0010\u0083\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001f002\u0006\u0010&\u001a\u00020\f2\b\u0010v\u001a\u0004\u0018\u000102H\u0002J>\u0010\u0084\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u0003H\u0086\u0001\u0012\u0005\u0012\u0003H\u0087\u00010E0\u0085\u0001\"\u0005\b\u0000\u0010\u0086\u0001\"\u0005\b\u0001\u0010\u0087\u0001*\u0010\u0012\u0005\u0012\u0003H\u0086\u0001\u0012\u0005\u0012\u0003H\u0087\u000108H\u0002R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018X\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0089\u0001"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineView;", "", "options", "Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "(Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;)V", "routesExpector", "Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesExpector;", "dataIdHolder", "Lcom/mapbox/navigation/ui/maps/route/line/api/DataIdHolder;", "(Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesExpector;Lcom/mapbox/navigation/ui/maps/route/line/api/DataIdHolder;)V", "casingLayerIds", "", "", "mainLayerIds", "maskingRouteLineLayerGroup", "<set-?>", "getOptions", "()Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "setOptions", "primaryRouteLineLayerGroup", "rebuildLayersOnFirstRender", "", "restrictedLayerIds", "sourceToFeatureMap", "", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineSourceKey;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineFeatureId;", "trafficLayerIds", "trailCasingLayerIds", "trailLayerIds", "adjustLayerVisibility", "", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "primaryRouteTrafficVisibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "primaryRouteVisibility", "alternativeRouteVisibility", "layerId", "visibility", "adjustMaskingLayersVisibility", "cancel", "createTrimOffsetCommand", "Lkotlin/Function0;", "dynamicData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "getAlternativeRoutesVisibility", "getExpressionUpdateFun", "Lkotlin/Function1;", com.umeng.analytics.pro.f.M, "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;", "getGradientUpdateCommands", "", "routeLineSourceKey", "routeLineData", "sourceLayerMap", "", "getGradientUpdateCommands-d4ouBD8", "(Lcom/mapbox/maps/Style;Ljava/lang/String;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;Ljava/util/Map;)Ljava/util/List;", "layerIds", "getLayerIdsForPrimaryRoute", "layerGroup", "sourceToLayerMap", "getMaskingLayerMoveCommands", "getMaskingLayerSourceSetCommands", "sourceId", "getMaskingSourceId", "getPrimaryRouteVisibility", "getRelatedSourceKey", "Lkotlin/Pair;", "featureId", "getSourceKeyForPrimaryRoute", "Lkotlin/Result;", "getSourceKeyForPrimaryRoute-IoAF18A", "(Lcom/mapbox/maps/Style;)Ljava/lang/Object;", "getTrafficVisibility", "getTrimOffsetCommands", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineData;", "getTrimOffsetCommands-d4ouBD8", "(Lcom/mapbox/maps/Style;Ljava/lang/String;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineData;Ljava/util/Map;)Ljava/util/List;", "hideAlternativeRoutes", "hideOriginAndDestinationPoints", "hidePrimaryRoute", "hideTraffic", "initPrimaryRouteLineLayerGroup", "initPrimaryRouteLineLayerGroup$libnavui_maps_release", "initializeLayers", "moveLayersUp", "sourceKey", "moveLayersUp-DHT6VO8", "(Lcom/mapbox/maps/Style;Ljava/lang/String;Ljava/util/Map;)V", "rebuildSourcesAndLayersIfNeeded", "renderClearRouteLineValue", "clearRouteLineValue", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineError;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineClearValue;", "map", "Lcom/mapbox/maps/MapboxMap;", "callback", "Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallback;", "renderClearRouteLineValueInternal", "Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedCallbackWrapper;", "renderRouteDrawData", "routeDrawData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteSetValue;", "renderRouteDrawDataInternal", "renderRouteLineUpdate", "update", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineUpdateValue;", "resetLayers", "showAlternativeRoutes", "showOriginAndDestinationPoints", "showPrimaryRoute", "showTraffic", "toExpressionUpdateFun", "routeLineDynamicData", "updateGradientCmd", "expressionProvider", "updateLayerScaling", "updateLineGradient", "expression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "", "(Lcom/mapbox/maps/Style;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;[Ljava/lang/String;)V", "updateSource", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "dataId", "", "(Lcom/mapbox/maps/Style;Ljava/lang/String;Lcom/mapbox/geojson/FeatureCollection;Ljava/lang/Integer;)V", "updateTrimOffset", "toMutableList", "", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxRouteLineView {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String TAG = "MbxRouteLineView";

    @NotNull
    private final Set<String> casingLayerIds;

    @NotNull
    private final DataIdHolder dataIdHolder;

    @NotNull
    private final Set<String> mainLayerIds;

    @NotNull
    private final Set<String> maskingRouteLineLayerGroup;

    @NotNull
    private MapboxRouteLineOptions options;

    @NotNull
    private Set<String> primaryRouteLineLayerGroup;
    private boolean rebuildLayersOnFirstRender;

    @NotNull
    private final Set<String> restrictedLayerIds;

    @NotNull
    private final RoutesExpector routesExpector;

    @NotNull
    private final Map<RouteLineSourceKey, RouteLineFeatureId> sourceToFeatureMap;

    @NotNull
    private final Set<String> trafficLayerIds;

    @NotNull
    private final Set<String> trailCasingLayerIds;

    @NotNull
    private final Set<String> trailLayerIds;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineView$Companion;", "", "()V", "TAG", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @VisibleForTesting
    public MapboxRouteLineView(@NotNull MapboxRouteLineOptions options, @NotNull RoutesExpector routesExpector, @NotNull DataIdHolder dataIdHolder) {
        Intrinsics.j(options, "options");
        Intrinsics.j(routesExpector, "routesExpector");
        Intrinsics.j(dataIdHolder, "dataIdHolder");
        this.routesExpector = routesExpector;
        this.dataIdHolder = dataIdHolder;
        this.rebuildLayersOnFirstRender = true;
        this.options = options;
        this.primaryRouteLineLayerGroup = kotlin.collections.x.e();
        this.trailCasingLayerIds = kotlin.collections.x.h(RouteLayerConstants.LAYER_GROUP_1_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_2_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_3_TRAIL_CASING, RouteLayerConstants.MASKING_LAYER_TRAIL_CASING);
        this.trailLayerIds = kotlin.collections.x.h(RouteLayerConstants.LAYER_GROUP_1_TRAIL, RouteLayerConstants.LAYER_GROUP_2_TRAIL, RouteLayerConstants.LAYER_GROUP_3_TRAIL, RouteLayerConstants.MASKING_LAYER_TRAIL);
        this.casingLayerIds = kotlin.collections.x.h(RouteLayerConstants.LAYER_GROUP_1_CASING, RouteLayerConstants.LAYER_GROUP_2_CASING, RouteLayerConstants.LAYER_GROUP_3_CASING, RouteLayerConstants.MASKING_LAYER_CASING);
        this.mainLayerIds = kotlin.collections.x.h(RouteLayerConstants.LAYER_GROUP_1_MAIN, RouteLayerConstants.LAYER_GROUP_2_MAIN, RouteLayerConstants.LAYER_GROUP_3_MAIN, RouteLayerConstants.MASKING_LAYER_MAIN);
        this.trafficLayerIds = kotlin.collections.x.h(RouteLayerConstants.LAYER_GROUP_1_TRAFFIC, RouteLayerConstants.LAYER_GROUP_2_TRAFFIC, RouteLayerConstants.LAYER_GROUP_3_TRAFFIC, RouteLayerConstants.MASKING_LAYER_TRAFFIC);
        this.restrictedLayerIds = kotlin.collections.x.h(RouteLayerConstants.LAYER_GROUP_1_RESTRICTED, RouteLayerConstants.LAYER_GROUP_2_RESTRICTED, RouteLayerConstants.LAYER_GROUP_3_RESTRICTED, RouteLayerConstants.MASKING_LAYER_RESTRICTED);
        this.maskingRouteLineLayerGroup = kotlin.collections.x.h(RouteLayerConstants.MASKING_LAYER_MAIN, RouteLayerConstants.MASKING_LAYER_CASING, RouteLayerConstants.MASKING_LAYER_TRAIL, RouteLayerConstants.MASKING_LAYER_TRAFFIC, RouteLayerConstants.MASKING_LAYER_TRAIL_CASING, RouteLayerConstants.MASKING_LAYER_RESTRICTED);
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        this.sourceToFeatureMap = kotlin.collections.t.m(new Pair(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2135getLayerGroup1SourceKey7K0eyGk()), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(null))), new Pair(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2136getLayerGroup2SourceKey7K0eyGk()), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(null))), new Pair(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2137getLayerGroup3SourceKey7K0eyGk()), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(null))));
    }

    private final void adjustLayerVisibility(Style style, String layerId, Visibility visibility) {
        Layer layer;
        if (!style.styleLayerExists(layerId) || (layer = LayerUtils.getLayer(style, layerId)) == null) {
            return;
        }
        layer.visibility(visibility);
    }

    private final void adjustMaskingLayersVisibility(Style style, Visibility primaryRouteTrafficVisibility, Visibility primaryRouteVisibility) {
        if (primaryRouteTrafficVisibility != null) {
            adjustLayerVisibility(style, RouteLayerConstants.MASKING_LAYER_TRAFFIC, primaryRouteTrafficVisibility);
        }
        if (primaryRouteVisibility == null) {
            return;
        }
        adjustLayerVisibility(style, RouteLayerConstants.MASKING_LAYER_MAIN, primaryRouteVisibility);
        adjustLayerVisibility(style, RouteLayerConstants.MASKING_LAYER_CASING, primaryRouteVisibility);
        adjustLayerVisibility(style, RouteLayerConstants.MASKING_LAYER_TRAIL, primaryRouteVisibility);
        adjustLayerVisibility(style, RouteLayerConstants.MASKING_LAYER_TRAIL, primaryRouteVisibility);
        adjustLayerVisibility(style, RouteLayerConstants.MASKING_LAYER_TRAIL_CASING, primaryRouteVisibility);
    }

    private final Function0<Unit> createTrimOffsetCommand(RouteLineDynamicData dynamicData, final String layerId, final Style style) {
        RouteLineTrimOffset trimOffset;
        final RouteLineExpressionProvider routeLineExpressionProvider = null;
        Double dValueOf = (dynamicData == null || (trimOffset = dynamicData.getTrimOffset()) == null) ? null : Double.valueOf(trimOffset.m2255unboximpl());
        if (dynamicData != null && dValueOf != null) {
            final double dDoubleValue = dValueOf.doubleValue();
            routeLineExpressionProvider = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h0
                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                public final Expression generateExpression() {
                    return MapboxRouteLineView.m2198createTrimOffsetCommand$lambda54$lambda53(dDoubleValue);
                }
            };
        }
        return new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.createTrimOffsetCommand.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2207invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2207invoke() {
                MapboxRouteLineView.this.updateTrimOffset(layerId, routeLineExpressionProvider).invoke(style);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createTrimOffsetCommand$lambda-54$lambda-53, reason: not valid java name */
    public static final Expression m2198createTrimOffsetCommand$lambda54$lambda53(double d7) {
        return ExpressionDslKt.literal((List<? extends Object>) kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(d7)));
    }

    private final Function1<Style, Unit> getExpressionUpdateFun(String layerId, RouteLineExpressionProvider provider) {
        return provider instanceof RouteLineTrimExpressionProvider ? updateTrimOffset(layerId, provider) : updateLineGradient(layerId, provider);
    }

    private final List<Function0<Unit>> getGradientUpdateCommands(Style style, Set<String> layerIds, RouteLineDynamicData routeLineData) {
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(layerIds, 10));
        Iterator<T> it = layerIds.iterator();
        while (true) {
            Pair pair = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (this.trailCasingLayerIds.contains(str)) {
                pair = new Pair(str, routeLineData.getTrailCasingExpressionProvider());
            } else if (this.trailLayerIds.contains(str)) {
                pair = new Pair(str, routeLineData.getTrailExpressionProvider());
            } else if (this.casingLayerIds.contains(str)) {
                pair = new Pair(str, routeLineData.getCasingExpressionProvider());
            } else if (this.mainLayerIds.contains(str)) {
                pair = new Pair(str, routeLineData.getBaseExpressionProvider());
            } else if (this.trafficLayerIds.contains(str)) {
                pair = new Pair(str, routeLineData.getTrafficExpressionProvider());
            } else if (this.restrictedLayerIds.contains(str)) {
                pair = new Pair(str, routeLineData.getRestrictedSectionExpressionProvider());
            }
            arrayList.add(pair);
        }
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Pair pair2 = (Pair) obj;
            if ((pair2 == null ? null : (RouteLineExpressionProvider) pair2.i()) != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(arrayList2, 10));
        for (Pair pair3 : arrayList2) {
            Intrinsics.g(pair3);
            arrayList3.add(updateGradientCmd(style, (RouteLineExpressionProvider) pair3.i(), (String) pair3.h()));
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: getGradientUpdateCommands-d4ouBD8, reason: not valid java name */
    private final List<Function0<Unit>> m2199getGradientUpdateCommandsd4ouBD8(Style style, String routeLineSourceKey, RouteLineDynamicData routeLineData, Map<RouteLineSourceKey, ? extends Set<String>> sourceLayerMap) {
        Set<String> set = sourceLayerMap.get(routeLineSourceKey != null ? RouteLineSourceKey.m2242boximpl(routeLineSourceKey) : null);
        List<Function0<Unit>> gradientUpdateCommands = set != null ? getGradientUpdateCommands(style, set, routeLineData) : null;
        return gradientUpdateCommands == null ? kotlin.collections.f.k() : gradientUpdateCommands;
    }

    private final Set<String> getLayerIdsForPrimaryRoute(Set<String> layerGroup, Map<RouteLineSourceKey, ? extends Set<String>> sourceToLayerMap, Style style) {
        return layerGroup.isEmpty() ? MapboxRouteLineUtils.INSTANCE.getLayerIdsForPrimaryRoute$libnavui_maps_release(style, sourceToLayerMap) : layerGroup;
    }

    private final List<Function0<Unit>> getMaskingLayerMoveCommands(final Style style) {
        ArrayList arrayList = new ArrayList();
        final String str = RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID;
        arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerMoveCommands.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2208invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2208invoke() {
                style.moveStyleLayer(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING, new LayerPosition(null, str, null));
            }
        });
        arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerMoveCommands.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2209invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2209invoke() {
                style.moveStyleLayer(RouteLayerConstants.MASKING_LAYER_TRAIL, new LayerPosition(null, str, null));
            }
        });
        arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerMoveCommands.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2210invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2210invoke() {
                style.moveStyleLayer(RouteLayerConstants.MASKING_LAYER_CASING, new LayerPosition(null, str, null));
            }
        });
        arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerMoveCommands.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2211invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2211invoke() {
                style.moveStyleLayer(RouteLayerConstants.MASKING_LAYER_MAIN, new LayerPosition(null, str, null));
            }
        });
        arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerMoveCommands.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2212invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2212invoke() {
                style.moveStyleLayer(RouteLayerConstants.MASKING_LAYER_TRAFFIC, new LayerPosition(null, str, null));
            }
        });
        arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerMoveCommands.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2213invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2213invoke() {
                style.moveStyleLayer(RouteLayerConstants.MASKING_LAYER_RESTRICTED, new LayerPosition(null, str, null));
            }
        });
        return arrayList;
    }

    private final List<Function0<Unit>> getMaskingLayerSourceSetCommands(final Style style, final String sourceId) {
        ArrayList arrayList = new ArrayList();
        if (!Intrinsics.e(sourceId, getMaskingSourceId(style))) {
            arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerSourceSetCommands.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2214invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2214invoke() {
                    style.setStyleLayerProperty(RouteLayerConstants.MASKING_LAYER_TRAFFIC, "source", ValueUtilsKt.toValue(sourceId));
                }
            });
            arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerSourceSetCommands.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2215invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2215invoke() {
                    style.setStyleLayerProperty(RouteLayerConstants.MASKING_LAYER_MAIN, "source", ValueUtilsKt.toValue(sourceId));
                }
            });
            arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerSourceSetCommands.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2216invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2216invoke() {
                    style.setStyleLayerProperty(RouteLayerConstants.MASKING_LAYER_CASING, "source", ValueUtilsKt.toValue(sourceId));
                }
            });
            arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerSourceSetCommands.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2217invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2217invoke() {
                    style.setStyleLayerProperty(RouteLayerConstants.MASKING_LAYER_TRAIL, "source", ValueUtilsKt.toValue(sourceId));
                }
            });
            arrayList.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.getMaskingLayerSourceSetCommands.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2218invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2218invoke() {
                    style.setStyleLayerProperty(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING, "source", ValueUtilsKt.toValue(sourceId));
                }
            });
        }
        return arrayList;
    }

    private final String getMaskingSourceId(Style style) {
        try {
            Object contents = style.getStyleLayerProperty(RouteLayerConstants.MASKING_LAYER_TRAFFIC, "source").getValue().getContents();
            if (contents != null) {
                return (String) contents;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Exception unused) {
            return null;
        }
    }

    private final Pair<RouteLineSourceKey, RouteLineFeatureId> getRelatedSourceKey(String featureId, List<Pair<RouteLineSourceKey, RouteLineFeatureId>> sourceToFeatureMap) {
        Object next;
        String strM2235constructorimpl = RouteLineFeatureId.m2235constructorimpl(featureId);
        Iterator<T> it = sourceToFeatureMap.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.e(RouteLineFeatureId.m2239idimpl(((RouteLineFeatureId) ((Pair) next).i()).getFeatureId()), RouteLineFeatureId.m2239idimpl(strM2235constructorimpl))) {
                return (Pair) next;
            }
        }
        next = null;
        return (Pair) next;
    }

    /* JADX INFO: renamed from: getSourceKeyForPrimaryRoute-IoAF18A, reason: not valid java name */
    private final Object m2200getSourceKeyForPrimaryRouteIoAF18A(Style style) {
        String strM2137getLayerGroup3SourceKey7K0eyGk;
        try {
            Result.Companion companion = Result.INSTANCE;
            MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
            String topRouteLineRelatedLayerId$libnavui_maps_release = mapboxRouteLineUtils.getTopRouteLineRelatedLayerId$libnavui_maps_release(style);
            if (topRouteLineRelatedLayerId$libnavui_maps_release == null) {
                strM2137getLayerGroup3SourceKey7K0eyGk = null;
            } else if (mapboxRouteLineUtils.getLayerGroup1SourceLayerIds().contains(topRouteLineRelatedLayerId$libnavui_maps_release)) {
                strM2137getLayerGroup3SourceKey7K0eyGk = mapboxRouteLineUtils.m2135getLayerGroup1SourceKey7K0eyGk();
            } else if (mapboxRouteLineUtils.getLayerGroup2SourceLayerIds().contains(topRouteLineRelatedLayerId$libnavui_maps_release)) {
                strM2137getLayerGroup3SourceKey7K0eyGk = mapboxRouteLineUtils.m2136getLayerGroup2SourceKey7K0eyGk();
            } else {
                if (!mapboxRouteLineUtils.getLayerGroup3SourceLayerIds().contains(topRouteLineRelatedLayerId$libnavui_maps_release)) {
                    throw new NoSuchElementException();
                }
                strM2137getLayerGroup3SourceKey7K0eyGk = mapboxRouteLineUtils.m2137getLayerGroup3SourceKey7K0eyGk();
            }
            if (strM2137getLayerGroup3SourceKey7K0eyGk != null) {
                return Result.b(RouteLineSourceKey.m2242boximpl(strM2137getLayerGroup3SourceKey7K0eyGk));
            }
            throw new NoSuchElementException();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.b(ResultKt.a(th));
        }
    }

    /* JADX INFO: renamed from: getTrimOffsetCommands-d4ouBD8, reason: not valid java name */
    private final List<Function0<Unit>> m2201getTrimOffsetCommandsd4ouBD8(Style style, String routeLineSourceKey, RouteLineData routeLineData, Map<RouteLineSourceKey, ? extends Set<String>> sourceLayerMap) {
        Set setK = kotlin.collections.y.k(this.trailCasingLayerIds, this.trailLayerIds);
        ArrayList arrayList = null;
        Set<String> set = sourceLayerMap.get(routeLineSourceKey != null ? RouteLineSourceKey.m2242boximpl(routeLineSourceKey) : null);
        if (set != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                if (!setK.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(kotlin.collections.g.v(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(createTrimOffsetCommand(routeLineData.getDynamicData(), (String) it.next(), style));
            }
        }
        return arrayList == null ? kotlin.collections.f.k() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: moveLayersUp-DHT6VO8, reason: not valid java name */
    public final void m2202moveLayersUpDHT6VO8(Style style, String sourceKey, Map<RouteLineSourceKey, ? extends Set<String>> sourceToLayerMap) {
        Set<String> set = sourceToLayerMap.get(RouteLineSourceKey.m2242boximpl(sourceKey));
        if (set == null) {
            return;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            style.moveStyleLayer((String) it.next(), new LayerPosition(null, RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID, null));
        }
    }

    private final void rebuildSourcesAndLayersIfNeeded(Style style) {
        if (this.rebuildLayersOnFirstRender || !MapboxRouteLineUtils.INSTANCE.layersAreInitialized$libnavui_maps_release(style, this.options)) {
            this.rebuildLayersOnFirstRender = false;
            resetLayers(style);
        }
    }

    private final void renderClearRouteLineValueInternal(final Style style, Expected<RouteLineError, RouteLineClearValue> clearRouteLineValue, final RoutesRenderedCallbackWrapper callback) {
        rebuildSourcesAndLayersIfNeeded(style);
        clearRouteLineValue.onValue(new Expected.Action() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g0
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxRouteLineView.m2203renderClearRouteLineValueInternal$lambda30(this.f45403a, style, callback, (RouteLineClearValue) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:46:0x0136  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x0182  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199 A[LOOP:2: B:60:0x0193->B:62:0x0199, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2 A[EDGE_INSN: B:66:0x00e2->B:36:0x00e2 BREAK  A[LOOP:0: B:27:0x00c1->B:67:0x00c1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x017c A[SYNTHETIC] */
    /* JADX INFO: renamed from: renderClearRouteLineValueInternal$lambda-30, reason: not valid java name */
    public static final void m2203renderClearRouteLineValueInternal$lambda30(final MapboxRouteLineView this$0, final Style style, RoutesRenderedCallbackWrapper routesRenderedCallbackWrapper, final RouteLineClearValue value) {
        RouteLineSourceKey routeLineSourceKeyM2242boximpl;
        String strM2248unboximpl;
        List<Feature> listFeatures;
        Feature feature;
        String strId;
        RouteLineFeatureId routeLineFeatureId;
        String strM2239idimpl;
        ArrayList arrayList;
        Iterator<T> it;
        int i7;
        Iterator it2;
        final String strM2248unboximpl2;
        List<Feature> listFeatures2;
        Feature feature2;
        String strId2;
        RouteLineFeatureId routeLineFeatureId2;
        String strM2239idimpl2;
        Object next;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "$style");
        Intrinsics.j(value, "value");
        ExpectedRoutesToRenderData expectedRoutesToRenderData = new ExpectedRoutesToRenderData();
        ArrayList arrayList2 = new ArrayList();
        Object objM2200getSourceKeyForPrimaryRouteIoAF18A = this$0.m2200getSourceKeyForPrimaryRouteIoAF18A(style);
        Throwable thD = Result.d(objM2200getSourceKeyForPrimaryRouteIoAF18A);
        if (thD == null) {
            String strM2248unboximpl3 = ((RouteLineSourceKey) objM2200getSourceKeyForPrimaryRouteIoAF18A).m2248unboximpl();
            routeLineSourceKeyM2242boximpl = strM2248unboximpl3 != null ? RouteLineSourceKey.m2242boximpl(strM2248unboximpl3) : null;
            if (routeLineSourceKeyM2242boximpl != null) {
                strM2248unboximpl = routeLineSourceKeyM2242boximpl.m2248unboximpl();
            } else {
                strM2248unboximpl = null;
            }
            if (strM2248unboximpl == null) {
                strM2248unboximpl = null;
            } else {
                final int iIncrementDataId = this$0.dataIdHolder.incrementDataId(strM2248unboximpl);
                listFeatures = value.getPrimaryRouteSource().features();
                if (listFeatures == null && (feature = (Feature) CollectionsKt___CollectionsKt.i0(listFeatures)) != null) {
                    strId = feature.id();
                } else {
                    strId = null;
                }
                routeLineFeatureId = this$0.sourceToFeatureMap.get(RouteLineSourceKey.m2242boximpl(strM2248unboximpl));
                if (routeLineFeatureId == null) {
                    strM2239idimpl = null;
                } else {
                    strM2239idimpl = RouteLineFeatureId.m2239idimpl(routeLineFeatureId.getFeatureId());
                }
                expectedRoutesToRenderData.addClearedRoute(strM2248unboximpl, iIncrementDataId, strM2239idimpl);
                expectedRoutesToRenderData.addRenderedRoute(strM2248unboximpl, iIncrementDataId, strId);
                final String str = strM2248unboximpl;
                arrayList2.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView$renderClearRouteLineValueInternal$1$primarySourceKey$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2220invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2220invoke() {
                        this.this$0.updateSource(style, str, value.getPrimaryRouteSource(), Integer.valueOf(iIncrementDataId));
                    }
                });
                this$0.sourceToFeatureMap.put(RouteLineSourceKey.m2242boximpl(strM2248unboximpl), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(strId)));
            }
            Set<RouteLineSourceKey> setKeySet = MapboxRouteLineUtils.INSTANCE.getSourceLayerMap().keySet();
            arrayList = new ArrayList();
            it = setKeySet.iterator();
            while (true) {
                if (it.hasNext()) {
                    break;
                }
                next = it.next();
                if (!(strM2248unboximpl != null ? RouteLineSourceKey.m2245equalsimpl0(((RouteLineSourceKey) next).m2248unboximpl(), strM2248unboximpl) : false)) {
                    arrayList.add(next);
                }
            }
            i7 = 0;
            for (Object obj : arrayList) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.f.u();
                }
                strM2248unboximpl2 = ((RouteLineSourceKey) obj).m2248unboximpl();
                if (i7 < value.getAlternativeRouteSourceSources().size()) {
                    final int iIncrementDataId2 = this$0.dataIdHolder.incrementDataId(strM2248unboximpl2);
                    final int i9 = i7;
                    arrayList2.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView$renderClearRouteLineValueInternal$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m2219invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m2219invoke() {
                            this.this$0.updateSource(style, strM2248unboximpl2, value.getAlternativeRouteSourceSources().get(i9), Integer.valueOf(iIncrementDataId2));
                        }
                    });
                    listFeatures2 = value.getAlternativeRouteSourceSources().get(i7).features();
                    if (listFeatures2 == null && (feature2 = (Feature) CollectionsKt___CollectionsKt.i0(listFeatures2)) != null) {
                        strId2 = feature2.id();
                    } else {
                        strId2 = null;
                    }
                    routeLineFeatureId2 = this$0.sourceToFeatureMap.get(RouteLineSourceKey.m2242boximpl(strM2248unboximpl2));
                    if (routeLineFeatureId2 == null) {
                        strM2239idimpl2 = null;
                    } else {
                        strM2239idimpl2 = RouteLineFeatureId.m2239idimpl(routeLineFeatureId2.getFeatureId());
                    }
                    expectedRoutesToRenderData.addClearedRoute(r18, r17, strM2239idimpl2);
                    expectedRoutesToRenderData.addRenderedRoute(r18, iIncrementDataId2, strId2);
                    this$0.sourceToFeatureMap.put(RouteLineSourceKey.m2242boximpl(strM2248unboximpl2), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(strId2)));
                }
                i7 = i8;
            }
            if (routesRenderedCallbackWrapper != null) {
                this$0.routesExpector.expectRoutes(expectedRoutesToRenderData.getAllRenderedRouteIds(), expectedRoutesToRenderData.getAllClearedRouteIds(), expectedRoutesToRenderData, routesRenderedCallbackWrapper);
            }
            it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((Function0) it2.next()).invoke();
            }
            updateSource$default(this$0, style, RouteLayerConstants.WAYPOINT_SOURCE_ID, value.getWaypointsSource(), null, 8, null);
            this$0.primaryRouteLineLayerGroup = kotlin.collections.x.e();
        }
        LoggerProviderKt.logE(TAG, thD.getMessage());
        if (routeLineSourceKeyM2242boximpl != null) {
            strM2248unboximpl = routeLineSourceKeyM2242boximpl.m2248unboximpl();
        } else {
            strM2248unboximpl = null;
        }
        if (strM2248unboximpl == null) {
            strM2248unboximpl = null;
        } else {
            final int iIncrementDataId3 = this$0.dataIdHolder.incrementDataId(strM2248unboximpl);
            listFeatures = value.getPrimaryRouteSource().features();
            if (listFeatures == null) {
                strId = null;
            } else {
                strId = feature.id();
            }
            routeLineFeatureId = this$0.sourceToFeatureMap.get(RouteLineSourceKey.m2242boximpl(strM2248unboximpl));
            if (routeLineFeatureId == null) {
                strM2239idimpl = null;
            } else {
                strM2239idimpl = RouteLineFeatureId.m2239idimpl(routeLineFeatureId.getFeatureId());
            }
            expectedRoutesToRenderData.addClearedRoute(strM2248unboximpl, iIncrementDataId3, strM2239idimpl);
            expectedRoutesToRenderData.addRenderedRoute(strM2248unboximpl, iIncrementDataId3, strId);
            final String str2 = strM2248unboximpl;
            arrayList2.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView$renderClearRouteLineValueInternal$1$primarySourceKey$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2220invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2220invoke() {
                    this.this$0.updateSource(style, str2, value.getPrimaryRouteSource(), Integer.valueOf(iIncrementDataId3));
                }
            });
            this$0.sourceToFeatureMap.put(RouteLineSourceKey.m2242boximpl(strM2248unboximpl), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(strId)));
        }
        Set<RouteLineSourceKey> setKeySet2 = MapboxRouteLineUtils.INSTANCE.getSourceLayerMap().keySet();
        arrayList = new ArrayList();
        it = setKeySet2.iterator();
        while (true) {
            if (it.hasNext()) {
                break;
                break;
            } else {
                next = it.next();
                if (!(strM2248unboximpl != null ? RouteLineSourceKey.m2245equalsimpl0(((RouteLineSourceKey) next).m2248unboximpl(), strM2248unboximpl) : false)) {
                    arrayList.add(next);
                }
            }
        }
        i7 = 0;
        while (r14.hasNext()) {
            int i10 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            strM2248unboximpl2 = ((RouteLineSourceKey) obj).m2248unboximpl();
            if (i7 < value.getAlternativeRouteSourceSources().size()) {
                final int iIncrementDataId4 = this$0.dataIdHolder.incrementDataId(strM2248unboximpl2);
                final int i11 = i7;
                arrayList2.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView$renderClearRouteLineValueInternal$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2219invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2219invoke() {
                        this.this$0.updateSource(style, strM2248unboximpl2, value.getAlternativeRouteSourceSources().get(i11), Integer.valueOf(iIncrementDataId4));
                    }
                });
                listFeatures2 = value.getAlternativeRouteSourceSources().get(i7).features();
                if (listFeatures2 == null) {
                    strId2 = null;
                } else {
                    strId2 = feature2.id();
                }
                routeLineFeatureId2 = this$0.sourceToFeatureMap.get(RouteLineSourceKey.m2242boximpl(strM2248unboximpl2));
                if (routeLineFeatureId2 == null) {
                    strM2239idimpl2 = null;
                } else {
                    strM2239idimpl2 = RouteLineFeatureId.m2239idimpl(routeLineFeatureId2.getFeatureId());
                }
                expectedRoutesToRenderData.addClearedRoute(r18, r17, strM2239idimpl2);
                expectedRoutesToRenderData.addRenderedRoute(r18, iIncrementDataId4, strId2);
                this$0.sourceToFeatureMap.put(RouteLineSourceKey.m2242boximpl(strM2248unboximpl2), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(strId2)));
            }
            i7 = i10;
        }
        if (routesRenderedCallbackWrapper != null) {
            this$0.routesExpector.expectRoutes(expectedRoutesToRenderData.getAllRenderedRouteIds(), expectedRoutesToRenderData.getAllClearedRouteIds(), expectedRoutesToRenderData, routesRenderedCallbackWrapper);
        }
        it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((Function0) it2.next()).invoke();
        }
        updateSource$default(this$0, style, RouteLayerConstants.WAYPOINT_SOURCE_ID, value.getWaypointsSource(), null, 8, null);
        this$0.primaryRouteLineLayerGroup = kotlin.collections.x.e();
    }

    private final void renderRouteDrawDataInternal(final Style style, Expected<RouteLineError, RouteSetValue> routeDrawData, final RoutesRenderedCallbackWrapper callback) {
        rebuildSourcesAndLayersIfNeeded(style);
        Visibility trafficVisibility = getTrafficVisibility(style);
        Visibility primaryRouteVisibility = getPrimaryRouteVisibility(style);
        Visibility alternativeRoutesVisibility = getAlternativeRoutesVisibility(style);
        Object objFold = routeDrawData.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j0
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineView.m2204renderRouteDrawDataInternal$lambda0((RouteLineError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k0
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineView.m2205renderRouteDrawDataInternal$lambda12(this.f45419a, style, callback, (RouteSetValue) obj);
            }
        });
        Intrinsics.i(objFold, "routeDrawData.fold({ err…\n            }\n        })");
        Iterator it = kotlin.collections.g.x((Iterable) objFold).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        this.primaryRouteLineLayerGroup = mapboxRouteLineUtils.getLayerIdsForPrimaryRoute$libnavui_maps_release(style, mapboxRouteLineUtils.getSourceLayerMap());
        updateLayerScaling(style);
        adjustLayerVisibility(style, trafficVisibility, primaryRouteVisibility, alternativeRoutesVisibility);
        adjustMaskingLayersVisibility(style, trafficVisibility, primaryRouteVisibility);
        Object objM2200getSourceKeyForPrimaryRouteIoAF18A = m2200getSourceKeyForPrimaryRouteIoAF18A(style);
        if (Result.f(objM2200getSourceKeyForPrimaryRouteIoAF18A)) {
            objM2200getSourceKeyForPrimaryRouteIoAF18A = null;
        }
        RouteLineSourceKey routeLineSourceKey = (RouteLineSourceKey) objM2200getSourceKeyForPrimaryRouteIoAF18A;
        String strM2248unboximpl = routeLineSourceKey != null ? routeLineSourceKey.m2248unboximpl() : null;
        List<Function0<Unit>> maskingLayerSourceSetCommands = strM2248unboximpl != null ? getMaskingLayerSourceSetCommands(style, strM2248unboximpl) : null;
        if (maskingLayerSourceSetCommands == null) {
            maskingLayerSourceSetCommands = kotlin.collections.f.k();
        }
        Iterator it2 = CollectionsKt___CollectionsKt.A0(maskingLayerSourceSetCommands, getMaskingLayerMoveCommands(style)).iterator();
        while (it2.hasNext()) {
            ((Function0) it2.next()).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderRouteDrawDataInternal$lambda-0, reason: not valid java name */
    public static final List m2204renderRouteDrawDataInternal$lambda0(RouteLineError error) {
        Intrinsics.j(error, "error");
        LoggerProviderKt.logE(TAG, error.getErrorMessage());
        return kotlin.collections.f.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderRouteDrawDataInternal$lambda-12, reason: not valid java name */
    public static final List m2205renderRouteDrawDataInternal$lambda12(final MapboxRouteLineView this$0, final Style style, RoutesRenderedCallbackWrapper routesRenderedCallbackWrapper, RouteSetValue routeSetValue) {
        Feature feature;
        List listK;
        List<Function0<Unit>> listK2;
        List listA0;
        Object next;
        List<Feature> listFeatures;
        Feature feature2;
        Feature feature3;
        Feature feature4;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "$style");
        Intrinsics.j(routeSetValue, "routeSetValue");
        updateSource$default(this$0, style, RouteLayerConstants.WAYPOINT_SOURCE_ID, routeSetValue.getWaypointsSource(), null, 8, null);
        List listA1 = CollectionsKt___CollectionsKt.A0(kotlin.collections.e.e(routeSetValue.getPrimaryRouteLineData()), routeSetValue.getAlternativeRouteLinesData());
        ArrayList arrayList = new ArrayList();
        Iterator it = listA1.iterator();
        while (it.hasNext()) {
            List<Feature> listFeatures2 = ((RouteLineData) it.next()).getFeatureCollection().features();
            String strId = (listFeatures2 == null || (feature4 = (Feature) CollectionsKt___CollectionsKt.i0(listFeatures2)) == null) ? null : feature4.id();
            if (strId != null) {
                arrayList.add(strId);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(listA1, 10));
        Iterator it2 = listA1.iterator();
        while (it2.hasNext()) {
            List<Feature> listFeatures3 = ((RouteLineData) it2.next()).getFeatureCollection().features();
            arrayList2.add(RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl((listFeatures3 == null || (feature3 = (Feature) CollectionsKt___CollectionsKt.i0(listFeatures3)) == null) ? null : feature3.id())));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!this$0.sourceToFeatureMap.values().contains(RouteLineFeatureId.m2234boximpl(((RouteLineFeatureId) obj).getFeatureId()))) {
                arrayList3.add(obj);
            }
        }
        Map<RouteLineSourceKey, RouteLineFeatureId> map = this$0.sourceToFeatureMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<RouteLineSourceKey, RouteLineFeatureId> entry : map.entrySet()) {
            if (!CollectionsKt___CollectionsKt.Y(arrayList, RouteLineFeatureId.m2239idimpl(entry.getValue().getFeatureId()))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        ExpectedRoutesToRenderData expectedRoutesToRenderData = new ExpectedRoutesToRenderData();
        for (final Map.Entry entry2 : linkedHashMap.entrySet()) {
            RouteLineFeatureId routeLineFeatureId = (RouteLineFeatureId) arrayDeque.L();
            Iterator it3 = listA1.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                listFeatures = ((RouteLineData) next).getFeatureCollection().features();
            } while (!Intrinsics.e((listFeatures == null || (feature2 = (Feature) CollectionsKt___CollectionsKt.i0(listFeatures)) == null) ? null : feature2.id(), routeLineFeatureId == null ? null : RouteLineFeatureId.m2239idimpl(routeLineFeatureId.getFeatureId())));
            RouteLineData routeLineData = (RouteLineData) next;
            FeatureCollection featureCollection = routeLineData == null ? null : routeLineData.getFeatureCollection();
            if (featureCollection == null) {
                featureCollection = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                Intrinsics.i(featureCollection, "fromFeatures(listOf())");
            }
            final FeatureCollection featureCollection2 = featureCollection;
            String strM2248unboximpl = ((RouteLineSourceKey) entry2.getKey()).m2248unboximpl();
            String strM2239idimpl = routeLineFeatureId == null ? null : RouteLineFeatureId.m2239idimpl(routeLineFeatureId.getFeatureId());
            final int iIncrementDataId = this$0.dataIdHolder.incrementDataId(strM2248unboximpl);
            RouteLineFeatureId routeLineFeatureId2 = this$0.sourceToFeatureMap.get(entry2.getKey());
            expectedRoutesToRenderData.addClearedRoute(strM2248unboximpl, iIncrementDataId, routeLineFeatureId2 == null ? null : RouteLineFeatureId.m2239idimpl(routeLineFeatureId2.getFeatureId()));
            expectedRoutesToRenderData.addRenderedRoute(strM2248unboximpl, iIncrementDataId, strM2239idimpl);
            ArrayList arrayList5 = arrayList4;
            arrayList5.add(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView$renderRouteDrawDataInternal$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2221invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2221invoke() {
                    this.this$0.updateSource(style, entry2.getKey().m2248unboximpl(), featureCollection2, Integer.valueOf(iIncrementDataId));
                }
            });
            this$0.sourceToFeatureMap.put((RouteLineSourceKey) entry2.getKey(), RouteLineFeatureId.m2234boximpl(RouteLineFeatureId.m2235constructorimpl(strM2239idimpl)));
            arrayDeque = arrayDeque;
            arrayList4 = arrayList5;
            expectedRoutesToRenderData = expectedRoutesToRenderData;
        }
        ExpectedRoutesToRenderData expectedRoutesToRenderData2 = expectedRoutesToRenderData;
        ArrayList arrayList6 = arrayList4;
        if (routesRenderedCallbackWrapper != null) {
            this$0.routesExpector.expectRoutes(CollectionsKt___CollectionsKt.W0(kotlin.collections.y.k(expectedRoutesToRenderData2.getAllRenderedRouteIds(), arrayList)), expectedRoutesToRenderData2.getAllClearedRouteIds(), expectedRoutesToRenderData2, routesRenderedCallbackWrapper);
        }
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            ((Function0) it4.next()).invoke();
        }
        List<Pair<RouteLineSourceKey, RouteLineFeatureId>> mutableList = this$0.toMutableList(this$0.sourceToFeatureMap);
        ArrayList arrayList7 = new ArrayList(kotlin.collections.g.v(listA1, 10));
        Iterator it5 = listA1.iterator();
        int i7 = 0;
        while (it5.hasNext()) {
            Object next2 = it5.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            RouteLineData routeLineData2 = (RouteLineData) next2;
            List<Feature> listFeatures4 = routeLineData2.getFeatureCollection().features();
            final Pair<RouteLineSourceKey, RouteLineFeatureId> relatedSourceKey = this$0.getRelatedSourceKey((listFeatures4 == null || (feature = (Feature) CollectionsKt___CollectionsKt.i0(listFeatures4)) == null) ? null : feature.id(), mutableList);
            List<Pair<RouteLineSourceKey, RouteLineFeatureId>> list = mutableList;
            if (list == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
            TypeIntrinsics.a(list).remove(relatedSourceKey);
            Unit unit = Unit.f48771a;
            if (relatedSourceKey != null) {
                RouteLineSourceKey routeLineSourceKey = (RouteLineSourceKey) relatedSourceKey.h();
                String strM2248unboximpl2 = routeLineSourceKey != null ? routeLineSourceKey.m2248unboximpl() : null;
                RouteLineDynamicData dynamicData = routeLineData2.getDynamicData();
                MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
                List listC0 = CollectionsKt___CollectionsKt.C0(this$0.m2199getGradientUpdateCommandsd4ouBD8(style, strM2248unboximpl2, dynamicData, mapboxRouteLineUtils.getSourceLayerMap()));
                if (i7 == 0) {
                    RouteLineDynamicData routeLineMaskingLayerDynamicData = routeSetValue.getRouteLineMaskingLayerDynamicData();
                    listK2 = routeLineMaskingLayerDynamicData != null ? this$0.getGradientUpdateCommands(style, mapboxRouteLineUtils.getMaskingLayerIds(), routeLineMaskingLayerDynamicData) : null;
                    if (listK2 == null) {
                        listK2 = kotlin.collections.f.k();
                    }
                } else {
                    listK2 = kotlin.collections.f.k();
                }
                if (RouteLineFeatureId.m2239idimpl(((RouteLineFeatureId) relatedSourceKey.i()).getFeatureId()) == null) {
                    listA0 = kotlin.collections.f.k();
                    mutableList = mutableList;
                    it5 = it5;
                } else {
                    List listN = i7 == 0 ? kotlin.collections.f.n(this$0.createTrimOffsetCommand(routeSetValue.getRouteLineMaskingLayerDynamicData(), RouteLayerConstants.MASKING_LAYER_CASING, style), this$0.createTrimOffsetCommand(routeSetValue.getRouteLineMaskingLayerDynamicData(), RouteLayerConstants.MASKING_LAYER_MAIN, style), this$0.createTrimOffsetCommand(routeSetValue.getRouteLineMaskingLayerDynamicData(), RouteLayerConstants.MASKING_LAYER_TRAFFIC, style), this$0.createTrimOffsetCommand(routeSetValue.getRouteLineMaskingLayerDynamicData(), RouteLayerConstants.MASKING_LAYER_RESTRICTED, style)) : kotlin.collections.f.k();
                    RouteLineSourceKey routeLineSourceKey2 = (RouteLineSourceKey) relatedSourceKey.h();
                    listA0 = CollectionsKt___CollectionsKt.A0(this$0.m2201getTrimOffsetCommandsd4ouBD8(style, routeLineSourceKey2 != null ? routeLineSourceKey2.m2248unboximpl() : null, routeLineData2, mapboxRouteLineUtils.getSourceLayerMap()), listN);
                }
                listK = CollectionsKt___CollectionsKt.A0(CollectionsKt___CollectionsKt.A0(CollectionsKt___CollectionsKt.A0(kotlin.collections.e.e(i7 == 0 ? new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView$renderRouteDrawDataInternal$2$3$1$layerMoveCommand$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2222invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2222invoke() {
                        this.this$0.m2202moveLayersUpDHT6VO8(style, ((RouteLineSourceKey) relatedSourceKey.h()).m2248unboximpl(), MapboxRouteLineUtils.INSTANCE.getSourceLayerMap());
                    }
                } : new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView$renderRouteDrawDataInternal$2$3$1$layerMoveCommand$2
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2223invoke() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2223invoke();
                        return Unit.f48771a;
                    }
                }), listA0), listC0), listK2);
            } else {
                mutableList = mutableList;
                it5 = it5;
                listK = null;
            }
            if (listK == null) {
                listK = kotlin.collections.f.k();
            }
            arrayList7.add(listK);
            mutableList = mutableList;
            i7 = i8;
            it5 = it5;
        }
        return arrayList7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderRouteLineUpdate$lambda-23, reason: not valid java name */
    public static final void m2206renderRouteLineUpdate$lambda23(MapboxRouteLineView this$0, Style style, RouteLineUpdateValue it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "$style");
        Intrinsics.j(it, "it");
        if (!it.getIgnorePrimaryRouteLineData()) {
            Set<String> set = this$0.primaryRouteLineLayerGroup;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(set, 10));
            Iterator<T> it2 = set.iterator();
            while (it2.hasNext()) {
                arrayList.add(this$0.toExpressionUpdateFun((String) it2.next(), it.getPrimaryRouteLineDynamicData()));
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((Function1) it3.next()).invoke(style);
            }
        }
        RouteLineDynamicData routeLineMaskingLayerDynamicData = it.getRouteLineMaskingLayerDynamicData();
        if (routeLineMaskingLayerDynamicData != null) {
            RouteLineExpressionProvider restrictedSectionExpressionProvider = routeLineMaskingLayerDynamicData.getRestrictedSectionExpressionProvider();
            if (restrictedSectionExpressionProvider != null) {
                this$0.getExpressionUpdateFun(RouteLayerConstants.MASKING_LAYER_RESTRICTED, restrictedSectionExpressionProvider).invoke(style);
            }
            RouteLineExpressionProvider trafficExpressionProvider = routeLineMaskingLayerDynamicData.getTrafficExpressionProvider();
            if (trafficExpressionProvider != null) {
                this$0.getExpressionUpdateFun(RouteLayerConstants.MASKING_LAYER_TRAFFIC, trafficExpressionProvider).invoke(style);
            }
            this$0.getExpressionUpdateFun(RouteLayerConstants.MASKING_LAYER_MAIN, routeLineMaskingLayerDynamicData.getBaseExpressionProvider()).invoke(style);
            this$0.getExpressionUpdateFun(RouteLayerConstants.MASKING_LAYER_CASING, routeLineMaskingLayerDynamicData.getCasingExpressionProvider()).invoke(style);
            this$0.getExpressionUpdateFun(RouteLayerConstants.MASKING_LAYER_TRAIL, routeLineMaskingLayerDynamicData.getTrailExpressionProvider()).invoke(style);
            this$0.getExpressionUpdateFun(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING, routeLineMaskingLayerDynamicData.getTrailCasingExpressionProvider()).invoke(style);
            if (routeLineMaskingLayerDynamicData.getBaseExpressionProvider() instanceof RouteLineTrimExpressionProvider) {
                return;
            }
            Iterator<T> it4 = this$0.getMaskingLayerMoveCommands(style).iterator();
            while (it4.hasNext()) {
                ((Function0) it4.next()).invoke();
            }
        }
    }

    private final void resetLayers(Style style) {
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        mapboxRouteLineUtils.removeLayers$libnavui_maps_release(style);
        mapboxRouteLineUtils.initializeLayers(style, this.options);
    }

    private final Function1<Style, Unit> toExpressionUpdateFun(String layerId, RouteLineDynamicData routeLineDynamicData) {
        RouteLineExpressionProvider restrictedSectionExpressionProvider;
        if (this.trailCasingLayerIds.contains(layerId)) {
            restrictedSectionExpressionProvider = routeLineDynamicData.getTrailCasingExpressionProvider();
        } else if (this.trailLayerIds.contains(layerId)) {
            restrictedSectionExpressionProvider = routeLineDynamicData.getTrailExpressionProvider();
        } else if (this.casingLayerIds.contains(layerId)) {
            restrictedSectionExpressionProvider = routeLineDynamicData.getCasingExpressionProvider();
        } else if (this.mainLayerIds.contains(layerId)) {
            restrictedSectionExpressionProvider = routeLineDynamicData.getBaseExpressionProvider();
        } else if (this.trafficLayerIds.contains(layerId)) {
            restrictedSectionExpressionProvider = routeLineDynamicData.getTrafficExpressionProvider();
        } else {
            restrictedSectionExpressionProvider = this.restrictedLayerIds.contains(layerId) ? routeLineDynamicData.getRestrictedSectionExpressionProvider() : null;
        }
        return getExpressionUpdateFun(layerId, restrictedSectionExpressionProvider);
    }

    private final <K, V> List<Pair<K, V>> toMutableList(Map<K, ? extends V> map) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(map.size());
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            arrayList2.add(new Pair(entry.getKey(), entry.getValue()));
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add((Pair) it.next());
        }
        return arrayList;
    }

    private final Function0<Unit> updateGradientCmd(final Style style, final RouteLineExpressionProvider expressionProvider, final String layerId) {
        return new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.updateGradientCmd.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2224invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2224invoke() {
                RouteLineExpressionProvider routeLineExpressionProvider = expressionProvider;
                MapboxRouteLineView mapboxRouteLineView = this;
                Style style2 = style;
                String str = layerId;
                if (routeLineExpressionProvider != null) {
                    mapboxRouteLineView.updateLineGradient(style2, routeLineExpressionProvider.generateExpression(), str);
                }
            }
        };
    }

    private final void updateLayerScaling(Style style) {
        for (String str : CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(this.trailCasingLayerIds, this.trailLayerIds), this.casingLayerIds), this.mainLayerIds), this.trafficLayerIds)) {
            Expression alternativeRouteTrafficLineScaleExpression = null;
            if (kotlin.collections.y.k(this.primaryRouteLineLayerGroup, this.maskingRouteLineLayerGroup).contains(str)) {
                if (this.casingLayerIds.contains(str) || this.trailCasingLayerIds.contains(str)) {
                    alternativeRouteTrafficLineScaleExpression = getOptions().getResourceProvider().getRouteCasingLineScaleExpression();
                } else if (this.mainLayerIds.contains(str) || this.trailLayerIds.contains(str)) {
                    alternativeRouteTrafficLineScaleExpression = getOptions().getResourceProvider().getRouteLineScaleExpression();
                } else if (this.trafficLayerIds.contains(str)) {
                    alternativeRouteTrafficLineScaleExpression = getOptions().getResourceProvider().getRouteTrafficLineScaleExpression();
                }
            } else if (this.casingLayerIds.contains(str) || this.trailCasingLayerIds.contains(str)) {
                alternativeRouteTrafficLineScaleExpression = getOptions().getResourceProvider().getAlternativeRouteCasingLineScaleExpression();
            } else if (this.mainLayerIds.contains(str) || this.trailLayerIds.contains(str)) {
                alternativeRouteTrafficLineScaleExpression = getOptions().getResourceProvider().getAlternativeRouteLineScaleExpression();
            } else if (this.trafficLayerIds.contains(str)) {
                alternativeRouteTrafficLineScaleExpression = getOptions().getResourceProvider().getAlternativeRouteTrafficLineScaleExpression();
            }
            if (alternativeRouteTrafficLineScaleExpression != null) {
                style.setStyleLayerProperty(str, PolylineAnnotationOptions.PROPERTY_LINE_WIDTH, alternativeRouteTrafficLineScaleExpression);
            }
        }
    }

    private final Function1<Style, Unit> updateLineGradient(final String layerId, final RouteLineExpressionProvider expressionProvider) {
        return new Function1<Style, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.updateLineGradient.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style style) {
                Intrinsics.j(style, "style");
                RouteLineExpressionProvider routeLineExpressionProvider = expressionProvider;
                MapboxRouteLineView mapboxRouteLineView = this;
                String str = layerId;
                if (routeLineExpressionProvider != null) {
                    mapboxRouteLineView.updateLineGradient(style, routeLineExpressionProvider.generateExpression(), str);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSource(Style style, String sourceId, FeatureCollection featureCollection, Integer dataId) {
        Source source = SourceUtils.getSource(style, sourceId);
        if (source == null) {
            return;
        }
        ((GeoJsonSource) source).featureCollection(featureCollection, dataId == null ? null : String.valueOf(dataId.intValue()));
    }

    static /* synthetic */ void updateSource$default(MapboxRouteLineView mapboxRouteLineView, Style style, String str, FeatureCollection featureCollection, Integer num, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            num = null;
        }
        mapboxRouteLineView.updateSource(style, str, featureCollection, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Function1<Style, Unit> updateTrimOffset(final String layerId, final RouteLineExpressionProvider expressionProvider) {
        return new Function1<Style, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView.updateTrimOffset.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style style) {
                Intrinsics.j(style, "style");
                RouteLineExpressionProvider routeLineExpressionProvider = expressionProvider;
                String str = layerId;
                if (routeLineExpressionProvider != null) {
                    style.setStyleLayerProperty(str, "line-trim-offset", routeLineExpressionProvider.generateExpression());
                }
            }
        };
    }

    public final void cancel() {
    }

    @Nullable
    public final Visibility getAlternativeRoutesVisibility(@NotNull Style style) {
        Object next;
        Intrinsics.j(style, "style");
        Set<String> set = this.primaryRouteLineLayerGroup;
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        Iterator it = CollectionsKt___CollectionsKt.K0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(mapboxRouteLineUtils.getLayerGroup1SourceLayerIds(), mapboxRouteLineUtils.getLayerGroup2SourceLayerIds()), mapboxRouteLineUtils.getLayerGroup3SourceLayerIds()), getLayerIdsForPrimaryRoute(set, mapboxRouteLineUtils.getSourceLayerMap(), style)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!this.mainLayerIds.contains((String) next));
        String str = (String) next;
        if (str == null) {
            return null;
        }
        return MapboxRouteLineUtils.INSTANCE.getLayerVisibility$libnavui_maps_release(style, str);
    }

    @NotNull
    public final MapboxRouteLineOptions getOptions() {
        return this.options;
    }

    @Nullable
    public final Visibility getPrimaryRouteVisibility(@NotNull Style style) {
        Object next;
        Intrinsics.j(style, "style");
        Iterator<T> it = getLayerIdsForPrimaryRoute(this.primaryRouteLineLayerGroup, MapboxRouteLineUtils.INSTANCE.getSourceLayerMap(), style).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!this.mainLayerIds.contains((String) next));
        String str = (String) next;
        if (str == null) {
            return null;
        }
        return MapboxRouteLineUtils.INSTANCE.getLayerVisibility$libnavui_maps_release(style, str);
    }

    @Nullable
    public final Visibility getTrafficVisibility(@NotNull Style style) {
        Object next;
        Intrinsics.j(style, "style");
        Iterator<T> it = getLayerIdsForPrimaryRoute(this.primaryRouteLineLayerGroup, MapboxRouteLineUtils.INSTANCE.getSourceLayerMap(), style).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!this.trafficLayerIds.contains((String) next));
        String str = (String) next;
        if (str == null) {
            return null;
        }
        return MapboxRouteLineUtils.INSTANCE.getLayerVisibility$libnavui_maps_release(style, str);
    }

    public final void hideAlternativeRoutes(@NotNull Style style) {
        Intrinsics.j(style, "style");
        Set<String> set = this.primaryRouteLineLayerGroup;
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        Iterator it = CollectionsKt___CollectionsKt.K0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(mapboxRouteLineUtils.getLayerGroup1SourceLayerIds(), mapboxRouteLineUtils.getLayerGroup2SourceLayerIds()), mapboxRouteLineUtils.getLayerGroup3SourceLayerIds()), getLayerIdsForPrimaryRoute(set, mapboxRouteLineUtils.getSourceLayerMap(), style)).iterator();
        while (it.hasNext()) {
            adjustLayerVisibility(style, (String) it.next(), Visibility.NONE);
        }
    }

    public final void hideOriginAndDestinationPoints(@NotNull Style style) {
        Intrinsics.j(style, "style");
        adjustLayerVisibility(style, RouteLayerConstants.WAYPOINT_LAYER_ID, Visibility.NONE);
    }

    public final void hidePrimaryRoute(@NotNull Style style) {
        Intrinsics.j(style, "style");
        Set<String> set = this.primaryRouteLineLayerGroup;
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        Iterator it = kotlin.collections.y.k(getLayerIdsForPrimaryRoute(set, mapboxRouteLineUtils.getSourceLayerMap(), style), mapboxRouteLineUtils.getMaskingLayerIds()).iterator();
        while (it.hasNext()) {
            adjustLayerVisibility(style, (String) it.next(), Visibility.NONE);
        }
    }

    public final void hideTraffic(@NotNull Style style) {
        Intrinsics.j(style, "style");
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        Set setX0 = CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(mapboxRouteLineUtils.getLayerGroup1SourceLayerIds(), mapboxRouteLineUtils.getLayerGroup2SourceLayerIds()), mapboxRouteLineUtils.getLayerGroup3SourceLayerIds()), mapboxRouteLineUtils.getMaskingLayerIds());
        ArrayList arrayList = new ArrayList();
        for (Object obj : setX0) {
            if (this.trafficLayerIds.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            adjustLayerVisibility(style, (String) it.next(), Visibility.NONE);
        }
    }

    public final void initPrimaryRouteLineLayerGroup$libnavui_maps_release(@NotNull Set<String> layerIds) {
        Intrinsics.j(layerIds, "layerIds");
        this.primaryRouteLineLayerGroup = layerIds;
    }

    public final void initializeLayers(@NotNull Style style) {
        Intrinsics.j(style, "style");
        rebuildSourcesAndLayersIfNeeded(style);
    }

    public final void renderClearRouteLineValue(@NotNull Style style, @NotNull Expected<RouteLineError, RouteLineClearValue> clearRouteLineValue) {
        Intrinsics.j(style, "style");
        Intrinsics.j(clearRouteLineValue, "clearRouteLineValue");
        renderClearRouteLineValueInternal(style, clearRouteLineValue, null);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void renderRouteDrawData(@NotNull Style style, @NotNull Expected<RouteLineError, RouteSetValue> routeDrawData, @NotNull MapboxMap map, @NotNull RoutesRenderedCallback callback) {
        Intrinsics.j(style, "style");
        Intrinsics.j(routeDrawData, "routeDrawData");
        Intrinsics.j(map, "map");
        Intrinsics.j(callback, "callback");
        renderRouteDrawDataInternal(style, routeDrawData, new RoutesRenderedCallbackWrapper(map, callback));
    }

    public final void renderRouteLineUpdate(@NotNull final Style style, @NotNull Expected<RouteLineError, RouteLineUpdateValue> update) {
        Intrinsics.j(style, "style");
        Intrinsics.j(update, "update");
        update.onValue(new Expected.Action() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i0
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxRouteLineView.m2206renderRouteLineUpdate$lambda23(this.f45409a, style, (RouteLineUpdateValue) obj);
            }
        });
    }

    @Deprecated(message = "Avoid using this setter as it will not correctly re-apply all mutated parameters. Recreate the instance and provide options via constructor instead.")
    public final void setOptions(@NotNull MapboxRouteLineOptions mapboxRouteLineOptions) {
        Intrinsics.j(mapboxRouteLineOptions, "<set-?>");
        this.options = mapboxRouteLineOptions;
    }

    public final void showAlternativeRoutes(@NotNull Style style) {
        Intrinsics.j(style, "style");
        Set<String> set = this.primaryRouteLineLayerGroup;
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        Iterator it = CollectionsKt___CollectionsKt.K0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(mapboxRouteLineUtils.getLayerGroup1SourceLayerIds(), mapboxRouteLineUtils.getLayerGroup2SourceLayerIds()), mapboxRouteLineUtils.getLayerGroup3SourceLayerIds()), getLayerIdsForPrimaryRoute(set, mapboxRouteLineUtils.getSourceLayerMap(), style)).iterator();
        while (it.hasNext()) {
            adjustLayerVisibility(style, (String) it.next(), Visibility.VISIBLE);
        }
    }

    public final void showOriginAndDestinationPoints(@NotNull Style style) {
        Intrinsics.j(style, "style");
        adjustLayerVisibility(style, RouteLayerConstants.WAYPOINT_LAYER_ID, Visibility.VISIBLE);
    }

    public final void showPrimaryRoute(@NotNull Style style) {
        Intrinsics.j(style, "style");
        Set<String> set = this.primaryRouteLineLayerGroup;
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        Iterator it = kotlin.collections.y.k(getLayerIdsForPrimaryRoute(set, mapboxRouteLineUtils.getSourceLayerMap(), style), mapboxRouteLineUtils.getMaskingLayerIds()).iterator();
        while (it.hasNext()) {
            adjustLayerVisibility(style, (String) it.next(), Visibility.VISIBLE);
        }
    }

    public final void showTraffic(@NotNull Style style) {
        Intrinsics.j(style, "style");
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        Set setX0 = CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(mapboxRouteLineUtils.getLayerGroup1SourceLayerIds(), mapboxRouteLineUtils.getLayerGroup2SourceLayerIds()), mapboxRouteLineUtils.getLayerGroup3SourceLayerIds()), mapboxRouteLineUtils.getMaskingLayerIds());
        ArrayList arrayList = new ArrayList();
        for (Object obj : setX0) {
            if (this.trafficLayerIds.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            adjustLayerVisibility(style, (String) it.next(), Visibility.VISIBLE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLineGradient(Style style, Expression expression, String... layerIds) {
        for (String str : layerIds) {
            style.setStyleLayerProperty(str, "line-gradient", expression);
        }
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void renderClearRouteLineValue(@NotNull Style style, @NotNull Expected<RouteLineError, RouteLineClearValue> clearRouteLineValue, @NotNull MapboxMap map, @NotNull RoutesRenderedCallback callback) {
        Intrinsics.j(style, "style");
        Intrinsics.j(clearRouteLineValue, "clearRouteLineValue");
        Intrinsics.j(map, "map");
        Intrinsics.j(callback, "callback");
        renderClearRouteLineValueInternal(style, clearRouteLineValue, new RoutesRenderedCallbackWrapper(map, callback));
    }

    private final void adjustLayerVisibility(Style style, Visibility primaryRouteTrafficVisibility, Visibility primaryRouteVisibility, Visibility alternativeRouteVisibility) {
        Pair pair;
        List<String> listX = kotlin.collections.g.x(MapboxRouteLineUtils.INSTANCE.getSourceLayerMap().values());
        ArrayList<Pair> arrayList = new ArrayList(kotlin.collections.g.v(listX, 10));
        for (String str : listX) {
            boolean zContains = this.trafficLayerIds.contains(str);
            if (zContains) {
                boolean zContains2 = this.primaryRouteLineLayerGroup.contains(str);
                if (zContains2) {
                    pair = new Pair(str, primaryRouteTrafficVisibility);
                } else {
                    if (zContains2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    pair = new Pair(str, alternativeRouteVisibility);
                }
            } else {
                if (zContains) {
                    throw new NoWhenBranchMatchedException();
                }
                boolean zContains3 = this.primaryRouteLineLayerGroup.contains(str);
                if (zContains3) {
                    pair = new Pair(str, primaryRouteVisibility);
                } else if (!zContains3) {
                    pair = new Pair(str, alternativeRouteVisibility);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            arrayList.add(pair);
        }
        for (Pair pair2 : arrayList) {
            Object objI = pair2.i();
            if (objI != null) {
                adjustLayerVisibility(style, (String) pair2.h(), (Visibility) objI);
            }
        }
    }

    public final void renderRouteDrawData(@NotNull Style style, @NotNull Expected<RouteLineError, RouteSetValue> routeDrawData) {
        Intrinsics.j(style, "style");
        Intrinsics.j(routeDrawData, "routeDrawData");
        renderRouteDrawDataInternal(style, routeDrawData, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxRouteLineView(@NotNull MapboxRouteLineOptions options) {
        this(options, new RoutesExpector(), new DataIdHolder());
        Intrinsics.j(options, "options");
    }
}
