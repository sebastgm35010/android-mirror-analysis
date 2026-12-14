package com.mapbox.navigation.ui.maps.internal.route.line;

import android.util.LruCache;
import androidx.annotation.ColorInt;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.JsonObject;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.Closure;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.MapboxStreetsV8;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.directions.v5.models.StepIntersection;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Value;
import com.mapbox.common.LoggingLevel;
import com.mapbox.common.location.LiveTrackingClientLifecycleMode;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.BackgroundLayer;
import com.mapbox.maps.extension.style.layers.generated.LineLayer;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayer;
import com.mapbox.maps.extension.style.layers.properties.generated.LineCap;
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.sources.SourceUtils;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.navigation.base.internal.extensions.WaypointExKt;
import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.core.routealternatives.AlternativeRouteMetadata;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData;
import com.mapbox.navigation.ui.maps.route.line.model.ExtractedRouteData;
import com.mapbox.navigation.ui.maps.route.line.model.ExtractedRouteRestrictionData;
import com.mapbox.navigation.ui.maps.route.line.model.InactiveRouteColors;
import com.mapbox.navigation.ui.maps.route.line.model.MapboxRouteLineOptions;
import com.mapbox.navigation.ui.maps.route.line.model.NavigationRouteLine;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineColorResources;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineDistancesIndex;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineDynamicData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineGranularDistances;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineScaleValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineSourceKey;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineTrimExpressionProvider;
import com.mapbox.navigation.ui.maps.route.line.model.RouteStyleDescriptor;
import com.mapbox.navigation.ui.maps.util.CacheResultUtils;
import com.mapbox.navigation.ui.utils.internal.extensions.DrawableExKt;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMisc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Æ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\u0011H\u0000¢\u0006\u0002\bKJ\u0015\u0010L\u001a\u00020M2\u0006\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0002\bNJ\u001d\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020QH\u0000¢\u0006\u0002\bSJ\"\u0010T\u001a\u00020+2\u0018\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u00110\u00110\u0011H\u0002J2\u0010V\u001a\b\u0012\u0004\u0012\u00020W0\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010Y\u001a\u00020Z2\u0006\u0010'\u001a\u00020&J1\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\u0014\u0010]\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0\u000fH\u0000¢\u0006\u0002\b^J(\u0010_\u001a\u00020Z2\b\u0010`\u001a\u0004\u0018\u00010M2\u0006\u0010a\u001a\u00020\u00062\u0006\u0010b\u001a\u00020\u0004H\u0080\u0010¢\u0006\u0002\bcJ$\u0010d\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020Z0e\u0018\u00010\u00112\u0006\u0010g\u001a\u00020\u0010H\u0002J%\u0010h\u001a\u00020\b2\u0006\u0010i\u001a\u00020Q2\u0006\u0010j\u001a\u00020+2\u0006\u0010k\u001a\u00020\u0006H\u0000¢\u0006\u0002\blJ\u0010\u0010m\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0010\u0010m\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020nH\u0002J-\u0010o\u001a\u00020\b2\u0006\u0010p\u001a\u00020q2\u0016\b\u0002\u0010]\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0\u000fH\u0000¢\u0006\u0002\brJ\u001c\u0010s\u001a\u0004\u0018\u00010\u00042\b\u0010t\u001a\u0004\u0018\u00010\u00042\u0006\u0010u\u001a\u00020vH\u0007J\u0016\u0010w\u001a\b\u0012\u0004\u0012\u00020x0\u00112\u0006\u0010g\u001a\u00020\u0010H\u0002J\u0018\u0010y\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u00042\u0006\u0010{\u001a\u00020|H\u0007JF\u0010}\u001a\b\u0012\u0004\u0012\u0002H~0\u0011\"\b\b\u0000\u0010~*\u00020\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\b2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u0002H~0\u00112\u000e\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u0002H~0\u0083\u0001H\u0000¢\u0006\u0003\b\u0084\u0001J:\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u0004062\u0006\u0010u\u001a\u00020v2\u0018\u0010C\u001a\u0014\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0004060DH\u0000ø\u0001\u0000¢\u0006\u0003\b\u0086\u0001J#\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\u0006\u0010u\u001a\u00020v2\u0007\u0010\u0089\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0003\b\u008a\u0001J%\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0007\u0010\u008d\u0001\u001a\u00020\bH\u0000¢\u0006\u0003\b\u008e\u0001JG\u0010\u008f\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060e2\b\u0010`\u001a\u0004\u0018\u00010M2\u000e\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010\u00112\u0007\u0010\u0092\u0001\u001a\u00020\u00062\u0007\u0010\u0093\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0094\u0001J;\u0010\u0095\u0001\u001a\u00030\u0096\u00012\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\\0\u00112\u0007\u0010\u0098\u0001\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\u00062\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0000¢\u0006\u0003\b\u009c\u0001JB\u0010\u009d\u0001\u001a\u00020H2\u0007\u0010\u0098\u0001\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\u00062\u0007\u0010\u009e\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0001\u001a\u00020\u00062\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\\0\u0011H\u0000¢\u0006\u0003\b \u0001JL\u0010¡\u0001\u001a\u00030\u0096\u00012\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\\0\u00112\u0007\u0010\u0098\u0001\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\u00062\u0007\u0010¢\u0001\u001a\u00020Z2\u0007\u0010£\u0001\u001a\u00020\u00062\u0007\u0010¤\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b¥\u0001J-\u0010¦\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040§\u00012\u0010\u0010¨\u0001\u001a\u000b\u0012\u0005\u0012\u00030©\u0001\u0018\u00010\u0011H\u0000¢\u0006\u0006\bª\u0001\u0010«\u0001J,\u0010¬\u0001\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u00ad\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040§\u00012\u0006\u0010a\u001a\u00020\u0006H\u0082\u0010¢\u0006\u0003\u0010®\u0001J!\u0010¯\u0001\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020Z2\u0006\u0010'\u001a\u00020&H\u0007J#\u0010°\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00110\u0083\u00012\r\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011J*\u0010²\u0001\u001a\u00020H2\u0007\u0010\u008d\u0001\u001a\u00020\b2\u0007\u0010³\u0001\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\bµ\u0001JK\u0010²\u0001\u001a\u00020H2\u0007\u0010\u0080\u0001\u001a\u00020\b2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u00112\u0007\u0010´\u0001\u001a\u00020\u00062\u0007\u0010¶\u0001\u001a\u00020\u00062\u0007\u0010·\u0001\u001a\u00020\u00062\u0007\u0010\u0099\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\bµ\u0001JC\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u00112\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010'\u001a\u00020&2\u0006\u0010Y\u001a\u00020Z2\r\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0000¢\u0006\u0003\b»\u0001J#\u0010¼\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00110\u0083\u00012\r\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020n0\u0011J\u0019\u0010½\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010u\u001a\u00020vH\u0000¢\u0006\u0003\b¾\u0001J3\u0010¿\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&H\u0000¢\u0006\u0003\bÀ\u0001JK\u0010Á\u0001\u001a\u00020H2\u0007\u0010\u0098\u0001\u001a\u00020\b2\u0007\u0010Â\u0001\u001a\u00020\u00062\u0007\u0010Ã\u0001\u001a\u00020\u00062\u0007\u0010Ä\u0001\u001a\u00020\b2\u0007\u0010Å\u0001\u001a\u00020Z2\r\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u0011H\u0000¢\u0006\u0003\bÇ\u0001J9\u0010Á\u0001\u001a\u00020H2\u0007\u0010\u0080\u0001\u001a\u00020\b2\u0007\u0010Â\u0001\u001a\u00020\u00062\u0007\u0010Ã\u0001\u001a\u00020\u00062\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u0011H\u0000¢\u0006\u0003\bÇ\u0001Jd\u0010È\u0001\u001a\u00030\u0096\u00012\u0006\u0010\u000e\u001a\u00020\u000b2\u0007\u0010É\u0001\u001a\u00020&2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010Y\u001a\u00020Z2\u0007\u0010\u0098\u0001\u001a\u00020\b2\u0007\u0010Â\u0001\u001a\u00020\u00062\u0007\u0010Ã\u0001\u001a\u00020\u00062\u0007\u0010Å\u0001\u001a\u00020Z2\u0007\u0010Ê\u0001\u001a\u00020\bH\u0000¢\u0006\u0003\bË\u0001JB\u0010Ì\u0001\u001a\u00020H2\u0007\u0010\u0080\u0001\u001a\u00020\b2\u0007\u0010Â\u0001\u001a\u00020\u00062\u0007\u0010Ã\u0001\u001a\u00020\u00062\u0007\u0010Í\u0001\u001a\u00020\b2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u0011H\u0000¢\u0006\u0003\bÎ\u0001J\u001a\u0010Ï\u0001\u001a\u00030Ð\u00012\u0006\u0010u\u001a\u00020v2\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001J!\u0010Ñ\u0001\u001a\u00020Z2\u0006\u0010u\u001a\u00020v2\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0000¢\u0006\u0003\bÒ\u0001J\u0012\u0010Ó\u0001\u001a\u00020\b2\u0007\u0010Ô\u0001\u001a\u00020\bH\u0002J\u0012\u0010Õ\u0001\u001a\u00020\b2\u0007\u0010Ö\u0001\u001a\u00020\bH\u0002J\u0018\u0010×\u0001\u001a\u00030Ð\u00012\u0006\u0010u\u001a\u00020vH\u0000¢\u0006\u0003\bØ\u0001J$\u0010Ù\u0001\u001a\u00020\u00042\b\u0010z\u001a\u0004\u0018\u00010\u00062\u0006\u0010'\u001a\u00020&H\u0000¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u0019\u0010Ü\u0001\u001a\u00030Ð\u00012\u0007\u0010Ý\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\bÞ\u0001J2\u0010ß\u0001\u001a\u00030Ð\u0001*\u00020v2\u0007\u0010à\u0001\u001a\u00020\u00042\u0007\u0010á\u0001\u001a\u00020\b2\u0007\u0010â\u0001\u001a\u00020Z2\u0007\u0010ã\u0001\u001a\u00020ZH\u0002J?\u0010ä\u0001\u001a\u00020Z*\u00020v2\u0007\u0010å\u0001\u001a\u00020\u00042'\u0010æ\u0001\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030è\u00010ç\u0001j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030è\u0001`é\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R^\u0010\t\u001aL\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012'\u0012%\u0012\u0004\u0012\u00020\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R9\u0010\u0016\u001a \u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110\u00178@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR^\u0010\u001d\u001aL\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012'\u0012%\u0012\u0004\u0012\u00020\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R@\u0010\u001f\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b( \u0012\u0004\u0012\u00020!0\nX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$RA\u0010%\u001a/\u0012\u0013\u0012\u00110&¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b('\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u000f0\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R1\u0010)\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0*\u0012\u0006\u0012\u0004\u0018\u00010+0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b,\u0010\u001aR1\u0010.\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0006\u0012\u0004\u0018\u00010+0\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u001c\u00100\u001a\u000201ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u000406¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001c\u00109\u001a\u000201ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u00104\u001a\u0004\b:\u00103R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000406¢\u0006\b\n\u0000\u001a\u0004\b<\u00108R\u001c\u0010=\u001a\u000201ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u00104\u001a\u0004\b>\u00103R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000406¢\u0006\b\n\u0000\u001a\u0004\b@\u00108R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000406¢\u0006\b\n\u0000\u001a\u0004\bB\u00108R&\u0010C\u001a\u0014\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0004060Dø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\bE\u0010F\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006ê\u0001"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/route/line/MapboxRouteLineUtils;", "", "()V", "LOG_CATEGORY", "", "NUMBER_OF_SUPPORTED_ROUTES", "", "VANISH_POINT_STOP_GAP", "", "extractRouteData", "Lkotlin/Function2;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "Lkotlin/ParameterName;", "name", PlaceTypes.ROUTE, "Lkotlin/Function1;", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "", "trafficCongestionProvider", "Lcom/mapbox/navigation/ui/maps/route/line/model/ExtractedRouteData;", "getExtractRouteData$libnavui_maps_release", "()Lkotlin/jvm/functions/Function2;", "extractRouteDataCache", "Landroid/util/LruCache;", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKeyRouteTraffic;", "getExtractRouteDataCache$libnavui_maps_release", "()Landroid/util/LruCache;", "extractRouteDataCache$delegate", "Lkotlin/Lazy;", "extractRouteDataWithTrafficAndRoadClassDeDuped", "getExtractRouteDataWithTrafficAndRoadClassDeDuped$libnavui_maps_release", "generateRouteFeatureData", "identifier", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteFeatureData;", "getRouteLegTrafficCongestionProvider", "getGetRouteLegTrafficCongestionProvider$libnavui_maps_release", "()Lkotlin/jvm/functions/Function1;", "getRouteLegTrafficNumericCongestionProvider", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineColorResources;", "routeLineColorResources", "getGetRouteLegTrafficNumericCongestionProvider$libnavui_maps_release", "granularDistancesCache", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKeyRoute;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineGranularDistances;", "getGranularDistancesCache", "granularDistancesCache$delegate", "granularDistancesProvider", "getGranularDistancesProvider$libnavui_maps_release", "layerGroup1SourceKey", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineSourceKey;", "getLayerGroup1SourceKey-7K0eyGk", "()Ljava/lang/String;", "Ljava/lang/String;", "layerGroup1SourceLayerIds", "", "getLayerGroup1SourceLayerIds", "()Ljava/util/Set;", "layerGroup2SourceKey", "getLayerGroup2SourceKey-7K0eyGk", "layerGroup2SourceLayerIds", "getLayerGroup2SourceLayerIds", "layerGroup3SourceKey", "getLayerGroup3SourceKey-7K0eyGk", "layerGroup3SourceLayerIds", "getLayerGroup3SourceLayerIds", "maskingLayerIds", "getMaskingLayerIds", "sourceLayerMap", "", "getSourceLayerMap", "()Ljava/util/Map;", "buildScalingExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "scalingValues", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineScaleValue;", "buildScalingExpression$libnavui_maps_release", "buildWayPointFeatureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "buildWayPointFeatureCollection$libnavui_maps_release", "calculateDistance", "point1", "Lcom/mapbox/geojson/Point;", "point2", "calculateDistance$libnavui_maps_release", "calculateGranularDistances", "stepsPoints", "calculateRouteLineSegments", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionData;", "trafficBackfillRoadClasses", "isPrimaryRoute", "", "extractRouteRestrictionData", "Lcom/mapbox/navigation/ui/maps/route/line/model/ExtractedRouteRestrictionData;", "distancesProvider", "extractRouteRestrictionData$libnavui_maps_release", "featureCollectionHasProperty", "featureCollection", "index", "property", "featureCollectionHasProperty$libnavui_maps_release", "filterForRestrictedIntersections", "Lkotlin/Pair;", "Lcom/mapbox/api/directions/v5/models/StepIntersection;", "leg", "findDistanceToNearestPointOnCurrentLine", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "granularDistances", "upcomingIndex", "findDistanceToNearestPointOnCurrentLine$libnavui_maps_release", "generateFeatureCollection", "Lcom/mapbox/navigation/ui/maps/route/line/model/NavigationRouteLine;", "getAlternativeRouteDeviationOffsets", TtmlNode.TAG_METADATA, "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "getAlternativeRouteDeviationOffsets$libnavui_maps_release", "getBelowLayerIdToUse", "belowLayerId", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "getClosureRanges", "Lkotlin/ranges/IntRange;", "getCongestionColorForInactiveRouteLegs", "congestionValue", "colors", "Lcom/mapbox/navigation/ui/maps/route/line/model/InactiveRouteColors;", "getFilteredRouteLineExpressionData", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/ui/maps/route/line/model/ExpressionOffsetData;", "distanceOffset", "routeLineExpressionData", "defaultObjectCreator", "Lkotlin/Function0;", "getFilteredRouteLineExpressionData$libnavui_maps_release", "getLayerIdsForPrimaryRoute", "getLayerIdsForPrimaryRoute$libnavui_maps_release", "getLayerVisibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "layerId", "getLayerVisibility$libnavui_maps_release", "getMaskingLayerDynamicData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "offset", "getMaskingLayerDynamicData$libnavui_maps_release", "getMatchingColors", "styleDescriptors", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteStyleDescriptor;", "fallbackLineColor", "fallbackLineCasingColor", "getMatchingColors$libnavui_maps_release", "getNonMaskingRestrictedLineExpressionProducer", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;", "routeData", "vanishingPointOffset", "activeLegIndex", "options", "Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "getNonMaskingRestrictedLineExpressionProducer$libnavui_maps_release", "getRestrictedLineExpression", "restrictedSectionColor", "restrictedSectionInactiveColor", "getRestrictedLineExpression$libnavui_maps_release", "getRestrictedLineExpressionProducer", "displayRestrictedEnabled", "activeColor", "inactiveColor", "getRestrictedLineExpressionProducer$libnavui_maps_release", "getRoadClassArray", "", "steps", "Lcom/mapbox/api/directions/v5/models/LegStep;", "getRoadClassArray$libnavui_maps_release", "(Ljava/util/List;)[Ljava/lang/String;", "getRoadClassForIndex", "roadClassArray", "([Ljava/lang/String;I)Ljava/lang/String;", "getRouteColorForCongestion", "getRouteFeatureDataProvider", "directionsRoutes", "getRouteLineExpression", "traveledColor", "lineBaseColor", "getRouteLineExpression$libnavui_maps_release", "defaultColor", "substitutionColor", "getRouteLineExpressionDataWithStreetClassOverride", "annotationExpressionData", "trafficOverrideRoadClasses", "getRouteLineExpressionDataWithStreetClassOverride$libnavui_maps_release", "getRouteLineFeatureDataProvider", "getTopRouteLineRelatedLayerId", "getTopRouteLineRelatedLayerId$libnavui_maps_release", "getTrafficCongestionAnnotationProvider", "getTrafficCongestionAnnotationProvider$libnavui_maps_release", "getTrafficLineExpression", "lineStartColor", "lineColor", "stopGap", "useSoftGradient", "segments", "getTrafficLineExpression$libnavui_maps_release", "getTrafficLineExpressionProducer", "colorResources", "softGradientTransitionDistance", "getTrafficLineExpressionProducer$libnavui_maps_release", "getTrafficLineExpressionSoftGradient", "softGradientStopGap", "getTrafficLineExpressionSoftGradient$libnavui_maps_release", "initializeLayers", "", "layersAreInitialized", "layersAreInitialized$libnavui_maps_release", "projectX", "x", "projectY", "y", "removeLayers", "removeLayers$libnavui_maps_release", "resolveNumericToValue", "resolveNumericToValue$libnavui_maps_release", "(Ljava/lang/Integer;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineColorResources;)Ljava/lang/String;", "trimRouteDataCacheToSize", "size", "trimRouteDataCacheToSize$libnavui_maps_release", "addNewOrReuseSource", "id", "tolerance", "useLineMetrics", "enableSharedCache", "sourcePropertiesCompatible", "sourceId", "properties", "Ljava/util/HashMap;", "Lcom/mapbox/bindgen/Value;", "Lkotlin/collections/HashMap;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRouteLineUtils {

    @NotNull
    public static final MapboxRouteLineUtils INSTANCE;

    @NotNull
    private static final String LOG_CATEGORY = "MapboxRouteLineUtils";
    private static final int NUMBER_OF_SUPPORTED_ROUTES = 3;
    public static final double VANISH_POINT_STOP_GAP = 1.0E-11d;

    @NotNull
    private static final Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<String>>, List<ExtractedRouteData>> extractRouteData;

    /* JADX INFO: renamed from: extractRouteDataCache$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy extractRouteDataCache;

    @NotNull
    private static final Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<String>>, List<ExtractedRouteData>> extractRouteDataWithTrafficAndRoadClassDeDuped;

    @NotNull
    private static final Function2<NavigationRoute, String, RouteFeatureData> generateRouteFeatureData;

    @NotNull
    private static final Function1<RouteLeg, List<String>> getRouteLegTrafficCongestionProvider;

    @NotNull
    private static final Function1<RouteLineColorResources, Function1<RouteLeg, List<String>>> getRouteLegTrafficNumericCongestionProvider;

    /* JADX INFO: renamed from: granularDistancesCache$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy granularDistancesCache;

    @NotNull
    private static final Function1<NavigationRoute, RouteLineGranularDistances> granularDistancesProvider;

    @NotNull
    private static final String layerGroup1SourceKey;

    @NotNull
    private static final Set<String> layerGroup1SourceLayerIds;

    @NotNull
    private static final String layerGroup2SourceKey;

    @NotNull
    private static final Set<String> layerGroup2SourceLayerIds;

    @NotNull
    private static final String layerGroup3SourceKey;

    @NotNull
    private static final Set<String> layerGroup3SourceLayerIds;

    @NotNull
    private static final Set<String> maskingLayerIds;

    @NotNull
    private static final Map<RouteLineSourceKey, Set<String>> sourceLayerMap;

    static {
        MapboxRouteLineUtils mapboxRouteLineUtils = new MapboxRouteLineUtils();
        INSTANCE = mapboxRouteLineUtils;
        extractRouteDataCache = LazyKt__LazyJVMKt.b(new Function0<LruCache<CacheResultUtils.CacheResultKeyRouteTraffic<List<? extends ExtractedRouteData>>, List<? extends ExtractedRouteData>>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$extractRouteDataCache$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LruCache<CacheResultUtils.CacheResultKeyRouteTraffic<List<ExtractedRouteData>>, List<ExtractedRouteData>> invoke() {
                return new LruCache<>(3);
            }
        });
        granularDistancesCache = LazyKt__LazyJVMKt.b(new Function0<LruCache<CacheResultUtils.CacheResultKeyRoute<RouteLineGranularDistances>, RouteLineGranularDistances>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$granularDistancesCache$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LruCache<CacheResultUtils.CacheResultKeyRoute<RouteLineGranularDistances>, RouteLineGranularDistances> invoke() {
                return new LruCache<>(3);
            }
        });
        layerGroup1SourceKey = RouteLineSourceKey.m2243constructorimpl(RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID);
        layerGroup2SourceKey = RouteLineSourceKey.m2243constructorimpl(RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID);
        layerGroup3SourceKey = RouteLineSourceKey.m2243constructorimpl(RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID);
        Set<String> setH = x.h(RouteLayerConstants.LAYER_GROUP_1_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_1_TRAIL, RouteLayerConstants.LAYER_GROUP_1_CASING, RouteLayerConstants.LAYER_GROUP_1_MAIN, RouteLayerConstants.LAYER_GROUP_1_TRAFFIC, RouteLayerConstants.LAYER_GROUP_1_RESTRICTED);
        layerGroup1SourceLayerIds = setH;
        Set<String> setH2 = x.h(RouteLayerConstants.LAYER_GROUP_2_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_2_TRAIL, RouteLayerConstants.LAYER_GROUP_2_CASING, RouteLayerConstants.LAYER_GROUP_2_MAIN, RouteLayerConstants.LAYER_GROUP_2_TRAFFIC, RouteLayerConstants.LAYER_GROUP_2_RESTRICTED);
        layerGroup2SourceLayerIds = setH2;
        Set<String> setH3 = x.h(RouteLayerConstants.LAYER_GROUP_3_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_3_TRAIL, RouteLayerConstants.LAYER_GROUP_3_CASING, RouteLayerConstants.LAYER_GROUP_3_MAIN, RouteLayerConstants.LAYER_GROUP_3_TRAFFIC, RouteLayerConstants.LAYER_GROUP_3_RESTRICTED);
        layerGroup3SourceLayerIds = setH3;
        maskingLayerIds = x.h(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING, RouteLayerConstants.MASKING_LAYER_TRAIL, RouteLayerConstants.MASKING_LAYER_CASING, RouteLayerConstants.MASKING_LAYER_MAIN, RouteLayerConstants.MASKING_LAYER_TRAFFIC, RouteLayerConstants.MASKING_LAYER_RESTRICTED);
        sourceLayerMap = t.l(new Pair(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2135getLayerGroup1SourceKey7K0eyGk()), setH), new Pair(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2136getLayerGroup2SourceKey7K0eyGk()), setH2), new Pair(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2137getLayerGroup3SourceKey7K0eyGk()), setH3));
        extractRouteDataWithTrafficAndRoadClassDeDuped = new Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<? extends String>>, List<? extends ExtractedRouteData>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$extractRouteDataWithTrafficAndRoadClassDeDuped$1
            /* JADX WARN: Code duplicated, block: B:24:0x008d  */
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final List<ExtractedRouteData> invoke(@NotNull NavigationRoute route, @NotNull Function1<? super RouteLeg, ? extends List<String>> trafficCongestionProvider) {
                Intrinsics.j(route, "route");
                Intrinsics.j(trafficCongestionProvider, "trafficCongestionProvider");
                List list = (List) MapboxRouteLineUtils.INSTANCE.getExtractRouteData$libnavui_maps_release().invoke(route, trafficCongestionProvider);
                ArrayList arrayList = new ArrayList();
                int i7 = 0;
                for (Object obj : list) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.f.u();
                    }
                    ExtractedRouteData extractedRouteData = (ExtractedRouteData) obj;
                    if (i7 == 0 || ((ExtractedRouteData) list.get(i7)).isLegOrigin()) {
                        arrayList.add(obj);
                    } else {
                        int i9 = i7 - 1;
                        if ((!Intrinsics.e(((ExtractedRouteData) list.get(i9)).getTrafficCongestionIdentifier(), extractedRouteData.getTrafficCongestionIdentifier()) || !Intrinsics.e(((ExtractedRouteData) list.get(i9)).getRoadClass(), extractedRouteData.getRoadClass())) && (!Intrinsics.e(((ExtractedRouteData) list.get(i9)).getTrafficCongestionIdentifier(), extractedRouteData.getTrafficCongestionIdentifier()) || extractedRouteData.getRoadClass() != null)) {
                            arrayList.add(obj);
                        }
                    }
                    i7 = i8;
                }
                return arrayList;
            }
        };
        CacheResultUtils cacheResultUtils = CacheResultUtils.INSTANCE;
        extractRouteData = cacheResultUtils.cacheRouteTrafficResult(new Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<? extends String>>, List<ExtractedRouteData>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$extractRouteData$1
            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            /* JADX WARN: Code duplicated, block: B:43:0x0112  */
            /* JADX WARN: Instruction removed from duplicated block: B:43:0x0112, please report this as an issue */
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final List<ExtractedRouteData> invoke(@NotNull NavigationRoute route, @NotNull Function1<? super RouteLeg, ? extends List<String>> trafficCongestionProvider) {
                String str;
                Intrinsics.j(route, "route");
                Intrinsics.j(trafficCongestionProvider, "trafficCongestionProvider");
                ArrayList arrayList = new ArrayList();
                RouteLineGranularDistances routeLineGranularDistances = (RouteLineGranularDistances) MapboxRouteLineUtils.INSTANCE.getGranularDistancesProvider$libnavui_maps_release().invoke(route);
                if (routeLineGranularDistances != null) {
                    int length = routeLineGranularDistances.getLegsDistances().length;
                    List<RouteLeg> listLegs = route.getDirectionsRoute().legs();
                    if (length == (listLegs == null ? 0 : listLegs.size())) {
                        List<RouteLeg> listLegs2 = route.getDirectionsRoute().legs();
                        if (listLegs2 != null) {
                            Iterator it = listLegs2.iterator();
                            int i7 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    kotlin.collections.f.u();
                                }
                                RouteLeg leg = (RouteLeg) next;
                                MapboxRouteLineUtils mapboxRouteLineUtils2 = MapboxRouteLineUtils.INSTANCE;
                                Intrinsics.i(leg, "leg");
                                Sequence sequenceW = CollectionsKt___CollectionsKt.W(mapboxRouteLineUtils2.getClosureRanges(leg));
                                String[] roadClassArray$libnavui_maps_release = mapboxRouteLineUtils2.getRoadClassArray$libnavui_maps_release(leg.steps());
                                List list = (List) trafficCongestionProvider.invoke(leg);
                                RouteLineDistancesIndex[] routeLineDistancesIndexArr = routeLineGranularDistances.getLegsDistances()[i7];
                                int length2 = routeLineDistancesIndexArr.length;
                                int i9 = 0;
                                int i10 = 0;
                                while (i10 < length2) {
                                    RouteLineDistancesIndex routeLineDistancesIndex = routeLineDistancesIndexArr[i10];
                                    int i11 = i9 + 1;
                                    Iterator f52632a = sequenceW.getF52632a();
                                    while (true) {
                                        if (!f52632a.hasNext()) {
                                            List list2 = list;
                                            if (list2 != null && !list2.isEmpty() && i9 < list.size()) {
                                                str = (String) list.get(i9);
                                                break;
                                            }
                                            str = "unknown";
                                            break;
                                        }
                                        if (((IntRange) f52632a.next()).r(i9)) {
                                            str = RouteLayerConstants.CLOSURE_CONGESTION_VALUE;
                                            break;
                                        }
                                    }
                                    Iterator it2 = it;
                                    arrayList.add(new ExtractedRouteData(1.0d - (routeLineDistancesIndex.getDistanceRemaining() / routeLineGranularDistances.getCompleteDistance()), str, MapboxRouteLineUtils.INSTANCE.getRoadClassForIndex(roadClassArray$libnavui_maps_release, i9), i7, i9 == 0));
                                    i10++;
                                    it = it2;
                                    length2 = length2;
                                    i9 = i11;
                                    routeLineDistancesIndexArr = routeLineDistancesIndexArr;
                                    roadClassArray$libnavui_maps_release = roadClassArray$libnavui_maps_release;
                                }
                                i7 = i8;
                            }
                        }
                    } else if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                        LoggerProviderKt.logE("Unable to produce route granular distances for '" + route.getId() + "'.", "MapboxRouteLineUtils");
                    }
                } else if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                    LoggerProviderKt.logE("Unable to produce route granular distances for '" + route.getId() + "'.", "MapboxRouteLineUtils");
                }
                return arrayList;
            }
        }, mapboxRouteLineUtils.getExtractRouteDataCache$libnavui_maps_release());
        getRouteLegTrafficNumericCongestionProvider = cacheResultUtils.cacheResult(new Function1<RouteLineColorResources, Function1<? super RouteLeg, ? extends List<? extends String>>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRouteLegTrafficNumericCongestionProvider$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Function1<RouteLeg, List<String>> invoke(@NotNull final RouteLineColorResources routeLineColorResources) {
                Intrinsics.j(routeLineColorResources, "routeLineColorResources");
                return new Function1<RouteLeg, List<? extends String>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRouteLegTrafficNumericCongestionProvider$1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final List<String> invoke(@NotNull RouteLeg routeLeg) {
                        List<Integer> listCongestionNumeric;
                        Intrinsics.j(routeLeg, "routeLeg");
                        LegAnnotation legAnnotationAnnotation = routeLeg.annotation();
                        ArrayList arrayList = null;
                        if (legAnnotationAnnotation != null && (listCongestionNumeric = legAnnotationAnnotation.congestionNumeric()) != null) {
                            List<Integer> list = listCongestionNumeric;
                            RouteLineColorResources routeLineColorResources2 = routeLineColorResources;
                            ArrayList arrayList2 = new ArrayList(g.v(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(MapboxRouteLineUtils.INSTANCE.resolveNumericToValue$libnavui_maps_release((Integer) it.next(), routeLineColorResources2));
                            }
                            arrayList = arrayList2;
                        }
                        return arrayList == null ? kotlin.collections.f.k() : arrayList;
                    }
                };
            }
        }, 1);
        getRouteLegTrafficCongestionProvider = new Function1<RouteLeg, List<? extends String>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRouteLegTrafficCongestionProvider$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<String> invoke(@NotNull RouteLeg routeLeg) {
                Intrinsics.j(routeLeg, "routeLeg");
                LegAnnotation legAnnotationAnnotation = routeLeg.annotation();
                List<String> listCongestion = legAnnotationAnnotation == null ? null : legAnnotationAnnotation.congestion();
                return listCongestion == null ? kotlin.collections.f.k() : listCongestion;
            }
        };
        granularDistancesProvider = cacheResultUtils.cacheRouteResult(new Function1<NavigationRoute, RouteLineGranularDistances>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$granularDistancesProvider$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final RouteLineGranularDistances invoke(@NotNull NavigationRoute route) {
                Intrinsics.j(route, "route");
                return MapboxRouteLineUtils.INSTANCE.calculateGranularDistances(DecodeUtils.stepsGeometryToPoints(route.getDirectionsRoute()));
            }
        }, mapboxRouteLineUtils.getGranularDistancesCache());
        generateRouteFeatureData = new Function2<NavigationRoute, String, RouteFeatureData>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$generateRouteFeatureData$1
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final RouteFeatureData invoke(@NotNull NavigationRoute route, @Nullable String str) {
                Feature featureFromGeometry;
                Intrinsics.j(route, "route");
                LineString lineStringCompleteGeometryToLineString = DecodeUtils.completeGeometryToLineString(route.getDirectionsRoute());
                if (str == null) {
                    featureFromGeometry = Feature.fromGeometry(lineStringCompleteGeometryToLineString, (JsonObject) null, route.getId());
                } else {
                    Feature featureFromGeometry2 = Feature.fromGeometry(lineStringCompleteGeometryToLineString, (JsonObject) null, route.getId());
                    featureFromGeometry2.addBooleanProperty(str, Boolean.TRUE);
                    featureFromGeometry = featureFromGeometry2;
                }
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.e.e(featureFromGeometry));
                Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(listOf(routeFeature))");
                return new RouteFeatureData(route, featureCollectionFromFeatures, lineStringCompleteGeometryToLineString);
            }
        };
    }

    private MapboxRouteLineUtils() {
    }

    private final void addNewOrReuseSource(Style style, String str, double d7, boolean z6, boolean z7) {
        String data;
        GeoJsonSource geoJsonSource = null;
        Source source = null;
        if (style.styleSourceExists(str)) {
            Source source2 = SourceUtils.getSource(style, str);
            if (source2 instanceof GeoJsonSource) {
                source = source2;
            } else {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + str + " is not requested type in getSourceAs.");
            }
            geoJsonSource = (GeoJsonSource) source;
        }
        HashMap<String, Value> mapK = t.k(TuplesKt.a("type", new Value("geojson")), TuplesKt.a("sharedCache", new Value(z7)), TuplesKt.a("maxzoom", new Value(16L)), TuplesKt.a("lineMetrics", new Value(z6)), TuplesKt.a("tolerance", new Value(d7)));
        if (geoJsonSource == null || !sourcePropertiesCompatible(style, str, mapK)) {
            if (geoJsonSource != null) {
                style.removeStyleSource(geoJsonSource.getSourceId());
            }
            String str2 = "";
            if (geoJsonSource != null && (data = geoJsonSource.getData()) != null) {
                str2 = data;
            }
            mapK.put("data", new Value(str2));
            Unit unit = Unit.f48771a;
            style.addStyleSource(str, new Value(mapK));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RouteLineGranularDistances calculateGranularDistances(List<? extends List<? extends List<Point>>> stepsPoints) {
        int i7;
        List<? extends List<? extends List<Point>>> list = stepsPoints;
        List<? extends List<? extends List<Point>>> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List list3 = (List) it.next();
            ArrayList arrayList2 = new ArrayList(g.v(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new RouteLineDistancesIndex[((List) it2.next()).size()]);
            }
            Object[] array = arrayList2.toArray(new RouteLineDistancesIndex[0][]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            arrayList.add((RouteLineDistancesIndex[][]) array);
        }
        Object[] array2 = arrayList.toArray(new RouteLineDistancesIndex[0][][]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        RouteLineDistancesIndex[][][] routeLineDistancesIndexArr = (RouteLineDistancesIndex[][][]) array2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iM = kotlin.collections.f.m(stepsPoints);
        boolean z6 = true;
        double dCalculateDistance$libnavui_maps_release = 0.0d;
        if (iM >= 0) {
            while (true) {
                int i8 = iM - 1;
                List<? extends List<Point>> list4 = list.get(iM);
                int iM2 = kotlin.collections.f.m(list4);
                if (iM2 >= 0) {
                    while (true) {
                        int i9 = iM2 - 1;
                        List<Point> list5 = list4.get(iM2);
                        if (list5.isEmpty() ^ z6) {
                            routeLineDistancesIndexArr[iM][iM2][kotlin.collections.f.m(list5)] = new RouteLineDistancesIndex((Point) CollectionsKt___CollectionsKt.r0(list5), dCalculateDistance$libnavui_maps_release);
                        }
                        int iM3 = kotlin.collections.f.m(list5);
                        int i10 = 1;
                        if (1 <= iM3) {
                            while (true) {
                                int i11 = iM3 - 1;
                                Point point = list5.get(iM3);
                                int i12 = iM3 - i10;
                                Point point2 = list5.get(i12);
                                List<Point> list6 = list5;
                                dCalculateDistance$libnavui_maps_release += calculateDistance$libnavui_maps_release(point, point2);
                                i7 = iM;
                                routeLineDistancesIndexArr[iM][iM2][i12] = new RouteLineDistancesIndex(point2, dCalculateDistance$libnavui_maps_release);
                                if (1 > i11) {
                                    break;
                                }
                                i10 = 1;
                                iM3 = i11;
                                list5 = list6;
                                iM = i7;
                            }
                        } else {
                            i7 = iM;
                        }
                        if (i9 < 0) {
                            break;
                        }
                        iM2 = i9;
                        iM = i7;
                        z6 = true;
                    }
                }
                if (i8 < 0) {
                    break;
                }
                list = stepsPoints;
                iM = i8;
                z6 = true;
            }
        }
        double d7 = dCalculateDistance$libnavui_maps_release;
        int length = routeLineDistancesIndexArr.length;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            RouteLineDistancesIndex[][] routeLineDistancesIndexArr2 = routeLineDistancesIndexArr[i13];
            int i15 = i14 + 1;
            ArrayList arrayList5 = new ArrayList();
            int length2 = routeLineDistancesIndexArr2.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length2) {
                int i18 = length;
                RouteLineDistancesIndex[] routeLineDistancesIndexArr3 = routeLineDistancesIndexArr2[i16];
                int i19 = i17 + 1;
                RouteLineDistancesIndex[][] routeLineDistancesIndexArr4 = routeLineDistancesIndexArr2;
                int i20 = i15;
                if (routeLineDistancesIndexArr3.length == 2) {
                    Object[] array3 = ArraysKt___ArraysKt.L0(routeLineDistancesIndexArr3).toArray(new RouteLineDistancesIndex[0]);
                    if (array3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    routeLineDistancesIndexArr3 = (RouteLineDistancesIndex[]) array3;
                }
                if (i17 != 0) {
                    routeLineDistancesIndexArr3 = (RouteLineDistancesIndex[]) ArraysKt___ArraysJvmKt.m(routeLineDistancesIndexArr3, 1, routeLineDistancesIndexArr3.length);
                }
                k.B(arrayList5, routeLineDistancesIndexArr3);
                i16++;
                routeLineDistancesIndexArr2 = routeLineDistancesIndexArr4;
                length = i18;
                i17 = i19;
                i15 = i20;
            }
            int i21 = length;
            int i22 = i15;
            Object[] array4 = arrayList5.toArray(new RouteLineDistancesIndex[0]);
            if (array4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            arrayList3.add(i14, array4);
            i13++;
            length = i21;
            i14 = i22;
        }
        int i23 = 0;
        for (Object obj : arrayList3) {
            int i24 = i23 + 1;
            if (i23 < 0) {
                kotlin.collections.f.u();
            }
            RouteLineDistancesIndex[] routeLineDistancesIndexArr5 = (RouteLineDistancesIndex[]) obj;
            if (i23 != 0) {
                routeLineDistancesIndexArr5 = (RouteLineDistancesIndex[]) ArraysKt___ArraysJvmKt.m(routeLineDistancesIndexArr5, 1, routeLineDistancesIndexArr5.length);
            }
            k.B(arrayList4, routeLineDistancesIndexArr5);
            i23 = i24;
        }
        Object[] array5 = arrayList4.toArray(new RouteLineDistancesIndex[0]);
        if (array5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        RouteLineDistancesIndex[] routeLineDistancesIndexArr6 = (RouteLineDistancesIndex[]) array5;
        Object[] array6 = arrayList3.toArray(new RouteLineDistancesIndex[0][]);
        if (array6 != null) {
            return new RouteLineGranularDistances(d7, routeLineDistancesIndexArr6, (RouteLineDistancesIndex[][]) array6, routeLineDistancesIndexArr);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    private final List<Pair<StepIntersection, Boolean>> filterForRestrictedIntersections(RouteLeg leg) {
        List listX;
        List<String> listClasses;
        List<LegStep> listSteps = leg.steps();
        if (listSteps == null) {
            listX = null;
        } else {
            List<LegStep> list = listSteps;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<StepIntersection> listIntersections = ((LegStep) it.next()).intersections();
                if (listIntersections == null) {
                    listIntersections = kotlin.collections.f.k();
                }
                arrayList.add(listIntersections);
            }
            listX = g.x(arrayList);
        }
        if (listX == null) {
            return null;
        }
        List list2 = listX;
        ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
        Iterator it2 = list2.iterator();
        int i7 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            StepIntersection stepIntersection = (StepIntersection) next;
            List<String> listClasses2 = stepIntersection.classes();
            boolean zContains = listClasses2 == null ? false : listClasses2.contains("restricted");
            arrayList2.add((zContains || i7 == 0 || ((i7 == 0 || (listClasses = ((StepIntersection) listX.get(i7 + (-1))).classes()) == null || !listClasses.contains("restricted")) ? false : true)) ? new Pair(stepIntersection, Boolean.valueOf(zContains)) : null);
            i7 = i8;
        }
        List<Pair<StepIntersection, Boolean>> listD0 = CollectionsKt___CollectionsKt.d0(arrayList2);
        if (listD0 != null && listD0.size() > 1) {
            return listD0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RouteFeatureData generateFeatureCollection(NavigationRoute route) {
        return (RouteFeatureData) generateRouteFeatureData.invoke(route, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ double getAlternativeRouteDeviationOffsets$libnavui_maps_release$default(MapboxRouteLineUtils mapboxRouteLineUtils, AlternativeRouteMetadata alternativeRouteMetadata, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = granularDistancesProvider;
        }
        return mapboxRouteLineUtils.getAlternativeRouteDeviationOffsets$libnavui_maps_release(alternativeRouteMetadata, function1);
    }

    @JvmStatic
    @Nullable
    public static final String getBelowLayerIdToUse(@Nullable String belowLayerId, @NotNull Style style) {
        boolean zStyleLayerExists;
        Intrinsics.j(style, "style");
        if (belowLayerId == null || (zStyleLayerExists = style.styleLayerExists(belowLayerId))) {
            return belowLayerId;
        }
        if (zStyleLayerExists) {
            throw new NoWhenBranchMatchedException();
        }
        LoggerProviderKt.logE("Layer " + ((Object) belowLayerId) + " not found. Route line related layers will be placed at top of the map stack.", LOG_CATEGORY);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<IntRange> getClosureRanges(RouteLeg leg) {
        ArrayList arrayList;
        List<Closure> listClosures = leg.closures();
        if (listClosures == null) {
            arrayList = null;
        } else {
            List<Closure> list = listClosures;
            ArrayList arrayList2 = new ArrayList(g.v(list, 10));
            for (Closure closure : list) {
                Integer numGeometryIndexStart = closure.geometryIndexStart();
                Intrinsics.i(numGeometryIndexStart, "it.geometryIndexStart()");
                int iIntValue = numGeometryIndexStart.intValue();
                Integer numGeometryIndexEnd = closure.geometryIndexEnd();
                Intrinsics.i(numGeometryIndexEnd, "it.geometryIndexEnd()");
                arrayList2.add(new IntRange(iIntValue, numGeometryIndexEnd.intValue()));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? kotlin.collections.f.k() : arrayList;
    }

    private final LruCache<CacheResultUtils.CacheResultKeyRoute<RouteLineGranularDistances>, RouteLineGranularDistances> getGranularDistancesCache() {
        return (LruCache) granularDistancesCache.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getMaskingLayerDynamicData$lambda-71, reason: not valid java name */
    public static final Expression m2129getMaskingLayerDynamicData$lambda71(Expression trimmedOffsetExpression) {
        Intrinsics.j(trimmedOffsetExpression, "$trimmedOffsetExpression");
        return trimmedOffsetExpression;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getMaskingLayerDynamicData$lambda-72, reason: not valid java name */
    public static final Expression m2130getMaskingLayerDynamicData$lambda72(Expression trimmedOffsetExpression) {
        Intrinsics.j(trimmedOffsetExpression, "$trimmedOffsetExpression");
        return trimmedOffsetExpression;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getMaskingLayerDynamicData$lambda-73, reason: not valid java name */
    public static final Expression m2131getMaskingLayerDynamicData$lambda73(Expression trimmedOffsetExpression) {
        Intrinsics.j(trimmedOffsetExpression, "$trimmedOffsetExpression");
        return trimmedOffsetExpression;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getMaskingLayerDynamicData$lambda-74, reason: not valid java name */
    public static final Expression m2132getMaskingLayerDynamicData$lambda74(Expression trimmedOffsetExpression) {
        Intrinsics.j(trimmedOffsetExpression, "$trimmedOffsetExpression");
        return trimmedOffsetExpression;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRestrictedLineExpressionProducer$lambda-60, reason: not valid java name */
    public static final Expression m2133getRestrictedLineExpressionProducer$lambda60(boolean z6, double d7, int i7, int i8, int i9, List routeData) {
        Intrinsics.j(routeData, "$routeData");
        return z6 ? INSTANCE.getRestrictedLineExpression$libnavui_maps_release(d7, i7, i8, i9, routeData) : ExpressionDslKt.color(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRoadClassForIndex(String[] roadClassArray, int index) {
        while (true) {
            if (!(!(roadClassArray.length == 0)) || roadClassArray.length <= index || index < 0) {
                break;
            }
            String str = roadClassArray[index];
            if (str != null) {
                return str;
            }
            index--;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getTrafficLineExpressionProducer$lambda-59, reason: not valid java name */
    public static final Expression m2134getTrafficLineExpressionProducer$lambda59(NavigationRoute route, List trafficBackfillRoadClasses, boolean z6, RouteLineColorResources colorResources, double d7, double d8, int i7, int i8, boolean z7) {
        Intrinsics.j(route, "$route");
        Intrinsics.j(trafficBackfillRoadClasses, "$trafficBackfillRoadClasses");
        Intrinsics.j(colorResources, "$colorResources");
        MapboxRouteLineUtils mapboxRouteLineUtils = INSTANCE;
        List<RouteLineExpressionData> listCalculateRouteLineSegments = mapboxRouteLineUtils.calculateRouteLineSegments(route, trafficBackfillRoadClasses, z6, colorResources);
        Double dDistance = route.getDirectionsRoute().distance();
        Intrinsics.i(dDistance, "route.directionsRoute.distance()");
        return mapboxRouteLineUtils.getTrafficLineExpression$libnavui_maps_release(d8, i7, i8, d7 / dDistance.doubleValue(), z7, listCalculateRouteLineSegments);
    }

    private final double projectX(double x6) {
        return (x6 / 360.0d) + 0.5d;
    }

    private final double projectY(double y6) {
        double dSin = Math.sin((y6 * 3.141592653589793d) / ((double) 180));
        double d7 = 1;
        double dLog = 0.5d - ((Math.log((d7 + dSin) / (d7 - dSin)) * 0.25d) / 3.141592653589793d);
        if (dLog < 0.0d) {
            return 0.0d;
        }
        if (dLog > 1.0d) {
            return 1.1d;
        }
        return dLog;
    }

    private final boolean sourcePropertiesCompatible(Style style, String str, HashMap<String, Value> map) {
        if (map.isEmpty()) {
            return true;
        }
        for (Map.Entry<String, Value> entry : map.entrySet()) {
            Value value = style.getStyleSourceProperty(str, entry.getKey()).getValue();
            Intrinsics.i(value, "getStyleSourceProperty(sourceId, it.key).value");
            Object contents = value.getContents();
            Value value2 = entry.getValue();
            Object contents2 = value2.getContents();
            if ((contents instanceof Double) && (contents2 instanceof Double)) {
                if (Math.abs(((Number) contents).doubleValue() - ((Number) contents2).doubleValue()) >= 1.0E-6d) {
                    return false;
                }
            } else if ((contents instanceof Float) && (contents2 instanceof Float)) {
                if (Math.abs(((Number) contents).floatValue() - ((Number) contents2).floatValue()) >= 1.0E-6f) {
                    return false;
                }
            } else if (!Intrinsics.e(value, value2)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final Expression buildScalingExpression$libnavui_maps_release(@NotNull List<RouteLineScaleValue> scalingValues) {
        Intrinsics.j(scalingValues, "scalingValues");
        Expression.ExpressionBuilder expressionBuilder = new Expression.ExpressionBuilder("interpolate");
        expressionBuilder.addArgument(Expression.INSTANCE.exponential(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$buildScalingExpression$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder exponential) {
                Intrinsics.j(exponential, "$this$exponential");
                exponential.literal(1.5d);
            }
        }));
        expressionBuilder.zoom();
        for (final RouteLineScaleValue routeLineScaleValue : scalingValues) {
            expressionBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$buildScalingExpression$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Expression.ExpressionBuilder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                    Intrinsics.j(stop, "$this$stop");
                    stop.literal(routeLineScaleValue.getScaleStop());
                    final RouteLineScaleValue routeLineScaleValue2 = routeLineScaleValue;
                    stop.product(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$buildScalingExpression$2$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Expression.ExpressionBuilder) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Expression.ExpressionBuilder product) {
                            Intrinsics.j(product, "$this$product");
                            product.literal(routeLineScaleValue2.getScaleMultiplier());
                            product.literal(routeLineScaleValue2.getScale());
                        }
                    });
                }
            });
        }
        return expressionBuilder.build();
    }

    @NotNull
    public final FeatureCollection buildWayPointFeatureCollection$libnavui_maps_release(@NotNull NavigationRoute route) {
        Intrinsics.j(route, "route");
        List<Waypoint> listInternalWaypoints = RouterExKt.internalWaypoints(route);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listInternalWaypoints) {
            if (WaypointExKt.isLegWaypoint((Waypoint) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        int i7 = 0;
        for (Object obj2 : arrayList) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            Feature featureFromGeometry = Feature.fromGeometry(((Waypoint) obj2).getLocation());
            featureFromGeometry.addStringProperty(RouteLayerConstants.WAYPOINT_PROPERTY_KEY, i7 == 0 ? "origin" : RouteLayerConstants.WAYPOINT_DESTINATION_VALUE);
            arrayList2.add(featureFromGeometry);
            i7 = i8;
        }
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(arrayList2);
        Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(waypointFeatures)");
        return featureCollectionFromFeatures;
    }

    public final double calculateDistance$libnavui_maps_release(@NotNull Point point1, @NotNull Point point2) {
        Intrinsics.j(point1, "point1");
        Intrinsics.j(point2, "point2");
        double[] dArr = {projectX(point1.longitude()) - projectX(point2.longitude()), projectY(point1.latitude()) - projectY(point2.latitude())};
        double d7 = dArr[0];
        double d8 = dArr[1];
        return Math.sqrt((d7 * d7) + (d8 * d8));
    }

    @NotNull
    public final List<RouteLineExpressionData> calculateRouteLineSegments(@NotNull NavigationRoute route, @NotNull List<String> trafficBackfillRoadClasses, boolean isPrimaryRoute, @NotNull RouteLineColorResources routeLineColorResources) {
        Intrinsics.j(route, "route");
        Intrinsics.j(trafficBackfillRoadClasses, "trafficBackfillRoadClasses");
        Intrinsics.j(routeLineColorResources, "routeLineColorResources");
        List<ExtractedRouteData> list = (List) extractRouteDataWithTrafficAndRoadClassDeDuped.invoke(route, getTrafficCongestionAnnotationProvider$libnavui_maps_release(route, routeLineColorResources));
        boolean zIsEmpty = list.isEmpty();
        if (!zIsEmpty) {
            return getRouteLineExpressionDataWithStreetClassOverride$libnavui_maps_release(list, routeLineColorResources, isPrimaryRoute, trafficBackfillRoadClasses);
        }
        if (zIsEmpty) {
            return kotlin.collections.e.e(new RouteLineExpressionData(0.0d, "", getRouteColorForCongestion("", isPrimaryRoute, routeLineColorResources), 0));
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final List<ExtractedRouteRestrictionData> extractRouteRestrictionData$libnavui_maps_release(@NotNull NavigationRoute route, @NotNull Function1<? super NavigationRoute, RouteLineGranularDistances> distancesProvider) {
        Intrinsics.j(route, "route");
        Intrinsics.j(distancesProvider, "distancesProvider");
        ArrayList arrayList = new ArrayList();
        List<RouteLeg> listLegs = route.getDirectionsRoute().legs();
        if (listLegs != null) {
            int i7 = 0;
            for (Object obj : listLegs) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.f.u();
                }
                RouteLeg leg = (RouteLeg) obj;
                MapboxRouteLineUtils mapboxRouteLineUtils = INSTANCE;
                Intrinsics.i(leg, "leg");
                List<Pair<StepIntersection, Boolean>> listFilterForRestrictedIntersections = mapboxRouteLineUtils.filterForRestrictedIntersections(leg);
                if (listFilterForRestrictedIntersections != null) {
                    RouteLineGranularDistances routeLineGranularDistances = (RouteLineGranularDistances) distancesProvider.invoke(route);
                    RouteLineDistancesIndex[][] legsDistances = routeLineGranularDistances == null ? null : routeLineGranularDistances.getLegsDistances();
                    Iterator<T> it = listFilterForRestrictedIntersections.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Integer numGeometryIndex = ((StepIntersection) pair.h()).geometryIndex();
                        if (numGeometryIndex != null && legsDistances != null) {
                            if ((!(legsDistances.length == 0)) && i7 < legsDistances.length) {
                                int iIntValue = numGeometryIndex.intValue();
                                RouteLineDistancesIndex[] routeLineDistancesIndexArr = legsDistances[i7];
                                if (iIntValue < routeLineDistancesIndexArr.length) {
                                    double distanceRemaining = routeLineDistancesIndexArr[numGeometryIndex.intValue()].getDistanceRemaining();
                                    Object objInvoke = distancesProvider.invoke(route);
                                    Intrinsics.g(objInvoke);
                                    double completeDistance = 1.0d - (distanceRemaining / ((RouteLineGranularDistances) objInvoke).getCompleteDistance());
                                    if (0.0d <= completeDistance && completeDistance <= 1.0d) {
                                        arrayList.add(new ExtractedRouteRestrictionData(completeDistance, ((Boolean) pair.i()).booleanValue(), i7));
                                    }
                                }
                            }
                        }
                    }
                }
                i7 = i8;
            }
        }
        return arrayList;
    }

    public final boolean featureCollectionHasProperty$libnavui_maps_release(@Nullable FeatureCollection featureCollection, int index, @NotNull String property) {
        List<Feature> listFeatures;
        Feature feature;
        Intrinsics.j(property, "property");
        while (featureCollection != null && (listFeatures = featureCollection.features()) != null && !listFeatures.isEmpty()) {
            List<Feature> listFeatures2 = featureCollection.features();
            Intrinsics.g(listFeatures2);
            if (index >= listFeatures2.size()) {
                return false;
            }
            List<Feature> listFeatures3 = featureCollection.features();
            if (listFeatures3 != null && (feature = listFeatures3.get(index)) != null && feature.hasNonNullValueForProperty(property)) {
                return true;
            }
            index++;
        }
        return false;
    }

    public final double findDistanceToNearestPointOnCurrentLine$libnavui_maps_release(@NotNull Point point, @NotNull RouteLineGranularDistances granularDistances, int upcomingIndex) {
        Intrinsics.j(point, "point");
        Intrinsics.j(granularDistances, "granularDistances");
        RouteLineDistancesIndex[] routeDistances = granularDistances.getRouteDistances();
        ArrayList arrayList = new ArrayList();
        int iMax = Math.max(upcomingIndex - 10, 0);
        if (iMax <= upcomingIndex) {
            while (true) {
                int i7 = iMax + 1;
                arrayList.add(routeDistances[iMax].getPoint());
                if (iMax == upcomingIndex) {
                    break;
                }
                iMax = i7;
            }
        }
        Number numberProperty = TurfMisc.nearestPointOnLine(point, arrayList, TurfConstants.UNIT_METERS).getNumberProperty("dist");
        if (numberProperty == null) {
            return 0.0d;
        }
        return numberProperty.doubleValue();
    }

    public final double getAlternativeRouteDeviationOffsets$libnavui_maps_release(@NotNull AlternativeRouteMetadata metadata, @NotNull Function1<? super NavigationRoute, RouteLineGranularDistances> distancesProvider) {
        Intrinsics.j(metadata, "metadata");
        Intrinsics.j(distancesProvider, "distancesProvider");
        RouteLineGranularDistances routeLineGranularDistances = (RouteLineGranularDistances) distancesProvider.invoke(metadata.getNavigationRoute());
        if (routeLineGranularDistances == null) {
            return 0.0d;
        }
        if (routeLineGranularDistances.getRouteDistances().length == 0 || routeLineGranularDistances.getCompleteDistance() <= 0.0d) {
            LoggerProviderKt.logW("Remaining distances array size is " + routeLineGranularDistances.getRouteDistances().length + " and the full distance is " + routeLineGranularDistances.getCompleteDistance() + " - unable to calculate the deviation point of the alternative with ID '" + metadata.getNavigationRoute().getId() + "' to hide the portion that overlaps with the primary route.", LOG_CATEGORY);
            return 0.0d;
        }
        int geometryIndexInRoute = metadata.getForkIntersectionOfAlternativeRoute().getGeometryIndexInRoute();
        RouteLineDistancesIndex[] routeDistances = routeLineGranularDistances.getRouteDistances();
        if (geometryIndexInRoute >= 0 && geometryIndexInRoute <= ArraysKt___ArraysKt.N(routeDistances)) {
            double distanceRemaining = routeDistances[geometryIndexInRoute].getDistanceRemaining();
            if (distanceRemaining <= routeLineGranularDistances.getCompleteDistance()) {
                return 1.0d - (distanceRemaining / routeLineGranularDistances.getCompleteDistance());
            }
            LoggerProviderKt.logW("distance remaining > full distance - unable to calculate the deviation point of the alternative with ID '" + metadata.getNavigationRoute().getId() + "' to hide the portion that overlaps with the primary route.", LOG_CATEGORY);
            return 0.0d;
        }
        LoggerProviderKt.logW("Remaining distance at index '" + geometryIndexInRoute + "' requested but there are " + routeLineGranularDistances.getRouteDistances().length + " elements in the distances array - unable to calculate the deviation point of the alternative with ID '" + metadata.getNavigationRoute().getId() + "' to hide the portion that overlaps with the primary route.", LOG_CATEGORY);
        return 0.0d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ColorInt
    public final int getCongestionColorForInactiveRouteLegs(@NotNull String congestionValue, @NotNull InactiveRouteColors colors) {
        Intrinsics.j(congestionValue, "congestionValue");
        Intrinsics.j(colors, "colors");
        switch (congestionValue.hashCode()) {
            case -1357520532:
                if (congestionValue.equals(RouteLayerConstants.CLOSURE_CONGESTION_VALUE)) {
                    return colors.getInactiveRouteLegClosureColor();
                }
                break;
            case -1297282981:
                if (congestionValue.equals("restricted")) {
                    return colors.getInactiveRouteLegRestrictedRoadColor();
                }
                break;
            case -905723276:
                if (congestionValue.equals(RouteLayerConstants.SEVERE_CONGESTION_VALUE)) {
                    return colors.getInactiveRouteLegSevereCongestionColor();
                }
                break;
            case -618857213:
                if (congestionValue.equals(RouteLayerConstants.MODERATE_CONGESTION_VALUE)) {
                    return colors.getInactiveRouteLegModerateCongestionColor();
                }
                break;
            case -284840886:
                if (congestionValue.equals("unknown")) {
                    return colors.getInactiveRouteLegUnknownCongestionColor();
                }
                break;
            case 107348:
                if (congestionValue.equals("low")) {
                    return colors.getInactiveRouteLegLowCongestionColor();
                }
                break;
            case 99152071:
                if (congestionValue.equals(RouteLayerConstants.HEAVY_CONGESTION_VALUE)) {
                    return colors.getInactiveRouteLegHeavyCongestionColor();
                }
                break;
        }
        return colors.getInactiveRouteLegUnknownCongestionColor();
    }

    @NotNull
    public final Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<String>>, List<ExtractedRouteData>> getExtractRouteData$libnavui_maps_release() {
        return extractRouteData;
    }

    @NotNull
    public final LruCache<CacheResultUtils.CacheResultKeyRouteTraffic<List<ExtractedRouteData>>, List<ExtractedRouteData>> getExtractRouteDataCache$libnavui_maps_release() {
        return (LruCache) extractRouteDataCache.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public final Function2<NavigationRoute, Function1<? super RouteLeg, ? extends List<String>>, List<ExtractedRouteData>> getExtractRouteDataWithTrafficAndRoadClassDeDuped$libnavui_maps_release() {
        return extractRouteDataWithTrafficAndRoadClassDeDuped;
    }

    @NotNull
    public final <T extends ExpressionOffsetData> List<T> getFilteredRouteLineExpressionData$libnavui_maps_release(double distanceOffset, @NotNull List<? extends T> routeLineExpressionData, @NotNull Function0<? extends T> defaultObjectCreator) {
        Intrinsics.j(routeLineExpressionData, "routeLineExpressionData");
        Intrinsics.j(defaultObjectCreator, "defaultObjectCreator");
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : routeLineExpressionData) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            ExpressionOffsetData expressionOffsetData = (ExpressionOffsetData) obj;
            if (expressionOffsetData.getOffset() > distanceOffset) {
                double offset = expressionOffsetData.getOffset();
                ExpressionOffsetData expressionOffsetData2 = (ExpressionOffsetData) CollectionsKt___CollectionsKt.j0(routeLineExpressionData, i8);
                if (!Intrinsics.a(offset, expressionOffsetData2 == null ? null : Double.valueOf(expressionOffsetData2.getOffset()))) {
                    arrayList.add(obj);
                }
            }
            i7 = i8;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        if (!zIsEmpty) {
            if (zIsEmpty) {
                throw new NoWhenBranchMatchedException();
            }
            int iIndexOf = routeLineExpressionData.indexOf(CollectionsKt___CollectionsKt.g0(arrayList));
            return CollectionsKt___CollectionsKt.A0(kotlin.collections.e.e((iIndexOf == 0 ? routeLineExpressionData.get(iIndexOf) : routeLineExpressionData.get(iIndexOf - 1)).copyWithNewOffset(distanceOffset)), arrayList);
        }
        boolean zIsEmpty2 = routeLineExpressionData.isEmpty();
        if (zIsEmpty2) {
            return kotlin.collections.e.e(defaultObjectCreator.invoke());
        }
        if (zIsEmpty2) {
            throw new NoWhenBranchMatchedException();
        }
        return kotlin.collections.e.e(((ExpressionOffsetData) CollectionsKt___CollectionsKt.r0(routeLineExpressionData)).copyWithNewOffset(distanceOffset));
    }

    @NotNull
    public final Function1<RouteLeg, List<String>> getGetRouteLegTrafficCongestionProvider$libnavui_maps_release() {
        return getRouteLegTrafficCongestionProvider;
    }

    @NotNull
    public final Function1<RouteLineColorResources, Function1<RouteLeg, List<String>>> getGetRouteLegTrafficNumericCongestionProvider$libnavui_maps_release() {
        return getRouteLegTrafficNumericCongestionProvider;
    }

    @NotNull
    public final Function1<NavigationRoute, RouteLineGranularDistances> getGranularDistancesProvider$libnavui_maps_release() {
        return granularDistancesProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: getLayerGroup1SourceKey-7K0eyGk, reason: not valid java name */
    public final String m2135getLayerGroup1SourceKey7K0eyGk() {
        return layerGroup1SourceKey;
    }

    @NotNull
    public final Set<String> getLayerGroup1SourceLayerIds() {
        return layerGroup1SourceLayerIds;
    }

    @NotNull
    /* JADX INFO: renamed from: getLayerGroup2SourceKey-7K0eyGk, reason: not valid java name */
    public final String m2136getLayerGroup2SourceKey7K0eyGk() {
        return layerGroup2SourceKey;
    }

    @NotNull
    public final Set<String> getLayerGroup2SourceLayerIds() {
        return layerGroup2SourceLayerIds;
    }

    @NotNull
    /* JADX INFO: renamed from: getLayerGroup3SourceKey-7K0eyGk, reason: not valid java name */
    public final String m2137getLayerGroup3SourceKey7K0eyGk() {
        return layerGroup3SourceKey;
    }

    @NotNull
    public final Set<String> getLayerGroup3SourceLayerIds() {
        return layerGroup3SourceLayerIds;
    }

    @NotNull
    public final Set<String> getLayerIdsForPrimaryRoute$libnavui_maps_release(@NotNull Style style, @NotNull Map<RouteLineSourceKey, ? extends Set<String>> sourceLayerMap2) {
        Set<String> setE;
        Intrinsics.j(style, "style");
        Intrinsics.j(sourceLayerMap2, "sourceLayerMap");
        String topRouteLineRelatedLayerId$libnavui_maps_release = getTopRouteLineRelatedLayerId$libnavui_maps_release(style);
        if (topRouteLineRelatedLayerId$libnavui_maps_release == null) {
            setE = null;
        } else {
            MapboxRouteLineUtils mapboxRouteLineUtils = INSTANCE;
            if (mapboxRouteLineUtils.getLayerGroup1SourceLayerIds().contains(topRouteLineRelatedLayerId$libnavui_maps_release)) {
                setE = sourceLayerMap2.get(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2135getLayerGroup1SourceKey7K0eyGk()));
            } else if (mapboxRouteLineUtils.getLayerGroup2SourceLayerIds().contains(topRouteLineRelatedLayerId$libnavui_maps_release)) {
                setE = sourceLayerMap2.get(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2136getLayerGroup2SourceKey7K0eyGk()));
            } else {
                setE = mapboxRouteLineUtils.getLayerGroup3SourceLayerIds().contains(topRouteLineRelatedLayerId$libnavui_maps_release) ? sourceLayerMap2.get(RouteLineSourceKey.m2242boximpl(mapboxRouteLineUtils.m2137getLayerGroup3SourceKey7K0eyGk())) : x.e();
            }
        }
        return setE == null ? x.e() : setE;
    }

    @Nullable
    public final Visibility getLayerVisibility$libnavui_maps_release(@NotNull Style style, @NotNull String layerId) {
        Intrinsics.j(style, "style");
        Intrinsics.j(layerId, "layerId");
        Layer layer = LayerUtils.getLayer(style, layerId);
        if (layer == null) {
            return null;
        }
        return layer.getVisibility();
    }

    @Nullable
    public final RouteLineDynamicData getMaskingLayerDynamicData$libnavui_maps_release(@Nullable NavigationRoute route, double offset) {
        DirectionsRoute directionsRoute;
        List<RouteLeg> listLegs;
        if (route == null || (directionsRoute = route.getDirectionsRoute()) == null || (listLegs = directionsRoute.legs()) == null || listLegs.size() <= 1) {
            return null;
        }
        final Expression expressionLiteral = ExpressionDslKt.literal((List<? extends Object>) kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(offset)));
        return new RouteLineDynamicData(new RouteLineTrimExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.b
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineUtils.m2129getMaskingLayerDynamicData$lambda71(expressionLiteral);
            }
        }, new RouteLineTrimExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.c
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineUtils.m2130getMaskingLayerDynamicData$lambda72(expressionLiteral);
            }
        }, new RouteLineTrimExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.d
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineUtils.m2131getMaskingLayerDynamicData$lambda73(expressionLiteral);
            }
        }, new RouteLineTrimExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.e
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineUtils.m2132getMaskingLayerDynamicData$lambda74(expressionLiteral);
            }
        }, null, null, null, 16, null);
    }

    @NotNull
    public final Set<String> getMaskingLayerIds() {
        return maskingLayerIds;
    }

    @NotNull
    public final Pair<Integer, Integer> getMatchingColors$libnavui_maps_release(@Nullable FeatureCollection featureCollection, @NotNull List<RouteStyleDescriptor> styleDescriptors, int fallbackLineColor, int fallbackLineCasingColor) {
        Object next;
        Intrinsics.j(styleDescriptors, "styleDescriptors");
        Iterator<T> it = styleDescriptors.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!INSTANCE.featureCollectionHasProperty$libnavui_maps_release(featureCollection, 0, ((RouteStyleDescriptor) next).getRouteIdentifier()));
        RouteStyleDescriptor routeStyleDescriptor = (RouteStyleDescriptor) next;
        Pair<Integer, Integer> pair = routeStyleDescriptor != null ? new Pair<>(Integer.valueOf(routeStyleDescriptor.getLineColor()), Integer.valueOf(routeStyleDescriptor.getLineCasingColor())) : null;
        return pair == null ? new Pair<>(Integer.valueOf(fallbackLineColor), Integer.valueOf(fallbackLineCasingColor)) : pair;
    }

    @NotNull
    public final RouteLineExpressionProvider getNonMaskingRestrictedLineExpressionProducer$libnavui_maps_release(@NotNull List<ExtractedRouteRestrictionData> routeData, double vanishingPointOffset, int activeLegIndex, @NotNull MapboxRouteLineOptions options) {
        Intrinsics.j(routeData, "routeData");
        Intrinsics.j(options, "options");
        RouteLineColorResources routeLineColorResources = options.getResourceProvider().getRouteLineColorResources();
        return getRestrictedLineExpressionProducer$libnavui_maps_release(routeData, vanishingPointOffset, activeLegIndex, options.getDisplayRestrictedRoadSections(), routeLineColorResources.getRestrictedRoadColor(), options.getStyleInactiveRouteLegsIndependently() ? routeLineColorResources.getInactiveRouteLegRestrictedRoadColor() : routeLineColorResources.getRestrictedRoadColor());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    @NotNull
    public final Expression getRestrictedLineExpression$libnavui_maps_release(final double vanishingPointOffset, int activeLegIndex, int restrictedSectionColor, int restrictedSectionInactiveColor, @NotNull List<ExtractedRouteRestrictionData> routeLineExpressionData) {
        final int i7;
        Intrinsics.j(routeLineExpressionData, "routeLineExpressionData");
        Expression.ExpressionBuilder expressionBuilder = new Expression.ExpressionBuilder("step");
        expressionBuilder.lineProgress();
        expressionBuilder.color(0);
        int i8 = Integer.MAX_VALUE;
        for (final ExtractedRouteRestrictionData extractedRouteRestrictionData : getFilteredRouteLineExpressionData$libnavui_maps_release(vanishingPointOffset, routeLineExpressionData, new Function0<ExtractedRouteRestrictionData>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRestrictedLineExpression$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ExtractedRouteRestrictionData invoke() {
                return new ExtractedRouteRestrictionData(vanishingPointOffset, false, 0, 6, null);
            }
        })) {
            if (activeLegIndex < 0 || extractedRouteRestrictionData.getLegIndex() == activeLegIndex) {
                if (extractedRouteRestrictionData.getIsInRestrictedSection()) {
                    i7 = restrictedSectionColor;
                } else {
                    i7 = 0;
                }
            } else if (extractedRouteRestrictionData.getIsInRestrictedSection()) {
                i7 = restrictedSectionInactiveColor;
            } else {
                i7 = 0;
            }
            if (i7 != i8) {
                expressionBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRestrictedLineExpression$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(extractedRouteRestrictionData.getOffset());
                        stop.color(i7);
                    }
                });
                i8 = i7;
            }
        }
        return expressionBuilder.build();
    }

    @NotNull
    public final RouteLineExpressionProvider getRestrictedLineExpressionProducer$libnavui_maps_release(@NotNull final List<ExtractedRouteRestrictionData> routeData, final double vanishingPointOffset, final int activeLegIndex, final boolean displayRestrictedEnabled, final int activeColor, final int inactiveColor) {
        Intrinsics.j(routeData, "routeData");
        return new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.f
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineUtils.m2133getRestrictedLineExpressionProducer$lambda60(displayRestrictedEnabled, vanishingPointOffset, activeLegIndex, activeColor, inactiveColor, routeData);
            }
        };
    }

    @NotNull
    public final String[] getRoadClassArray$libnavui_maps_release(@Nullable List<? extends LegStep> steps) {
        String strRoadClass;
        List<StepIntersection> listK = null;
        if (steps != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = steps.iterator();
            while (it.hasNext()) {
                List<StepIntersection> listIntersections = ((LegStep) it.next()).intersections();
                if (listIntersections != null) {
                    arrayList.add(listIntersections);
                }
            }
            List listX = g.x(arrayList);
            if (listX != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listX) {
                    if (((StepIntersection) obj).geometryIndex() != null) {
                        arrayList2.add(obj);
                    }
                }
                listK = CollectionsKt___CollectionsKt.S0(arrayList2);
            }
        }
        if (listK == null) {
            listK = kotlin.collections.f.k();
        }
        boolean z6 = !listK.isEmpty();
        if (!z6) {
            if (z6) {
                throw new NoWhenBranchMatchedException();
            }
            return new String[0];
        }
        Integer numGeometryIndex = ((StepIntersection) CollectionsKt___CollectionsKt.r0(listK)).geometryIndex();
        Intrinsics.g(numGeometryIndex);
        int iIntValue = numGeometryIndex.intValue() + 1;
        String[] strArr = new String[iIntValue];
        for (StepIntersection stepIntersection : listK) {
            MapboxStreetsV8 mapboxStreetsV8 = stepIntersection.mapboxStreetsV8();
            String str = "intersection_without_class_fallback";
            if (mapboxStreetsV8 != null && (strRoadClass = mapboxStreetsV8.roadClass()) != null) {
                str = strRoadClass;
            }
            Integer numGeometryIndex2 = stepIntersection.geometryIndex();
            Intrinsics.g(numGeometryIndex2);
            Intrinsics.i(numGeometryIndex2, "it.geometryIndex()!!");
            if (numGeometryIndex2.intValue() < iIntValue) {
                Integer numGeometryIndex3 = stepIntersection.geometryIndex();
                Intrinsics.g(numGeometryIndex3);
                Intrinsics.i(numGeometryIndex3, "it.geometryIndex()!!");
                strArr[numGeometryIndex3.intValue()] = str;
            } else {
                LoggerProviderKt.logE("Geometry index for step intersection unexpected or incorrect. There is a risk of incorrect road class styling applied to the route line.", LOG_CATEGORY);
            }
        }
        return strArr;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ColorInt
    public final int getRouteColorForCongestion(@NotNull String congestionValue, boolean isPrimaryRoute, @NotNull RouteLineColorResources routeLineColorResources) {
        Intrinsics.j(congestionValue, "congestionValue");
        Intrinsics.j(routeLineColorResources, "routeLineColorResources");
        if (isPrimaryRoute) {
            switch (congestionValue.hashCode()) {
                case -1357520532:
                    if (congestionValue.equals(RouteLayerConstants.CLOSURE_CONGESTION_VALUE)) {
                        return routeLineColorResources.getRouteClosureColor();
                    }
                    break;
                case -1297282981:
                    if (congestionValue.equals("restricted")) {
                        return routeLineColorResources.getRestrictedRoadColor();
                    }
                    break;
                case -905723276:
                    if (congestionValue.equals(RouteLayerConstants.SEVERE_CONGESTION_VALUE)) {
                        return routeLineColorResources.getRouteSevereCongestionColor();
                    }
                    break;
                case -618857213:
                    if (congestionValue.equals(RouteLayerConstants.MODERATE_CONGESTION_VALUE)) {
                        return routeLineColorResources.getRouteModerateCongestionColor();
                    }
                    break;
                case -284840886:
                    if (congestionValue.equals("unknown")) {
                        return routeLineColorResources.getRouteUnknownCongestionColor();
                    }
                    break;
                case 107348:
                    if (congestionValue.equals("low")) {
                        return routeLineColorResources.getRouteLowCongestionColor();
                    }
                    break;
                case 99152071:
                    if (congestionValue.equals(RouteLayerConstants.HEAVY_CONGESTION_VALUE)) {
                        return routeLineColorResources.getRouteHeavyCongestionColor();
                    }
                    break;
            }
            return routeLineColorResources.getRouteDefaultColor();
        }
        if (isPrimaryRoute) {
            throw new NoWhenBranchMatchedException();
        }
        switch (congestionValue.hashCode()) {
            case -1357520532:
                if (congestionValue.equals(RouteLayerConstants.CLOSURE_CONGESTION_VALUE)) {
                    return routeLineColorResources.getAlternativeRouteClosureColor();
                }
                break;
            case -1297282981:
                if (congestionValue.equals("restricted")) {
                    return routeLineColorResources.getAlternativeRouteRestrictedRoadColor();
                }
                break;
            case -905723276:
                if (congestionValue.equals(RouteLayerConstants.SEVERE_CONGESTION_VALUE)) {
                    return routeLineColorResources.getAlternativeRouteSevereCongestionColor();
                }
                break;
            case -618857213:
                if (congestionValue.equals(RouteLayerConstants.MODERATE_CONGESTION_VALUE)) {
                    return routeLineColorResources.getAlternativeRouteModerateCongestionColor();
                }
                break;
            case -284840886:
                if (congestionValue.equals("unknown")) {
                    return routeLineColorResources.getAlternativeRouteUnknownCongestionColor();
                }
                break;
            case 107348:
                if (congestionValue.equals("low")) {
                    return routeLineColorResources.getAlternativeRouteLowCongestionColor();
                }
                break;
            case 99152071:
                if (congestionValue.equals(RouteLayerConstants.HEAVY_CONGESTION_VALUE)) {
                    return routeLineColorResources.getAlternativeRouteHeavyCongestionColor();
                }
                break;
        }
        return routeLineColorResources.getAlternativeRouteDefaultColor();
    }

    @NotNull
    public final Function0<List<RouteFeatureData>> getRouteFeatureDataProvider(@NotNull final List<NavigationRoute> directionsRoutes) {
        Intrinsics.j(directionsRoutes, "directionsRoutes");
        return new Function0<List<? extends RouteFeatureData>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.getRouteFeatureDataProvider.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<RouteFeatureData> invoke() {
                List<NavigationRoute> list = directionsRoutes;
                MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
                ArrayList arrayList = new ArrayList(g.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(mapboxRouteLineUtils.generateFeatureCollection((NavigationRoute) it.next()));
                }
                return arrayList;
            }
        };
    }

    @NotNull
    public final Expression getRouteLineExpression$libnavui_maps_release(final double distanceOffset, @NotNull List<RouteLineExpressionData> routeLineExpressionData, int lineBaseColor, final int defaultColor, int substitutionColor, int activeLegIndex) {
        Intrinsics.j(routeLineExpressionData, "routeLineExpressionData");
        Expression.ExpressionBuilder expressionBuilder = new Expression.ExpressionBuilder("step");
        expressionBuilder.lineProgress();
        expressionBuilder.color(lineBaseColor);
        int i7 = Integer.MAX_VALUE;
        for (final RouteLineExpressionData routeLineExpressionData2 : getFilteredRouteLineExpressionData$libnavui_maps_release(distanceOffset, routeLineExpressionData, new Function0<RouteLineExpressionData>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRouteLineExpression$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RouteLineExpressionData invoke() {
                return new RouteLineExpressionData(distanceOffset, "", defaultColor, 0);
            }
        })) {
            final int i8 = (activeLegIndex < 0 || routeLineExpressionData2.getLegIndex() == activeLegIndex) ? defaultColor : substitutionColor;
            if (i8 != i7) {
                expressionBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRouteLineExpression$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(routeLineExpressionData2.getOffset());
                        stop.color(i8);
                    }
                });
                i7 = i8;
            }
        }
        return expressionBuilder.build();
    }

    @NotNull
    public final List<RouteLineExpressionData> getRouteLineExpressionDataWithStreetClassOverride$libnavui_maps_release(@NotNull List<ExtractedRouteData> annotationExpressionData, @NotNull RouteLineColorResources routeLineColorResources, boolean isPrimaryRoute, @NotNull List<String> trafficOverrideRoadClasses) {
        Intrinsics.j(annotationExpressionData, "annotationExpressionData");
        Intrinsics.j(routeLineColorResources, "routeLineColorResources");
        Intrinsics.j(trafficOverrideRoadClasses, "trafficOverrideRoadClasses");
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : annotationExpressionData) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            ExtractedRouteData extractedRouteData = (ExtractedRouteData) obj;
            String trafficCongestionIdentifier = (Intrinsics.e(extractedRouteData.getTrafficCongestionIdentifier(), "unknown") && CollectionsKt___CollectionsKt.Y(trafficOverrideRoadClasses, extractedRouteData.getRoadClass())) ? "low" : extractedRouteData.getTrafficCongestionIdentifier();
            int routeColorForCongestion = INSTANCE.getRouteColorForCongestion(trafficCongestionIdentifier, isPrimaryRoute, routeLineColorResources);
            if (i7 == 0 || extractedRouteData.isLegOrigin()) {
                arrayList.add(new RouteLineExpressionData(extractedRouteData.getOffset(), trafficCongestionIdentifier, routeColorForCongestion, extractedRouteData.getLegIndex()));
            } else if (routeColorForCongestion != ((RouteLineExpressionData) CollectionsKt___CollectionsKt.r0(arrayList)).getSegmentColor()) {
                arrayList.add(new RouteLineExpressionData(extractedRouteData.getOffset(), trafficCongestionIdentifier, routeColorForCongestion, extractedRouteData.getLegIndex()));
            }
            i7 = i8;
        }
        return arrayList;
    }

    @NotNull
    public final Function0<List<RouteFeatureData>> getRouteLineFeatureDataProvider(@NotNull final List<NavigationRouteLine> directionsRoutes) {
        Intrinsics.j(directionsRoutes, "directionsRoutes");
        return new Function0<List<? extends RouteFeatureData>>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.getRouteLineFeatureDataProvider.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<RouteFeatureData> invoke() {
                List<NavigationRouteLine> list = directionsRoutes;
                MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
                ArrayList arrayList = new ArrayList(g.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(mapboxRouteLineUtils.generateFeatureCollection((NavigationRouteLine) it.next()));
                }
                return arrayList;
            }
        };
    }

    @NotNull
    public final Map<RouteLineSourceKey, Set<String>> getSourceLayerMap() {
        return sourceLayerMap;
    }

    @Nullable
    public final String getTopRouteLineRelatedLayerId$libnavui_maps_release(@NotNull Style style) {
        Object objB;
        Object next;
        Intrinsics.j(style, "style");
        try {
            Result.Companion companion = Result.INSTANCE;
            List<StyleObjectInfo> listSubList = style.getStyleLayers().subList(style.getStyleLayers().indexOf(new StyleObjectInfo(RouteLayerConstants.BOTTOM_LEVEL_ROUTE_LINE_LAYER_ID, LiveTrackingClientLifecycleMode.BACKGROUND)), style.getStyleLayers().indexOf(new StyleObjectInfo(RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID, LiveTrackingClientLifecycleMode.BACKGROUND)));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSubList) {
                if (!getMaskingLayerIds().contains(((StyleObjectInfo) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
            int i7 = 0;
            for (Object obj2 : arrayList) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.f.u();
                }
                arrayList2.add(new Pair(Integer.valueOf(i7), ((StyleObjectInfo) obj2).getId()));
                i7 = i8;
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Pair) next).h()).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((Pair) next2).h()).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Pair pair = (Pair) next;
            objB = Result.b(pair == null ? null : (String) pair.i());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th));
        }
        return (String) (Result.f(objB) ? null : objB);
    }

    @NotNull
    public final Function1<RouteLeg, List<String>> getTrafficCongestionAnnotationProvider$libnavui_maps_release(@NotNull NavigationRoute route, @NotNull RouteLineColorResources routeLineColorResources) {
        List<String> listAnnotationsList;
        Intrinsics.j(route, "route");
        Intrinsics.j(routeLineColorResources, "routeLineColorResources");
        RouteOptions routeOptions = route.getDirectionsRoute().routeOptions();
        return (routeOptions == null || (listAnnotationsList = routeOptions.annotationsList()) == null || !listAnnotationsList.contains(DirectionsCriteria.ANNOTATION_CONGESTION_NUMERIC)) ? getRouteLegTrafficCongestionProvider : (Function1) getRouteLegTrafficNumericCongestionProvider.invoke(routeLineColorResources);
    }

    @NotNull
    public final Expression getTrafficLineExpression$libnavui_maps_release(final double distanceOffset, int lineStartColor, final int lineColor, @NotNull List<RouteLineExpressionData> routeLineExpressionData) {
        Intrinsics.j(routeLineExpressionData, "routeLineExpressionData");
        Expression.ExpressionBuilder expressionBuilder = new Expression.ExpressionBuilder("step");
        expressionBuilder.lineProgress();
        expressionBuilder.color(lineStartColor);
        int segmentColor = Integer.MAX_VALUE;
        for (final RouteLineExpressionData routeLineExpressionData2 : getFilteredRouteLineExpressionData$libnavui_maps_release(distanceOffset, routeLineExpressionData, new Function0<RouteLineExpressionData>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpression$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RouteLineExpressionData invoke() {
                return new RouteLineExpressionData(distanceOffset, "", lineColor, 0);
            }
        })) {
            if (routeLineExpressionData2.getSegmentColor() != segmentColor) {
                segmentColor = routeLineExpressionData2.getSegmentColor();
                expressionBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpression$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(routeLineExpressionData2.getOffset());
                        stop.color(routeLineExpressionData2.getSegmentColor());
                    }
                });
            }
        }
        return expressionBuilder.build();
    }

    @NotNull
    public final RouteLineExpressionProvider getTrafficLineExpressionProducer$libnavui_maps_release(@NotNull final NavigationRoute route, @NotNull final RouteLineColorResources colorResources, @NotNull final List<String> trafficBackfillRoadClasses, final boolean isPrimaryRoute, final double vanishingPointOffset, final int lineStartColor, final int lineColor, final boolean useSoftGradient, final double softGradientTransitionDistance) {
        Intrinsics.j(route, "route");
        Intrinsics.j(colorResources, "colorResources");
        Intrinsics.j(trafficBackfillRoadClasses, "trafficBackfillRoadClasses");
        return new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.a
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineUtils.m2134getTrafficLineExpressionProducer$lambda59(route, trafficBackfillRoadClasses, isPrimaryRoute, colorResources, softGradientTransitionDistance, vanishingPointOffset, lineStartColor, lineColor, useSoftGradient);
            }
        };
    }

    @NotNull
    public final Expression getTrafficLineExpressionSoftGradient$libnavui_maps_release(final double distanceOffset, final int lineStartColor, final int lineColor, double softGradientStopGap, @NotNull List<RouteLineExpressionData> routeLineExpressionData) {
        Intrinsics.j(routeLineExpressionData, "routeLineExpressionData");
        Expression.InterpolatorBuilder interpolatorBuilder = new Expression.InterpolatorBuilder("interpolate");
        interpolatorBuilder.linear();
        interpolatorBuilder.lineProgress();
        final List filteredRouteLineExpressionData$libnavui_maps_release = getFilteredRouteLineExpressionData$libnavui_maps_release(distanceOffset, routeLineExpressionData, new Function0<RouteLineExpressionData>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpressionSoftGradient$filteredItems$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RouteLineExpressionData invoke() {
                return new RouteLineExpressionData(distanceOffset, "", lineColor, 0);
            }
        });
        final int i7 = 0;
        for (Object obj : filteredRouteLineExpressionData$libnavui_maps_release) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            final RouteLineExpressionData routeLineExpressionData2 = (RouteLineExpressionData) obj;
            final double d7 = 1.0E-11d;
            if (i7 == 0) {
                if (routeLineExpressionData2.getOffset() > 0.0d) {
                    interpolatorBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpressionSoftGradient$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Expression.ExpressionBuilder) obj2);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                            Intrinsics.j(stop, "$this$stop");
                            stop.literal(0.0d);
                            stop.color(lineStartColor);
                        }
                    });
                    if (routeLineExpressionData2.getOffset() > 1.0E-11d) {
                        interpolatorBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpressionSoftGradient$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Expression.ExpressionBuilder) obj2);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(routeLineExpressionData2.getOffset() - d7);
                                stop.color(lineStartColor);
                            }
                        });
                    }
                }
                interpolatorBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpressionSoftGradient$1$3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Expression.ExpressionBuilder) obj2);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(routeLineExpressionData2.getOffset());
                        stop.color(routeLineExpressionData2.getSegmentColor());
                    }
                });
            } else if (routeLineExpressionData2.getOffset() < 1.0d) {
                final double offset = routeLineExpressionData2.getOffset() - softGradientStopGap;
                int i9 = i7 - 1;
                if (offset <= ((RouteLineExpressionData) filteredRouteLineExpressionData$libnavui_maps_release.get(i9)).getOffset()) {
                    offset = ((RouteLineExpressionData) filteredRouteLineExpressionData$libnavui_maps_release.get(i9)).getOffset() + 1.0E-11d;
                }
                interpolatorBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpressionSoftGradient$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Expression.ExpressionBuilder) obj2);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(offset);
                        stop.color(filteredRouteLineExpressionData$libnavui_maps_release.get(i7 - 1).getSegmentColor());
                    }
                });
                interpolatorBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getTrafficLineExpressionSoftGradient$1$5
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Expression.ExpressionBuilder) obj2);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(routeLineExpressionData2.getOffset());
                        stop.color(routeLineExpressionData2.getSegmentColor());
                    }
                });
            }
            i7 = i8;
        }
        return interpolatorBuilder.build();
    }

    public final void initializeLayers(@NotNull Style style, @NotNull MapboxRouteLineOptions options) {
        Intrinsics.j(style, "style");
        Intrinsics.j(options, "options");
        String belowLayerIdToUse = getBelowLayerIdToUse(options.getRouteLineBelowLayerId(), style);
        addNewOrReuseSource(style, RouteLayerConstants.WAYPOINT_SOURCE_ID, options.getTolerance(), false, false);
        addNewOrReuseSource(style, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID, options.getTolerance(), true, options.getShareLineGeometrySources());
        addNewOrReuseSource(style, RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID, options.getTolerance(), true, options.getShareLineGeometrySources());
        addNewOrReuseSource(style, RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID, options.getTolerance(), true, options.getShareLineGeometrySources());
        if (!style.styleLayerExists(RouteLayerConstants.BOTTOM_LEVEL_ROUTE_LINE_LAYER_ID)) {
            BackgroundLayer backgroundLayer = new BackgroundLayer(RouteLayerConstants.BOTTOM_LEVEL_ROUTE_LINE_LAYER_ID);
            backgroundLayer.backgroundOpacity(0.0d);
            Unit unit = Unit.f48771a;
            LayerUtils.addPersistentLayer(style, backgroundLayer, new LayerPosition(null, belowLayerIdToUse, null));
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_TRAIL_CASING)) {
            LineLayer lineLayerLineColor = new LineLayer(RouteLayerConstants.LAYER_GROUP_3_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit2 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_TRAIL)) {
            LineLayer lineLayerLineColor2 = new LineLayer(RouteLayerConstants.LAYER_GROUP_3_TRAIL, RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor2, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor2.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit3 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_CASING)) {
            LineLayer lineLayerLineColor3 = new LineLayer(RouteLayerConstants.LAYER_GROUP_3_CASING, RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor3, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor3.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit4 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_MAIN)) {
            LineLayer lineLayerLineColor4 = new LineLayer(RouteLayerConstants.LAYER_GROUP_3_MAIN, RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor4, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor4.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit5 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_TRAFFIC)) {
            LineLayer lineLayerLineColor5 = new LineLayer(RouteLayerConstants.LAYER_GROUP_3_TRAFFIC, RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteTrafficLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor5, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor5.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit6 = Unit.f48771a;
        }
        if (options.getDisplayRestrictedRoadSections() && !style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_RESTRICTED)) {
            LineLayer lineLayerLineCap = new LineLayer(RouteLayerConstants.LAYER_GROUP_3_RESTRICTED, RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID).lineWidth(options.getResourceProvider().getRestrictedRoadLineWidth()).lineJoin(LineJoin.ROUND).lineOpacity(options.getResourceProvider().getRestrictedRoadOpacity()).lineColor(options.getResourceProvider().getRouteLineColorResources().getRestrictedRoadColor()).lineDasharray(options.getResourceProvider().getRestrictedRoadDashArray()).lineCap(LineCap.ROUND);
            LayerUtils.addPersistentLayer(style, lineLayerLineCap, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineCap.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit7 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_TRAIL_CASING)) {
            LineLayer lineLayerLineColor6 = new LineLayer(RouteLayerConstants.LAYER_GROUP_2_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor6, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor6.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit8 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_TRAIL)) {
            LineLayer lineLayerLineColor7 = new LineLayer(RouteLayerConstants.LAYER_GROUP_2_TRAIL, RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor7, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor7.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit9 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_CASING)) {
            LineLayer lineLayerLineColor8 = new LineLayer(RouteLayerConstants.LAYER_GROUP_2_CASING, RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor8, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor8.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit10 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_MAIN)) {
            LineLayer lineLayerLineColor9 = new LineLayer(RouteLayerConstants.LAYER_GROUP_2_MAIN, RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor9, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor9.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit11 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_TRAFFIC)) {
            LineLayer lineLayerLineColor10 = new LineLayer(RouteLayerConstants.LAYER_GROUP_2_TRAFFIC, RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteTrafficLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor10, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor10.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit12 = Unit.f48771a;
        }
        if (options.getDisplayRestrictedRoadSections() && !style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_RESTRICTED)) {
            LineLayer lineLayerLineCap2 = new LineLayer(RouteLayerConstants.LAYER_GROUP_2_RESTRICTED, RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID).lineWidth(options.getResourceProvider().getRestrictedRoadLineWidth()).lineJoin(LineJoin.ROUND).lineOpacity(options.getResourceProvider().getRestrictedRoadOpacity()).lineColor(options.getResourceProvider().getRouteLineColorResources().getRestrictedRoadColor()).lineDasharray(options.getResourceProvider().getRestrictedRoadDashArray()).lineCap(LineCap.ROUND);
            LayerUtils.addPersistentLayer(style, lineLayerLineCap2, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineCap2.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit13 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_TRAIL_CASING)) {
            LineLayer lineLayerLineColor11 = new LineLayer(RouteLayerConstants.LAYER_GROUP_1_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor11, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor11.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit14 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_TRAIL)) {
            LineLayer lineLayerLineColor12 = new LineLayer(RouteLayerConstants.LAYER_GROUP_1_TRAIL, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor12, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor12.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit15 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_CASING)) {
            LineLayer lineLayerLineColor13 = new LineLayer(RouteLayerConstants.LAYER_GROUP_1_CASING, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor13, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor13.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit16 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_MAIN)) {
            LineLayer lineLayerLineColor14 = new LineLayer(RouteLayerConstants.LAYER_GROUP_1_MAIN, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor14, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor14.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit17 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_TRAFFIC)) {
            LineLayer lineLayerLineColor15 = new LineLayer(RouteLayerConstants.LAYER_GROUP_1_TRAFFIC, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteTrafficLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor15, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor15.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit18 = Unit.f48771a;
        }
        if (options.getDisplayRestrictedRoadSections() && !style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_RESTRICTED)) {
            LineLayer lineLayerLineCap3 = new LineLayer(RouteLayerConstants.LAYER_GROUP_1_RESTRICTED, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineWidth(options.getResourceProvider().getRestrictedRoadLineWidth()).lineJoin(LineJoin.ROUND).lineOpacity(options.getResourceProvider().getRestrictedRoadOpacity()).lineColor(options.getResourceProvider().getRouteLineColorResources().getRestrictedRoadColor()).lineDasharray(options.getResourceProvider().getRestrictedRoadDashArray()).lineCap(LineCap.ROUND);
            LayerUtils.addPersistentLayer(style, lineLayerLineCap3, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineCap3.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit19 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING)) {
            LineLayer lineLayerLineColor16 = new LineLayer(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor16, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor16.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit20 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_TRAIL)) {
            LineLayer lineLayerLineColor17 = new LineLayer(RouteLayerConstants.MASKING_LAYER_TRAIL, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor17, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor17.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit21 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_CASING)) {
            LineLayer lineLayerLineColor18 = new LineLayer(RouteLayerConstants.MASKING_LAYER_CASING, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteCasingLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor18, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor18.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit22 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_MAIN)) {
            LineLayer lineLayerLineColor19 = new LineLayer(RouteLayerConstants.MASKING_LAYER_MAIN, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor19, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor19.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit23 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_TRAFFIC)) {
            LineLayer lineLayerLineColor20 = new LineLayer(RouteLayerConstants.MASKING_LAYER_TRAFFIC, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineCap(LineCap.ROUND).lineJoin(LineJoin.ROUND).lineWidth(options.getResourceProvider().getRouteTrafficLineScaleExpression()).lineColor(-7829368);
            LayerUtils.addPersistentLayer(style, lineLayerLineColor20, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineColor20.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit24 = Unit.f48771a;
        }
        if (options.getDisplayRestrictedRoadSections() && !style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_RESTRICTED)) {
            LineLayer lineLayerLineCap4 = new LineLayer(RouteLayerConstants.MASKING_LAYER_RESTRICTED, RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID).lineWidth(options.getResourceProvider().getRestrictedRoadLineWidth()).lineJoin(LineJoin.ROUND).lineOpacity(options.getResourceProvider().getRestrictedRoadOpacity()).lineColor(options.getResourceProvider().getRouteLineColorResources().getRestrictedRoadColor()).lineDasharray(options.getResourceProvider().getRestrictedRoadDashArray()).lineCap(LineCap.ROUND);
            LayerUtils.addPersistentLayer(style, lineLayerLineCap4, new LayerPosition(null, belowLayerIdToUse, null));
            MapboxRouteLineUtilsKt.layerLineDepthOcclusionFactor(style, lineLayerLineCap4.getLayerId(), options.getLineDepthOcclusionFactor());
            Unit unit25 = Unit.f48771a;
        }
        if (!style.styleLayerExists(RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID)) {
            BackgroundLayer backgroundLayer2 = new BackgroundLayer(RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID);
            backgroundLayer2.backgroundOpacity(0.0d);
            Unit unit26 = Unit.f48771a;
            LayerUtils.addPersistentLayer(style, backgroundLayer2, new LayerPosition(null, belowLayerIdToUse, null));
        }
        if (!style.hasStyleImage(RouteLayerConstants.ORIGIN_MARKER_NAME)) {
            style.addImage(RouteLayerConstants.ORIGIN_MARKER_NAME, DrawableExKt.getBitmap(options.getOriginIcon()));
        }
        if (!style.hasStyleImage(RouteLayerConstants.DESTINATION_MARKER_NAME)) {
            style.addImage(RouteLayerConstants.DESTINATION_MARKER_NAME, DrawableExKt.getBitmap(options.getDestinationIcon()));
        }
        if (style.styleLayerExists(RouteLayerConstants.WAYPOINT_LAYER_ID)) {
            return;
        }
        LayerUtils.addPersistentLayer(style, new SymbolLayer(RouteLayerConstants.WAYPOINT_LAYER_ID, RouteLayerConstants.WAYPOINT_SOURCE_ID).iconOffset(options.getWaypointLayerIconOffset()).iconAnchor(options.getWaypointLayerIconAnchor()).iconImage(ExpressionDslKt.match(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.29
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder match) {
                Intrinsics.j(match, "$this$match");
                match.toString(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.29.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder toString) {
                        Intrinsics.j(toString, "$this$toString");
                        toString.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.29.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                                Intrinsics.j(get, "$this$get");
                                get.literal(RouteLayerConstants.WAYPOINT_PROPERTY_KEY);
                            }
                        });
                    }
                });
                match.literal("origin");
                match.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.29.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(RouteLayerConstants.ORIGIN_MARKER_NAME);
                    }
                });
                match.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.29.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(RouteLayerConstants.DESTINATION_MARKER_NAME);
                    }
                });
            }
        })).iconSize(ExpressionDslKt.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.30
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.InterpolatorBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                Intrinsics.j(interpolate, "$this$interpolate");
                interpolate.exponential(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.30.1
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
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.30.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(0.0d);
                        stop.literal(0.6d);
                    }
                });
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.30.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(10.0d);
                        stop.literal(0.8d);
                    }
                });
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.30.4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(12.0d);
                        stop.literal(1.3d);
                    }
                });
                interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils.initializeLayers.30.5
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(22.0d);
                        stop.literal(2.8d);
                    }
                });
            }
        })).iconPitchAlignment(options.getIconPitchAlignment()).iconAllowOverlap(true).iconIgnorePlacement(true).iconKeepUpright(true), new LayerPosition(null, belowLayerIdToUse, null));
    }

    public final boolean layersAreInitialized$libnavui_maps_release(@NotNull Style style, @NotNull MapboxRouteLineOptions options) {
        Intrinsics.j(style, "style");
        Intrinsics.j(options, "options");
        return style.styleSourceExists(RouteLayerConstants.LAYER_GROUP_1_SOURCE_ID) && style.styleSourceExists(RouteLayerConstants.LAYER_GROUP_2_SOURCE_ID) && style.styleSourceExists(RouteLayerConstants.LAYER_GROUP_3_SOURCE_ID) && style.styleLayerExists(RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID) && style.styleLayerExists(RouteLayerConstants.BOTTOM_LEVEL_ROUTE_LINE_LAYER_ID) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_TRAIL_CASING) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_TRAIL) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_CASING) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_MAIN) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_TRAFFIC) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_TRAIL_CASING) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_TRAIL) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_CASING) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_MAIN) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_TRAFFIC) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_TRAIL_CASING) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_TRAIL) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_CASING) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_MAIN) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_TRAFFIC) && style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING) && style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_TRAIL) && style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_CASING) && style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_MAIN) && style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_TRAFFIC) && (!options.getDisplayRestrictedRoadSections() || (style.styleLayerExists(RouteLayerConstants.MASKING_LAYER_RESTRICTED) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_1_RESTRICTED) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_2_RESTRICTED) && style.styleLayerExists(RouteLayerConstants.LAYER_GROUP_3_RESTRICTED)));
    }

    public final void removeLayers$libnavui_maps_release(@NotNull Style style) {
        Intrinsics.j(style, "style");
        style.removeStyleLayer(RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID);
        style.removeStyleLayer(RouteLayerConstants.BOTTOM_LEVEL_ROUTE_LINE_LAYER_ID);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_1_TRAIL_CASING);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_1_TRAIL);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_1_CASING);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_1_MAIN);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_1_TRAFFIC);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_1_RESTRICTED);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_2_TRAIL_CASING);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_2_TRAIL);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_2_CASING);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_2_MAIN);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_2_TRAFFIC);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_2_RESTRICTED);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_3_TRAIL_CASING);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_3_TRAIL);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_3_CASING);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_3_MAIN);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_3_TRAFFIC);
        style.removeStyleLayer(RouteLayerConstants.LAYER_GROUP_3_RESTRICTED);
        style.removeStyleLayer(RouteLayerConstants.MASKING_LAYER_TRAIL_CASING);
        style.removeStyleLayer(RouteLayerConstants.MASKING_LAYER_TRAIL);
        style.removeStyleLayer(RouteLayerConstants.MASKING_LAYER_CASING);
        style.removeStyleLayer(RouteLayerConstants.MASKING_LAYER_MAIN);
        style.removeStyleLayer(RouteLayerConstants.MASKING_LAYER_TRAFFIC);
        style.removeStyleLayer(RouteLayerConstants.MASKING_LAYER_RESTRICTED);
        style.removeStyleLayer(RouteLayerConstants.WAYPOINT_LAYER_ID);
        style.removeStyleImage(RouteLayerConstants.ORIGIN_MARKER_NAME);
        style.removeStyleImage(RouteLayerConstants.DESTINATION_MARKER_NAME);
    }

    @NotNull
    public final String resolveNumericToValue$libnavui_maps_release(@Nullable Integer congestionValue, @NotNull RouteLineColorResources routeLineColorResources) {
        Intrinsics.j(routeLineColorResources, "routeLineColorResources");
        IntRange lowCongestionRange = routeLineColorResources.getLowCongestionRange();
        if (congestionValue != null && lowCongestionRange.r(congestionValue.intValue())) {
            return "low";
        }
        IntRange heavyCongestionRange = routeLineColorResources.getHeavyCongestionRange();
        if (congestionValue != null && heavyCongestionRange.r(congestionValue.intValue())) {
            return RouteLayerConstants.HEAVY_CONGESTION_VALUE;
        }
        IntRange severeCongestionRange = routeLineColorResources.getSevereCongestionRange();
        if (congestionValue == null || !severeCongestionRange.r(congestionValue.intValue())) {
            return (congestionValue == null || !routeLineColorResources.getModerateCongestionRange().r(congestionValue.intValue())) ? "unknown" : RouteLayerConstants.MODERATE_CONGESTION_VALUE;
        }
        return RouteLayerConstants.SEVERE_CONGESTION_VALUE;
    }

    public final void trimRouteDataCacheToSize$libnavui_maps_release(int size) {
        getExtractRouteDataCache$libnavui_maps_release().trimToSize(size);
        getGranularDistancesCache().trimToSize(size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RouteFeatureData generateFeatureCollection(NavigationRouteLine route) {
        return (RouteFeatureData) generateRouteFeatureData.invoke(route.getRoute(), route.getIdentifier());
    }

    @NotNull
    public final Expression getRouteLineExpression$libnavui_maps_release(final double offset, int traveledColor, final int lineBaseColor) {
        Expression.ExpressionBuilder expressionBuilder = new Expression.ExpressionBuilder("step");
        expressionBuilder.lineProgress();
        expressionBuilder.color(traveledColor);
        expressionBuilder.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils$getRouteLineExpression$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                Intrinsics.j(stop, "$this$stop");
                stop.literal(offset);
                stop.color(lineBaseColor);
            }
        });
        return expressionBuilder.build();
    }

    @NotNull
    public final Expression getTrafficLineExpression$libnavui_maps_release(double vanishingPointOffset, int lineStartColor, int lineColor, double stopGap, boolean useSoftGradient, @NotNull List<RouteLineExpressionData> segments) {
        Intrinsics.j(segments, "segments");
        if (useSoftGradient) {
            return getTrafficLineExpressionSoftGradient$libnavui_maps_release(vanishingPointOffset, lineStartColor, lineColor, stopGap, segments);
        }
        return getTrafficLineExpression$libnavui_maps_release(vanishingPointOffset, lineStartColor, lineColor, segments);
    }
}
