package com.mapbox.maps.plugin.annotation;

import android.graphics.Bitmap;
import android.graphics.PointF;
import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.JsonElement;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.QueryFeaturesCallback;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.image.ImageExtensionImpl;
import com.mapbox.maps.extension.style.image.ImageUtils;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.CircleLayer;
import com.mapbox.maps.extension.style.layers.generated.CircleLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.CircleLayerKt;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayer;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayerDsl;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayerKt;
import com.mapbox.maps.extension.style.sources.SourceUtils;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSourceKt;
import com.mapbox.maps.plugin.InvalidPluginConfigurationException;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.annotation.Annotation;
import com.mapbox.maps.plugin.annotation.AnnotationOptions;
import com.mapbox.maps.plugin.annotation.OnAnnotationClickListener;
import com.mapbox.maps.plugin.annotation.OnAnnotationDragListener;
import com.mapbox.maps.plugin.annotation.OnAnnotationInteractionListener;
import com.mapbox.maps.plugin.annotation.OnAnnotationLongClickListener;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotation;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate;
import com.mapbox.maps.plugin.delegates.MapListenerDelegate;
import com.mapbox.maps.plugin.delegates.MapStyleStateDelegate;
import com.mapbox.maps.plugin.gestures.GesturesPlugin;
import com.mapbox.maps.plugin.gestures.TopPriorityAsyncMapClickListener;
import com.mapbox.maps.plugin.gestures.TopPriorityOnMoveListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.m;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000  \u0001*\b\b\u0000\u0010\u0001*\u00020\u0002*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00010\u0004*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0006*\u000e\b\u0003\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00030\b*\u000e\b\u0004\u0010\t*\b\u0012\u0004\u0012\u0002H\u00030\n*\u000e\b\u0005\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u00030\f*\u000e\b\u0006\u0010\r*\b\u0012\u0004\u0012\u0002H\u00030\u000e*\b\b\u0007\u0010\u000f*\u00020\u00102,\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\r0\u0011:\n \u0001¡\u0001¢\u0001£\u0001¤\u0001B\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u001e\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020q2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010rH\u0002J\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020t0\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010rH\u0002J\u0015\u0010u\u001a\u00028\u00012\u0006\u0010v\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010wJ\u001c\u0010u\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b2\f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00020\u001bH\u0016J*\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020G2\u0018\u0010|\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020G0}0\u001bH\u0002J\b\u0010~\u001a\u00020\u007fH\u0002J\u000e\u0010\u0080\u0001\u001a\u00028\u0007H$¢\u0006\u0002\u0010/J\t\u0010\u0081\u0001\u001a\u000209H\u0002J\u000e\u0010\u0082\u0001\u001a\u00028\u0007H$¢\u0006\u0002\u0010/J\t\u0010\u0083\u0001\u001a\u000209H\u0002J\u0018\u0010\u0084\u0001\u001a\u00020o2\u0007\u0010\u0085\u0001\u001a\u00028\u0001H\u0016¢\u0006\u0003\u0010\u0086\u0001J\u0017\u0010\u0084\u0001\u001a\u00020o2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u001bH\u0016J\t\u0010\u0087\u0001\u001a\u00020oH\u0016J\u0012\u0010\u0088\u0001\u001a\u00020o2\u0007\u0010\u0089\u0001\u001a\u00020 H\u0016J\t\u0010\u008a\u0001\u001a\u00020 H&J\u0011\u0010\u008b\u0001\u001a\u00020o2\u0006\u0010p\u001a\u00020qH\u0002J\u0011\u0010\u008c\u0001\u001a\u00020o2\u0006\u0010p\u001a\u00020qH\u0004J\t\u0010\u008d\u0001\u001a\u00020oH$J\t\u0010\u008e\u0001\u001a\u00020oH\u0016J\u0019\u0010\u008f\u0001\u001a\u00020o2\u0006\u0010m\u001a\u00020G2\u0006\u0010F\u001a\u00020GH\u0016J\u0019\u0010\u0090\u0001\u001a\u0004\u0018\u00018\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001¢\u0006\u0003\u0010\u0093\u0001J\u0019\u0010\u0090\u0001\u001a\u0004\u0018\u00018\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001¢\u0006\u0003\u0010\u0096\u0001J2\u0010\u0097\u0001\u001a\u00030\u0098\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u00012\u001c\u0010\u0099\u0001\u001a\u0017\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020o0\u009a\u0001H\u0002J\u0018\u0010\u009b\u0001\u001a\u00020o2\u0007\u0010\u0085\u0001\u001a\u00028\u0001H\u0016¢\u0006\u0003\u0010\u0086\u0001J\u0012\u0010\u009c\u0001\u001a\u00020o2\u0007\u0010\u0089\u0001\u001a\u00020 H$J\u0018\u0010\u009d\u0001\u001a\u00020o2\u0007\u0010\u0085\u0001\u001a\u00028\u0001H\u0016¢\u0006\u0003\u0010\u0086\u0001J\u0017\u0010\u009d\u0001\u001a\u00020o2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u001bH\u0016J\t\u0010\u009e\u0001\u001a\u00020oH\u0002J\t\u0010\u009f\u0001\u001a\u00020oH\u0002R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00028\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00040\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u000e\u0010$\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0&X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001a\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00028\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u0004\u0018\u00018\u0007X\u0080\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0012\u00103\u001a\u00020 X¤\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00028\u00030\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001dR\u001c\u00108\u001a\u0004\u0018\u000109X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020 X¤\u0004¢\u0006\u0006\u001a\u0004\b?\u00105R\u0012\u0010@\u001a\u0004\u0018\u00018\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010AR\u0014\u0010B\u001a\u00020CX\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010H\u001a\u00020\u0019X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00060\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u001dR\u001e\u0010M\u001a\u0004\u0018\u00018\u0007X\u0080\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R\u001a\u0010P\u001a\u0004\u0018\u00010QX¦\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0012\u0010V\u001a\u00020 X¤\u0004¢\u0006\u0006\u001a\u0004\bW\u00105R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00050\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u001dR\u000e\u0010Z\u001a\u00020[X\u0082\u000e¢\u0006\u0002\n\u0000RB\u0010\\\u001a60]R2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020_X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0082\u000e¢\u0006\u0002\n\u0000RB\u0010b\u001a60cR2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070\u0000X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010d\u001a60eR2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010f\u001a\u0004\u0018\u000109X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010;\"\u0004\bh\u0010=R\u0012\u0010i\u001a\u00020 X¤\u0004¢\u0006\u0006\u001a\u0004\bj\u00105R\u000e\u0010k\u001a\u00020lX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¥\u0001"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;", "G", "Lcom/mapbox/geojson/Geometry;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/maps/plugin/annotation/Annotation;", ExifInterface.LATITUDE_SOUTH, "Lcom/mapbox/maps/plugin/annotation/AnnotationOptions;", "D", "Lcom/mapbox/maps/plugin/annotation/OnAnnotationDragListener;", "U", "Lcom/mapbox/maps/plugin/annotation/OnAnnotationClickListener;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/mapbox/maps/plugin/annotation/OnAnnotationLongClickListener;", "I", "Lcom/mapbox/maps/plugin/annotation/OnAnnotationInteractionListener;", "L", "Lcom/mapbox/maps/extension/style/layers/Layer;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "annotationConfig", "Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;", "(Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;Lcom/mapbox/maps/plugin/annotation/AnnotationConfig;)V", "annotationMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "annotations", "", "getAnnotations", "()Ljava/util/List;", "associatedLayers", "", "", "associatedSources", "clickListeners", "getClickListeners", "currentId", "dataDrivenPropertyUsageMap", "", "", "getDataDrivenPropertyUsageMap", "()Ljava/util/Map;", "getDelegateProvider", "()Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "dragAnnotationMap", "dragLayer", "getDragLayer$plugin_annotation_publicRelease", "()Lcom/mapbox/maps/extension/style/layers/Layer;", "setDragLayer$plugin_annotation_publicRelease", "(Lcom/mapbox/maps/extension/style/layers/Layer;)V", "Lcom/mapbox/maps/extension/style/layers/Layer;", "dragLayerId", "getDragLayerId", "()Ljava/lang/String;", "dragListeners", "getDragListeners", "dragSource", "Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource;", "getDragSource$plugin_annotation_publicRelease", "()Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource;", "setDragSource$plugin_annotation_publicRelease", "(Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource;)V", "dragSourceId", "getDragSourceId", "draggingAnnotation", "Lcom/mapbox/maps/plugin/annotation/Annotation;", "gesturesPlugin", "Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;", "getGesturesPlugin$annotations", "()V", "height", "", "id", "getId$plugin_annotation_publicRelease", "()J", "interactionListener", "getInteractionListener", "layer", "getLayer$plugin_annotation_publicRelease", "setLayer$plugin_annotation_publicRelease", "layerFilter", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getLayerFilter", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "setLayerFilter", "(Lcom/mapbox/maps/extension/style/expressions/generated/Expression;)V", "layerId", "getLayerId", "longClickListeners", "getLongClickListeners", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "mapClickResolver", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$MapClick;", "mapFeatureQueryDelegate", "Lcom/mapbox/maps/plugin/delegates/MapFeatureQueryDelegate;", "mapListenerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapListenerDelegate;", "mapLongClickResolver", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$MapLongClick;", "mapMoveResolver", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$MapMove;", "source", "getSource$plugin_annotation_publicRelease", "setSource$plugin_annotation_publicRelease", "sourceId", "getSourceId", "styleStateDelegate", "Lcom/mapbox/maps/plugin/delegates/MapStyleStateDelegate;", "width", "addIconToStyle", "", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/extension/style/StyleInterface;", "", "convertAnnotationsToFeatures", "Lcom/mapbox/geojson/Feature;", "create", "option", "(Lcom/mapbox/maps/plugin/annotation/AnnotationOptions;)Lcom/mapbox/maps/plugin/annotation/Annotation;", "options", "createClusterLevelLayer", "Lcom/mapbox/maps/extension/style/layers/generated/CircleLayer;", HttpConstants.LEVEL, "colorLevels", "Lkotlin/Pair;", "createClusterTextLayer", "Lcom/mapbox/maps/extension/style/layers/generated/SymbolLayer;", "createDragLayer", "createDragSource", "createLayer", "createSource", "delete", "annotation", "(Lcom/mapbox/maps/plugin/annotation/Annotation;)V", "deleteAll", "enableDataDrivenProperty", "property", "getAnnotationIdKey", "initClusterLayers", "initLayerAndSource", "initializeDataDrivenPropertyMap", "onDestroy", "onSizeChanged", "queryMapForFeatures", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/geojson/Point;)Lcom/mapbox/maps/plugin/annotation/Annotation;", "screenCoordinate", "Lcom/mapbox/maps/ScreenCoordinate;", "(Lcom/mapbox/maps/ScreenCoordinate;)Lcom/mapbox/maps/plugin/annotation/Annotation;", "queryMapForFeaturesAsync", "Lcom/mapbox/common/Cancelable;", "qrfResult", "Lkotlin/Function2;", "selectAnnotation", "setDataDrivenPropertyIsUsed", "update", "updateDragSource", "updateSource", "Companion", "MapClick", "MapLongClick", "MapMove", "TopPriorityClickListenerImpl", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AnnotationManagerImpl<G extends Geometry, T extends Annotation<G>, S extends AnnotationOptions<G, T>, D extends OnAnnotationDragListener<? extends T>, U extends OnAnnotationClickListener<T>, V extends OnAnnotationLongClickListener<T>, I extends OnAnnotationInteractionListener<T>, L extends Layer> implements AnnotationManager<G, T, S, D, U, V, I> {
    private static final long QUERY_WAIT_TIME = 2;

    @NotNull
    private static final String TAG = "AnnotationManagerImpl";

    @Nullable
    private final AnnotationConfig annotationConfig;

    @NotNull
    private final ConcurrentHashMap<Long, T> annotationMap;

    @NotNull
    private final List<String> associatedLayers;

    @NotNull
    private final List<String> associatedSources;

    @NotNull
    private final List<U> clickListeners;
    private long currentId;

    @NotNull
    private final Map<String, Boolean> dataDrivenPropertyUsageMap;

    @NotNull
    private final MapDelegateProvider delegateProvider;

    @NotNull
    private final ConcurrentHashMap<Long, T> dragAnnotationMap;

    @Nullable
    private L dragLayer;

    @NotNull
    private final List<D> dragListeners;

    @Nullable
    private GeoJsonSource dragSource;

    @Nullable
    private T draggingAnnotation;

    @NotNull
    private GesturesPlugin gesturesPlugin;
    private int height;
    private final long id;

    @NotNull
    private final List<I> interactionListener;

    @Nullable
    private L layer;

    @NotNull
    private final List<V> longClickListeners;

    @NotNull
    private MapCameraManagerDelegate mapCameraManagerDelegate;

    @NotNull
    private final AnnotationManagerImpl<G, T, S, D, U, V, I, L>.MapClick mapClickResolver;

    @NotNull
    private MapFeatureQueryDelegate mapFeatureQueryDelegate;

    @NotNull
    private MapListenerDelegate mapListenerDelegate;

    @NotNull
    private final AnnotationManagerImpl<G, T, S, D, U, V, I, L>.MapLongClick mapLongClickResolver;

    @NotNull
    private final AnnotationManagerImpl<G, T, S, D, U, V, I, L>.MapMove mapMoveResolver;

    @Nullable
    private GeoJsonSource source;

    @NotNull
    private MapStyleStateDelegate styleStateDelegate;
    private int width;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String POINT_COUNT = "point_count";

    @NotNull
    private static final Expression DEFAULT_TEXT_FIELD = Expression.INSTANCE.get(POINT_COUNT);

    @NotNull
    private static AtomicLong ID_GENERATOR = new AtomicLong(0);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$Companion;", "", "()V", "DEFAULT_TEXT_FIELD", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "ID_GENERATOR", "Ljava/util/concurrent/atomic/AtomicLong;", "getID_GENERATOR", "()Ljava/util/concurrent/atomic/AtomicLong;", "setID_GENERATOR", "(Ljava/util/concurrent/atomic/AtomicLong;)V", "POINT_COUNT", "", "QUERY_WAIT_TIME", "", "TAG", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AtomicLong getID_GENERATOR() {
            return AnnotationManagerImpl.ID_GENERATOR;
        }

        public final void setID_GENERATOR(@NotNull AtomicLong atomicLong) {
            Intrinsics.j(atomicLong, "<set-?>");
            AnnotationManagerImpl.ID_GENERATOR = atomicLong;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u0000260\u0001R2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$MapClick;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$TopPriorityClickListenerImpl;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;", "(Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;)V", "couldSkipClick", "", "processAnnotation", "annotation", "(Lcom/mapbox/maps/plugin/annotation/Annotation;)Z", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class MapClick extends AnnotationManagerImpl<G, T, S, D, U, V, I, L>.TopPriorityClickListenerImpl {
        final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapClick(AnnotationManagerImpl this$0) {
            super(this$0);
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.TopPriorityClickListenerImpl
        public boolean couldSkipClick() {
            return this.this$0.getClickListeners().isEmpty() && this.this$0.getInteractionListener().isEmpty();
        }

        @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.TopPriorityClickListenerImpl
        public boolean processAnnotation(@NotNull T annotation) {
            Intrinsics.j(annotation, "annotation");
            Iterator<T> it = this.this$0.getClickListeners().iterator();
            while (it.hasNext()) {
                if (((OnAnnotationClickListener) it.next()).onAnnotationClick(annotation)) {
                    return true;
                }
            }
            this.this$0.selectAnnotation(annotation);
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u0000260\u0001R2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$MapLongClick;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$TopPriorityClickListenerImpl;", "Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;", "(Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;)V", "couldSkipClick", "", "processAnnotation", "annotation", "(Lcom/mapbox/maps/plugin/annotation/Annotation;)Z", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class MapLongClick extends AnnotationManagerImpl<G, T, S, D, U, V, I, L>.TopPriorityClickListenerImpl {
        final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapLongClick(AnnotationManagerImpl this$0) {
            super(this$0);
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.TopPriorityClickListenerImpl
        public boolean couldSkipClick() {
            return this.this$0.getLongClickListeners().isEmpty();
        }

        @Override // com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.TopPriorityClickListenerImpl
        public boolean processAnnotation(@NotNull T annotation) {
            Intrinsics.j(annotation, "annotation");
            Iterator<T> it = this.this$0.getLongClickListeners().iterator();
            while (it.hasNext()) {
                if (((OnAnnotationLongClickListener) it.next()).onAnnotationLongClick(annotation)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$MapMove;", "Lcom/mapbox/maps/plugin/gestures/TopPriorityOnMoveListener;", "(Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;)V", "asyncQrfCancelable", "Lcom/mapbox/common/Cancelable;", "onMove", "", "detector", "Lcom/mapbox/android/gestures/MoveGestureDetector;", "onMoveBegin", "", "onMoveEnd", "startDragging", "annotation", "(Lcom/mapbox/maps/plugin/annotation/Annotation;)Z", "stopDragging", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class MapMove implements TopPriorityOnMoveListener {

        @Nullable
        private Cancelable asyncQrfCancelable;
        final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

        public MapMove(AnnotationManagerImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean startDragging(T annotation) {
            if (!annotation.getIsDraggable()) {
                return false;
            }
            Iterator<T> it = this.this$0.getDragListeners().iterator();
            while (it.hasNext()) {
                ((OnAnnotationDragListener) it.next()).onAnnotationDragStarted(annotation);
            }
            ((AnnotationManagerImpl) this.this$0).draggingAnnotation = annotation;
            return true;
        }

        private final void stopDragging() {
            Annotation<?> annotation = ((AnnotationManagerImpl) this.this$0).draggingAnnotation;
            if (annotation == null) {
                return;
            }
            AnnotationManagerImpl<G, T, S, D, U, V, I, L> annotationManagerImpl = this.this$0;
            Iterator<T> it = annotationManagerImpl.getDragListeners().iterator();
            while (it.hasNext()) {
                ((OnAnnotationDragListener) it.next()).onAnnotationDragFinished(annotation);
            }
            ((AnnotationManagerImpl) annotationManagerImpl).draggingAnnotation = null;
        }

        @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
        public boolean onMove(@NotNull MoveGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            Annotation<?> annotation = ((AnnotationManagerImpl) this.this$0).draggingAnnotation;
            if (annotation != null) {
                AnnotationManagerImpl<G, T, S, D, U, V, I, L> annotationManagerImpl = this.this$0;
                if (detector.getPointersCount() > 1 || !annotation.getIsDraggable()) {
                    stopDragging();
                    return true;
                }
                MoveDistancesObject moveObject = detector.getMoveObject(0);
                PointF pointF = new PointF(moveObject.getCurrentX(), moveObject.getCurrentY());
                float f7 = pointF.x;
                if (f7 < 0.0f || pointF.y < 0.0f || f7 > ((AnnotationManagerImpl) annotationManagerImpl).width || pointF.y > ((AnnotationManagerImpl) annotationManagerImpl).height) {
                    stopDragging();
                    return true;
                }
                if (((AnnotationManagerImpl) annotationManagerImpl).annotationMap.containsKey(Long.valueOf(annotation.getId()))) {
                    ((AnnotationManagerImpl) annotationManagerImpl).annotationMap.remove(Long.valueOf(annotation.getId()));
                    ((AnnotationManagerImpl) annotationManagerImpl).dragAnnotationMap.put(Long.valueOf(annotation.getId()), annotation);
                    annotationManagerImpl.updateSource();
                }
                MapCameraManagerDelegate mapCameraManagerDelegate = annotationManagerImpl.getDelegateProvider().getMapCameraManagerDelegate();
                Intrinsics.i(moveObject, "moveObject");
                Geometry offsetGeometry = annotation.getOffsetGeometry(mapCameraManagerDelegate, moveObject);
                if (offsetGeometry != null) {
                    annotation.setGeometry(offsetGeometry);
                    annotationManagerImpl.updateDragSource();
                    Iterator<T> it = annotationManagerImpl.getDragListeners().iterator();
                    while (it.hasNext()) {
                        ((OnAnnotationDragListener) it.next()).onAnnotationDrag(annotation);
                    }
                    return true;
                }
                annotationManagerImpl.updateDragSource();
            }
            return this.asyncQrfCancelable != null;
        }

        @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
        public void onMoveBegin(@NotNull MoveGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            if (detector.getPointersCount() == 1) {
                Cancelable cancelable = this.asyncQrfCancelable;
                if (cancelable != null) {
                    cancelable.cancel();
                }
                this.asyncQrfCancelable = this.this$0.queryMapForFeaturesAsync(new ScreenCoordinate(detector.getFocalPoint().x, detector.getFocalPoint().y), new Function2<T, Boolean, Unit>(this) { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl$MapMove$onMoveBegin$1
                    final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L>.MapMove this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Annotation) obj, ((Boolean) obj2).booleanValue());
                        return Unit.f48771a;
                    }

                    /* JADX WARN: Incorrect types in method signature: (TT;Z)V */
                    public final void invoke(@Nullable Annotation annotation, boolean z6) {
                        if (annotation != null) {
                            this.this$0.startDragging(annotation);
                        }
                        ((AnnotationManagerImpl.MapMove) this.this$0).asyncQrfCancelable = null;
                    }
                });
            }
        }

        @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
        public void onMoveEnd(@NotNull MoveGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            stopDragging();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b§\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0016J\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0011R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl$TopPriorityClickListenerImpl;", "Lcom/mapbox/maps/plugin/gestures/TopPriorityAsyncMapClickListener;", "(Lcom/mapbox/maps/plugin/annotation/AnnotationManagerImpl;)V", "asyncQrfCancelable", "Lcom/mapbox/common/Cancelable;", "asyncHandleClick", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "continueToNextListener", "Lkotlin/Function0;", "couldSkipClick", "", "onMapClick", "onMapLongClick", "processAnnotation", "annotation", "(Lcom/mapbox/maps/plugin/annotation/Annotation;)Z", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public abstract class TopPriorityClickListenerImpl implements TopPriorityAsyncMapClickListener {

        @Nullable
        private Cancelable asyncQrfCancelable;
        final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

        public TopPriorityClickListenerImpl(AnnotationManagerImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.maps.plugin.gestures.TopPriorityAsyncMapClickListener
        public void asyncHandleClick(@NotNull Point point, @NotNull final Function0<Unit> continueToNextListener) {
            Intrinsics.j(point, "point");
            Intrinsics.j(continueToNextListener, "continueToNextListener");
            if (couldSkipClick()) {
                return;
            }
            try {
                Cancelable cancelable = this.asyncQrfCancelable;
                if (cancelable != null) {
                    cancelable.cancel();
                }
            } catch (UnsatisfiedLinkError unused) {
            }
            AnnotationManagerImpl<G, T, S, D, U, V, I, L> annotationManagerImpl = this.this$0;
            this.asyncQrfCancelable = annotationManagerImpl.queryMapForFeaturesAsync(((AnnotationManagerImpl) annotationManagerImpl).mapCameraManagerDelegate.pixelForCoordinate(point), new Function2<T, Boolean, Unit>() { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl$TopPriorityClickListenerImpl$asyncHandleClick$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Annotation) obj, ((Boolean) obj2).booleanValue());
                    return Unit.f48771a;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;Z)V */
                public final void invoke(@Nullable Annotation annotation, boolean z6) {
                    if (z6) {
                        return;
                    }
                    if (annotation != null && this.processAnnotation(annotation)) {
                        return;
                    }
                    continueToNextListener.invoke();
                }
            });
        }

        public abstract boolean couldSkipClick();

        @Override // com.mapbox.maps.plugin.gestures.OnMapClickListener
        public boolean onMapClick(@NotNull Point point) {
            Intrinsics.j(point, "point");
            throw new UnsupportedOperationException();
        }

        @Override // com.mapbox.maps.plugin.gestures.OnMapLongClickListener
        public boolean onMapLongClick(@NotNull Point point) {
            Intrinsics.j(point, "point");
            throw new UnsupportedOperationException();
        }

        public abstract boolean processAnnotation(@NotNull T annotation);
    }

    public AnnotationManagerImpl(@NotNull MapDelegateProvider delegateProvider, @Nullable AnnotationConfig annotationConfig) throws InvalidPluginConfigurationException {
        Intrinsics.j(delegateProvider, "delegateProvider");
        this.delegateProvider = delegateProvider;
        this.annotationConfig = annotationConfig;
        this.id = ID_GENERATOR.incrementAndGet();
        this.mapCameraManagerDelegate = delegateProvider.getMapCameraManagerDelegate();
        this.mapFeatureQueryDelegate = delegateProvider.getMapFeatureQueryDelegate();
        this.styleStateDelegate = delegateProvider.getStyleStateDelegate();
        this.mapListenerDelegate = delegateProvider.getMapListenerDelegate();
        this.dataDrivenPropertyUsageMap = new HashMap();
        AnnotationManagerImpl<G, T, S, D, U, V, I, L>.MapClick mapClick = new MapClick(this);
        this.mapClickResolver = mapClick;
        AnnotationManagerImpl<G, T, S, D, U, V, I, L>.MapLongClick mapLongClick = new MapLongClick(this);
        this.mapLongClickResolver = mapLongClick;
        AnnotationManagerImpl<G, T, S, D, U, V, I, L>.MapMove mapMove = new MapMove(this);
        this.mapMoveResolver = mapMove;
        this.annotationMap = new ConcurrentHashMap<>();
        this.dragAnnotationMap = new ConcurrentHashMap<>();
        this.associatedLayers = new ArrayList();
        this.associatedSources = new ArrayList();
        GesturesPlugin gesturesPlugin = (GesturesPlugin) delegateProvider.getMapPluginProviderDelegate().getPlugin(Plugin.MAPBOX_GESTURES_PLUGIN_ID);
        if (gesturesPlugin == null) {
            throw new InvalidPluginConfigurationException("Can't look up an instance of plugin, is it available on the clazz path and loaded through the map?");
        }
        this.gesturesPlugin = gesturesPlugin;
        this.dragListeners = new ArrayList();
        this.clickListeners = new ArrayList();
        this.longClickListeners = new ArrayList();
        this.interactionListener = new ArrayList();
        this.gesturesPlugin.addOnMapClickListener(mapClick);
        this.gesturesPlugin.addOnMapLongClickListener(mapLongClick);
        this.gesturesPlugin.addOnMoveListener(mapMove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addIconToStyle(StyleInterface style, Collection<? extends T> annotations) {
        final Bitmap iconImageBitmap;
        ArrayList arrayList = new ArrayList();
        for (Object obj : annotations) {
            if (((Annotation) obj).getType() == AnnotationType.PointAnnotation) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            PointAnnotation pointAnnotation = (PointAnnotation) ((Annotation) it.next());
            String iconImage = pointAnnotation.getIconImage();
            if (iconImage != null && m.I(iconImage, PointAnnotation.ICON_DEFAULT_NAME_PREFIX, false, 2, null) && (iconImageBitmap = pointAnnotation.getIconImageBitmap()) != null) {
                ImageUtils.addImage(style, ImageUtils.image(iconImage, new Function1<ImageExtensionImpl.Builder, Unit>() { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl$addIconToStyle$2$1$1$imagePlugin$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((ImageExtensionImpl.Builder) obj2);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull ImageExtensionImpl.Builder image) {
                        Intrinsics.j(image, "$this$image");
                        image.bitmap(iconImageBitmap);
                    }
                }));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Feature> convertAnnotationsToFeatures(Collection<? extends T> annotations) {
        Collection<? extends T> collection = annotations;
        ArrayList arrayList = new ArrayList(g.v(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Annotation annotation = (Annotation) it.next();
            annotation.setUsedDataDrivenProperties();
            arrayList.add(Feature.fromGeometry(annotation.getGeometry(), annotation.getJsonObjectCopy(), annotation.getFeatureIdentifier()));
        }
        return arrayList;
    }

    private final CircleLayer createClusterLevelLayer(final int level, final List<Pair<Integer, Integer>> colorLevels) {
        return CircleLayerKt.circleLayer("mapbox-android-cluster-circle-layer-" + this.id + "-level-" + level, getSourceId(), new Function1<CircleLayerDsl, Unit>() { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.createClusterLevelLayer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CircleLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CircleLayerDsl circleLayer) {
                AnnotationSourceOptions annotationSourceOptions;
                ClusterOptions clusterOptions;
                Intrinsics.j(circleLayer, "$this$circleLayer");
                circleLayer.circleColor(((Number) colorLevels.get(level).i()).intValue());
                AnnotationConfig annotationConfig = ((AnnotationManagerImpl) this).annotationConfig;
                if (annotationConfig != null && (annotationSourceOptions = annotationConfig.getAnnotationSourceOptions()) != null && (clusterOptions = annotationSourceOptions.getClusterOptions()) != null) {
                    if (clusterOptions.getCircleRadiusExpression() == null) {
                        circleLayer.circleRadius(clusterOptions.getCircleRadius());
                    } else {
                        Value circleRadiusExpression = clusterOptions.getCircleRadiusExpression();
                        if (circleRadiusExpression == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.extension.style.expressions.generated.Expression");
                        }
                        circleLayer.circleRadius((Expression) circleRadiusExpression);
                    }
                }
                Expression.Companion companion = Expression.INSTANCE;
                Expression number = companion.toNumber(companion.get(AnnotationManagerImpl.POINT_COUNT));
                circleLayer.filter(level == 0 ? companion.all(companion.has(AnnotationManagerImpl.POINT_COUNT), companion.gte(number, ExpressionDslKt.literal(((Number) colorLevels.get(level).h()).intValue()))) : companion.all(companion.has(AnnotationManagerImpl.POINT_COUNT), companion.gt(number, ExpressionDslKt.literal(((Number) colorLevels.get(level).h()).intValue())), companion.lt(number, ExpressionDslKt.literal(((Number) colorLevels.get(level - 1).h()).intValue()))));
            }
        });
    }

    private final SymbolLayer createClusterTextLayer() {
        return SymbolLayerKt.symbolLayer(Intrinsics.s("mapbox-android-cluster-text-layer-", Long.valueOf(this.id)), getSourceId(), new Function1<SymbolLayerDsl, Unit>(this) { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.createClusterTextLayer.1
            final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SymbolLayerDsl) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SymbolLayerDsl symbolLayer) {
                AnnotationSourceOptions annotationSourceOptions;
                ClusterOptions clusterOptions;
                Expression expression;
                Intrinsics.j(symbolLayer, "$this$symbolLayer");
                AnnotationConfig annotationConfig = ((AnnotationManagerImpl) this.this$0).annotationConfig;
                if (annotationConfig == null || (annotationSourceOptions = annotationConfig.getAnnotationSourceOptions()) == null || (clusterOptions = annotationSourceOptions.getClusterOptions()) == null) {
                    return;
                }
                if (clusterOptions.getTextField() == null) {
                    expression = AnnotationManagerImpl.DEFAULT_TEXT_FIELD;
                } else {
                    Value textField = clusterOptions.getTextField();
                    if (textField == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.extension.style.expressions.generated.Expression");
                    }
                    expression = (Expression) textField;
                }
                symbolLayer.textField(expression);
                if (clusterOptions.getTextSizeExpression() == null) {
                    symbolLayer.textSize(clusterOptions.getTextSize());
                } else {
                    Value textSizeExpression = clusterOptions.getTextSizeExpression();
                    if (textSizeExpression == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.extension.style.expressions.generated.Expression");
                    }
                    symbolLayer.textSize((Expression) textSizeExpression);
                }
                if (clusterOptions.getTextColorExpression() == null) {
                    symbolLayer.textColor(clusterOptions.getTextColor());
                } else {
                    Value textColorExpression = clusterOptions.getTextColorExpression();
                    if (textColorExpression == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.extension.style.expressions.generated.Expression");
                    }
                    symbolLayer.textColor((Expression) textColorExpression);
                }
                symbolLayer.textIgnorePlacement(true);
                symbolLayer.textAllowOverlap(true);
            }
        });
    }

    private final GeoJsonSource createDragSource() {
        return GeoJsonSourceKt.geoJsonSource(getDragSourceId(), new Function1<GeoJsonSource.Builder, Unit>(this) { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.createDragSource.1
            final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GeoJsonSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                AnnotationSourceOptions annotationSourceOptions;
                Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                AnnotationConfig annotationConfig = ((AnnotationManagerImpl) this.this$0).annotationConfig;
                if (annotationConfig == null || (annotationSourceOptions = annotationConfig.getAnnotationSourceOptions()) == null) {
                    return;
                }
                Long maxZoom = annotationSourceOptions.getMaxZoom();
                if (maxZoom != null) {
                    geoJsonSource.maxzoom(maxZoom.longValue());
                }
                Long buffer = annotationSourceOptions.getBuffer();
                if (buffer != null) {
                    geoJsonSource.buffer(buffer.longValue());
                }
                Boolean lineMetrics = annotationSourceOptions.getLineMetrics();
                if (lineMetrics != null) {
                    geoJsonSource.lineMetrics(lineMetrics.booleanValue());
                }
                Double tolerance = annotationSourceOptions.getTolerance();
                if (tolerance == null) {
                    return;
                }
                geoJsonSource.tolerance(tolerance.doubleValue());
            }
        });
    }

    private final GeoJsonSource createSource() {
        return GeoJsonSourceKt.geoJsonSource(getSourceId(), new Function1<GeoJsonSource.Builder, Unit>(this) { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.createSource.1
            final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GeoJsonSource.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                AnnotationSourceOptions annotationSourceOptions;
                Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                AnnotationConfig annotationConfig = ((AnnotationManagerImpl) this.this$0).annotationConfig;
                if (annotationConfig == null || (annotationSourceOptions = annotationConfig.getAnnotationSourceOptions()) == null) {
                    return;
                }
                Long maxZoom = annotationSourceOptions.getMaxZoom();
                if (maxZoom != null) {
                    geoJsonSource.maxzoom(maxZoom.longValue());
                }
                Long buffer = annotationSourceOptions.getBuffer();
                if (buffer != null) {
                    geoJsonSource.buffer(buffer.longValue());
                }
                Boolean lineMetrics = annotationSourceOptions.getLineMetrics();
                if (lineMetrics != null) {
                    geoJsonSource.lineMetrics(lineMetrics.booleanValue());
                }
                Double tolerance = annotationSourceOptions.getTolerance();
                if (tolerance != null) {
                    geoJsonSource.tolerance(tolerance.doubleValue());
                }
                ClusterOptions clusterOptions = annotationSourceOptions.getClusterOptions();
                if (clusterOptions == null) {
                    return;
                }
                geoJsonSource.cluster(clusterOptions.getCluster());
                geoJsonSource.clusterMaxZoom(clusterOptions.getClusterMaxZoom());
                geoJsonSource.clusterRadius(clusterOptions.getClusterRadius());
                HashMap<String, Object> clusterProperties = clusterOptions.getClusterProperties();
                if (clusterProperties == null) {
                    return;
                }
                geoJsonSource.clusterProperties(clusterProperties);
            }
        });
    }

    private static /* synthetic */ void getGesturesPlugin$annotations() {
    }

    private final void initClusterLayers(StyleInterface style) {
        AnnotationSourceOptions annotationSourceOptions;
        ClusterOptions clusterOptions;
        AnnotationConfig annotationConfig = this.annotationConfig;
        if (annotationConfig == null || (annotationSourceOptions = annotationConfig.getAnnotationSourceOptions()) == null || (clusterOptions = annotationSourceOptions.getClusterOptions()) == null) {
            return;
        }
        int i7 = 0;
        for (Object obj : clusterOptions.getColorLevels()) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            CircleLayer circleLayerCreateClusterLevelLayer = createClusterLevelLayer(i7, clusterOptions.getColorLevels());
            if (!style.styleLayerExists(circleLayerCreateClusterLevelLayer.getLayerId())) {
                LayerUtils.addPersistentLayer$default(style, circleLayerCreateClusterLevelLayer, null, 2, null);
                this.associatedLayers.add(circleLayerCreateClusterLevelLayer.getLayerId());
            }
            i7 = i8;
        }
        SymbolLayer symbolLayerCreateClusterTextLayer = createClusterTextLayer();
        if (style.styleLayerExists(symbolLayerCreateClusterTextLayer.getLayerId())) {
            return;
        }
        LayerUtils.addPersistentLayer$default(style, symbolLayerCreateClusterTextLayer, null, 2, null);
        this.associatedLayers.add(symbolLayerCreateClusterTextLayer.getLayerId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: queryMapForFeatures$lambda-24, reason: not valid java name */
    public static final void m1901queryMapForFeatures$lambda24(final AnnotationManagerImpl this$0, ScreenCoordinate screenCoordinate, List layerList, final CountDownLatch latch, final Ref.ObjectRef annotation) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(screenCoordinate, "$screenCoordinate");
        Intrinsics.j(layerList, "$layerList");
        Intrinsics.j(latch, "$latch");
        Intrinsics.j(annotation, "$annotation");
        this$0.mapFeatureQueryDelegate.queryRenderedFeatures(new RenderedQueryGeometry(screenCoordinate), new RenderedQueryOptions(layerList, ExpressionDslKt.literal(true)), new QueryFeaturesCallback() { // from class: com.mapbox.maps.plugin.annotation.a
            @Override // com.mapbox.maps.QueryFeaturesCallback
            public final void run(Expected expected) {
                AnnotationManagerImpl.m1902queryMapForFeatures$lambda24$lambda23(this.f45096a, latch, annotation, expected);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: queryMapForFeatures$lambda-24$lambda-23, reason: not valid java name */
    public static final void m1902queryMapForFeatures$lambda24$lambda23(AnnotationManagerImpl this$0, CountDownLatch latch, Ref.ObjectRef annotation, Expected features) {
        QueriedFeature queriedFeature;
        Feature feature;
        JsonElement property;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(latch, "$latch");
        Intrinsics.j(annotation, "$annotation");
        Intrinsics.j(features, "features");
        List list = (List) features.getValue();
        if (list != null && (queriedFeature = (QueriedFeature) CollectionsKt___CollectionsKt.i0(list)) != null && (feature = queriedFeature.getFeature()) != null && (property = feature.getProperty(this$0.getAnnotationIdKey())) != null) {
            long asLong = property.getAsLong();
            if (this$0.annotationMap.containsKey(Long.valueOf(asLong))) {
                annotation.f49119b = this$0.annotationMap.get(Long.valueOf(asLong));
            } else if (this$0.dragAnnotationMap.containsKey(Long.valueOf(asLong))) {
                annotation.f49119b = this$0.dragAnnotationMap.get(Long.valueOf(asLong));
            } else {
                MapboxLogger.logE(TAG, "The queried id: " + asLong + ", doesn't belong to an active annotation.");
            }
        }
        latch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Cancelable queryMapForFeaturesAsync(ScreenCoordinate screenCoordinate, final Function2<? super T, ? super Boolean, Unit> qrfResult) {
        ArrayList arrayList = new ArrayList();
        L l6 = this.layer;
        if (l6 != null) {
            arrayList.add(l6.getLayerId());
        }
        L l7 = this.dragLayer;
        if (l7 != null) {
            arrayList.add(l7.getLayerId());
        }
        return this.mapFeatureQueryDelegate.queryRenderedFeatures(new RenderedQueryGeometry(screenCoordinate), new RenderedQueryOptions(arrayList, ExpressionDslKt.literal(true)), new QueryFeaturesCallback() { // from class: com.mapbox.maps.plugin.annotation.c
            @Override // com.mapbox.maps.QueryFeaturesCallback
            public final void run(Expected expected) {
                AnnotationManagerImpl.m1903queryMapForFeaturesAsync$lambda29(this.f45104a, qrfResult, expected);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: queryMapForFeaturesAsync$lambda-29, reason: not valid java name */
    public static final void m1903queryMapForFeaturesAsync$lambda29(AnnotationManagerImpl this$0, Function2 qrfResult, Expected features) {
        QueriedFeature queriedFeature;
        Feature feature;
        JsonElement property;
        Unit unit;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(qrfResult, "$qrfResult");
        Intrinsics.j(features, "features");
        List list = (List) features.getValue();
        if (list == null || (queriedFeature = (QueriedFeature) CollectionsKt___CollectionsKt.i0(list)) == null || (feature = queriedFeature.getFeature()) == null || (property = feature.getProperty(this$0.getAnnotationIdKey())) == null) {
            unit = null;
        } else {
            long asLong = property.getAsLong();
            if (this$0.annotationMap.containsKey(Long.valueOf(asLong))) {
                qrfResult.invoke(this$0.annotationMap.get(Long.valueOf(asLong)), Boolean.FALSE);
            } else if (this$0.dragAnnotationMap.containsKey(Long.valueOf(asLong))) {
                qrfResult.invoke(this$0.dragAnnotationMap.get(Long.valueOf(asLong)), Boolean.FALSE);
            } else {
                MapboxLogger.logE(TAG, "The queried id: " + asLong + ", doesn't belong to an active annotation.");
            }
            unit = Unit.f48771a;
        }
        if (unit == null) {
            if (features.isError()) {
                qrfResult.invoke(null, Boolean.TRUE);
            } else {
                qrfResult.invoke(null, Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDragSource() {
        this.delegateProvider.getStyle(new Function1<StyleInterface, Unit>(this) { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.updateDragSource.1
            final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StyleInterface) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull StyleInterface style) {
                AnnotationManagerImpl<G, T, S, D, U, V, I, L> annotationManagerImpl;
                Layer dragLayer$plugin_annotation_publicRelease;
                Intrinsics.j(style, "style");
                GeoJsonSource dragSource = this.this$0.getDragSource();
                if (dragSource == null || (dragLayer$plugin_annotation_publicRelease = (annotationManagerImpl = this.this$0).getDragLayer$plugin_annotation_publicRelease()) == null) {
                    return;
                }
                if (!style.styleSourceExists(dragSource.getSourceId()) || !style.styleLayerExists(dragLayer$plugin_annotation_publicRelease.getLayerId())) {
                    MapboxLogger.logE(AnnotationManagerImpl.TAG, "Can't update dragSource: drag source or layer has not been added to style.");
                    return;
                }
                Collection collectionValues = ((AnnotationManagerImpl) annotationManagerImpl).dragAnnotationMap.values();
                Intrinsics.i(collectionValues, "dragAnnotationMap.values");
                annotationManagerImpl.addIconToStyle(style, collectionValues);
                Collection collectionValues2 = ((AnnotationManagerImpl) annotationManagerImpl).dragAnnotationMap.values();
                Intrinsics.i(collectionValues2, "dragAnnotationMap.values");
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures((List<Feature>) annotationManagerImpl.convertAnnotationsToFeatures(collectionValues2));
                Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
                GeoJsonSource.featureCollection$default(dragSource, featureCollectionFromFeatures, null, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSource() {
        this.delegateProvider.getStyle(new Function1<StyleInterface, Unit>(this) { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.updateSource.1
            final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StyleInterface) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull StyleInterface style) {
                AnnotationManagerImpl<G, T, S, D, U, V, I, L> annotationManagerImpl;
                Layer layer$plugin_annotation_publicRelease;
                Intrinsics.j(style, "style");
                if (this.this$0.getSource() == null || this.this$0.getLayer$plugin_annotation_publicRelease() == null) {
                    this.this$0.initLayerAndSource(style);
                }
                GeoJsonSource source = this.this$0.getSource();
                if (source == null || (layer$plugin_annotation_publicRelease = (annotationManagerImpl = this.this$0).getLayer$plugin_annotation_publicRelease()) == null) {
                    return;
                }
                if (!style.styleSourceExists(source.getSourceId()) || !style.styleLayerExists(layer$plugin_annotation_publicRelease.getLayerId())) {
                    MapboxLogger.logE(AnnotationManagerImpl.TAG, "Can't update source: source or layer has not been added to style.");
                    return;
                }
                Collection collectionValues = ((AnnotationManagerImpl) annotationManagerImpl).annotationMap.values();
                Intrinsics.i(collectionValues, "annotationMap.values");
                annotationManagerImpl.addIconToStyle(style, collectionValues);
                Collection collectionValues2 = ((AnnotationManagerImpl) annotationManagerImpl).annotationMap.values();
                Intrinsics.i(collectionValues2, "annotationMap.values");
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures((List<Feature>) annotationManagerImpl.convertAnnotationsToFeatures(collectionValues2));
                Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(features)");
                GeoJsonSource.featureCollection$default(source, featureCollectionFromFeatures, null, 2, null);
            }
        });
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean addClickListener(@NotNull U u6) {
        return AnnotationManager.DefaultImpls.addClickListener(this, u6);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean addDragListener(@NotNull D d7) {
        return AnnotationManager.DefaultImpls.addDragListener(this, d7);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean addInteractionListener(@NotNull I i7) {
        return AnnotationManager.DefaultImpls.addInteractionListener(this, i7);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean addLongClickListener(@NotNull V v6) {
        return AnnotationManager.DefaultImpls.addLongClickListener(this, v6);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public T create(@NotNull S option) {
        Intrinsics.j(option, "option");
        T t6 = (T) option.build(this.currentId, this);
        this.annotationMap.put(Long.valueOf(t6.getId()), t6);
        this.currentId++;
        updateSource();
        return t6;
    }

    @NotNull
    protected abstract L createDragLayer();

    @NotNull
    protected abstract L createLayer();

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void delete(@NotNull T annotation) {
        Intrinsics.j(annotation, "annotation");
        if (this.annotationMap.containsKey(Long.valueOf(annotation.getId()))) {
            this.annotationMap.remove(Long.valueOf(annotation.getId()));
            updateSource();
        } else {
            if (this.dragAnnotationMap.containsKey(Long.valueOf(annotation.getId()))) {
                this.dragAnnotationMap.remove(Long.valueOf(annotation.getId()));
                updateDragSource();
                return;
            }
            MapboxLogger.logE(TAG, "Can't delete annotation: " + annotation + ", the annotation isn't an active annotation.");
        }
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void deleteAll() {
        if (!this.annotationMap.isEmpty()) {
            this.annotationMap.clear();
            updateSource();
        }
        if (!this.dragAnnotationMap.isEmpty()) {
            this.dragAnnotationMap.clear();
            updateDragSource();
        }
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void enableDataDrivenProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        if (Intrinsics.e(this.dataDrivenPropertyUsageMap.get(property), Boolean.FALSE)) {
            this.dataDrivenPropertyUsageMap.put(property, Boolean.TRUE);
            setDataDrivenPropertyIsUsed(property);
        }
    }

    @NotNull
    public abstract String getAnnotationIdKey();

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public List<T> getAnnotations() {
        Collection<T> collectionValues = this.annotationMap.values();
        Intrinsics.i(collectionValues, "annotationMap.values");
        List listS0 = CollectionsKt___CollectionsKt.S0(collectionValues);
        Collection<T> collectionValues2 = this.dragAnnotationMap.values();
        Intrinsics.i(collectionValues2, "dragAnnotationMap.values");
        return CollectionsKt___CollectionsKt.A0(listS0, CollectionsKt___CollectionsKt.S0(collectionValues2));
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public List<U> getClickListeners() {
        return this.clickListeners;
    }

    @NotNull
    protected final Map<String, Boolean> getDataDrivenPropertyUsageMap() {
        return this.dataDrivenPropertyUsageMap;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public final MapDelegateProvider getDelegateProvider() {
        return this.delegateProvider;
    }

    @Nullable
    public final L getDragLayer$plugin_annotation_publicRelease() {
        return this.dragLayer;
    }

    @NotNull
    protected abstract String getDragLayerId();

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public List<D> getDragListeners() {
        return this.dragListeners;
    }

    @Nullable
    /* JADX INFO: renamed from: getDragSource$plugin_annotation_publicRelease, reason: from getter */
    public final GeoJsonSource getDragSource() {
        return this.dragSource;
    }

    @NotNull
    protected abstract String getDragSourceId();

    /* JADX INFO: renamed from: getId$plugin_annotation_publicRelease, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public List<I> getInteractionListener() {
        return this.interactionListener;
    }

    @Nullable
    public final L getLayer$plugin_annotation_publicRelease() {
        return this.layer;
    }

    @Nullable
    public abstract Expression getLayerFilter();

    @NotNull
    protected abstract String getLayerId();

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public List<V> getLongClickListeners() {
        return this.longClickListeners;
    }

    @Nullable
    /* JADX INFO: renamed from: getSource$plugin_annotation_publicRelease, reason: from getter */
    public final GeoJsonSource getSource() {
        return this.source;
    }

    @NotNull
    protected abstract String getSourceId();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void initLayerAndSource(@NotNull StyleInterface style) {
        Layer layer$plugin_annotation_publicRelease;
        String layerId;
        String belowLayerId;
        Intrinsics.j(style, "style");
        if (this.layer == null || this.source == null) {
            initializeDataDrivenPropertyMap();
            this.source = createSource();
            this.layer = (L) createLayer();
            this.dragSource = createDragSource();
            this.dragLayer = (L) createDragLayer();
        }
        GeoJsonSource geoJsonSource = this.source;
        if (geoJsonSource != null && !style.styleSourceExists(geoJsonSource.getSourceId())) {
            SourceUtils.addSource(style, geoJsonSource);
            this.associatedSources.add(geoJsonSource.getSourceId());
        }
        L l6 = this.layer;
        if (l6 != null && !style.styleLayerExists(l6.getLayerId())) {
            AnnotationConfig annotationConfig = this.annotationConfig;
            if (annotationConfig == null || (belowLayerId = annotationConfig.getBelowLayerId()) == null) {
                LayerUtils.addPersistentLayer$default(style, l6, null, 2, null);
            } else if (style.styleLayerExists(belowLayerId)) {
                LayerUtils.addPersistentLayer(style, l6, new LayerPosition(null, this.annotationConfig.getBelowLayerId(), null));
            } else {
                MapboxLogger.logW(TAG, "Layer with id " + belowLayerId + " doesn't exist in style " + style.getStyleURI() + ", will add annotation layer directly.");
                LayerUtils.addPersistentLayer$default(style, l6, null, 2, null);
            }
            this.associatedLayers.add(l6.getLayerId());
        }
        GeoJsonSource geoJsonSource2 = this.dragSource;
        if (geoJsonSource2 != null && !style.styleSourceExists(geoJsonSource2.getSourceId())) {
            SourceUtils.addSource(style, geoJsonSource2);
            this.associatedSources.add(geoJsonSource2.getSourceId());
        }
        L l7 = this.dragLayer;
        if (l7 != null && !style.styleLayerExists(l7.getLayerId()) && (layer$plugin_annotation_publicRelease = getLayer$plugin_annotation_publicRelease()) != null && (layerId = layer$plugin_annotation_publicRelease.getLayerId()) != null) {
            LayerUtils.addPersistentLayer(style, l7, new LayerPosition(layerId, null, null));
            this.associatedLayers.add(l7.getLayerId());
        }
        if (this.layer instanceof SymbolLayer) {
            initClusterLayers(style);
        }
        updateSource();
    }

    protected abstract void initializeDataDrivenPropertyMap();

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void onDestroy() {
        this.delegateProvider.getStyle(new Function1<StyleInterface, Unit>(this) { // from class: com.mapbox.maps.plugin.annotation.AnnotationManagerImpl.onDestroy.1
            final /* synthetic */ AnnotationManagerImpl<G, T, S, D, U, V, I, L> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StyleInterface) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull StyleInterface style) {
                Intrinsics.j(style, "style");
                for (String str : ((AnnotationManagerImpl) this.this$0).associatedLayers) {
                    if (style.styleLayerExists(str)) {
                        style.removeStyleLayer(str);
                    }
                }
                for (String str2 : ((AnnotationManagerImpl) this.this$0).associatedSources) {
                    if (style.styleSourceExists(str2)) {
                        style.removeStyleSource(str2);
                    }
                }
            }
        });
        this.gesturesPlugin.removeOnMapClickListener(this.mapClickResolver);
        this.gesturesPlugin.removeOnMapLongClickListener(this.mapLongClickResolver);
        this.gesturesPlugin.removeOnMoveListener(this.mapMoveResolver);
        this.annotationMap.clear();
        this.dragAnnotationMap.clear();
        getDragListeners().clear();
        getClickListeners().clear();
        getLongClickListeners().clear();
        getInteractionListener().clear();
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void onSizeChanged(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Nullable
    public final T queryMapForFeatures(@NotNull Point point) {
        Intrinsics.j(point, "point");
        return (T) queryMapForFeatures(this.mapCameraManagerDelegate.pixelForCoordinate(point));
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean removeClickListener(@NotNull U u6) {
        return AnnotationManager.DefaultImpls.removeClickListener(this, u6);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean removeDragListener(@NotNull D d7) {
        return AnnotationManager.DefaultImpls.removeDragListener(this, d7);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean removeInteractionListener(@NotNull I i7) {
        return AnnotationManager.DefaultImpls.removeInteractionListener(this, i7);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public boolean removeLongClickListener(@NotNull V v6) {
        return AnnotationManager.DefaultImpls.removeLongClickListener(this, v6);
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void selectAnnotation(@NotNull T annotation) {
        Intrinsics.j(annotation, "annotation");
        if (this.annotationMap.containsKey(Long.valueOf(annotation.getId()))) {
            annotation.setSelected(!annotation.getIsSelected());
            this.annotationMap.put(Long.valueOf(annotation.getId()), annotation);
            for (I i7 : getInteractionListener()) {
                if (annotation.getIsSelected()) {
                    i7.onSelectAnnotation(annotation);
                } else {
                    i7.onDeselectAnnotation(annotation);
                }
            }
            return;
        }
        if (!this.dragAnnotationMap.containsKey(Long.valueOf(annotation.getId()))) {
            MapboxLogger.logE(TAG, "Can't select annotation: " + annotation + ", the annotation isn't an active annotation.");
            return;
        }
        annotation.setSelected(!annotation.getIsSelected());
        this.dragAnnotationMap.put(Long.valueOf(annotation.getId()), annotation);
        for (I i8 : getInteractionListener()) {
            if (annotation.getIsSelected()) {
                i8.onSelectAnnotation(annotation);
            } else {
                i8.onDeselectAnnotation(annotation);
            }
        }
    }

    protected abstract void setDataDrivenPropertyIsUsed(@NotNull String property);

    public final void setDragLayer$plugin_annotation_publicRelease(@Nullable L l6) {
        this.dragLayer = l6;
    }

    public final void setDragSource$plugin_annotation_publicRelease(@Nullable GeoJsonSource geoJsonSource) {
        this.dragSource = geoJsonSource;
    }

    public final void setLayer$plugin_annotation_publicRelease(@Nullable L l6) {
        this.layer = l6;
    }

    public abstract void setLayerFilter(@Nullable Expression expression);

    public final void setSource$plugin_annotation_publicRelease(@Nullable GeoJsonSource geoJsonSource) {
        this.source = geoJsonSource;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void update(@NotNull T annotation) {
        Intrinsics.j(annotation, "annotation");
        if (this.annotationMap.containsKey(Long.valueOf(annotation.getId()))) {
            this.annotationMap.put(Long.valueOf(annotation.getId()), annotation);
            updateSource();
        } else {
            if (this.dragAnnotationMap.containsKey(Long.valueOf(annotation.getId()))) {
                this.dragAnnotationMap.put(Long.valueOf(annotation.getId()), annotation);
                updateDragSource();
                return;
            }
            MapboxLogger.logE(TAG, "Can't update annotation: " + annotation + ", the annotation isn't an active annotation.");
        }
    }

    @Nullable
    public final T queryMapForFeatures(@NotNull final ScreenCoordinate screenCoordinate) throws InterruptedException {
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ArrayList arrayList = new ArrayList();
        L l6 = this.layer;
        if (l6 != null) {
            arrayList.add(l6.getLayerId());
        }
        L l7 = this.dragLayer;
        if (l7 != null) {
            arrayList.add(l7.getLayerId());
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mapFeatureQueryDelegate.executeOnRenderThread(new Runnable() { // from class: com.mapbox.maps.plugin.annotation.b
            @Override // java.lang.Runnable
            public final void run() {
                AnnotationManagerImpl.m1901queryMapForFeatures$lambda24(this.f45099b, screenCoordinate, arrayList, countDownLatch, objectRef);
            }
        });
        countDownLatch.await(2L, TimeUnit.SECONDS);
        return (T) objectRef.f49119b;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    @NotNull
    public List<T> create(@NotNull List<? extends S> options) {
        Intrinsics.j(options, "options");
        List<? extends S> list = options;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Annotation annotationBuild = ((AnnotationOptions) it.next()).build(this.currentId, this);
            this.annotationMap.put(Long.valueOf(annotationBuild.getId()), (T) annotationBuild);
            this.currentId++;
            arrayList.add(annotationBuild);
        }
        updateSource();
        return arrayList;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void delete(@NotNull List<? extends T> annotations) {
        Intrinsics.j(annotations, "annotations");
        Iterator<T> it = annotations.iterator();
        boolean z6 = false;
        boolean z7 = false;
        while (it.hasNext()) {
            Annotation annotation = (Annotation) it.next();
            if (this.annotationMap.containsKey(Long.valueOf(annotation.getId()))) {
                this.annotationMap.remove(Long.valueOf(annotation.getId()));
                z6 = true;
            } else if (this.dragAnnotationMap.containsKey(Long.valueOf(annotation.getId()))) {
                this.dragAnnotationMap.remove(Long.valueOf(annotation.getId()));
                z7 = true;
            }
        }
        if (z6) {
            updateSource();
        }
        if (z7) {
            updateDragSource();
        }
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationManager
    public void update(@NotNull List<? extends T> annotations) {
        Intrinsics.j(annotations, "annotations");
        Iterator<T> it = annotations.iterator();
        boolean z6 = false;
        boolean z7 = false;
        while (it.hasNext()) {
            Annotation annotation = (Annotation) it.next();
            if (this.annotationMap.containsKey(Long.valueOf(annotation.getId()))) {
                this.annotationMap.put(Long.valueOf(annotation.getId()), (T) annotation);
                z6 = true;
            } else if (this.dragAnnotationMap.containsKey(Long.valueOf(annotation.getId()))) {
                this.dragAnnotationMap.put(Long.valueOf(annotation.getId()), (T) annotation);
                z7 = true;
            } else {
                MapboxLogger.logE(TAG, "Can't update annotation: " + annotation + ", the annotation isn't an active annotation.");
            }
        }
        if (z6) {
            updateSource();
        }
        if (z7) {
            updateDragSource();
        }
    }
}
