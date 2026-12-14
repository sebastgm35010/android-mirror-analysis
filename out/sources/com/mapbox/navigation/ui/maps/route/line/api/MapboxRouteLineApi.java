package com.mapbox.navigation.ui.maps.route.line.api;

import android.util.LruCache;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.LoggingLevel;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.base.internal.CoalescingBlockingQueue;
import com.mapbox.navigation.base.internal.utils.DirectionsRouteEx;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.mapbox.navigation.core.routealternatives.AlternativeRouteMetadata;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.model.ClosestRouteValue;
import com.mapbox.navigation.ui.maps.route.line.model.ExtractedRouteRestrictionData;
import com.mapbox.navigation.ui.maps.route.line.model.InactiveRouteColors;
import com.mapbox.navigation.ui.maps.route.line.model.MapboxRouteLineOptions;
import com.mapbox.navigation.ui.maps.route.line.model.NavigationRouteLine;
import com.mapbox.navigation.ui.maps.route.line.model.NavigationRouteLineEx;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLine;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineClearValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineColorResources;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineDynamicData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineError;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineGranularDistances;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineTrimOffset;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineUpdateValue;
import com.mapbox.navigation.ui.maps.route.line.model.RouteNotFound;
import com.mapbox.navigation.ui.maps.route.line.model.RouteSetValue;
import com.mapbox.navigation.ui.maps.route.line.model.VanishingPointState;
import com.mapbox.navigation.ui.maps.route.line.model.VanishingRouteLineExpressions;
import com.mapbox.navigation.ui.maps.util.CacheResultUtils;
import com.mapbox.navigation.utils.internal.AsyncExKt;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 £\u00012\u00020\u0001:\u0002£\u0001B\u0011\u0012\u0006\u0010p\u001a\u00020o¢\u0006\u0006\b¡\u0001\u0010¢\u0001J3\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JE\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!JW\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010(\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J1\u00100\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-H\u0082@ø\u0001\u0000¢\u0006\u0004\b0\u00101J;\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00052\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0$2\u0006\u00102\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u00106J\u001b\u00109\u001a\u00020\t2\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u001b¢\u0006\u0004\b9\u0010:J\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u001bH\u0007¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010>H\u0007¢\u0006\u0004\bA\u0010BJ\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020\"0\u001b¢\u0006\u0004\bC\u0010@J\u000f\u0010D\u001a\u0004\u0018\u00010\"¢\u0006\u0004\bD\u0010EJ7\u0010G\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020F0\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004H\u0007¢\u0006\u0004\bG\u0010HJ5\u0010I\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bI\u0010HJ=\u0010I\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\u0006\u0010(\u001a\u00020\u00112\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bI\u0010JJC\u0010I\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bI\u0010KJK\u0010I\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\u0006\u0010(\u001a\u00020\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bI\u0010LJ5\u0010N\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020M0\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bN\u0010HJC\u0010N\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020M0\u001b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bN\u0010KJK\u0010N\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020M0\u001b2\u0006\u0010(\u001a\u00020\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bN\u0010LJ'\u0010O\u001a\u00020\t2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0\u00050\u0004¢\u0006\u0004\bO\u0010PJ!\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010Q\u001a\u00020\u0015¢\u0006\u0004\bR\u0010SJ'\u0010U\u001a\u00020\t2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020T0\u00050\u0004¢\u0006\u0004\bU\u0010PJ!\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010V\u001a\u00020;¢\u0006\u0004\bW\u0010XJ/\u0010Y\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\u0004\bY\u0010ZJ-\u0010`\u001a\u00020\u00022\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0\u001b2\u0006\u0010]\u001a\u00020;2\u0006\u00102\u001a\u00020\u0011H\u0000¢\u0006\u0004\b^\u0010_J#\u0010`\u001a\u0004\u0018\u00010\u00022\b\u0010a\u001a\u0004\u0018\u00010\"2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b^\u0010bJ/\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\u0004\b\u0013\u0010cJ?\u0010 \u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u00050\u0004¢\u0006\u0004\b \u0010eJ\r\u0010f\u001a\u00020\t¢\u0006\u0004\bf\u00106J\u0017\u0010i\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\bg\u0010hJ\u0017\u0010n\u001a\u00020\t2\u0006\u0010k\u001a\u00020jH\u0000¢\u0006\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010r\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\"0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010uR\u001c\u0010v\u001a\b\u0012\u0004\u0012\u00020[0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020w0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010uR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010{R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u001c0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010uR\u0015\u0010\u007f\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0084\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0080\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010(\u001a\u00020\u00112\u0007\u0010\u0088\u0001\u001a\u00020\u00118\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b(\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u0002070\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u0090\u0001\u001a\u000f\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020;0\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001RY\u0010\u0099\u0001\u001a;\u0012*\u0012(\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u001b\u0012\u0005\u0012\u00030\u0094\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u001b0\u0093\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u001b0\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001RE\u0010\u009d\u0001\u001a(\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u001b\u0012\u0005\u0012\u00030\u0094\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u001b0\u009c\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006¤\u0001"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;", "", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "routeLineOverlayDynamicData", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineError;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineUpdateValue;", "consumer", "", "provideRouteLegUpdate", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "routeProgress", "maskingLayerData", "highlightActiveLeg", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "", "legIndexToHighlight", "showRouteWithLegIndexHighlighted", "(ILcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "Lcom/mapbox/geojson/Point;", "target", "Lcom/mapbox/maps/MapboxMap;", "mapboxMap", "", "padding", "", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteFeatureData;", "featuresData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteNotFound;", "Lcom/mapbox/navigation/ui/maps/route/line/model/ClosestRouteValue;", "findClosestRoute", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/maps/MapboxMap;FLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "newRoutes", "Lkotlin/Function0;", "featureDataProvider", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "alternativeRoutesMetadata", "activeLegIndex", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteSetValue;", "setNewRouteData", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", MapExtensionsKt.ROUTES_SOURCE, "", "vanishingRouteLineEnabled", "alternativeRouteMetadataAvailable", "preWarmRouteCaches", "(Ljava/util/List;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "legIndex", "buildDrawRoutesState", "(Lkotlin/jvm/functions/Function0;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetCaches", "()V", "", "roadClasses", "setRoadClasses", "(Ljava/util/List;)V", "", "getVanishPointOffset", "()D", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getRoutes", "()Ljava/util/List;", "getPrimaryRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getNavigationRoutes", "getPrimaryNavigationRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLine;", "setRoutes", "(Ljava/util/List;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "setNavigationRoutes", "(Ljava/util/List;ILcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "(Ljava/util/List;Ljava/util/List;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "(Ljava/util/List;ILjava/util/List;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "Lcom/mapbox/navigation/ui/maps/route/line/model/NavigationRouteLine;", "setNavigationRouteLines", "getRouteDrawData", "(Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "updateTraveledRouteLine", "(Lcom/mapbox/geojson/Point;)Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineClearValue;", "clearRouteLine", "offset", "setVanishingOffset", "(D)Lcom/mapbox/bindgen/Expected;", "updateWithRouteProgress", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionData;", "segments", "distance", "getRouteLineDynamicDataForMaskingLayers$libnavui_maps_release", "(Ljava/util/List;DI)Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "getRouteLineDynamicDataForMaskingLayers", PlaceTypes.ROUTE, "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigation/base/trip/model/RouteProgress;)Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "(ILcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "resultConsumer", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/maps/MapboxMap;FLcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", "cancel", "updateUpcomingRoutePointIndex$libnavui_maps_release", "(Lcom/mapbox/navigation/base/trip/model/RouteProgress;)V", "updateUpcomingRoutePointIndex", "Lcom/mapbox/navigation/base/trip/model/RouteProgressState;", "routeProgressState", "updateVanishingPointState$libnavui_maps_release", "(Lcom/mapbox/navigation/base/trip/model/RouteProgressState;)V", "updateVanishingPointState", "Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "routeLineOptions", "Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "primaryRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "", "Ljava/util/List;", "routeLineExpressionData", "Lcom/mapbox/navigation/ui/maps/route/line/model/ExtractedRouteRestrictionData;", "restrictedExpressionData", "", "lastIndexUpdateTimeNano", "J", "lastPointUpdateTimeNano", "routeFeatureData", "Lcom/mapbox/navigation/utils/internal/JobControl;", "jobControl", "Lcom/mapbox/navigation/utils/internal/JobControl;", "Lkotlinx/coroutines/sync/b;", "mutex", "Lkotlinx/coroutines/sync/b;", "routeProgressUpdatesJobControl", "Lcom/mapbox/navigation/base/internal/CoalescingBlockingQueue;", "routeProgressUpdatesQueue", "Lcom/mapbox/navigation/base/internal/CoalescingBlockingQueue;", "<set-?>", "I", "getActiveLegIndex$libnavui_maps_release", "()I", "Ljava/util/concurrent/CopyOnWriteArrayList;", "trafficBackfillRoadClasses", "Ljava/util/concurrent/CopyOnWriteArrayList;", "", "alternativesDeviationOffset", "Ljava/util/Map;", "Landroid/util/LruCache;", "Lcom/mapbox/navigation/ui/maps/util/CacheResultUtils$CacheResultKey3;", "Lcom/mapbox/navigation/ui/maps/route/line/model/InactiveRouteColors;", "alternativelyStyleSegmentsNotInLegCache$delegate", "Lkotlin/Lazy;", "getAlternativelyStyleSegmentsNotInLegCache", "()Landroid/util/LruCache;", "alternativelyStyleSegmentsNotInLegCache", "lastLocationPoint", "Lcom/mapbox/geojson/Point;", "Lkotlin/Function3;", "alternativelyStyleSegmentsNotInLeg", "Lkotlin/jvm/functions/Function3;", "getAlternativelyStyleSegmentsNotInLeg$libnavui_maps_release", "()Lkotlin/jvm/functions/Function3;", "<init>", "(Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;)V", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxRouteLineApi {
    private static final int INVALID_ACTIVE_LEG_INDEX = -1;

    @NotNull
    private static final String LOG_CATEGORY = "MapboxRouteLineApi";
    private int activeLegIndex;

    @NotNull
    private final Function3<Integer, List<RouteLineExpressionData>, InactiveRouteColors, List<RouteLineExpressionData>> alternativelyStyleSegmentsNotInLeg;

    /* JADX INFO: renamed from: alternativelyStyleSegmentsNotInLegCache$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy alternativelyStyleSegmentsNotInLegCache;

    @NotNull
    private Map<String, Double> alternativesDeviationOffset;

    @NotNull
    private final JobControl jobControl;
    private long lastIndexUpdateTimeNano;

    @Nullable
    private Point lastLocationPoint;
    private long lastPointUpdateTimeNano;

    @NotNull
    private final kotlinx.coroutines.sync.b mutex;

    @Nullable
    private NavigationRoute primaryRoute;

    @NotNull
    private List<ExtractedRouteRestrictionData> restrictedExpressionData;

    @NotNull
    private final List<RouteFeatureData> routeFeatureData;

    @NotNull
    private List<RouteLineExpressionData> routeLineExpressionData;

    @NotNull
    private final MapboxRouteLineOptions routeLineOptions;

    @NotNull
    private final JobControl routeProgressUpdatesJobControl;

    @NotNull
    private final CoalescingBlockingQueue routeProgressUpdatesQueue;

    @NotNull
    private final List<NavigationRoute> routes;

    @NotNull
    private final CopyOnWriteArrayList<String> trafficBackfillRoadClasses;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi", f = "MapboxRouteLineApi.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {1474, 1618, 1621, 1656, 1668, 1673, 1827}, m = "buildDrawRoutesState", n = {"this", "legIndex", "this", "partitionedRoutes", "primaryRoute", "primaryRouteTrafficLineExpressionDef", "alternateRoute1LineColors", "alternateRoute2LineColors", "alternateRoute1TrafficExpressionDef", "alternateRoute2TrafficExpressionDef", "primaryRouteRestrictedSectionsExpressionDef", "primaryRouteSource", "alternativeRoute1FeatureCollection", "alternativeRoute2FeatureCollection", "legIndex", "vanishingPointOffset", "alternative1PercentageTraveled", "alternative2PercentageTraveled", "this", "partitionedRoutes", "primaryRoute", "alternateRoute1LineColors", "alternateRoute2LineColors", "alternateRoute1TrafficExpressionDef", "alternateRoute2TrafficExpressionDef", "primaryRouteRestrictedSectionsExpressionDef", "primaryRouteSource", "alternativeRoute1FeatureCollection", "alternativeRoute2FeatureCollection", "wayPointsFeatureCollection", "legIndex", "vanishingPointOffset", "alternative1PercentageTraveled", "alternative2PercentageTraveled", "this", "primaryRoute", "alternateRoute1LineColors", "alternateRoute2LineColors", "alternateRoute1TrafficExpressionDef", "alternateRoute2TrafficExpressionDef", "primaryRouteRestrictedSectionsExpressionDef", "primaryRouteSource", "alternativeRoute1FeatureCollection", "alternativeRoute2FeatureCollection", "wayPointsFeatureCollection", "primaryRouteTrafficLineExpressionProducer", "legIndex", "vanishingPointOffset", "alternative1PercentageTraveled", "alternative2PercentageTraveled", "this", "primaryRoute", "alternateRoute1LineColors", "alternateRoute2LineColors", "alternateRoute2TrafficExpressionDef", "primaryRouteRestrictedSectionsExpressionDef", "primaryRouteSource", "alternativeRoute1FeatureCollection", "alternativeRoute2FeatureCollection", "wayPointsFeatureCollection", "primaryRouteTrafficLineExpressionProducer", "legIndex", "vanishingPointOffset", "alternative1PercentageTraveled", "alternative2PercentageTraveled", "this", "primaryRoute", "alternateRoute1LineColors", "alternateRoute2LineColors", "primaryRouteRestrictedSectionsExpressionDef", "primaryRouteSource", "alternativeRoute1FeatureCollection", "alternativeRoute2FeatureCollection", "wayPointsFeatureCollection", "primaryRouteTrafficLineExpressionProducer", "alternateRoute1TrafficExpressionProducer", "legIndex", "vanishingPointOffset", "alternative1PercentageTraveled", "alternative2PercentageTraveled", "this", "primaryRoute", "primaryRouteSource", "alternativeRoute1FeatureCollection", "alternativeRoute2FeatureCollection", "wayPointsFeatureCollection", "primaryRouteTrafficLineExpressionProducer", "alternateRoute1TrafficExpressionProducer", "alternateRoute2TrafficExpressionProducer", "primaryRouteBaseExpressionProducer", "primaryRouteCasingExpressionProducer", "primaryRouteTrailExpressionProducer", "primaryRouteTrailCasingExpressionProducer", "alternateRoute1BaseExpressionProducer", "alternateRoute1CasingExpressionProducer", "alternateRoute1TrailExpressionProducer", "alternateRoute1TrailCasingExpressionProducer", "alternateRoute1RestrictedSectionsExpressionProducer", "alternateRoute2BaseExpressionProducer", "alternateRoute2CasingExpressionProducer", "alternateRoute2TrailExpressionProducer", "alternateRoute2TrailCasingExpressionProducer", "alternateRoute2RestrictedSectionsExpressionProducer", "legIndex", "vanishingPointOffset", "alternative1PercentageTraveled", "alternative2PercentageTraveled"}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "D$0", "D$1", "D$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "D$0", "D$1", "D$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "D$0", "D$1", "D$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "D$0", "D$1", "D$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "D$0", "D$1", "D$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "I$0", "D$0", "D$1", "D$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        double D$1;
        double D$2;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxRouteLineApi.this.buildDrawRoutesState(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$clearRouteLine$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$clearRouteLine$1", f = "MapboxRouteLineApi.kt", i = {0}, l = {1936}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C08031 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<RouteLineError, RouteLineClearValue>> $consumer;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08031(MapboxNavigationConsumer<Expected<RouteLineError, RouteLineClearValue>> mapboxNavigationConsumer, Continuation<? super C08031> continuation) {
            super(2, continuation);
            this.$consumer = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxRouteLineApi.this.new C08031(this.$consumer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlinx.coroutines.sync.b bVar;
            MapboxRouteLineApi mapboxRouteLineApi;
            MapboxNavigationConsumer<Expected<RouteLineError, RouteLineClearValue>> mapboxNavigationConsumer;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                bVar = MapboxRouteLineApi.this.mutex;
                mapboxRouteLineApi = MapboxRouteLineApi.this;
                MapboxNavigationConsumer<Expected<RouteLineError, RouteLineClearValue>> mapboxNavigationConsumer2 = this.$consumer;
                this.L$0 = bVar;
                this.L$1 = mapboxRouteLineApi;
                this.L$2 = mapboxNavigationConsumer2;
                this.label = 1;
                if (bVar.b(null, this) == objC) {
                    return objC;
                }
                mapboxNavigationConsumer = mapboxNavigationConsumer2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mapboxNavigationConsumer = (MapboxNavigationConsumer) this.L$2;
                mapboxRouteLineApi = (MapboxRouteLineApi) this.L$1;
                bVar = (kotlinx.coroutines.sync.b) this.L$0;
                ResultKt.b(obj);
            }
            try {
                mapboxRouteLineApi.lastLocationPoint = null;
                VanishingRouteLine vanishingRouteLine = mapboxRouteLineApi.routeLineOptions.getVanishingRouteLine();
                if (vanishingRouteLine != null) {
                    vanishingRouteLine.setVanishPointOffset(0.0d);
                }
                mapboxRouteLineApi.activeLegIndex = -1;
                mapboxRouteLineApi.routes.clear();
                mapboxRouteLineApi.routeFeatureData.clear();
                mapboxRouteLineApi.routeLineExpressionData = kotlin.collections.f.k();
                mapboxRouteLineApi.resetCaches();
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(listOf())");
                List listN = kotlin.collections.f.n(FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k()), FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k()));
                FeatureCollection featureCollectionFromFeatures2 = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                Intrinsics.i(featureCollectionFromFeatures2, "fromFeatures(listOf())");
                Expected<RouteLineError, RouteLineClearValue> expectedCreateValue = ExpectedFactory.createValue(new RouteLineClearValue(featureCollectionFromFeatures, listN, featureCollectionFromFeatures2));
                Intrinsics.i(expectedCreateValue, "createValue(\n           …  )\n                    )");
                mapboxNavigationConsumer.accept(expectedCreateValue);
                Unit unit = Unit.f48771a;
                return Unit.f48771a;
            } finally {
                bVar.c(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08031) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$findClosestRoute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$findClosestRoute$1", f = "MapboxRouteLineApi.kt", i = {0, 0, 1, 2, 2, 2}, l = {1936, 1306, 1947}, m = "invokeSuspend", n = {"featuresDataCopy", "$this$withLock_u24default$iv", "featuresDataCopy", "featuresDataCopy", "state", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2"})
    static final class C08041 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxMap $mapboxMap;
        final /* synthetic */ float $padding;
        final /* synthetic */ MapboxNavigationConsumer<Expected<RouteNotFound, ClosestRouteValue>> $resultConsumer;
        final /* synthetic */ Point $target;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ MapboxRouteLineApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08041(MapboxMap mapboxMap, MapboxNavigationConsumer<Expected<RouteNotFound, ClosestRouteValue>> mapboxNavigationConsumer, MapboxRouteLineApi mapboxRouteLineApi, Point point, float f7, Continuation<? super C08041> continuation) {
            super(2, continuation);
            this.$mapboxMap = mapboxMap;
            this.$resultConsumer = mapboxNavigationConsumer;
            this.this$0 = mapboxRouteLineApi;
            this.$target = point;
            this.$padding = f7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08041(this.$mapboxMap, this.$resultConsumer, this.this$0, this.$target, this.$padding, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00da A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00db  */
        /* JADX WARN: Code duplicated, block: B:31:0x00f6 A[Catch: all -> 0x0108, LOOP:0: B:29:0x00f0->B:31:0x00f6, LOOP_END, TryCatch #0 {all -> 0x0108, blocks: (B:28:0x00dd, B:29:0x00f0, B:31:0x00f6, B:34:0x010a, B:35:0x011d, B:37:0x0123, B:38:0x0135, B:40:0x013b, B:42:0x0152, B:41:0x013f), top: B:51:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:37:0x0123 A[Catch: all -> 0x0108, LOOP:1: B:35:0x011d->B:37:0x0123, LOOP_END, TryCatch #0 {all -> 0x0108, blocks: (B:28:0x00dd, B:29:0x00f0, B:31:0x00f6, B:34:0x010a, B:35:0x011d, B:37:0x0123, B:38:0x0135, B:40:0x013b, B:42:0x0152, B:41:0x013f), top: B:51:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:40:0x013b A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:28:0x00dd, B:29:0x00f0, B:31:0x00f6, B:34:0x010a, B:35:0x011d, B:37:0x0123, B:38:0x0135, B:40:0x013b, B:42:0x0152, B:41:0x013f), top: B:51:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:41:0x013f A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:28:0x00dd, B:29:0x00f0, B:31:0x00f6, B:34:0x010a, B:35:0x011d, B:37:0x0123, B:38:0x0135, B:40:0x013b, B:42:0x0152, B:41:0x013f), top: B:51:0x00dd }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Ref.ObjectRef objectRef;
            MapboxRouteLineApi mapboxRouteLineApi;
            kotlinx.coroutines.sync.b bVar;
            Ref.ObjectRef objectRef2;
            Expected<RouteNotFound, ClosestRouteValue> expected;
            kotlinx.coroutines.sync.b bVar2;
            MapboxRouteLineApi mapboxRouteLineApi2;
            MapboxNavigationConsumer<Expected<RouteNotFound, ClosestRouteValue>> mapboxNavigationConsumer;
            kotlinx.coroutines.sync.b bVar3;
            MapboxNavigationConsumer<Expected<RouteNotFound, ClosestRouteValue>> mapboxNavigationConsumer2;
            ArrayList arrayList;
            Iterator it;
            ArrayList arrayList2;
            Iterator it2;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    if (this.$mapboxMap.getIsMapValid()) {
                        objectRef = new Ref.ObjectRef();
                        kotlinx.coroutines.sync.b bVar4 = this.this$0.mutex;
                        mapboxRouteLineApi = this.this$0;
                        this.L$0 = objectRef;
                        this.L$1 = bVar4;
                        this.L$2 = mapboxRouteLineApi;
                        this.label = 1;
                        if (bVar4.b(null, this) == objC) {
                            return objC;
                        }
                        bVar = bVar4;
                    } else {
                        MapboxNavigationConsumer<Expected<RouteNotFound, ClosestRouteValue>> mapboxNavigationConsumer3 = this.$resultConsumer;
                        Expected<RouteNotFound, ClosestRouteValue> expectedCreateError = ExpectedFactory.createError(new RouteNotFound("MapboxMap instance is invalid", null));
                        Intrinsics.i(expectedCreateError, "createError(\n           …ll)\n                    )");
                        mapboxNavigationConsumer3.accept(expectedCreateError);
                    }
                    return Unit.f48771a;
                }
                if (i7 == 1) {
                    mapboxRouteLineApi = (MapboxRouteLineApi) this.L$2;
                    bVar = (kotlinx.coroutines.sync.b) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.b(obj);
                } else if (i7 == 2) {
                    Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$0;
                    ResultKt.b(obj);
                    objectRef2 = objectRef3;
                    expected = (Expected) obj;
                    bVar2 = this.this$0.mutex;
                    mapboxRouteLineApi2 = this.this$0;
                    mapboxNavigationConsumer = this.$resultConsumer;
                    this.L$0 = objectRef2;
                    this.L$1 = expected;
                    this.L$2 = bVar2;
                    this.L$3 = mapboxRouteLineApi2;
                    this.L$4 = mapboxNavigationConsumer;
                    this.label = 3;
                    if (bVar2.b(null, this) == objC) {
                        return objC;
                    }
                    bVar3 = bVar2;
                    mapboxNavigationConsumer2 = mapboxNavigationConsumer;
                } else {
                    if (i7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mapboxNavigationConsumer2 = (MapboxNavigationConsumer) this.L$4;
                    mapboxRouteLineApi2 = (MapboxRouteLineApi) this.L$3;
                    bVar3 = (kotlinx.coroutines.sync.b) this.L$2;
                    expected = (Expected) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.b(obj);
                }
                try {
                    Iterable iterable = (Iterable) objectRef2.f49119b;
                    arrayList = new ArrayList(kotlin.collections.g.v(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RouteFeatureData) it.next()).getRoute().getId());
                    }
                    List list = mapboxRouteLineApi2.routeFeatureData;
                    arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((RouteFeatureData) it2.next()).getRoute().getId());
                    }
                    if (Intrinsics.e(arrayList, arrayList2)) {
                        mapboxNavigationConsumer2.accept(expected);
                    } else {
                        Expected<RouteNotFound, ClosestRouteValue> expectedCreateError2 = ExpectedFactory.createError(new RouteNotFound("Routes have changed", null));
                        Intrinsics.i(expectedCreateError2, "createError(\n           …                        )");
                        mapboxNavigationConsumer2.accept(expectedCreateError2);
                    }
                    Unit unit = Unit.f48771a;
                    return Unit.f48771a;
                } finally {
                    bVar3.c(null);
                }
                objectRef.f49119b = CollectionsKt___CollectionsKt.S0(mapboxRouteLineApi.routeFeatureData);
                Unit unit2 = Unit.f48771a;
                bVar.c(null);
                MapboxRouteLineApi mapboxRouteLineApi3 = this.this$0;
                Point point = this.$target;
                MapboxMap mapboxMap = this.$mapboxMap;
                float f7 = this.$padding;
                List list2 = (List) objectRef.f49119b;
                this.L$0 = objectRef;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                obj = mapboxRouteLineApi3.findClosestRoute(point, mapboxMap, f7, list2, this);
                if (obj == objC) {
                    return objC;
                }
                objectRef2 = objectRef;
                expected = (Expected) obj;
                bVar2 = this.this$0.mutex;
                mapboxRouteLineApi2 = this.this$0;
                mapboxNavigationConsumer = this.$resultConsumer;
                this.L$0 = objectRef2;
                this.L$1 = expected;
                this.L$2 = bVar2;
                this.L$3 = mapboxRouteLineApi2;
                this.L$4 = mapboxNavigationConsumer;
                this.label = 3;
                if (bVar2.b(null, this) == objC) {
                    return objC;
                }
                bVar3 = bVar2;
                mapboxNavigationConsumer2 = mapboxNavigationConsumer;
                Iterable iterable2 = (Iterable) objectRef2.f49119b;
                arrayList = new ArrayList(kotlin.collections.g.v(iterable2, 10));
                it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RouteFeatureData) it.next()).getRoute().getId());
                }
                List list3 = mapboxRouteLineApi2.routeFeatureData;
                arrayList2 = new ArrayList(kotlin.collections.g.v(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((RouteFeatureData) it2.next()).getRoute().getId());
                }
                if (Intrinsics.e(arrayList, arrayList2)) {
                    mapboxNavigationConsumer2.accept(expected);
                } else {
                    Expected<RouteNotFound, ClosestRouteValue> expectedCreateError3 = ExpectedFactory.createError(new RouteNotFound("Routes have changed", null));
                    Intrinsics.i(expectedCreateError3, "createError(\n           …                        )");
                    mapboxNavigationConsumer2.accept(expectedCreateError3);
                }
                Unit unit3 = Unit.f48771a;
                return Unit.f48771a;
            } catch (Throwable th) {
                bVar.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08041) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$findClosestRoute$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi", f = "MapboxRouteLineApi.kt", i = {0}, l = {1365}, m = "findClosestRoute", n = {"routesAndFeatures"}, s = {"L$0"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxRouteLineApi.this.findClosestRoute(null, null, 0.0f, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$getRouteDrawData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$getRouteDrawData$1", f = "MapboxRouteLineApi.kt", i = {0, 1}, l = {1936, 516}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C08051 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> $consumer;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08051(MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer, Continuation<? super C08051> continuation) {
            super(2, continuation);
            this.$consumer = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxRouteLineApi.this.new C08051(this.$consumer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlinx.coroutines.sync.b bVar;
            MapboxRouteLineApi mapboxRouteLineApi;
            MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer;
            kotlinx.coroutines.sync.b bVar2;
            Throwable th;
            MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer2;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    bVar = MapboxRouteLineApi.this.mutex;
                    MapboxRouteLineApi mapboxRouteLineApi2 = MapboxRouteLineApi.this;
                    MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer3 = this.$consumer;
                    this.L$0 = bVar;
                    this.L$1 = mapboxRouteLineApi2;
                    this.L$2 = mapboxNavigationConsumer3;
                    this.label = 1;
                    if (bVar.b(null, this) == objC) {
                        return objC;
                    }
                    mapboxRouteLineApi = mapboxRouteLineApi2;
                    mapboxNavigationConsumer = mapboxNavigationConsumer3;
                } else {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mapboxNavigationConsumer2 = (MapboxNavigationConsumer) this.L$1;
                        bVar2 = (kotlinx.coroutines.sync.b) this.L$0;
                        try {
                            ResultKt.b(obj);
                            mapboxNavigationConsumer2.accept((Expected) obj);
                            Unit unit = Unit.f48771a;
                            bVar2.c(null);
                            return Unit.f48771a;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar2.c(null);
                            throw th;
                        }
                    }
                    mapboxNavigationConsumer = (MapboxNavigationConsumer) this.L$2;
                    mapboxRouteLineApi = (MapboxRouteLineApi) this.L$1;
                    kotlinx.coroutines.sync.b bVar3 = (kotlinx.coroutines.sync.b) this.L$0;
                    ResultKt.b(obj);
                    bVar = bVar3;
                }
                Function0<List<RouteFeatureData>> routeFeatureDataProvider = MapboxRouteLineUtils.INSTANCE.getRouteFeatureDataProvider(mapboxRouteLineApi.routes);
                int activeLegIndex = mapboxRouteLineApi.getActiveLegIndex();
                this.L$0 = bVar;
                this.L$1 = mapboxNavigationConsumer;
                this.L$2 = null;
                this.label = 2;
                Object objBuildDrawRoutesState = mapboxRouteLineApi.buildDrawRoutesState(routeFeatureDataProvider, activeLegIndex, this);
                if (objBuildDrawRoutesState == objC) {
                    return objC;
                }
                mapboxNavigationConsumer2 = mapboxNavigationConsumer;
                bVar2 = bVar;
                obj = objBuildDrawRoutesState;
                mapboxNavigationConsumer2.accept((Expected) obj);
                Unit unit2 = Unit.f48771a;
                bVar2.c(null);
                return Unit.f48771a;
            } catch (Throwable th3) {
                bVar2 = bVar;
                th = th3;
                bVar2.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08051) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$preWarmRouteCaches$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi", f = "MapboxRouteLineApi.kt", i = {0, 0}, l = {1447}, m = "preWarmRouteCaches", n = {"this", MapExtensionsKt.ROUTES_SOURCE}, s = {"L$0", "L$1"})
    static final class C08061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08061(Continuation<? super C08061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxRouteLineApi.this.preWarmRouteCaches(null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$preWarmRouteCaches$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$preWarmRouteCaches$2", f = "MapboxRouteLineApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08072 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $alternativeRouteMetadataAvailable;
        final /* synthetic */ List<NavigationRoute> $routes;
        final /* synthetic */ boolean $vanishingRouteLineEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08072(boolean z6, List<NavigationRoute> list, boolean z7, Continuation<? super C08072> continuation) {
            super(2, continuation);
            this.$vanishingRouteLineEnabled = z6;
            this.$routes = list;
            this.$alternativeRouteMetadataAvailable = z7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08072(this.$vanishingRouteLineEnabled, this.$routes, this.$alternativeRouteMetadataAvailable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (this.$vanishingRouteLineEnabled) {
                MapboxRouteLineUtils.INSTANCE.getGranularDistancesProvider$libnavui_maps_release().invoke(CollectionsKt___CollectionsKt.g0(this.$routes));
            }
            if (this.$alternativeRouteMetadataAvailable) {
                Iterator it = CollectionsKt___CollectionsKt.a0(this.$routes, 1).iterator();
                while (it.hasNext()) {
                    MapboxRouteLineUtils.INSTANCE.getGranularDistancesProvider$libnavui_maps_release().invoke((NavigationRoute) it.next());
                }
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08072) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setNavigationRouteLines$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setNavigationRouteLines$1", f = "MapboxRouteLineApi.kt", i = {0, 1}, l = {1936, 492}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C08081 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $activeLegIndex;
        final /* synthetic */ List<AlternativeRouteMetadata> $alternativeRoutesMetadata;
        final /* synthetic */ MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> $consumer;
        final /* synthetic */ List<NavigationRouteLine> $newRoutes;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08081(List<NavigationRouteLine> list, List<AlternativeRouteMetadata> list2, int i7, MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer, Continuation<? super C08081> continuation) {
            super(2, continuation);
            this.$newRoutes = list;
            this.$alternativeRoutesMetadata = list2;
            this.$activeLegIndex = i7;
            this.$consumer = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxRouteLineApi.this.new C08081(this.$newRoutes, this.$alternativeRoutesMetadata, this.$activeLegIndex, this.$consumer, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.sync.b] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5, types: [kotlinx.coroutines.sync.b] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            List<NavigationRouteLine> list;
            MapboxRouteLineApi mapboxRouteLineApi;
            List<AlternativeRouteMetadata> list2;
            int i7;
            MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer;
            kotlinx.coroutines.sync.b bVar;
            MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer2;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            ?? r6 = this.label;
            try {
                if (r6 != 0) {
                    if (r6 == 1) {
                        int i8 = this.I$0;
                        mapboxNavigationConsumer = (MapboxNavigationConsumer) this.L$4;
                        list2 = (List) this.L$3;
                        mapboxRouteLineApi = (MapboxRouteLineApi) this.L$2;
                        list = (List) this.L$1;
                        kotlinx.coroutines.sync.b bVar2 = (kotlinx.coroutines.sync.b) this.L$0;
                        ResultKt.b(obj);
                        i7 = i8;
                        bVar = bVar2;
                    } else {
                        if (r6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mapboxNavigationConsumer2 = (MapboxNavigationConsumer) this.L$1;
                        kotlinx.coroutines.sync.b bVar3 = (kotlinx.coroutines.sync.b) this.L$0;
                        ResultKt.b(obj);
                        r6 = bVar3;
                    }
                    mapboxNavigationConsumer2.accept((Expected) obj);
                    Unit unit = Unit.f48771a;
                    r6.c(null);
                    return Unit.f48771a;
                }
                ResultKt.b(obj);
                kotlinx.coroutines.sync.b bVar4 = MapboxRouteLineApi.this.mutex;
                list = this.$newRoutes;
                mapboxRouteLineApi = MapboxRouteLineApi.this;
                list2 = this.$alternativeRoutesMetadata;
                int i9 = this.$activeLegIndex;
                MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> mapboxNavigationConsumer3 = this.$consumer;
                this.L$0 = bVar4;
                this.L$1 = list;
                this.L$2 = mapboxRouteLineApi;
                this.L$3 = list2;
                this.L$4 = mapboxNavigationConsumer3;
                this.I$0 = i9;
                this.label = 1;
                if (bVar4.b(null, this) == objC) {
                    return objC;
                }
                i7 = i9;
                mapboxNavigationConsumer = mapboxNavigationConsumer3;
                bVar = bVar4;
                List<AlternativeRouteMetadata> list3 = list2;
                MapboxRouteLineApi mapboxRouteLineApi2 = mapboxRouteLineApi;
                Function0<List<RouteFeatureData>> routeLineFeatureDataProvider = MapboxRouteLineUtils.INSTANCE.getRouteLineFeatureDataProvider(list);
                List<NavigationRouteLine> list4 = list;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list4, 10));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((NavigationRouteLine) it.next()).getRoute());
                }
                this.L$0 = bVar;
                this.L$1 = mapboxNavigationConsumer;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                obj = mapboxRouteLineApi2.setNewRouteData(arrayList, routeLineFeatureDataProvider, list3, i7, this);
                if (obj == objC) {
                    return objC;
                }
                mapboxNavigationConsumer2 = mapboxNavigationConsumer;
                r6 = bVar;
                mapboxNavigationConsumer2.accept((Expected) obj);
                Unit unit2 = Unit.f48771a;
                r6.c(null);
                return Unit.f48771a;
            } catch (Throwable th) {
                r6.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08081) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setNewRouteData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi", f = "MapboxRouteLineApi.kt", i = {0, 0, 0, 0}, l = {1428, 1438}, m = "setNewRouteData", n = {"this", "featureDataProvider", "distinctAlternativeRouteMetadata", "activeLegIndex"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C08091 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08091(Continuation<? super C08091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxRouteLineApi.this.setNewRouteData(null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setRoadClasses$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setRoadClasses$1", f = "MapboxRouteLineApi.kt", i = {0}, l = {1936}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C08101 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $roadClasses;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08101(List<String> list, Continuation<? super C08101> continuation) {
            super(2, continuation);
            this.$roadClasses = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxRouteLineApi.this.new C08101(this.$roadClasses, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            MapboxRouteLineApi mapboxRouteLineApi;
            kotlinx.coroutines.sync.b bVar;
            List<String> list;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                kotlinx.coroutines.sync.b bVar2 = MapboxRouteLineApi.this.mutex;
                mapboxRouteLineApi = MapboxRouteLineApi.this;
                List<String> list2 = this.$roadClasses;
                this.L$0 = bVar2;
                this.L$1 = mapboxRouteLineApi;
                this.L$2 = list2;
                this.label = 1;
                if (bVar2.b(null, this) == objC) {
                    return objC;
                }
                bVar = bVar2;
                list = list2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$2;
                mapboxRouteLineApi = (MapboxRouteLineApi) this.L$1;
                bVar = (kotlinx.coroutines.sync.b) this.L$0;
                ResultKt.b(obj);
            }
            try {
                mapboxRouteLineApi.trafficBackfillRoadClasses.clear();
                mapboxRouteLineApi.trafficBackfillRoadClasses.addAll(list);
                Unit unit = Unit.f48771a;
                return Unit.f48771a;
            } finally {
                bVar.c(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08101) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1", f = "MapboxRouteLineApi.kt", i = {0}, l = {1936}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C08111 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> $consumer;
        final /* synthetic */ int $legIndexToHighlight;
        final /* synthetic */ RouteLineDynamicData $maskingLayerData;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08111(MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> mapboxNavigationConsumer, int i7, RouteLineDynamicData routeLineDynamicData, Continuation<? super C08111> continuation) {
            super(2, continuation);
            this.$consumer = mapboxNavigationConsumer;
            this.$legIndexToHighlight = i7;
            this.$maskingLayerData = routeLineDynamicData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxRouteLineApi.this.new C08111(this.$consumer, this.$legIndexToHighlight, this.$maskingLayerData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlinx.coroutines.sync.b bVar;
            final MapboxRouteLineApi mapboxRouteLineApi;
            MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> mapboxNavigationConsumer;
            final int i7;
            RouteLineDynamicData routeLineDynamicData;
            Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError;
            Function0<RouteLineExpressionProvider> function0;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i8 = this.label;
            if (i8 == 0) {
                ResultKt.b(obj);
                bVar = MapboxRouteLineApi.this.mutex;
                mapboxRouteLineApi = MapboxRouteLineApi.this;
                mapboxNavigationConsumer = this.$consumer;
                int i9 = this.$legIndexToHighlight;
                RouteLineDynamicData routeLineDynamicData2 = this.$maskingLayerData;
                this.L$0 = bVar;
                this.L$1 = mapboxRouteLineApi;
                this.L$2 = mapboxNavigationConsumer;
                this.L$3 = routeLineDynamicData2;
                this.I$0 = i9;
                this.label = 1;
                if (bVar.b(null, this) == objC) {
                    return objC;
                }
                i7 = i9;
                routeLineDynamicData = routeLineDynamicData2;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i7 = this.I$0;
                routeLineDynamicData = (RouteLineDynamicData) this.L$3;
                mapboxNavigationConsumer = (MapboxNavigationConsumer) this.L$2;
                mapboxRouteLineApi = (MapboxRouteLineApi) this.L$1;
                bVar = (kotlinx.coroutines.sync.b) this.L$0;
                ResultKt.b(obj);
            }
            try {
                NavigationRoute navigationRoute = mapboxRouteLineApi.primaryRoute;
                final DirectionsRoute directionsRoute = navigationRoute == null ? null : navigationRoute.getDirectionsRoute();
                List<RouteLeg> listLegs = directionsRoute == null ? null : directionsRoute.legs();
                if (directionsRoute == null || listLegs == null) {
                    expectedCreateError = null;
                } else if (i7 < 0 || i7 > kotlin.collections.f.m(listLegs)) {
                    expectedCreateError = ExpectedFactory.createError(new RouteLineError("Leg index provided is out of range of the primary route legs collection.", null));
                } else {
                    final List list = (List) mapboxRouteLineApi.getAlternativelyStyleSegmentsNotInLeg$libnavui_maps_release().invoke(Boxing.d(i7), mapboxRouteLineApi.routeLineExpressionData, new InactiveRouteColors(mapboxRouteLineApi.routeLineOptions));
                    Function0<Expression> function1 = new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$routeLineExpressionProvider$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Expression invoke() {
                            return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(0.0d, list, mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteDefaultColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteDefaultColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getInActiveRouteLegsColor(), i7);
                        }
                    };
                    Function0<Expression> function2 = new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$casingLineExpressionProvider$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Expression invoke() {
                            return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(0.0d, list, mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteCasingColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteCasingColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getInactiveRouteLegCasingColor(), i7);
                        }
                    };
                    Function0<Expression> function3 = new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$trafficLineExpressionProvider$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Expression invoke() {
                            Double dDistance = directionsRoute.distance();
                            Intrinsics.i(dDistance, "directionsRoute.distance()");
                            return MapboxRouteLineUtils.INSTANCE.getTrafficLineExpression$libnavui_maps_release(0.0d, mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteLineTraveledColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteUnknownCongestionColor(), mapboxRouteLineApi.routeLineOptions.getSoftGradientTransition() / dDistance.doubleValue(), mapboxRouteLineApi.routeLineOptions.getDisplaySoftGradientForTraffic(), list);
                        }
                    };
                    boolean zIsEmpty = mapboxRouteLineApi.restrictedExpressionData.isEmpty();
                    if (zIsEmpty) {
                        function0 = null;
                    } else {
                        if (zIsEmpty) {
                            throw new NoWhenBranchMatchedException();
                        }
                        function0 = new Function0<RouteLineExpressionProvider>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$restrictedLineExpressionProvider$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final RouteLineExpressionProvider invoke() {
                                return MapboxRouteLineUtils.INSTANCE.getNonMaskingRestrictedLineExpressionProducer$libnavui_maps_release(mapboxRouteLineApi.restrictedExpressionData, 0.0d, i7, mapboxRouteLineApi.routeLineOptions);
                            }
                        };
                    }
                    MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1 mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1 = new Function0() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            invoke();
                            throw new KotlinNothingValueException();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Void invoke() {
                            throw new UnsupportedOperationException("alternative routes do not support dynamic updates yet");
                        }
                    };
                    expectedCreateError = ExpectedFactory.createValue(new RouteLineUpdateValue(new RouteLineDynamicData(new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(function1), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(function2), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(function3), function0 == null ? null : (RouteLineExpressionProvider) function0.invoke(), null, null, null, 112, null), kotlin.collections.f.n(new RouteLineDynamicData(new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), null, null, null, 112, null), new RouteLineDynamicData(new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), new MapboxRouteLineApi$sam$i$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$showRouteWithLegIndexHighlighted$1$1$expected$1$alternativesProvider$1), null, null, null, 112, null)), routeLineDynamicData));
                }
                if (expectedCreateError == null) {
                    expectedCreateError = ExpectedFactory.createError(new RouteLineError("", null));
                    Intrinsics.i(expectedCreateError, "createError<RouteLineErr…, null)\n                )");
                }
                mapboxNavigationConsumer.accept(expectedCreateError);
                Unit unit = Unit.f48771a;
                bVar.c(null);
                return Unit.f48771a;
            } catch (Throwable th) {
                bVar.c(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08111) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public MapboxRouteLineApi(@NotNull MapboxRouteLineOptions routeLineOptions) {
        Intrinsics.j(routeLineOptions, "routeLineOptions");
        this.routeLineOptions = routeLineOptions;
        this.routes = new ArrayList();
        this.routeLineExpressionData = kotlin.collections.f.k();
        this.restrictedExpressionData = kotlin.collections.f.k();
        this.routeFeatureData = new ArrayList();
        InternalJobControlFactory internalJobControlFactory = InternalJobControlFactory.INSTANCE;
        this.jobControl = internalJobControlFactory.createDefaultScopeJobControl();
        kotlinx.coroutines.sync.b bVarB = kotlinx.coroutines.sync.d.b(false, 1, null);
        this.mutex = bVarB;
        JobControl jobControlCreateImmediateMainScopeJobControl = internalJobControlFactory.createImmediateMainScopeJobControl();
        this.routeProgressUpdatesJobControl = jobControlCreateImmediateMainScopeJobControl;
        this.routeProgressUpdatesQueue = new CoalescingBlockingQueue(jobControlCreateImmediateMainScopeJobControl.getScope(), bVarB);
        this.activeLegIndex = -1;
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.trafficBackfillRoadClasses = copyOnWriteArrayList;
        this.alternativesDeviationOffset = kotlin.collections.t.i();
        this.alternativelyStyleSegmentsNotInLegCache = LazyKt__LazyJVMKt.b(new Function0<LruCache<CacheResultUtils.CacheResultKey3<? extends Integer, List<? extends RouteLineExpressionData>, InactiveRouteColors, List<? extends RouteLineExpressionData>>, List<? extends RouteLineExpressionData>>>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$alternativelyStyleSegmentsNotInLegCache$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LruCache<CacheResultUtils.CacheResultKey3<Integer, List<RouteLineExpressionData>, InactiveRouteColors, List<RouteLineExpressionData>>, List<RouteLineExpressionData>> invoke() {
                return new LruCache<>(4);
            }
        });
        copyOnWriteArrayList.addAll(routeLineOptions.getResourceProvider().getTrafficBackfillRoadClasses());
        this.alternativelyStyleSegmentsNotInLeg = CacheResultUtils.INSTANCE.cacheResult(new Function3<Integer, List<? extends RouteLineExpressionData>, InactiveRouteColors, List<? extends RouteLineExpressionData>>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$alternativelyStyleSegmentsNotInLeg$1
            {
                super(3);
            }

            @NotNull
            public final List<RouteLineExpressionData> invoke(final int i7, @NotNull List<RouteLineExpressionData> segments, @NotNull final InactiveRouteColors colors) {
                Intrinsics.j(segments, "segments");
                Intrinsics.j(colors, "colors");
                return AsyncExKt.parallelMap(segments, new Function1<RouteLineExpressionData, RouteLineExpressionData>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$alternativelyStyleSegmentsNotInLeg$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final RouteLineExpressionData invoke(@NotNull RouteLineExpressionData it) {
                        Intrinsics.j(it, "it");
                        return it.getLegIndex() != i7 ? it.copyWithNewSegmentColor(MapboxRouteLineUtils.INSTANCE.getCongestionColorForInactiveRouteLegs(it.getCongestionValue(), colors)) : it;
                    }
                }, this.this$0.jobControl.getScope());
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke(((Number) obj).intValue(), (List<RouteLineExpressionData>) obj2, (InactiveRouteColors) obj3);
            }
        }, getAlternativelyStyleSegmentsNotInLegCache());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x05a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:103:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:104:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:107:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:124:0x0600  */
    /* JADX WARN: Code duplicated, block: B:127:0x061e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0639  */
    /* JADX WARN: Code duplicated, block: B:130:0x0647  */
    /* JADX WARN: Code duplicated, block: B:131:0x0649  */
    /* JADX WARN: Code duplicated, block: B:142:0x0665  */
    /* JADX WARN: Code duplicated, block: B:143:0x0667 A[PHI: r13
  0x0667: PHI (r13v11 boolean) = (r13v6 boolean), (r13v12 boolean) binds: [B:141:0x0663, B:130:0x0647] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:145:0x066a  */
    /* JADX WARN: Code duplicated, block: B:147:0x06a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:150:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:152:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:156:0x0767 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x0768  */
    /* JADX WARN: Code duplicated, block: B:159:0x0781  */
    /* JADX WARN: Code duplicated, block: B:160:0x078a  */
    /* JADX WARN: Code duplicated, block: B:163:0x07bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x07be  */
    /* JADX WARN: Code duplicated, block: B:166:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:167:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:170:0x08c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:171:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:173:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:174:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:176:0x0905  */
    /* JADX WARN: Code duplicated, block: B:177:0x0908  */
    /* JADX WARN: Code duplicated, block: B:182:0x0917  */
    /* JADX WARN: Code duplicated, block: B:188:0x093f  */
    /* JADX WARN: Code duplicated, block: B:191:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:194:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0323 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x031e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0329  */
    /* JADX WARN: Code duplicated, block: B:38:0x0347  */
    /* JADX WARN: Code duplicated, block: B:43:0x037d  */
    /* JADX WARN: Code duplicated, block: B:49:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0400  */
    /* JADX WARN: Code duplicated, block: B:63:0x0422  */
    /* JADX WARN: Code duplicated, block: B:64:0x0424  */
    /* JADX WARN: Code duplicated, block: B:67:0x0450  */
    /* JADX WARN: Code duplicated, block: B:76:0x046f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0473  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0507  */
    /* JADX WARN: Code duplicated, block: B:86:0x0509  */
    /* JADX WARN: Code duplicated, block: B:88:0x050f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0519  */
    /* JADX WARN: Code duplicated, block: B:91:0x051b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0521  */
    /* JADX WARN: Code duplicated, block: B:96:0x055d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x055e  */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x0667, please report this as an issue */
    public final Object buildDrawRoutesState(Function0<? extends List<RouteFeatureData>> function0, int i7, Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        int i8;
        MapboxRouteLineApi mapboxRouteLineApi;
        List list;
        Iterator it;
        int i9;
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pair;
        RouteFeatureData routeFeatureData;
        RouteFeatureData routeFeatureData2;
        RouteFeatureData routeFeatureData3;
        VanishingRouteLine vanishingRouteLine;
        double vanishPointOffset;
        double d7;
        u0 u0VarB;
        NavigationRoute route;
        Double d8;
        double dDoubleValue;
        FeatureCollection featureCollection;
        Pair<Integer, Integer> matchingColors$libnavui_maps_release;
        NavigationRoute route2;
        Double d9;
        double dDoubleValue2;
        FeatureCollection featureCollection2;
        double d10;
        Pair<Integer, Integer> matchingColors$libnavui_maps_release2;
        u0 u0VarB2;
        u0 u0VarB3;
        u0 u0VarB4;
        double d11;
        FeatureCollection featureCollection3;
        FeatureCollection featureCollection4;
        FeatureCollection featureCollection5;
        int i10;
        double d12;
        Object obj;
        FeatureCollection featureCollection6;
        u0 u0Var;
        Pair<Integer, Integer> pair2;
        u0 u0Var2;
        Pair<Integer, Integer> pair3;
        double d13;
        u0 u0Var3;
        FeatureCollection featureCollection7;
        double d14;
        FeatureCollection featureCollection8;
        FeatureCollection featureCollection9;
        Object obj2;
        Object obj3;
        MapboxRouteLineApi mapboxRouteLineApi2;
        double d15;
        FeatureCollection featureCollection10;
        FeatureCollection featureCollection11;
        RouteFeatureData routeFeatureData4;
        u0 u0Var4;
        FeatureCollection featureCollection12;
        double d16;
        u0 u0Var5;
        int i11;
        RouteLineExpressionProvider routeLineExpressionProvider;
        int i12;
        u0 u0VarB5;
        RouteFeatureData routeFeatureData5;
        NavigationRoute route3;
        DirectionsRoute directionsRoute;
        List<RouteLeg> listLegs;
        boolean z6;
        boolean z7;
        RouteFeatureData routeFeatureData6;
        double d17;
        int i13;
        Pair<Integer, Integer> pair4;
        Object obj4;
        RouteFeatureData routeFeatureData7;
        RouteLineExpressionProvider routeLineExpressionProvider2;
        int i14;
        u0 u0Var6;
        double d18;
        FeatureCollection featureCollection13;
        FeatureCollection featureCollection14;
        double d19;
        Pair<Integer, Integer> pair5;
        FeatureCollection featureCollection15;
        double d20;
        int i15;
        Pair<Integer, Integer> pair6;
        RouteFeatureData routeFeatureData8;
        double d21;
        Object obj5;
        RouteLineExpressionProvider routeLineExpressionProvider3;
        u0 u0Var7;
        double d22;
        MapboxRouteLineApi mapboxRouteLineApi3;
        Pair<Integer, Integer> pair7;
        FeatureCollection featureCollection16;
        RouteFeatureData routeFeatureData9;
        u0 u0Var8;
        double d23;
        RouteFeatureData routeFeatureData10;
        MapboxRouteLineApi mapboxRouteLineApi4;
        Pair<Integer, Integer> pair8;
        FeatureCollection featureCollection17;
        FeatureCollection featureCollection18;
        double d24;
        double d25;
        RouteLineExpressionProvider routeLineExpressionProvider4;
        u0 u0Var9;
        u0 u0Var10;
        FeatureCollection featureCollection19;
        Object obj6;
        double d26;
        NavigationRoute route4;
        DirectionsRoute directionsRoute2;
        List<RouteLeg> listLegs2;
        double d27;
        double d28;
        Pair<Integer, Integer> pair9;
        RouteFeatureData routeFeatureData11;
        Object obj7;
        Object obj8;
        u0 u0Var11;
        RouteLineExpressionProvider routeLineExpressionProvider5;
        int i16;
        double d29;
        FeatureCollection featureCollection20;
        RouteFeatureData routeFeatureData12;
        double d30;
        FeatureCollection featureCollection21;
        FeatureCollection featureCollection22;
        FeatureCollection featureCollection23;
        u0 u0Var12;
        RouteLineExpressionProvider routeLineExpressionProvider6;
        RouteLineExpressionProvider routeLineExpressionProvider7;
        RouteLineExpressionProvider routeLineExpressionProvider8;
        Object obj9;
        FeatureCollection featureCollection24;
        FeatureCollection featureCollection25;
        double d31;
        Pair<Integer, Integer> pair10;
        RouteLineExpressionProvider routeLineExpressionProvider9;
        MapboxRouteLineApi mapboxRouteLineApi5;
        Pair<Integer, Integer> pair11;
        FeatureCollection featureCollection26;
        final double d32;
        int i17;
        final double d33;
        RouteFeatureData routeFeatureData13;
        u0 u0Var13;
        RouteLineExpressionProvider routeLineExpressionProvider10;
        FeatureCollection primaryRouteSource;
        RouteLineExpressionProvider routeLineExpressionProvider11;
        Object obj10;
        RouteLineExpressionProvider routeLineExpressionProvider12;
        RouteLineExpressionProvider routeLineExpressionProvider13;
        RouteLineExpressionProvider routeLineExpressionProvider14;
        RouteLineExpressionProvider routeLineExpressionProvider15;
        FeatureCollection featureCollection27;
        RouteLineExpressionProvider routeLineExpressionProvider16;
        RouteLineExpressionProvider routeLineExpressionProvider17;
        RouteLineExpressionProvider routeLineExpressionProvider18;
        RouteLineExpressionProvider routeLineExpressionProvider19;
        RouteLineExpressionProvider routeLineExpressionProvider20;
        double d34;
        RouteLineExpressionProvider routeLineExpressionProvider21;
        RouteLineExpressionProvider routeLineExpressionProvider22;
        double d35;
        RouteLineExpressionProvider routeLineExpressionProvider23;
        RouteLineExpressionProvider routeLineExpressionProvider24;
        RouteLineExpressionProvider routeLineExpressionProvider25;
        RouteLineExpressionProvider routeLineExpressionProvider26;
        RouteLineExpressionProvider routeLineExpressionProvider27;
        MapboxRouteLineApi mapboxRouteLineApi6;
        RouteLineExpressionProvider routeLineExpressionProvider28;
        int i18;
        RouteLineExpressionProvider routeLineExpressionProvider29;
        RouteLineExpressionProvider routeLineExpressionProvider30;
        RouteLineExpressionProvider routeLineExpressionProvider31;
        FeatureCollection alternativeRoute1FeatureCollection;
        RouteLineExpressionProvider routeLineExpressionProvider32;
        MapboxRouteLineApi mapboxRouteLineApi7;
        RouteLineExpressionProvider routeLineExpressionProvider33;
        RouteLineExpressionProvider routeLineExpressionProvider34;
        RouteLineExpressionProvider routeLineExpressionProvider35;
        double d36;
        RouteLineExpressionProvider routeLineExpressionProvider36;
        RouteLineExpressionProvider routeLineExpressionProvider37;
        FeatureCollection featureCollection28;
        RouteLineExpressionProvider routeLineExpressionProvider38;
        RouteLineExpressionProvider routeLineExpressionProvider39;
        RouteLineExpressionProvider routeLineExpressionProvider40;
        RouteFeatureData routeFeatureData14;
        int i19;
        RouteLineExpressionProvider routeLineExpressionProvider41;
        FeatureCollection alternativeRoute2FeatureCollection;
        RouteLineExpressionProvider routeLineExpressionProvider42;
        RouteLineExpressionProvider routeLineExpressionProvider43;
        NavigationRoute route5;
        DirectionsRoute directionsRoute3;
        RouteLineDynamicData routeLineDynamicData;
        List<RouteLeg> listLegs3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i20 = anonymousClass1.label;
            if ((i20 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i20 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objC = anonymousClass1.result;
        Object objC2 = kotlin.coroutines.intrinsics.a.c();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.b(objC);
                this.lastLocationPoint = null;
                u0 u0VarB6 = kotlinx.coroutines.l.b(this.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$routeFeatureDataDef$1(function0, null), 3, null);
                anonymousClass1.L$0 = this;
                i8 = i7;
                anonymousClass1.I$0 = i8;
                anonymousClass1.label = 1;
                objC = u0VarB6.c(anonymousClass1);
                if (objC == objC2) {
                    return objC2;
                }
                mapboxRouteLineApi = this;
                int i21 = i8;
                List list2 = (List) objC;
                list = list2;
                if ((list instanceof Collection) || !list.isEmpty()) {
                    it = list.iterator();
                    i9 = 0;
                    while (it.hasNext()) {
                        if (((RouteFeatureData) it.next()).getLineString().coordinates().size() >= 2 && (i9 = i9 + 1) < 0) {
                            kotlin.collections.f.t();
                        }
                    }
                    if (i9 > 0) {
                        Expected expectedCreateError = ExpectedFactory.createError(new RouteLineError("The route geometry contained less than two coordinates. At least two coordinates are required to render a route line.", null));
                        Intrinsics.i(expectedCreateError, "createError(\n           …          )\n            )");
                        return expectedCreateError;
                    }
                }
                mapboxRouteLineApi.routeFeatureData.clear();
                mapboxRouteLineApi.routeFeatureData.addAll(list2);
                List<RouteFeatureData> list3 = mapboxRouteLineApi.routeFeatureData;
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                for (Object obj11 : list3) {
                    if (Intrinsics.e(((RouteFeatureData) obj11).getRoute(), CollectionsKt___CollectionsKt.g0(mapboxRouteLineApi.routes))) {
                        arrayList.add(obj11);
                    } else {
                        arrayList2.add(obj11);
                    }
                }
                pair = new Pair(arrayList, arrayList2);
                routeFeatureData = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                routeFeatureData2 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.i());
                routeFeatureData3 = (RouteFeatureData) CollectionsKt___CollectionsKt.j0((List) pair.i(), 1);
                vanishingRouteLine = mapboxRouteLineApi.routeLineOptions.getVanishingRouteLine();
                if (vanishingRouteLine == null) {
                    vanishPointOffset = 0.0d;
                } else {
                    vanishPointOffset = vanishingRouteLine.getVanishPointOffset();
                }
                d7 = vanishPointOffset;
                u0VarB = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1(routeFeatureData, mapboxRouteLineApi, d7, i21, null), 3, null);
                if (routeFeatureData2 != null || (route = routeFeatureData2.getRoute()) == null || (d8 = mapboxRouteLineApi.alternativesDeviationOffset.get(route.getId())) == null) {
                    dDoubleValue = 0.0d;
                } else {
                    dDoubleValue = d8.doubleValue();
                }
                MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
                if (routeFeatureData2 == null) {
                    featureCollection = null;
                } else {
                    featureCollection = routeFeatureData2.getFeatureCollection();
                }
                matchingColors$libnavui_maps_release = mapboxRouteLineUtils.getMatchingColors$libnavui_maps_release(featureCollection, mapboxRouteLineApi.routeLineOptions.getRouteStyleDescriptors(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteDefaultColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteCasingColor());
                if (routeFeatureData3 != null || (route2 = routeFeatureData3.getRoute()) == null || (d9 = mapboxRouteLineApi.alternativesDeviationOffset.get(route2.getId())) == null) {
                    dDoubleValue2 = 0.0d;
                } else {
                    dDoubleValue2 = d9.doubleValue();
                }
                if (routeFeatureData3 == null) {
                    featureCollection2 = null;
                } else {
                    featureCollection2 = routeFeatureData3.getFeatureCollection();
                }
                d10 = dDoubleValue2;
                matchingColors$libnavui_maps_release2 = mapboxRouteLineUtils.getMatchingColors$libnavui_maps_release(featureCollection2, mapboxRouteLineApi.routeLineOptions.getRouteStyleDescriptors(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteDefaultColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteCasingColor());
                u0VarB2 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1(routeFeatureData2, mapboxRouteLineApi, null), 3, null);
                u0VarB3 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1(pair, routeFeatureData3, mapboxRouteLineApi, null), 3, null);
                u0VarB4 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1(routeFeatureData, mapboxRouteLineApi, i21, null), 3, null);
                d11 = dDoubleValue;
                u0 u0VarB7 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1(routeFeatureData, null), 3, null);
                if (routeFeatureData == null) {
                    featureCollection3 = null;
                } else {
                    featureCollection3 = routeFeatureData.getFeatureCollection();
                }
                if (featureCollection3 == null) {
                    featureCollection3 = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                }
                if (routeFeatureData2 == null) {
                    featureCollection4 = null;
                } else {
                    featureCollection4 = routeFeatureData2.getFeatureCollection();
                }
                if (featureCollection4 == null) {
                    featureCollection4 = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                }
                if (routeFeatureData3 == null) {
                    featureCollection5 = null;
                } else {
                    featureCollection5 = routeFeatureData3.getFeatureCollection();
                }
                if (featureCollection5 == null) {
                    featureCollection5 = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                }
                anonymousClass1.L$0 = mapboxRouteLineApi;
                anonymousClass1.L$1 = pair;
                anonymousClass1.L$2 = routeFeatureData;
                anonymousClass1.L$3 = u0VarB;
                anonymousClass1.L$4 = matchingColors$libnavui_maps_release;
                anonymousClass1.L$5 = matchingColors$libnavui_maps_release2;
                anonymousClass1.L$6 = u0VarB2;
                anonymousClass1.L$7 = u0VarB3;
                anonymousClass1.L$8 = u0VarB4;
                anonymousClass1.L$9 = featureCollection3;
                anonymousClass1.L$10 = featureCollection4;
                anonymousClass1.L$11 = featureCollection5;
                anonymousClass1.I$0 = i21;
                i10 = i21;
                anonymousClass1.D$0 = d7;
                anonymousClass1.D$1 = d11;
                anonymousClass1.D$2 = d10;
                anonymousClass1.label = 2;
                objC = u0VarB7.c(anonymousClass1);
                if (objC == objC2) {
                    return objC2;
                }
                d12 = d10;
                obj = objC2;
                featureCollection6 = featureCollection4;
                u0Var = u0VarB3;
                pair2 = matchingColors$libnavui_maps_release2;
                u0Var2 = u0VarB2;
                pair3 = matchingColors$libnavui_maps_release;
                d13 = d11;
                u0Var3 = u0VarB;
                featureCollection7 = featureCollection3;
                d14 = d7;
                featureCollection8 = (FeatureCollection) objC;
                anonymousClass1.L$0 = mapboxRouteLineApi;
                anonymousClass1.L$1 = pair;
                anonymousClass1.L$2 = routeFeatureData;
                anonymousClass1.L$3 = pair3;
                anonymousClass1.L$4 = pair2;
                anonymousClass1.L$5 = u0Var2;
                anonymousClass1.L$6 = u0Var;
                anonymousClass1.L$7 = u0VarB4;
                anonymousClass1.L$8 = featureCollection7;
                anonymousClass1.L$9 = featureCollection6;
                anonymousClass1.L$10 = featureCollection5;
                anonymousClass1.L$11 = featureCollection8;
                anonymousClass1.I$0 = i10;
                anonymousClass1.D$0 = d14;
                featureCollection9 = featureCollection6;
                anonymousClass1.D$1 = d13;
                anonymousClass1.D$2 = d12;
                anonymousClass1.label = 3;
                objC = u0Var3.c(anonymousClass1);
                obj2 = obj;
                if (objC == obj2) {
                    return obj2;
                }
                obj3 = obj2;
                mapboxRouteLineApi2 = mapboxRouteLineApi;
                d15 = d13;
                featureCollection10 = featureCollection8;
                RouteFeatureData routeFeatureData15 = routeFeatureData;
                featureCollection11 = featureCollection7;
                routeFeatureData4 = routeFeatureData15;
                u0Var4 = u0Var2;
                featureCollection12 = featureCollection9;
                d16 = d14;
                int i22 = i10;
                u0Var5 = u0VarB4;
                i11 = i22;
                if (objC != null) {
                    final Expression expression = (Expression) objC;
                    routeLineExpressionProvider = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.l
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2163buildDrawRoutesState$lambda32$lambda31(expression);
                        }
                    };
                } else {
                    routeLineExpressionProvider = null;
                }
                if (mapboxRouteLineApi2.routeLineOptions.getVanishingRouteLine() != null && !mapboxRouteLineApi2.routeLineOptions.getStyleInactiveRouteLegsIndependently()) {
                    if (routeFeatureData4 != null && (route4 = routeFeatureData4.getRoute()) != null && (directionsRoute2 = route4.getDirectionsRoute()) != null && (listLegs2 = directionsRoute2.legs()) != null) {
                        i12 = i11;
                        if (listLegs2.size() > 1) {
                        }
                        if (u0VarB5 == null) {
                            routeFeatureData10 = routeFeatureData4;
                            i14 = i12;
                            mapboxRouteLineApi4 = mapboxRouteLineApi2;
                            pair8 = pair3;
                            featureCollection17 = featureCollection10;
                            featureCollection18 = featureCollection11;
                            d24 = d16;
                            d25 = d15;
                            u0 u0Var14 = u0Var5;
                            routeLineExpressionProvider4 = routeLineExpressionProvider;
                            u0Var9 = u0Var14;
                            double d37 = d12;
                            u0Var10 = u0Var4;
                            featureCollection19 = featureCollection5;
                            obj6 = obj3;
                            d26 = d37;
                        } else {
                            routeFeatureData5 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                            if (routeFeatureData5 != null || (route3 = routeFeatureData5.getRoute()) == null || (directionsRoute = route3.getDirectionsRoute()) == null || (listLegs = directionsRoute.legs()) == null) {
                                z6 = true;
                            } else {
                                z6 = true;
                                z7 = listLegs.size() > 1;
                                if (z7 == z6) {
                                    anonymousClass1.L$0 = mapboxRouteLineApi2;
                                    anonymousClass1.L$1 = routeFeatureData4;
                                    anonymousClass1.L$2 = pair3;
                                    anonymousClass1.L$3 = pair2;
                                    anonymousClass1.L$4 = u0Var4;
                                    anonymousClass1.L$5 = u0Var;
                                    anonymousClass1.L$6 = u0Var5;
                                    anonymousClass1.L$7 = featureCollection11;
                                    anonymousClass1.L$8 = featureCollection12;
                                    anonymousClass1.L$9 = featureCollection5;
                                    anonymousClass1.L$10 = featureCollection10;
                                    anonymousClass1.L$11 = routeLineExpressionProvider;
                                    anonymousClass1.L$12 = mapboxRouteLineApi2;
                                    i15 = i12;
                                    anonymousClass1.I$0 = i15;
                                    pair6 = pair3;
                                    routeFeatureData8 = routeFeatureData4;
                                    anonymousClass1.D$0 = d16;
                                    anonymousClass1.D$1 = d15;
                                    d21 = d12;
                                    anonymousClass1.D$2 = d21;
                                    anonymousClass1.label = 4;
                                    objC = u0VarB5.c(anonymousClass1);
                                    obj5 = obj3;
                                    if (objC == obj5) {
                                        return obj5;
                                    }
                                    d18 = d21;
                                    routeLineExpressionProvider3 = routeLineExpressionProvider;
                                    u0Var7 = u0Var4;
                                    d22 = d15;
                                    pair5 = pair6;
                                    mapboxRouteLineApi3 = mapboxRouteLineApi2;
                                    pair7 = pair2;
                                    featureCollection16 = featureCollection10;
                                    double d38 = d16;
                                    routeFeatureData9 = routeFeatureData8;
                                    featureCollection15 = featureCollection12;
                                    u0Var8 = u0Var5;
                                    featureCollection14 = featureCollection5;
                                    d23 = d38;
                                    mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                                    Unit unit = Unit.f48771a;
                                    routeLineExpressionProvider2 = routeLineExpressionProvider3;
                                    mapboxRouteLineApi2 = mapboxRouteLineApi3;
                                    obj4 = obj5;
                                    i14 = i15;
                                    routeFeatureData7 = routeFeatureData9;
                                    featureCollection13 = featureCollection16;
                                    pair2 = pair7;
                                    u0 u0Var15 = u0Var7;
                                    u0Var6 = u0Var8;
                                    u0Var4 = u0Var15;
                                    d20 = d23;
                                    d19 = d22;
                                } else {
                                    routeFeatureData6 = routeFeatureData4;
                                    d17 = d12;
                                    i13 = i12;
                                    pair4 = pair3;
                                    obj4 = obj3;
                                    if (z7) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    kotlinx.coroutines.l.d(mapboxRouteLineApi2.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$buildDrawRoutesState$3$1(mapboxRouteLineApi2, u0VarB5, null), 2, null);
                                    routeFeatureData7 = routeFeatureData6;
                                    routeLineExpressionProvider2 = routeLineExpressionProvider;
                                    i14 = i13;
                                    u0Var6 = u0Var5;
                                    d18 = d17;
                                    featureCollection13 = featureCollection10;
                                    featureCollection14 = featureCollection5;
                                    d19 = d15;
                                    pair5 = pair4;
                                    featureCollection15 = featureCollection12;
                                    d20 = d16;
                                }
                                RouteFeatureData routeFeatureData16 = routeFeatureData7;
                                mapboxRouteLineApi4 = mapboxRouteLineApi2;
                                pair8 = pair5;
                                d25 = d19;
                                featureCollection18 = featureCollection11;
                                FeatureCollection featureCollection29 = featureCollection14;
                                routeLineExpressionProvider4 = routeLineExpressionProvider2;
                                routeFeatureData10 = routeFeatureData16;
                                double d39 = d18;
                                obj6 = obj4;
                                u0Var10 = u0Var4;
                                featureCollection17 = featureCollection13;
                                featureCollection19 = featureCollection29;
                                d24 = d20;
                                u0Var9 = u0Var6;
                                featureCollection12 = featureCollection15;
                                d26 = d39;
                            }
                            if (z7 == z6) {
                                anonymousClass1.L$0 = mapboxRouteLineApi2;
                                anonymousClass1.L$1 = routeFeatureData4;
                                anonymousClass1.L$2 = pair3;
                                anonymousClass1.L$3 = pair2;
                                anonymousClass1.L$4 = u0Var4;
                                anonymousClass1.L$5 = u0Var;
                                anonymousClass1.L$6 = u0Var5;
                                anonymousClass1.L$7 = featureCollection11;
                                anonymousClass1.L$8 = featureCollection12;
                                anonymousClass1.L$9 = featureCollection5;
                                anonymousClass1.L$10 = featureCollection10;
                                anonymousClass1.L$11 = routeLineExpressionProvider;
                                anonymousClass1.L$12 = mapboxRouteLineApi2;
                                i15 = i12;
                                anonymousClass1.I$0 = i15;
                                pair6 = pair3;
                                routeFeatureData8 = routeFeatureData4;
                                anonymousClass1.D$0 = d16;
                                anonymousClass1.D$1 = d15;
                                d21 = d12;
                                anonymousClass1.D$2 = d21;
                                anonymousClass1.label = 4;
                                objC = u0VarB5.c(anonymousClass1);
                                obj5 = obj3;
                                if (objC == obj5) {
                                    return obj5;
                                }
                                d18 = d21;
                                routeLineExpressionProvider3 = routeLineExpressionProvider;
                                u0Var7 = u0Var4;
                                d22 = d15;
                                pair5 = pair6;
                                mapboxRouteLineApi3 = mapboxRouteLineApi2;
                                pair7 = pair2;
                                featureCollection16 = featureCollection10;
                                double d310 = d16;
                                routeFeatureData9 = routeFeatureData8;
                                featureCollection15 = featureCollection12;
                                u0Var8 = u0Var5;
                                featureCollection14 = featureCollection5;
                                d23 = d310;
                                mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                                Unit unit2 = Unit.f48771a;
                                routeLineExpressionProvider2 = routeLineExpressionProvider3;
                                mapboxRouteLineApi2 = mapboxRouteLineApi3;
                                obj4 = obj5;
                                i14 = i15;
                                routeFeatureData7 = routeFeatureData9;
                                featureCollection13 = featureCollection16;
                                pair2 = pair7;
                                u0 u0Var16 = u0Var7;
                                u0Var6 = u0Var8;
                                u0Var4 = u0Var16;
                                d20 = d23;
                                d19 = d22;
                            } else {
                                routeFeatureData6 = routeFeatureData4;
                                d17 = d12;
                                i13 = i12;
                                pair4 = pair3;
                                obj4 = obj3;
                                if (z7) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                kotlinx.coroutines.l.d(mapboxRouteLineApi2.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$buildDrawRoutesState$3$1(mapboxRouteLineApi2, u0VarB5, null), 2, null);
                                routeFeatureData7 = routeFeatureData6;
                                routeLineExpressionProvider2 = routeLineExpressionProvider;
                                i14 = i13;
                                u0Var6 = u0Var5;
                                d18 = d17;
                                featureCollection13 = featureCollection10;
                                featureCollection14 = featureCollection5;
                                d19 = d15;
                                pair5 = pair4;
                                featureCollection15 = featureCollection12;
                                d20 = d16;
                            }
                            RouteFeatureData routeFeatureData17 = routeFeatureData7;
                            mapboxRouteLineApi4 = mapboxRouteLineApi2;
                            pair8 = pair5;
                            d25 = d19;
                            featureCollection18 = featureCollection11;
                            FeatureCollection featureCollection210 = featureCollection14;
                            routeLineExpressionProvider4 = routeLineExpressionProvider2;
                            routeFeatureData10 = routeFeatureData17;
                            double d311 = d18;
                            obj6 = obj4;
                            u0Var10 = u0Var4;
                            featureCollection17 = featureCollection13;
                            featureCollection19 = featureCollection210;
                            d24 = d20;
                            u0Var9 = u0Var6;
                            featureCollection12 = featureCollection15;
                            d26 = d311;
                        }
                        anonymousClass1.L$0 = mapboxRouteLineApi4;
                        anonymousClass1.L$1 = routeFeatureData10;
                        anonymousClass1.L$2 = pair8;
                        anonymousClass1.L$3 = pair2;
                        anonymousClass1.L$4 = u0Var;
                        anonymousClass1.L$5 = u0Var9;
                        anonymousClass1.L$6 = featureCollection18;
                        anonymousClass1.L$7 = featureCollection12;
                        anonymousClass1.L$8 = featureCollection19;
                        anonymousClass1.L$9 = featureCollection17;
                        anonymousClass1.L$10 = routeLineExpressionProvider4;
                        anonymousClass1.L$11 = null;
                        anonymousClass1.L$12 = null;
                        anonymousClass1.I$0 = i14;
                        anonymousClass1.D$0 = d24;
                        d27 = d24;
                        d28 = d25;
                        anonymousClass1.D$1 = d28;
                        pair9 = pair8;
                        routeFeatureData11 = routeFeatureData10;
                        anonymousClass1.D$2 = d26;
                        anonymousClass1.label = 5;
                        objC = u0Var10.c(anonymousClass1);
                        obj7 = obj6;
                        if (objC == obj7) {
                            return obj7;
                        }
                        obj8 = obj7;
                        u0Var11 = u0Var;
                        routeLineExpressionProvider5 = routeLineExpressionProvider4;
                        i16 = i14;
                        d29 = d27;
                        FeatureCollection featureCollection30 = featureCollection18;
                        featureCollection20 = featureCollection17;
                        routeFeatureData12 = routeFeatureData11;
                        d30 = d28;
                        featureCollection21 = featureCollection30;
                        u0 u0Var17 = u0Var9;
                        featureCollection22 = featureCollection12;
                        featureCollection23 = featureCollection19;
                        u0Var12 = u0Var17;
                        if (objC != null) {
                            final Expression expression2 = (Expression) objC;
                            routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression2);
                                }
                            };
                        } else {
                            routeLineExpressionProvider6 = null;
                        }
                        anonymousClass1.L$0 = mapboxRouteLineApi4;
                        anonymousClass1.L$1 = routeFeatureData12;
                        anonymousClass1.L$2 = pair9;
                        anonymousClass1.L$3 = pair2;
                        anonymousClass1.L$4 = u0Var12;
                        anonymousClass1.L$5 = featureCollection21;
                        anonymousClass1.L$6 = featureCollection22;
                        anonymousClass1.L$7 = featureCollection23;
                        anonymousClass1.L$8 = featureCollection20;
                        anonymousClass1.L$9 = routeLineExpressionProvider5;
                        anonymousClass1.L$10 = routeLineExpressionProvider6;
                        anonymousClass1.I$0 = i16;
                        anonymousClass1.D$0 = d29;
                        routeLineExpressionProvider7 = routeLineExpressionProvider5;
                        routeLineExpressionProvider8 = routeLineExpressionProvider6;
                        anonymousClass1.D$1 = d30;
                        anonymousClass1.D$2 = d26;
                        anonymousClass1.label = 6;
                        objC = u0Var11.c(anonymousClass1);
                        obj9 = obj8;
                        if (objC == obj9) {
                            return obj9;
                        }
                        featureCollection24 = featureCollection23;
                        featureCollection25 = featureCollection22;
                        d31 = d29;
                        pair10 = pair9;
                        routeLineExpressionProvider9 = routeLineExpressionProvider8;
                        mapboxRouteLineApi5 = mapboxRouteLineApi4;
                        pair11 = pair2;
                        featureCollection26 = featureCollection20;
                        d32 = d26;
                        i17 = i16;
                        d33 = d30;
                        FeatureCollection featureCollection31 = featureCollection21;
                        routeFeatureData13 = routeFeatureData12;
                        u0Var13 = u0Var12;
                        routeLineExpressionProvider10 = routeLineExpressionProvider7;
                        primaryRouteSource = featureCollection31;
                        if (objC != null) {
                            final Expression expression3 = (Expression) objC;
                            routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression3);
                                }
                            };
                        } else {
                            routeLineExpressionProvider11 = null;
                        }
                        final RouteLineColorResources routeLineColorResources = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                        obj10 = obj9;
                        u0 u0Var18 = u0Var13;
                        final Pair<Integer, Integer> pair12 = pair11;
                        final MapboxRouteLineApi mapboxRouteLineApi8 = mapboxRouteLineApi5;
                        routeLineExpressionProvider13 = routeLineExpressionProvider11;
                        routeLineExpressionProvider14 = routeLineExpressionProvider9;
                        final Pair<Integer, Integer> pair13 = pair10;
                        final double d40 = d31;
                        routeLineExpressionProvider15 = routeLineExpressionProvider10;
                        featureCollection27 = featureCollection26;
                        final int i23 = i17;
                        routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d40, routeLineColorResources, i23);
                            }
                        };
                        final int i24 = i17;
                        routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d40, routeLineColorResources, i24);
                            }
                        };
                        final double d41 = d31;
                        routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d41, routeLineColorResources);
                            }
                        };
                        routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d41, routeLineColorResources);
                            }
                        };
                        routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair13);
                            }
                        };
                        routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair13);
                            }
                        };
                        RouteLineExpressionProvider routeLineExpressionProvider44 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                            }
                        };
                        d34 = d41;
                        routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                            }
                        };
                        routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                            }
                        };
                        d35 = d33;
                        routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair12);
                            }
                        };
                        routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair12);
                            }
                        };
                        routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                            }
                        };
                        routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                            }
                        };
                        routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                            }
                        };
                        anonymousClass1.L$0 = mapboxRouteLineApi5;
                        anonymousClass1.L$1 = routeFeatureData13;
                        anonymousClass1.L$2 = primaryRouteSource;
                        mapboxRouteLineApi6 = mapboxRouteLineApi5;
                        anonymousClass1.L$3 = featureCollection25;
                        anonymousClass1.L$4 = featureCollection24;
                        anonymousClass1.L$5 = featureCollection27;
                        anonymousClass1.L$6 = routeLineExpressionProvider15;
                        anonymousClass1.L$7 = routeLineExpressionProvider14;
                        anonymousClass1.L$8 = routeLineExpressionProvider13;
                        anonymousClass1.L$9 = routeLineExpressionProvider12;
                        anonymousClass1.L$10 = routeLineExpressionProvider16;
                        anonymousClass1.L$11 = routeLineExpressionProvider17;
                        anonymousClass1.L$12 = routeLineExpressionProvider18;
                        anonymousClass1.L$13 = routeLineExpressionProvider19;
                        anonymousClass1.L$14 = routeLineExpressionProvider20;
                        anonymousClass1.L$15 = routeLineExpressionProvider44;
                        anonymousClass1.L$16 = routeLineExpressionProvider21;
                        anonymousClass1.L$17 = routeLineExpressionProvider22;
                        anonymousClass1.L$18 = routeLineExpressionProvider23;
                        anonymousClass1.L$19 = routeLineExpressionProvider24;
                        routeLineExpressionProvider28 = routeLineExpressionProvider44;
                        anonymousClass1.L$20 = routeLineExpressionProvider25;
                        anonymousClass1.L$21 = routeLineExpressionProvider26;
                        anonymousClass1.L$22 = routeLineExpressionProvider27;
                        i18 = i17;
                        anonymousClass1.I$0 = i18;
                        anonymousClass1.D$0 = d34;
                        anonymousClass1.D$1 = d35;
                        anonymousClass1.D$2 = d32;
                        anonymousClass1.label = 7;
                        objC = u0Var18.c(anonymousClass1);
                        if (objC == obj10) {
                            return obj10;
                        }
                        routeLineExpressionProvider29 = routeLineExpressionProvider25;
                        routeLineExpressionProvider30 = routeLineExpressionProvider27;
                        routeLineExpressionProvider31 = routeLineExpressionProvider24;
                        alternativeRoute1FeatureCollection = featureCollection25;
                        routeLineExpressionProvider32 = routeLineExpressionProvider26;
                        mapboxRouteLineApi7 = mapboxRouteLineApi6;
                        routeLineExpressionProvider33 = routeLineExpressionProvider15;
                        routeLineExpressionProvider34 = routeLineExpressionProvider20;
                        routeLineExpressionProvider35 = routeLineExpressionProvider16;
                        d36 = d35;
                        routeLineExpressionProvider36 = routeLineExpressionProvider22;
                        routeLineExpressionProvider37 = routeLineExpressionProvider18;
                        featureCollection28 = featureCollection27;
                        routeLineExpressionProvider38 = routeLineExpressionProvider19;
                        routeLineExpressionProvider39 = routeLineExpressionProvider13;
                        routeLineExpressionProvider40 = routeLineExpressionProvider17;
                        routeFeatureData14 = routeFeatureData13;
                        i19 = i18;
                        routeLineExpressionProvider41 = routeLineExpressionProvider21;
                        alternativeRoute2FeatureCollection = featureCollection24;
                        routeLineExpressionProvider42 = routeLineExpressionProvider12;
                        if (objC != null) {
                            final Expression expression4 = (Expression) objC;
                            routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression4);
                                }
                            };
                        } else {
                            routeLineExpressionProvider43 = null;
                        }
                        if (routeFeatureData14 == null && (route5 = routeFeatureData14.getRoute()) != null) {
                            directionsRoute3 = route5.getDirectionsRoute();
                        } else {
                            directionsRoute3 = null;
                        }
                        if (directionsRoute3 != null || (listLegs3 = directionsRoute3.legs()) == null || listLegs3.size() <= 1) {
                            final Expression routeLineExpression$libnavui_maps_release = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                            routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release);
                                }
                            }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release);
                                }
                            }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release);
                                }
                            }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release);
                                }
                            }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release);
                                }
                            }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                                @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                                public final Expression generateExpression() {
                                    return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release);
                                }
                            }, null);
                        } else {
                            List<RouteLineExpressionData> list4 = mapboxRouteLineApi7.routeLineExpressionData;
                            Double dDistance = directionsRoute3.distance();
                            Intrinsics.i(dDistance, "route.distance()");
                            routeLineDynamicData = mapboxRouteLineApi7.getRouteLineDynamicDataForMaskingLayers$libnavui_maps_release(list4, dDistance.doubleValue(), i19);
                        }
                        Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                        RouteLineData routeLineData = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                        Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                        RouteLineData routeLineData2 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                        Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                        List listN = kotlin.collections.f.n(routeLineData2, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                        FeatureCollection wayPointsFeatureCollection = featureCollection28;
                        Intrinsics.i(wayPointsFeatureCollection, "wayPointsFeatureCollection");
                        Expected expectedCreateValue = ExpectedFactory.createValue(new RouteSetValue(routeLineData, listN, wayPointsFeatureCollection, routeLineDynamicData));
                        Intrinsics.i(expectedCreateValue, "createValue(\n           …a\n            )\n        )");
                        return expectedCreateValue;
                    }
                    i12 = i11;
                    u0VarB5 = null;
                    if (u0VarB5 == null) {
                        routeFeatureData10 = routeFeatureData4;
                        i14 = i12;
                        mapboxRouteLineApi4 = mapboxRouteLineApi2;
                        pair8 = pair3;
                        featureCollection17 = featureCollection10;
                        featureCollection18 = featureCollection11;
                        d24 = d16;
                        d25 = d15;
                        u0 u0Var19 = u0Var5;
                        routeLineExpressionProvider4 = routeLineExpressionProvider;
                        u0Var9 = u0Var19;
                        double d312 = d12;
                        u0Var10 = u0Var4;
                        featureCollection19 = featureCollection5;
                        obj6 = obj3;
                        d26 = d312;
                    } else {
                        routeFeatureData5 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                        if (routeFeatureData5 != null) {
                            z6 = true;
                        } else {
                            z6 = true;
                            if (listLegs.size() > 1) {
                            }
                        }
                        if (z7 == z6) {
                            anonymousClass1.L$0 = mapboxRouteLineApi2;
                            anonymousClass1.L$1 = routeFeatureData4;
                            anonymousClass1.L$2 = pair3;
                            anonymousClass1.L$3 = pair2;
                            anonymousClass1.L$4 = u0Var4;
                            anonymousClass1.L$5 = u0Var;
                            anonymousClass1.L$6 = u0Var5;
                            anonymousClass1.L$7 = featureCollection11;
                            anonymousClass1.L$8 = featureCollection12;
                            anonymousClass1.L$9 = featureCollection5;
                            anonymousClass1.L$10 = featureCollection10;
                            anonymousClass1.L$11 = routeLineExpressionProvider;
                            anonymousClass1.L$12 = mapboxRouteLineApi2;
                            i15 = i12;
                            anonymousClass1.I$0 = i15;
                            pair6 = pair3;
                            routeFeatureData8 = routeFeatureData4;
                            anonymousClass1.D$0 = d16;
                            anonymousClass1.D$1 = d15;
                            d21 = d12;
                            anonymousClass1.D$2 = d21;
                            anonymousClass1.label = 4;
                            objC = u0VarB5.c(anonymousClass1);
                            obj5 = obj3;
                            if (objC == obj5) {
                                return obj5;
                            }
                            d18 = d21;
                            routeLineExpressionProvider3 = routeLineExpressionProvider;
                            u0Var7 = u0Var4;
                            d22 = d15;
                            pair5 = pair6;
                            mapboxRouteLineApi3 = mapboxRouteLineApi2;
                            pair7 = pair2;
                            featureCollection16 = featureCollection10;
                            double d313 = d16;
                            routeFeatureData9 = routeFeatureData8;
                            featureCollection15 = featureCollection12;
                            u0Var8 = u0Var5;
                            featureCollection14 = featureCollection5;
                            d23 = d313;
                            mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                            Unit unit3 = Unit.f48771a;
                            routeLineExpressionProvider2 = routeLineExpressionProvider3;
                            mapboxRouteLineApi2 = mapboxRouteLineApi3;
                            obj4 = obj5;
                            i14 = i15;
                            routeFeatureData7 = routeFeatureData9;
                            featureCollection13 = featureCollection16;
                            pair2 = pair7;
                            u0 u0Var110 = u0Var7;
                            u0Var6 = u0Var8;
                            u0Var4 = u0Var110;
                            d20 = d23;
                            d19 = d22;
                        } else {
                            routeFeatureData6 = routeFeatureData4;
                            d17 = d12;
                            i13 = i12;
                            pair4 = pair3;
                            obj4 = obj3;
                            if (z7) {
                                throw new NoWhenBranchMatchedException();
                            }
                            kotlinx.coroutines.l.d(mapboxRouteLineApi2.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$buildDrawRoutesState$3$1(mapboxRouteLineApi2, u0VarB5, null), 2, null);
                            routeFeatureData7 = routeFeatureData6;
                            routeLineExpressionProvider2 = routeLineExpressionProvider;
                            i14 = i13;
                            u0Var6 = u0Var5;
                            d18 = d17;
                            featureCollection13 = featureCollection10;
                            featureCollection14 = featureCollection5;
                            d19 = d15;
                            pair5 = pair4;
                            featureCollection15 = featureCollection12;
                            d20 = d16;
                        }
                        RouteFeatureData routeFeatureData18 = routeFeatureData7;
                        mapboxRouteLineApi4 = mapboxRouteLineApi2;
                        pair8 = pair5;
                        d25 = d19;
                        featureCollection18 = featureCollection11;
                        FeatureCollection featureCollection211 = featureCollection14;
                        routeLineExpressionProvider4 = routeLineExpressionProvider2;
                        routeFeatureData10 = routeFeatureData18;
                        double d314 = d18;
                        obj6 = obj4;
                        u0Var10 = u0Var4;
                        featureCollection17 = featureCollection13;
                        featureCollection19 = featureCollection211;
                        d24 = d20;
                        u0Var9 = u0Var6;
                        featureCollection12 = featureCollection15;
                        d26 = d314;
                    }
                    anonymousClass1.L$0 = mapboxRouteLineApi4;
                    anonymousClass1.L$1 = routeFeatureData10;
                    anonymousClass1.L$2 = pair8;
                    anonymousClass1.L$3 = pair2;
                    anonymousClass1.L$4 = u0Var;
                    anonymousClass1.L$5 = u0Var9;
                    anonymousClass1.L$6 = featureCollection18;
                    anonymousClass1.L$7 = featureCollection12;
                    anonymousClass1.L$8 = featureCollection19;
                    anonymousClass1.L$9 = featureCollection17;
                    anonymousClass1.L$10 = routeLineExpressionProvider4;
                    anonymousClass1.L$11 = null;
                    anonymousClass1.L$12 = null;
                    anonymousClass1.I$0 = i14;
                    anonymousClass1.D$0 = d24;
                    d27 = d24;
                    d28 = d25;
                    anonymousClass1.D$1 = d28;
                    pair9 = pair8;
                    routeFeatureData11 = routeFeatureData10;
                    anonymousClass1.D$2 = d26;
                    anonymousClass1.label = 5;
                    objC = u0Var10.c(anonymousClass1);
                    obj7 = obj6;
                    if (objC == obj7) {
                        return obj7;
                    }
                    obj8 = obj7;
                    u0Var11 = u0Var;
                    routeLineExpressionProvider5 = routeLineExpressionProvider4;
                    i16 = i14;
                    d29 = d27;
                    FeatureCollection featureCollection32 = featureCollection18;
                    featureCollection20 = featureCollection17;
                    routeFeatureData12 = routeFeatureData11;
                    d30 = d28;
                    featureCollection21 = featureCollection32;
                    u0 u0Var111 = u0Var9;
                    featureCollection22 = featureCollection12;
                    featureCollection23 = featureCollection19;
                    u0Var12 = u0Var111;
                    if (objC != null) {
                        final Expression expression5 = (Expression) objC;
                        routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression5);
                            }
                        };
                    } else {
                        routeLineExpressionProvider6 = null;
                    }
                    anonymousClass1.L$0 = mapboxRouteLineApi4;
                    anonymousClass1.L$1 = routeFeatureData12;
                    anonymousClass1.L$2 = pair9;
                    anonymousClass1.L$3 = pair2;
                    anonymousClass1.L$4 = u0Var12;
                    anonymousClass1.L$5 = featureCollection21;
                    anonymousClass1.L$6 = featureCollection22;
                    anonymousClass1.L$7 = featureCollection23;
                    anonymousClass1.L$8 = featureCollection20;
                    anonymousClass1.L$9 = routeLineExpressionProvider5;
                    anonymousClass1.L$10 = routeLineExpressionProvider6;
                    anonymousClass1.I$0 = i16;
                    anonymousClass1.D$0 = d29;
                    routeLineExpressionProvider7 = routeLineExpressionProvider5;
                    routeLineExpressionProvider8 = routeLineExpressionProvider6;
                    anonymousClass1.D$1 = d30;
                    anonymousClass1.D$2 = d26;
                    anonymousClass1.label = 6;
                    objC = u0Var11.c(anonymousClass1);
                    obj9 = obj8;
                    if (objC == obj9) {
                        return obj9;
                    }
                    featureCollection24 = featureCollection23;
                    featureCollection25 = featureCollection22;
                    d31 = d29;
                    pair10 = pair9;
                    routeLineExpressionProvider9 = routeLineExpressionProvider8;
                    mapboxRouteLineApi5 = mapboxRouteLineApi4;
                    pair11 = pair2;
                    featureCollection26 = featureCollection20;
                    d32 = d26;
                    i17 = i16;
                    d33 = d30;
                    FeatureCollection featureCollection33 = featureCollection21;
                    routeFeatureData13 = routeFeatureData12;
                    u0Var13 = u0Var12;
                    routeLineExpressionProvider10 = routeLineExpressionProvider7;
                    primaryRouteSource = featureCollection33;
                    if (objC != null) {
                        final Expression expression6 = (Expression) objC;
                        routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression6);
                            }
                        };
                    } else {
                        routeLineExpressionProvider11 = null;
                    }
                    final RouteLineColorResources routeLineColorResources2 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                    obj10 = obj9;
                    u0 u0Var112 = u0Var13;
                    final Pair pair14 = pair11;
                    final MapboxRouteLineApi mapboxRouteLineApi9 = mapboxRouteLineApi5;
                    routeLineExpressionProvider13 = routeLineExpressionProvider11;
                    routeLineExpressionProvider14 = routeLineExpressionProvider9;
                    final Pair pair15 = pair10;
                    final double d42 = d31;
                    routeLineExpressionProvider15 = routeLineExpressionProvider10;
                    featureCollection27 = featureCollection26;
                    final int i25 = i17;
                    routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d42, routeLineColorResources2, i25);
                        }
                    };
                    final int i26 = i17;
                    routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d42, routeLineColorResources2, i26);
                        }
                    };
                    final double d43 = d31;
                    routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d43, routeLineColorResources2);
                        }
                    };
                    routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d43, routeLineColorResources2);
                        }
                    };
                    routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair15);
                        }
                    };
                    routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair15);
                        }
                    };
                    RouteLineExpressionProvider routeLineExpressionProvider45 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                        }
                    };
                    d34 = d43;
                    routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                        }
                    };
                    routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                        }
                    };
                    d35 = d33;
                    routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair14);
                        }
                    };
                    routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair14);
                        }
                    };
                    routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                        }
                    };
                    routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                        }
                    };
                    routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                        }
                    };
                    anonymousClass1.L$0 = mapboxRouteLineApi5;
                    anonymousClass1.L$1 = routeFeatureData13;
                    anonymousClass1.L$2 = primaryRouteSource;
                    mapboxRouteLineApi6 = mapboxRouteLineApi5;
                    anonymousClass1.L$3 = featureCollection25;
                    anonymousClass1.L$4 = featureCollection24;
                    anonymousClass1.L$5 = featureCollection27;
                    anonymousClass1.L$6 = routeLineExpressionProvider15;
                    anonymousClass1.L$7 = routeLineExpressionProvider14;
                    anonymousClass1.L$8 = routeLineExpressionProvider13;
                    anonymousClass1.L$9 = routeLineExpressionProvider12;
                    anonymousClass1.L$10 = routeLineExpressionProvider16;
                    anonymousClass1.L$11 = routeLineExpressionProvider17;
                    anonymousClass1.L$12 = routeLineExpressionProvider18;
                    anonymousClass1.L$13 = routeLineExpressionProvider19;
                    anonymousClass1.L$14 = routeLineExpressionProvider20;
                    anonymousClass1.L$15 = routeLineExpressionProvider45;
                    anonymousClass1.L$16 = routeLineExpressionProvider21;
                    anonymousClass1.L$17 = routeLineExpressionProvider22;
                    anonymousClass1.L$18 = routeLineExpressionProvider23;
                    anonymousClass1.L$19 = routeLineExpressionProvider24;
                    routeLineExpressionProvider28 = routeLineExpressionProvider45;
                    anonymousClass1.L$20 = routeLineExpressionProvider25;
                    anonymousClass1.L$21 = routeLineExpressionProvider26;
                    anonymousClass1.L$22 = routeLineExpressionProvider27;
                    i18 = i17;
                    anonymousClass1.I$0 = i18;
                    anonymousClass1.D$0 = d34;
                    anonymousClass1.D$1 = d35;
                    anonymousClass1.D$2 = d32;
                    anonymousClass1.label = 7;
                    objC = u0Var112.c(anonymousClass1);
                    if (objC == obj10) {
                        return obj10;
                    }
                    routeLineExpressionProvider29 = routeLineExpressionProvider25;
                    routeLineExpressionProvider30 = routeLineExpressionProvider27;
                    routeLineExpressionProvider31 = routeLineExpressionProvider24;
                    alternativeRoute1FeatureCollection = featureCollection25;
                    routeLineExpressionProvider32 = routeLineExpressionProvider26;
                    mapboxRouteLineApi7 = mapboxRouteLineApi6;
                    routeLineExpressionProvider33 = routeLineExpressionProvider15;
                    routeLineExpressionProvider34 = routeLineExpressionProvider20;
                    routeLineExpressionProvider35 = routeLineExpressionProvider16;
                    d36 = d35;
                    routeLineExpressionProvider36 = routeLineExpressionProvider22;
                    routeLineExpressionProvider37 = routeLineExpressionProvider18;
                    featureCollection28 = featureCollection27;
                    routeLineExpressionProvider38 = routeLineExpressionProvider19;
                    routeLineExpressionProvider39 = routeLineExpressionProvider13;
                    routeLineExpressionProvider40 = routeLineExpressionProvider17;
                    routeFeatureData14 = routeFeatureData13;
                    i19 = i18;
                    routeLineExpressionProvider41 = routeLineExpressionProvider21;
                    alternativeRoute2FeatureCollection = featureCollection24;
                    routeLineExpressionProvider42 = routeLineExpressionProvider12;
                    if (objC != null) {
                        final Expression expression7 = (Expression) objC;
                        routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression7);
                            }
                        };
                    } else {
                        routeLineExpressionProvider43 = null;
                    }
                    if (routeFeatureData14 == null) {
                        directionsRoute3 = null;
                    } else {
                        directionsRoute3 = route5.getDirectionsRoute();
                    }
                    if (directionsRoute3 != null) {
                        final Expression routeLineExpression$libnavui_maps_release2 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                        routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release2);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release2);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release2);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release2);
                            }
                        }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release2);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release2);
                            }
                        }, null);
                    } else {
                        final Expression routeLineExpression$libnavui_maps_release3 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                        routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release3);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release3);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release3);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release3);
                            }
                        }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release3);
                            }
                        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                            public final Expression generateExpression() {
                                return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release3);
                            }
                        }, null);
                    }
                    Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                    RouteLineData routeLineData3 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                    Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                    RouteLineData routeLineData4 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                    Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                    List listN2 = kotlin.collections.f.n(routeLineData4, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                    FeatureCollection wayPointsFeatureCollection2 = featureCollection28;
                    Intrinsics.i(wayPointsFeatureCollection2, "wayPointsFeatureCollection");
                    Expected expectedCreateValue2 = ExpectedFactory.createValue(new RouteSetValue(routeLineData3, listN2, wayPointsFeatureCollection2, routeLineDynamicData));
                    Intrinsics.i(expectedCreateValue2, "createValue(\n           …a\n            )\n        )");
                    return expectedCreateValue2;
                }
                i12 = i11;
                u0VarB5 = kotlinx.coroutines.l.b(mapboxRouteLineApi2.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(pair, mapboxRouteLineApi2, null), 3, null);
                if (u0VarB5 == null) {
                    routeFeatureData10 = routeFeatureData4;
                    i14 = i12;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair3;
                    featureCollection17 = featureCollection10;
                    featureCollection18 = featureCollection11;
                    d24 = d16;
                    d25 = d15;
                    u0 u0Var113 = u0Var5;
                    routeLineExpressionProvider4 = routeLineExpressionProvider;
                    u0Var9 = u0Var113;
                    double d315 = d12;
                    u0Var10 = u0Var4;
                    featureCollection19 = featureCollection5;
                    obj6 = obj3;
                    d26 = d315;
                } else {
                    routeFeatureData5 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                    if (routeFeatureData5 != null) {
                        z6 = true;
                    } else {
                        z6 = true;
                        if (listLegs.size() > 1) {
                        }
                    }
                    if (z7 == z6) {
                        anonymousClass1.L$0 = mapboxRouteLineApi2;
                        anonymousClass1.L$1 = routeFeatureData4;
                        anonymousClass1.L$2 = pair3;
                        anonymousClass1.L$3 = pair2;
                        anonymousClass1.L$4 = u0Var4;
                        anonymousClass1.L$5 = u0Var;
                        anonymousClass1.L$6 = u0Var5;
                        anonymousClass1.L$7 = featureCollection11;
                        anonymousClass1.L$8 = featureCollection12;
                        anonymousClass1.L$9 = featureCollection5;
                        anonymousClass1.L$10 = featureCollection10;
                        anonymousClass1.L$11 = routeLineExpressionProvider;
                        anonymousClass1.L$12 = mapboxRouteLineApi2;
                        i15 = i12;
                        anonymousClass1.I$0 = i15;
                        pair6 = pair3;
                        routeFeatureData8 = routeFeatureData4;
                        anonymousClass1.D$0 = d16;
                        anonymousClass1.D$1 = d15;
                        d21 = d12;
                        anonymousClass1.D$2 = d21;
                        anonymousClass1.label = 4;
                        objC = u0VarB5.c(anonymousClass1);
                        obj5 = obj3;
                        if (objC == obj5) {
                            return obj5;
                        }
                        d18 = d21;
                        routeLineExpressionProvider3 = routeLineExpressionProvider;
                        u0Var7 = u0Var4;
                        d22 = d15;
                        pair5 = pair6;
                        mapboxRouteLineApi3 = mapboxRouteLineApi2;
                        pair7 = pair2;
                        featureCollection16 = featureCollection10;
                        double d316 = d16;
                        routeFeatureData9 = routeFeatureData8;
                        featureCollection15 = featureCollection12;
                        u0Var8 = u0Var5;
                        featureCollection14 = featureCollection5;
                        d23 = d316;
                        mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                        Unit unit4 = Unit.f48771a;
                        routeLineExpressionProvider2 = routeLineExpressionProvider3;
                        mapboxRouteLineApi2 = mapboxRouteLineApi3;
                        obj4 = obj5;
                        i14 = i15;
                        routeFeatureData7 = routeFeatureData9;
                        featureCollection13 = featureCollection16;
                        pair2 = pair7;
                        u0 u0Var114 = u0Var7;
                        u0Var6 = u0Var8;
                        u0Var4 = u0Var114;
                        d20 = d23;
                        d19 = d22;
                    } else {
                        routeFeatureData6 = routeFeatureData4;
                        d17 = d12;
                        i13 = i12;
                        pair4 = pair3;
                        obj4 = obj3;
                        if (z7) {
                            throw new NoWhenBranchMatchedException();
                        }
                        kotlinx.coroutines.l.d(mapboxRouteLineApi2.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$buildDrawRoutesState$3$1(mapboxRouteLineApi2, u0VarB5, null), 2, null);
                        routeFeatureData7 = routeFeatureData6;
                        routeLineExpressionProvider2 = routeLineExpressionProvider;
                        i14 = i13;
                        u0Var6 = u0Var5;
                        d18 = d17;
                        featureCollection13 = featureCollection10;
                        featureCollection14 = featureCollection5;
                        d19 = d15;
                        pair5 = pair4;
                        featureCollection15 = featureCollection12;
                        d20 = d16;
                    }
                    RouteFeatureData routeFeatureData19 = routeFeatureData7;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair5;
                    d25 = d19;
                    featureCollection18 = featureCollection11;
                    FeatureCollection featureCollection212 = featureCollection14;
                    routeLineExpressionProvider4 = routeLineExpressionProvider2;
                    routeFeatureData10 = routeFeatureData19;
                    double d317 = d18;
                    obj6 = obj4;
                    u0Var10 = u0Var4;
                    featureCollection17 = featureCollection13;
                    featureCollection19 = featureCollection212;
                    d24 = d20;
                    u0Var9 = u0Var6;
                    featureCollection12 = featureCollection15;
                    d26 = d317;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData10;
                anonymousClass1.L$2 = pair8;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var;
                anonymousClass1.L$5 = u0Var9;
                anonymousClass1.L$6 = featureCollection18;
                anonymousClass1.L$7 = featureCollection12;
                anonymousClass1.L$8 = featureCollection19;
                anonymousClass1.L$9 = featureCollection17;
                anonymousClass1.L$10 = routeLineExpressionProvider4;
                anonymousClass1.L$11 = null;
                anonymousClass1.L$12 = null;
                anonymousClass1.I$0 = i14;
                anonymousClass1.D$0 = d24;
                d27 = d24;
                d28 = d25;
                anonymousClass1.D$1 = d28;
                pair9 = pair8;
                routeFeatureData11 = routeFeatureData10;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 5;
                objC = u0Var10.c(anonymousClass1);
                obj7 = obj6;
                if (objC == obj7) {
                    return obj7;
                }
                obj8 = obj7;
                u0Var11 = u0Var;
                routeLineExpressionProvider5 = routeLineExpressionProvider4;
                i16 = i14;
                d29 = d27;
                FeatureCollection featureCollection34 = featureCollection18;
                featureCollection20 = featureCollection17;
                routeFeatureData12 = routeFeatureData11;
                d30 = d28;
                featureCollection21 = featureCollection34;
                u0 u0Var115 = u0Var9;
                featureCollection22 = featureCollection12;
                featureCollection23 = featureCollection19;
                u0Var12 = u0Var115;
                if (objC != null) {
                    final Expression expression8 = (Expression) objC;
                    routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression8);
                        }
                    };
                } else {
                    routeLineExpressionProvider6 = null;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData12;
                anonymousClass1.L$2 = pair9;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var12;
                anonymousClass1.L$5 = featureCollection21;
                anonymousClass1.L$6 = featureCollection22;
                anonymousClass1.L$7 = featureCollection23;
                anonymousClass1.L$8 = featureCollection20;
                anonymousClass1.L$9 = routeLineExpressionProvider5;
                anonymousClass1.L$10 = routeLineExpressionProvider6;
                anonymousClass1.I$0 = i16;
                anonymousClass1.D$0 = d29;
                routeLineExpressionProvider7 = routeLineExpressionProvider5;
                routeLineExpressionProvider8 = routeLineExpressionProvider6;
                anonymousClass1.D$1 = d30;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 6;
                objC = u0Var11.c(anonymousClass1);
                obj9 = obj8;
                if (objC == obj9) {
                    return obj9;
                }
                featureCollection24 = featureCollection23;
                featureCollection25 = featureCollection22;
                d31 = d29;
                pair10 = pair9;
                routeLineExpressionProvider9 = routeLineExpressionProvider8;
                mapboxRouteLineApi5 = mapboxRouteLineApi4;
                pair11 = pair2;
                featureCollection26 = featureCollection20;
                d32 = d26;
                i17 = i16;
                d33 = d30;
                FeatureCollection featureCollection35 = featureCollection21;
                routeFeatureData13 = routeFeatureData12;
                u0Var13 = u0Var12;
                routeLineExpressionProvider10 = routeLineExpressionProvider7;
                primaryRouteSource = featureCollection35;
                if (objC != null) {
                    final Expression expression9 = (Expression) objC;
                    routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression9);
                        }
                    };
                } else {
                    routeLineExpressionProvider11 = null;
                }
                final RouteLineColorResources routeLineColorResources3 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                obj10 = obj9;
                u0 u0Var116 = u0Var13;
                final Pair pair16 = pair11;
                final MapboxRouteLineApi mapboxRouteLineApi10 = mapboxRouteLineApi5;
                routeLineExpressionProvider13 = routeLineExpressionProvider11;
                routeLineExpressionProvider14 = routeLineExpressionProvider9;
                final Pair pair17 = pair10;
                final double d44 = d31;
                routeLineExpressionProvider15 = routeLineExpressionProvider10;
                featureCollection27 = featureCollection26;
                final int i27 = i17;
                routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d44, routeLineColorResources3, i27);
                    }
                };
                final int i28 = i17;
                routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d44, routeLineColorResources3, i28);
                    }
                };
                final double d45 = d31;
                routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d45, routeLineColorResources3);
                    }
                };
                routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d45, routeLineColorResources3);
                    }
                };
                routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair17);
                    }
                };
                routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair17);
                    }
                };
                RouteLineExpressionProvider routeLineExpressionProvider46 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                    }
                };
                d34 = d45;
                routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                    }
                };
                routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                    }
                };
                d35 = d33;
                routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair16);
                    }
                };
                routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair16);
                    }
                };
                routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                    }
                };
                routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                    }
                };
                routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                    }
                };
                anonymousClass1.L$0 = mapboxRouteLineApi5;
                anonymousClass1.L$1 = routeFeatureData13;
                anonymousClass1.L$2 = primaryRouteSource;
                mapboxRouteLineApi6 = mapboxRouteLineApi5;
                anonymousClass1.L$3 = featureCollection25;
                anonymousClass1.L$4 = featureCollection24;
                anonymousClass1.L$5 = featureCollection27;
                anonymousClass1.L$6 = routeLineExpressionProvider15;
                anonymousClass1.L$7 = routeLineExpressionProvider14;
                anonymousClass1.L$8 = routeLineExpressionProvider13;
                anonymousClass1.L$9 = routeLineExpressionProvider12;
                anonymousClass1.L$10 = routeLineExpressionProvider16;
                anonymousClass1.L$11 = routeLineExpressionProvider17;
                anonymousClass1.L$12 = routeLineExpressionProvider18;
                anonymousClass1.L$13 = routeLineExpressionProvider19;
                anonymousClass1.L$14 = routeLineExpressionProvider20;
                anonymousClass1.L$15 = routeLineExpressionProvider46;
                anonymousClass1.L$16 = routeLineExpressionProvider21;
                anonymousClass1.L$17 = routeLineExpressionProvider22;
                anonymousClass1.L$18 = routeLineExpressionProvider23;
                anonymousClass1.L$19 = routeLineExpressionProvider24;
                routeLineExpressionProvider28 = routeLineExpressionProvider46;
                anonymousClass1.L$20 = routeLineExpressionProvider25;
                anonymousClass1.L$21 = routeLineExpressionProvider26;
                anonymousClass1.L$22 = routeLineExpressionProvider27;
                i18 = i17;
                anonymousClass1.I$0 = i18;
                anonymousClass1.D$0 = d34;
                anonymousClass1.D$1 = d35;
                anonymousClass1.D$2 = d32;
                anonymousClass1.label = 7;
                objC = u0Var116.c(anonymousClass1);
                if (objC == obj10) {
                    return obj10;
                }
                routeLineExpressionProvider29 = routeLineExpressionProvider25;
                routeLineExpressionProvider30 = routeLineExpressionProvider27;
                routeLineExpressionProvider31 = routeLineExpressionProvider24;
                alternativeRoute1FeatureCollection = featureCollection25;
                routeLineExpressionProvider32 = routeLineExpressionProvider26;
                mapboxRouteLineApi7 = mapboxRouteLineApi6;
                routeLineExpressionProvider33 = routeLineExpressionProvider15;
                routeLineExpressionProvider34 = routeLineExpressionProvider20;
                routeLineExpressionProvider35 = routeLineExpressionProvider16;
                d36 = d35;
                routeLineExpressionProvider36 = routeLineExpressionProvider22;
                routeLineExpressionProvider37 = routeLineExpressionProvider18;
                featureCollection28 = featureCollection27;
                routeLineExpressionProvider38 = routeLineExpressionProvider19;
                routeLineExpressionProvider39 = routeLineExpressionProvider13;
                routeLineExpressionProvider40 = routeLineExpressionProvider17;
                routeFeatureData14 = routeFeatureData13;
                i19 = i18;
                routeLineExpressionProvider41 = routeLineExpressionProvider21;
                alternativeRoute2FeatureCollection = featureCollection24;
                routeLineExpressionProvider42 = routeLineExpressionProvider12;
                if (objC != null) {
                    final Expression expression10 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression10);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release4 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release4);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release4);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release4);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release4);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release4);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release4);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release5 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release5);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release5);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release5);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release5);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release5);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release5);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData5 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData6 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN3 = kotlin.collections.f.n(routeLineData6, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection3 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection3, "wayPointsFeatureCollection");
                Expected expectedCreateValue3 = ExpectedFactory.createValue(new RouteSetValue(routeLineData5, listN3, wayPointsFeatureCollection3, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue3, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue3;
            case 1:
                i8 = anonymousClass1.I$0;
                MapboxRouteLineApi mapboxRouteLineApi11 = (MapboxRouteLineApi) anonymousClass1.L$0;
                ResultKt.b(objC);
                mapboxRouteLineApi = mapboxRouteLineApi11;
                int i29 = i8;
                List list5 = (List) objC;
                list = list5;
                if (list instanceof Collection) {
                    it = list.iterator();
                    i9 = 0;
                    while (it.hasNext()) {
                        if (((RouteFeatureData) it.next()).getLineString().coordinates().size() >= 2) {
                        }
                    }
                    if (i9 > 0) {
                        Expected expectedCreateError2 = ExpectedFactory.createError(new RouteLineError("The route geometry contained less than two coordinates. At least two coordinates are required to render a route line.", null));
                        Intrinsics.i(expectedCreateError2, "createError(\n           …          )\n            )");
                        return expectedCreateError2;
                    }
                } else {
                    it = list.iterator();
                    i9 = 0;
                    while (it.hasNext()) {
                        if (((RouteFeatureData) it.next()).getLineString().coordinates().size() >= 2) {
                        }
                    }
                    if (i9 > 0) {
                        Expected expectedCreateError3 = ExpectedFactory.createError(new RouteLineError("The route geometry contained less than two coordinates. At least two coordinates are required to render a route line.", null));
                        Intrinsics.i(expectedCreateError3, "createError(\n           …          )\n            )");
                        return expectedCreateError3;
                    }
                }
                mapboxRouteLineApi.routeFeatureData.clear();
                mapboxRouteLineApi.routeFeatureData.addAll(list5);
                List<RouteFeatureData> list6 = mapboxRouteLineApi.routeFeatureData;
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r4.hasNext()) {
                    if (Intrinsics.e(((RouteFeatureData) obj11).getRoute(), CollectionsKt___CollectionsKt.g0(mapboxRouteLineApi.routes))) {
                        arrayList.add(obj11);
                    } else {
                        arrayList2.add(obj11);
                    }
                }
                pair = new Pair(arrayList, arrayList2);
                routeFeatureData = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                routeFeatureData2 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.i());
                routeFeatureData3 = (RouteFeatureData) CollectionsKt___CollectionsKt.j0((List) pair.i(), 1);
                vanishingRouteLine = mapboxRouteLineApi.routeLineOptions.getVanishingRouteLine();
                if (vanishingRouteLine == null) {
                    vanishPointOffset = 0.0d;
                } else {
                    vanishPointOffset = vanishingRouteLine.getVanishPointOffset();
                }
                d7 = vanishPointOffset;
                u0VarB = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1(routeFeatureData, mapboxRouteLineApi, d7, i29, null), 3, null);
                if (routeFeatureData2 != null) {
                    dDoubleValue = 0.0d;
                } else {
                    dDoubleValue = d8.doubleValue();
                }
                MapboxRouteLineUtils mapboxRouteLineUtils2 = MapboxRouteLineUtils.INSTANCE;
                if (routeFeatureData2 == null) {
                    featureCollection = null;
                } else {
                    featureCollection = routeFeatureData2.getFeatureCollection();
                }
                matchingColors$libnavui_maps_release = mapboxRouteLineUtils2.getMatchingColors$libnavui_maps_release(featureCollection, mapboxRouteLineApi.routeLineOptions.getRouteStyleDescriptors(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteDefaultColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteCasingColor());
                if (routeFeatureData3 != null) {
                    dDoubleValue2 = 0.0d;
                } else {
                    dDoubleValue2 = d9.doubleValue();
                }
                if (routeFeatureData3 == null) {
                    featureCollection2 = null;
                } else {
                    featureCollection2 = routeFeatureData3.getFeatureCollection();
                }
                d10 = dDoubleValue2;
                matchingColors$libnavui_maps_release2 = mapboxRouteLineUtils2.getMatchingColors$libnavui_maps_release(featureCollection2, mapboxRouteLineApi.routeLineOptions.getRouteStyleDescriptors(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteDefaultColor(), mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteCasingColor());
                u0VarB2 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1(routeFeatureData2, mapboxRouteLineApi, null), 3, null);
                u0VarB3 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1(pair, routeFeatureData3, mapboxRouteLineApi, null), 3, null);
                u0VarB4 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1(routeFeatureData, mapboxRouteLineApi, i29, null), 3, null);
                d11 = dDoubleValue;
                u0 u0VarB8 = kotlinx.coroutines.l.b(mapboxRouteLineApi.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1(routeFeatureData, null), 3, null);
                if (routeFeatureData == null) {
                    featureCollection3 = null;
                } else {
                    featureCollection3 = routeFeatureData.getFeatureCollection();
                }
                if (featureCollection3 == null) {
                    featureCollection3 = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                }
                if (routeFeatureData2 == null) {
                    featureCollection4 = null;
                } else {
                    featureCollection4 = routeFeatureData2.getFeatureCollection();
                }
                if (featureCollection4 == null) {
                    featureCollection4 = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                }
                if (routeFeatureData3 == null) {
                    featureCollection5 = null;
                } else {
                    featureCollection5 = routeFeatureData3.getFeatureCollection();
                }
                if (featureCollection5 == null) {
                    featureCollection5 = FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k());
                }
                anonymousClass1.L$0 = mapboxRouteLineApi;
                anonymousClass1.L$1 = pair;
                anonymousClass1.L$2 = routeFeatureData;
                anonymousClass1.L$3 = u0VarB;
                anonymousClass1.L$4 = matchingColors$libnavui_maps_release;
                anonymousClass1.L$5 = matchingColors$libnavui_maps_release2;
                anonymousClass1.L$6 = u0VarB2;
                anonymousClass1.L$7 = u0VarB3;
                anonymousClass1.L$8 = u0VarB4;
                anonymousClass1.L$9 = featureCollection3;
                anonymousClass1.L$10 = featureCollection4;
                anonymousClass1.L$11 = featureCollection5;
                anonymousClass1.I$0 = i29;
                i10 = i29;
                anonymousClass1.D$0 = d7;
                anonymousClass1.D$1 = d11;
                anonymousClass1.D$2 = d10;
                anonymousClass1.label = 2;
                objC = u0VarB8.c(anonymousClass1);
                if (objC == objC2) {
                    return objC2;
                }
                d12 = d10;
                obj = objC2;
                featureCollection6 = featureCollection4;
                u0Var = u0VarB3;
                pair2 = matchingColors$libnavui_maps_release2;
                u0Var2 = u0VarB2;
                pair3 = matchingColors$libnavui_maps_release;
                d13 = d11;
                u0Var3 = u0VarB;
                featureCollection7 = featureCollection3;
                d14 = d7;
                featureCollection8 = (FeatureCollection) objC;
                anonymousClass1.L$0 = mapboxRouteLineApi;
                anonymousClass1.L$1 = pair;
                anonymousClass1.L$2 = routeFeatureData;
                anonymousClass1.L$3 = pair3;
                anonymousClass1.L$4 = pair2;
                anonymousClass1.L$5 = u0Var2;
                anonymousClass1.L$6 = u0Var;
                anonymousClass1.L$7 = u0VarB4;
                anonymousClass1.L$8 = featureCollection7;
                anonymousClass1.L$9 = featureCollection6;
                anonymousClass1.L$10 = featureCollection5;
                anonymousClass1.L$11 = featureCollection8;
                anonymousClass1.I$0 = i10;
                anonymousClass1.D$0 = d14;
                featureCollection9 = featureCollection6;
                anonymousClass1.D$1 = d13;
                anonymousClass1.D$2 = d12;
                anonymousClass1.label = 3;
                objC = u0Var3.c(anonymousClass1);
                obj2 = obj;
                if (objC == obj2) {
                    return obj2;
                }
                obj3 = obj2;
                mapboxRouteLineApi2 = mapboxRouteLineApi;
                d15 = d13;
                featureCollection10 = featureCollection8;
                RouteFeatureData routeFeatureData110 = routeFeatureData;
                featureCollection11 = featureCollection7;
                routeFeatureData4 = routeFeatureData110;
                u0Var4 = u0Var2;
                featureCollection12 = featureCollection9;
                d16 = d14;
                int i210 = i10;
                u0Var5 = u0VarB4;
                i11 = i210;
                if (objC != null) {
                    final Expression expression11 = (Expression) objC;
                    routeLineExpressionProvider = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.l
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2163buildDrawRoutesState$lambda32$lambda31(expression11);
                        }
                    };
                } else {
                    routeLineExpressionProvider = null;
                }
                if (mapboxRouteLineApi2.routeLineOptions.getVanishingRouteLine() != null) {
                    i12 = i11;
                    u0VarB5 = kotlinx.coroutines.l.b(mapboxRouteLineApi2.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(pair, mapboxRouteLineApi2, null), 3, null);
                } else {
                    i12 = i11;
                    u0VarB5 = kotlinx.coroutines.l.b(mapboxRouteLineApi2.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(pair, mapboxRouteLineApi2, null), 3, null);
                }
                if (u0VarB5 == null) {
                    routeFeatureData10 = routeFeatureData4;
                    i14 = i12;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair3;
                    featureCollection17 = featureCollection10;
                    featureCollection18 = featureCollection11;
                    d24 = d16;
                    d25 = d15;
                    u0 u0Var117 = u0Var5;
                    routeLineExpressionProvider4 = routeLineExpressionProvider;
                    u0Var9 = u0Var117;
                    double d318 = d12;
                    u0Var10 = u0Var4;
                    featureCollection19 = featureCollection5;
                    obj6 = obj3;
                    d26 = d318;
                } else {
                    routeFeatureData5 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                    if (routeFeatureData5 != null) {
                        z6 = true;
                    } else {
                        z6 = true;
                        if (listLegs.size() > 1) {
                        }
                    }
                    if (z7 == z6) {
                        anonymousClass1.L$0 = mapboxRouteLineApi2;
                        anonymousClass1.L$1 = routeFeatureData4;
                        anonymousClass1.L$2 = pair3;
                        anonymousClass1.L$3 = pair2;
                        anonymousClass1.L$4 = u0Var4;
                        anonymousClass1.L$5 = u0Var;
                        anonymousClass1.L$6 = u0Var5;
                        anonymousClass1.L$7 = featureCollection11;
                        anonymousClass1.L$8 = featureCollection12;
                        anonymousClass1.L$9 = featureCollection5;
                        anonymousClass1.L$10 = featureCollection10;
                        anonymousClass1.L$11 = routeLineExpressionProvider;
                        anonymousClass1.L$12 = mapboxRouteLineApi2;
                        i15 = i12;
                        anonymousClass1.I$0 = i15;
                        pair6 = pair3;
                        routeFeatureData8 = routeFeatureData4;
                        anonymousClass1.D$0 = d16;
                        anonymousClass1.D$1 = d15;
                        d21 = d12;
                        anonymousClass1.D$2 = d21;
                        anonymousClass1.label = 4;
                        objC = u0VarB5.c(anonymousClass1);
                        obj5 = obj3;
                        if (objC == obj5) {
                            return obj5;
                        }
                        d18 = d21;
                        routeLineExpressionProvider3 = routeLineExpressionProvider;
                        u0Var7 = u0Var4;
                        d22 = d15;
                        pair5 = pair6;
                        mapboxRouteLineApi3 = mapboxRouteLineApi2;
                        pair7 = pair2;
                        featureCollection16 = featureCollection10;
                        double d319 = d16;
                        routeFeatureData9 = routeFeatureData8;
                        featureCollection15 = featureCollection12;
                        u0Var8 = u0Var5;
                        featureCollection14 = featureCollection5;
                        d23 = d319;
                        mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                        Unit unit5 = Unit.f48771a;
                        routeLineExpressionProvider2 = routeLineExpressionProvider3;
                        mapboxRouteLineApi2 = mapboxRouteLineApi3;
                        obj4 = obj5;
                        i14 = i15;
                        routeFeatureData7 = routeFeatureData9;
                        featureCollection13 = featureCollection16;
                        pair2 = pair7;
                        u0 u0Var118 = u0Var7;
                        u0Var6 = u0Var8;
                        u0Var4 = u0Var118;
                        d20 = d23;
                        d19 = d22;
                    } else {
                        routeFeatureData6 = routeFeatureData4;
                        d17 = d12;
                        i13 = i12;
                        pair4 = pair3;
                        obj4 = obj3;
                        if (z7) {
                            throw new NoWhenBranchMatchedException();
                        }
                        kotlinx.coroutines.l.d(mapboxRouteLineApi2.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$buildDrawRoutesState$3$1(mapboxRouteLineApi2, u0VarB5, null), 2, null);
                        routeFeatureData7 = routeFeatureData6;
                        routeLineExpressionProvider2 = routeLineExpressionProvider;
                        i14 = i13;
                        u0Var6 = u0Var5;
                        d18 = d17;
                        featureCollection13 = featureCollection10;
                        featureCollection14 = featureCollection5;
                        d19 = d15;
                        pair5 = pair4;
                        featureCollection15 = featureCollection12;
                        d20 = d16;
                    }
                    RouteFeatureData routeFeatureData111 = routeFeatureData7;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair5;
                    d25 = d19;
                    featureCollection18 = featureCollection11;
                    FeatureCollection featureCollection213 = featureCollection14;
                    routeLineExpressionProvider4 = routeLineExpressionProvider2;
                    routeFeatureData10 = routeFeatureData111;
                    double d3110 = d18;
                    obj6 = obj4;
                    u0Var10 = u0Var4;
                    featureCollection17 = featureCollection13;
                    featureCollection19 = featureCollection213;
                    d24 = d20;
                    u0Var9 = u0Var6;
                    featureCollection12 = featureCollection15;
                    d26 = d3110;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData10;
                anonymousClass1.L$2 = pair8;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var;
                anonymousClass1.L$5 = u0Var9;
                anonymousClass1.L$6 = featureCollection18;
                anonymousClass1.L$7 = featureCollection12;
                anonymousClass1.L$8 = featureCollection19;
                anonymousClass1.L$9 = featureCollection17;
                anonymousClass1.L$10 = routeLineExpressionProvider4;
                anonymousClass1.L$11 = null;
                anonymousClass1.L$12 = null;
                anonymousClass1.I$0 = i14;
                anonymousClass1.D$0 = d24;
                d27 = d24;
                d28 = d25;
                anonymousClass1.D$1 = d28;
                pair9 = pair8;
                routeFeatureData11 = routeFeatureData10;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 5;
                objC = u0Var10.c(anonymousClass1);
                obj7 = obj6;
                if (objC == obj7) {
                    return obj7;
                }
                obj8 = obj7;
                u0Var11 = u0Var;
                routeLineExpressionProvider5 = routeLineExpressionProvider4;
                i16 = i14;
                d29 = d27;
                FeatureCollection featureCollection36 = featureCollection18;
                featureCollection20 = featureCollection17;
                routeFeatureData12 = routeFeatureData11;
                d30 = d28;
                featureCollection21 = featureCollection36;
                u0 u0Var119 = u0Var9;
                featureCollection22 = featureCollection12;
                featureCollection23 = featureCollection19;
                u0Var12 = u0Var119;
                if (objC != null) {
                    final Expression expression12 = (Expression) objC;
                    routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression12);
                        }
                    };
                } else {
                    routeLineExpressionProvider6 = null;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData12;
                anonymousClass1.L$2 = pair9;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var12;
                anonymousClass1.L$5 = featureCollection21;
                anonymousClass1.L$6 = featureCollection22;
                anonymousClass1.L$7 = featureCollection23;
                anonymousClass1.L$8 = featureCollection20;
                anonymousClass1.L$9 = routeLineExpressionProvider5;
                anonymousClass1.L$10 = routeLineExpressionProvider6;
                anonymousClass1.I$0 = i16;
                anonymousClass1.D$0 = d29;
                routeLineExpressionProvider7 = routeLineExpressionProvider5;
                routeLineExpressionProvider8 = routeLineExpressionProvider6;
                anonymousClass1.D$1 = d30;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 6;
                objC = u0Var11.c(anonymousClass1);
                obj9 = obj8;
                if (objC == obj9) {
                    return obj9;
                }
                featureCollection24 = featureCollection23;
                featureCollection25 = featureCollection22;
                d31 = d29;
                pair10 = pair9;
                routeLineExpressionProvider9 = routeLineExpressionProvider8;
                mapboxRouteLineApi5 = mapboxRouteLineApi4;
                pair11 = pair2;
                featureCollection26 = featureCollection20;
                d32 = d26;
                i17 = i16;
                d33 = d30;
                FeatureCollection featureCollection37 = featureCollection21;
                routeFeatureData13 = routeFeatureData12;
                u0Var13 = u0Var12;
                routeLineExpressionProvider10 = routeLineExpressionProvider7;
                primaryRouteSource = featureCollection37;
                if (objC != null) {
                    final Expression expression13 = (Expression) objC;
                    routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression13);
                        }
                    };
                } else {
                    routeLineExpressionProvider11 = null;
                }
                final RouteLineColorResources routeLineColorResources4 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                obj10 = obj9;
                u0 u0Var1110 = u0Var13;
                final Pair pair18 = pair11;
                final MapboxRouteLineApi mapboxRouteLineApi12 = mapboxRouteLineApi5;
                routeLineExpressionProvider13 = routeLineExpressionProvider11;
                routeLineExpressionProvider14 = routeLineExpressionProvider9;
                final Pair pair19 = pair10;
                final double d46 = d31;
                routeLineExpressionProvider15 = routeLineExpressionProvider10;
                featureCollection27 = featureCollection26;
                final int i211 = i17;
                routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d46, routeLineColorResources4, i211);
                    }
                };
                final int i212 = i17;
                routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d46, routeLineColorResources4, i212);
                    }
                };
                final double d47 = d31;
                routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d47, routeLineColorResources4);
                    }
                };
                routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d47, routeLineColorResources4);
                    }
                };
                routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair19);
                    }
                };
                routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair19);
                    }
                };
                RouteLineExpressionProvider routeLineExpressionProvider47 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                    }
                };
                d34 = d47;
                routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                    }
                };
                routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                    }
                };
                d35 = d33;
                routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair18);
                    }
                };
                routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair18);
                    }
                };
                routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                    }
                };
                routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                    }
                };
                routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                    }
                };
                anonymousClass1.L$0 = mapboxRouteLineApi5;
                anonymousClass1.L$1 = routeFeatureData13;
                anonymousClass1.L$2 = primaryRouteSource;
                mapboxRouteLineApi6 = mapboxRouteLineApi5;
                anonymousClass1.L$3 = featureCollection25;
                anonymousClass1.L$4 = featureCollection24;
                anonymousClass1.L$5 = featureCollection27;
                anonymousClass1.L$6 = routeLineExpressionProvider15;
                anonymousClass1.L$7 = routeLineExpressionProvider14;
                anonymousClass1.L$8 = routeLineExpressionProvider13;
                anonymousClass1.L$9 = routeLineExpressionProvider12;
                anonymousClass1.L$10 = routeLineExpressionProvider16;
                anonymousClass1.L$11 = routeLineExpressionProvider17;
                anonymousClass1.L$12 = routeLineExpressionProvider18;
                anonymousClass1.L$13 = routeLineExpressionProvider19;
                anonymousClass1.L$14 = routeLineExpressionProvider20;
                anonymousClass1.L$15 = routeLineExpressionProvider47;
                anonymousClass1.L$16 = routeLineExpressionProvider21;
                anonymousClass1.L$17 = routeLineExpressionProvider22;
                anonymousClass1.L$18 = routeLineExpressionProvider23;
                anonymousClass1.L$19 = routeLineExpressionProvider24;
                routeLineExpressionProvider28 = routeLineExpressionProvider47;
                anonymousClass1.L$20 = routeLineExpressionProvider25;
                anonymousClass1.L$21 = routeLineExpressionProvider26;
                anonymousClass1.L$22 = routeLineExpressionProvider27;
                i18 = i17;
                anonymousClass1.I$0 = i18;
                anonymousClass1.D$0 = d34;
                anonymousClass1.D$1 = d35;
                anonymousClass1.D$2 = d32;
                anonymousClass1.label = 7;
                objC = u0Var1110.c(anonymousClass1);
                if (objC == obj10) {
                    return obj10;
                }
                routeLineExpressionProvider29 = routeLineExpressionProvider25;
                routeLineExpressionProvider30 = routeLineExpressionProvider27;
                routeLineExpressionProvider31 = routeLineExpressionProvider24;
                alternativeRoute1FeatureCollection = featureCollection25;
                routeLineExpressionProvider32 = routeLineExpressionProvider26;
                mapboxRouteLineApi7 = mapboxRouteLineApi6;
                routeLineExpressionProvider33 = routeLineExpressionProvider15;
                routeLineExpressionProvider34 = routeLineExpressionProvider20;
                routeLineExpressionProvider35 = routeLineExpressionProvider16;
                d36 = d35;
                routeLineExpressionProvider36 = routeLineExpressionProvider22;
                routeLineExpressionProvider37 = routeLineExpressionProvider18;
                featureCollection28 = featureCollection27;
                routeLineExpressionProvider38 = routeLineExpressionProvider19;
                routeLineExpressionProvider39 = routeLineExpressionProvider13;
                routeLineExpressionProvider40 = routeLineExpressionProvider17;
                routeFeatureData14 = routeFeatureData13;
                i19 = i18;
                routeLineExpressionProvider41 = routeLineExpressionProvider21;
                alternativeRoute2FeatureCollection = featureCollection24;
                routeLineExpressionProvider42 = routeLineExpressionProvider12;
                if (objC != null) {
                    final Expression expression14 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression14);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release6 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release6);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release6);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release6);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release6);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release6);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release6);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release7 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release7);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release7);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release7);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release7);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release7);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release7);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData7 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData8 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN4 = kotlin.collections.f.n(routeLineData8, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection4 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection4, "wayPointsFeatureCollection");
                Expected expectedCreateValue4 = ExpectedFactory.createValue(new RouteSetValue(routeLineData7, listN4, wayPointsFeatureCollection4, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue4, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue4;
            case 2:
                double d48 = anonymousClass1.D$2;
                double d49 = anonymousClass1.D$1;
                double d50 = anonymousClass1.D$0;
                int i30 = anonymousClass1.I$0;
                FeatureCollection featureCollection38 = (FeatureCollection) anonymousClass1.L$11;
                FeatureCollection featureCollection39 = (FeatureCollection) anonymousClass1.L$10;
                FeatureCollection featureCollection40 = (FeatureCollection) anonymousClass1.L$9;
                u0 u0Var20 = (u0) anonymousClass1.L$8;
                u0 u0Var21 = (u0) anonymousClass1.L$7;
                d12 = d48;
                u0 u0Var22 = (u0) anonymousClass1.L$6;
                Pair<Integer, Integer> pair20 = (Pair) anonymousClass1.L$5;
                Pair<Integer, Integer> pair21 = (Pair) anonymousClass1.L$4;
                u0 u0Var23 = (u0) anonymousClass1.L$3;
                RouteFeatureData routeFeatureData20 = (RouteFeatureData) anonymousClass1.L$2;
                Pair pair22 = (Pair) anonymousClass1.L$1;
                MapboxRouteLineApi mapboxRouteLineApi13 = (MapboxRouteLineApi) anonymousClass1.L$0;
                ResultKt.b(objC);
                featureCollection6 = featureCollection39;
                featureCollection5 = featureCollection38;
                mapboxRouteLineApi = mapboxRouteLineApi13;
                featureCollection7 = featureCollection40;
                pair = pair22;
                d13 = d49;
                d14 = d50;
                u0VarB4 = u0Var20;
                routeFeatureData = routeFeatureData20;
                pair2 = pair20;
                u0Var3 = u0Var23;
                u0Var2 = u0Var22;
                obj = objC2;
                pair3 = pair21;
                i10 = i30;
                u0Var = u0Var21;
                featureCollection8 = (FeatureCollection) objC;
                anonymousClass1.L$0 = mapboxRouteLineApi;
                anonymousClass1.L$1 = pair;
                anonymousClass1.L$2 = routeFeatureData;
                anonymousClass1.L$3 = pair3;
                anonymousClass1.L$4 = pair2;
                anonymousClass1.L$5 = u0Var2;
                anonymousClass1.L$6 = u0Var;
                anonymousClass1.L$7 = u0VarB4;
                anonymousClass1.L$8 = featureCollection7;
                anonymousClass1.L$9 = featureCollection6;
                anonymousClass1.L$10 = featureCollection5;
                anonymousClass1.L$11 = featureCollection8;
                anonymousClass1.I$0 = i10;
                anonymousClass1.D$0 = d14;
                featureCollection9 = featureCollection6;
                anonymousClass1.D$1 = d13;
                anonymousClass1.D$2 = d12;
                anonymousClass1.label = 3;
                objC = u0Var3.c(anonymousClass1);
                obj2 = obj;
                if (objC == obj2) {
                    return obj2;
                }
                obj3 = obj2;
                mapboxRouteLineApi2 = mapboxRouteLineApi;
                d15 = d13;
                featureCollection10 = featureCollection8;
                RouteFeatureData routeFeatureData112 = routeFeatureData;
                featureCollection11 = featureCollection7;
                routeFeatureData4 = routeFeatureData112;
                u0Var4 = u0Var2;
                featureCollection12 = featureCollection9;
                d16 = d14;
                int i213 = i10;
                u0Var5 = u0VarB4;
                i11 = i213;
                if (objC != null) {
                    final Expression expression15 = (Expression) objC;
                    routeLineExpressionProvider = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.l
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2163buildDrawRoutesState$lambda32$lambda31(expression15);
                        }
                    };
                } else {
                    routeLineExpressionProvider = null;
                }
                if (mapboxRouteLineApi2.routeLineOptions.getVanishingRouteLine() != null) {
                    i12 = i11;
                    u0VarB5 = kotlinx.coroutines.l.b(mapboxRouteLineApi2.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(pair, mapboxRouteLineApi2, null), 3, null);
                } else {
                    i12 = i11;
                    u0VarB5 = kotlinx.coroutines.l.b(mapboxRouteLineApi2.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(pair, mapboxRouteLineApi2, null), 3, null);
                }
                if (u0VarB5 == null) {
                    routeFeatureData10 = routeFeatureData4;
                    i14 = i12;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair3;
                    featureCollection17 = featureCollection10;
                    featureCollection18 = featureCollection11;
                    d24 = d16;
                    d25 = d15;
                    u0 u0Var1111 = u0Var5;
                    routeLineExpressionProvider4 = routeLineExpressionProvider;
                    u0Var9 = u0Var1111;
                    double d3111 = d12;
                    u0Var10 = u0Var4;
                    featureCollection19 = featureCollection5;
                    obj6 = obj3;
                    d26 = d3111;
                } else {
                    routeFeatureData5 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                    if (routeFeatureData5 != null) {
                        z6 = true;
                    } else {
                        z6 = true;
                        if (listLegs.size() > 1) {
                        }
                    }
                    if (z7 == z6) {
                        anonymousClass1.L$0 = mapboxRouteLineApi2;
                        anonymousClass1.L$1 = routeFeatureData4;
                        anonymousClass1.L$2 = pair3;
                        anonymousClass1.L$3 = pair2;
                        anonymousClass1.L$4 = u0Var4;
                        anonymousClass1.L$5 = u0Var;
                        anonymousClass1.L$6 = u0Var5;
                        anonymousClass1.L$7 = featureCollection11;
                        anonymousClass1.L$8 = featureCollection12;
                        anonymousClass1.L$9 = featureCollection5;
                        anonymousClass1.L$10 = featureCollection10;
                        anonymousClass1.L$11 = routeLineExpressionProvider;
                        anonymousClass1.L$12 = mapboxRouteLineApi2;
                        i15 = i12;
                        anonymousClass1.I$0 = i15;
                        pair6 = pair3;
                        routeFeatureData8 = routeFeatureData4;
                        anonymousClass1.D$0 = d16;
                        anonymousClass1.D$1 = d15;
                        d21 = d12;
                        anonymousClass1.D$2 = d21;
                        anonymousClass1.label = 4;
                        objC = u0VarB5.c(anonymousClass1);
                        obj5 = obj3;
                        if (objC == obj5) {
                            return obj5;
                        }
                        d18 = d21;
                        routeLineExpressionProvider3 = routeLineExpressionProvider;
                        u0Var7 = u0Var4;
                        d22 = d15;
                        pair5 = pair6;
                        mapboxRouteLineApi3 = mapboxRouteLineApi2;
                        pair7 = pair2;
                        featureCollection16 = featureCollection10;
                        double d3112 = d16;
                        routeFeatureData9 = routeFeatureData8;
                        featureCollection15 = featureCollection12;
                        u0Var8 = u0Var5;
                        featureCollection14 = featureCollection5;
                        d23 = d3112;
                        mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                        Unit unit6 = Unit.f48771a;
                        routeLineExpressionProvider2 = routeLineExpressionProvider3;
                        mapboxRouteLineApi2 = mapboxRouteLineApi3;
                        obj4 = obj5;
                        i14 = i15;
                        routeFeatureData7 = routeFeatureData9;
                        featureCollection13 = featureCollection16;
                        pair2 = pair7;
                        u0 u0Var1112 = u0Var7;
                        u0Var6 = u0Var8;
                        u0Var4 = u0Var1112;
                        d20 = d23;
                        d19 = d22;
                    } else {
                        routeFeatureData6 = routeFeatureData4;
                        d17 = d12;
                        i13 = i12;
                        pair4 = pair3;
                        obj4 = obj3;
                        if (z7) {
                            throw new NoWhenBranchMatchedException();
                        }
                        kotlinx.coroutines.l.d(mapboxRouteLineApi2.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$buildDrawRoutesState$3$1(mapboxRouteLineApi2, u0VarB5, null), 2, null);
                        routeFeatureData7 = routeFeatureData6;
                        routeLineExpressionProvider2 = routeLineExpressionProvider;
                        i14 = i13;
                        u0Var6 = u0Var5;
                        d18 = d17;
                        featureCollection13 = featureCollection10;
                        featureCollection14 = featureCollection5;
                        d19 = d15;
                        pair5 = pair4;
                        featureCollection15 = featureCollection12;
                        d20 = d16;
                    }
                    RouteFeatureData routeFeatureData113 = routeFeatureData7;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair5;
                    d25 = d19;
                    featureCollection18 = featureCollection11;
                    FeatureCollection featureCollection214 = featureCollection14;
                    routeLineExpressionProvider4 = routeLineExpressionProvider2;
                    routeFeatureData10 = routeFeatureData113;
                    double d3113 = d18;
                    obj6 = obj4;
                    u0Var10 = u0Var4;
                    featureCollection17 = featureCollection13;
                    featureCollection19 = featureCollection214;
                    d24 = d20;
                    u0Var9 = u0Var6;
                    featureCollection12 = featureCollection15;
                    d26 = d3113;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData10;
                anonymousClass1.L$2 = pair8;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var;
                anonymousClass1.L$5 = u0Var9;
                anonymousClass1.L$6 = featureCollection18;
                anonymousClass1.L$7 = featureCollection12;
                anonymousClass1.L$8 = featureCollection19;
                anonymousClass1.L$9 = featureCollection17;
                anonymousClass1.L$10 = routeLineExpressionProvider4;
                anonymousClass1.L$11 = null;
                anonymousClass1.L$12 = null;
                anonymousClass1.I$0 = i14;
                anonymousClass1.D$0 = d24;
                d27 = d24;
                d28 = d25;
                anonymousClass1.D$1 = d28;
                pair9 = pair8;
                routeFeatureData11 = routeFeatureData10;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 5;
                objC = u0Var10.c(anonymousClass1);
                obj7 = obj6;
                if (objC == obj7) {
                    return obj7;
                }
                obj8 = obj7;
                u0Var11 = u0Var;
                routeLineExpressionProvider5 = routeLineExpressionProvider4;
                i16 = i14;
                d29 = d27;
                FeatureCollection featureCollection310 = featureCollection18;
                featureCollection20 = featureCollection17;
                routeFeatureData12 = routeFeatureData11;
                d30 = d28;
                featureCollection21 = featureCollection310;
                u0 u0Var1113 = u0Var9;
                featureCollection22 = featureCollection12;
                featureCollection23 = featureCollection19;
                u0Var12 = u0Var1113;
                if (objC != null) {
                    final Expression expression16 = (Expression) objC;
                    routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression16);
                        }
                    };
                } else {
                    routeLineExpressionProvider6 = null;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData12;
                anonymousClass1.L$2 = pair9;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var12;
                anonymousClass1.L$5 = featureCollection21;
                anonymousClass1.L$6 = featureCollection22;
                anonymousClass1.L$7 = featureCollection23;
                anonymousClass1.L$8 = featureCollection20;
                anonymousClass1.L$9 = routeLineExpressionProvider5;
                anonymousClass1.L$10 = routeLineExpressionProvider6;
                anonymousClass1.I$0 = i16;
                anonymousClass1.D$0 = d29;
                routeLineExpressionProvider7 = routeLineExpressionProvider5;
                routeLineExpressionProvider8 = routeLineExpressionProvider6;
                anonymousClass1.D$1 = d30;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 6;
                objC = u0Var11.c(anonymousClass1);
                obj9 = obj8;
                if (objC == obj9) {
                    return obj9;
                }
                featureCollection24 = featureCollection23;
                featureCollection25 = featureCollection22;
                d31 = d29;
                pair10 = pair9;
                routeLineExpressionProvider9 = routeLineExpressionProvider8;
                mapboxRouteLineApi5 = mapboxRouteLineApi4;
                pair11 = pair2;
                featureCollection26 = featureCollection20;
                d32 = d26;
                i17 = i16;
                d33 = d30;
                FeatureCollection featureCollection311 = featureCollection21;
                routeFeatureData13 = routeFeatureData12;
                u0Var13 = u0Var12;
                routeLineExpressionProvider10 = routeLineExpressionProvider7;
                primaryRouteSource = featureCollection311;
                if (objC != null) {
                    final Expression expression17 = (Expression) objC;
                    routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression17);
                        }
                    };
                } else {
                    routeLineExpressionProvider11 = null;
                }
                final RouteLineColorResources routeLineColorResources5 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                obj10 = obj9;
                u0 u0Var1114 = u0Var13;
                final Pair pair110 = pair11;
                final MapboxRouteLineApi mapboxRouteLineApi14 = mapboxRouteLineApi5;
                routeLineExpressionProvider13 = routeLineExpressionProvider11;
                routeLineExpressionProvider14 = routeLineExpressionProvider9;
                final Pair pair111 = pair10;
                final double d410 = d31;
                routeLineExpressionProvider15 = routeLineExpressionProvider10;
                featureCollection27 = featureCollection26;
                final int i214 = i17;
                routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d410, routeLineColorResources5, i214);
                    }
                };
                final int i215 = i17;
                routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d410, routeLineColorResources5, i215);
                    }
                };
                final double d411 = d31;
                routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d411, routeLineColorResources5);
                    }
                };
                routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d411, routeLineColorResources5);
                    }
                };
                routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair111);
                    }
                };
                routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair111);
                    }
                };
                RouteLineExpressionProvider routeLineExpressionProvider48 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                    }
                };
                d34 = d411;
                routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                    }
                };
                routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                    }
                };
                d35 = d33;
                routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair110);
                    }
                };
                routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair110);
                    }
                };
                routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                    }
                };
                routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                    }
                };
                routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                    }
                };
                anonymousClass1.L$0 = mapboxRouteLineApi5;
                anonymousClass1.L$1 = routeFeatureData13;
                anonymousClass1.L$2 = primaryRouteSource;
                mapboxRouteLineApi6 = mapboxRouteLineApi5;
                anonymousClass1.L$3 = featureCollection25;
                anonymousClass1.L$4 = featureCollection24;
                anonymousClass1.L$5 = featureCollection27;
                anonymousClass1.L$6 = routeLineExpressionProvider15;
                anonymousClass1.L$7 = routeLineExpressionProvider14;
                anonymousClass1.L$8 = routeLineExpressionProvider13;
                anonymousClass1.L$9 = routeLineExpressionProvider12;
                anonymousClass1.L$10 = routeLineExpressionProvider16;
                anonymousClass1.L$11 = routeLineExpressionProvider17;
                anonymousClass1.L$12 = routeLineExpressionProvider18;
                anonymousClass1.L$13 = routeLineExpressionProvider19;
                anonymousClass1.L$14 = routeLineExpressionProvider20;
                anonymousClass1.L$15 = routeLineExpressionProvider48;
                anonymousClass1.L$16 = routeLineExpressionProvider21;
                anonymousClass1.L$17 = routeLineExpressionProvider22;
                anonymousClass1.L$18 = routeLineExpressionProvider23;
                anonymousClass1.L$19 = routeLineExpressionProvider24;
                routeLineExpressionProvider28 = routeLineExpressionProvider48;
                anonymousClass1.L$20 = routeLineExpressionProvider25;
                anonymousClass1.L$21 = routeLineExpressionProvider26;
                anonymousClass1.L$22 = routeLineExpressionProvider27;
                i18 = i17;
                anonymousClass1.I$0 = i18;
                anonymousClass1.D$0 = d34;
                anonymousClass1.D$1 = d35;
                anonymousClass1.D$2 = d32;
                anonymousClass1.label = 7;
                objC = u0Var1114.c(anonymousClass1);
                if (objC == obj10) {
                    return obj10;
                }
                routeLineExpressionProvider29 = routeLineExpressionProvider25;
                routeLineExpressionProvider30 = routeLineExpressionProvider27;
                routeLineExpressionProvider31 = routeLineExpressionProvider24;
                alternativeRoute1FeatureCollection = featureCollection25;
                routeLineExpressionProvider32 = routeLineExpressionProvider26;
                mapboxRouteLineApi7 = mapboxRouteLineApi6;
                routeLineExpressionProvider33 = routeLineExpressionProvider15;
                routeLineExpressionProvider34 = routeLineExpressionProvider20;
                routeLineExpressionProvider35 = routeLineExpressionProvider16;
                d36 = d35;
                routeLineExpressionProvider36 = routeLineExpressionProvider22;
                routeLineExpressionProvider37 = routeLineExpressionProvider18;
                featureCollection28 = featureCollection27;
                routeLineExpressionProvider38 = routeLineExpressionProvider19;
                routeLineExpressionProvider39 = routeLineExpressionProvider13;
                routeLineExpressionProvider40 = routeLineExpressionProvider17;
                routeFeatureData14 = routeFeatureData13;
                i19 = i18;
                routeLineExpressionProvider41 = routeLineExpressionProvider21;
                alternativeRoute2FeatureCollection = featureCollection24;
                routeLineExpressionProvider42 = routeLineExpressionProvider12;
                if (objC != null) {
                    final Expression expression18 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression18);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release8 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release8);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release8);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release8);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release8);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release8);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release8);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release9 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release9);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release9);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release9);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release9);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release9);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release9);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData9 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData10 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN5 = kotlin.collections.f.n(routeLineData10, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection5 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection5, "wayPointsFeatureCollection");
                Expected expectedCreateValue5 = ExpectedFactory.createValue(new RouteSetValue(routeLineData9, listN5, wayPointsFeatureCollection5, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue5, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue5;
            case 3:
                double d51 = anonymousClass1.D$2;
                double d52 = anonymousClass1.D$1;
                double d53 = anonymousClass1.D$0;
                int i31 = anonymousClass1.I$0;
                featureCollection10 = (FeatureCollection) anonymousClass1.L$11;
                featureCollection5 = (FeatureCollection) anonymousClass1.L$10;
                FeatureCollection featureCollection41 = (FeatureCollection) anonymousClass1.L$9;
                featureCollection11 = (FeatureCollection) anonymousClass1.L$8;
                u0Var5 = (u0) anonymousClass1.L$7;
                d12 = d51;
                u0 u0Var24 = (u0) anonymousClass1.L$6;
                u0 u0Var25 = (u0) anonymousClass1.L$5;
                Pair<Integer, Integer> pair23 = (Pair) anonymousClass1.L$4;
                Pair<Integer, Integer> pair24 = (Pair) anonymousClass1.L$3;
                RouteFeatureData routeFeatureData21 = (RouteFeatureData) anonymousClass1.L$2;
                Pair pair25 = (Pair) anonymousClass1.L$1;
                MapboxRouteLineApi mapboxRouteLineApi15 = (MapboxRouteLineApi) anonymousClass1.L$0;
                ResultKt.b(objC);
                mapboxRouteLineApi2 = mapboxRouteLineApi15;
                d16 = d53;
                i11 = i31;
                routeFeatureData4 = routeFeatureData21;
                u0Var = u0Var24;
                pair2 = pair23;
                obj3 = objC2;
                pair3 = pair24;
                u0Var4 = u0Var25;
                featureCollection12 = featureCollection41;
                pair = pair25;
                d15 = d52;
                if (objC != null) {
                    final Expression expression19 = (Expression) objC;
                    routeLineExpressionProvider = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.l
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2163buildDrawRoutesState$lambda32$lambda31(expression19);
                        }
                    };
                } else {
                    routeLineExpressionProvider = null;
                }
                if (mapboxRouteLineApi2.routeLineOptions.getVanishingRouteLine() != null) {
                    i12 = i11;
                    u0VarB5 = kotlinx.coroutines.l.b(mapboxRouteLineApi2.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(pair, mapboxRouteLineApi2, null), 3, null);
                } else {
                    i12 = i11;
                    u0VarB5 = kotlinx.coroutines.l.b(mapboxRouteLineApi2.jobControl.getScope(), null, null, new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(pair, mapboxRouteLineApi2, null), 3, null);
                }
                if (u0VarB5 == null) {
                    routeFeatureData10 = routeFeatureData4;
                    i14 = i12;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair3;
                    featureCollection17 = featureCollection10;
                    featureCollection18 = featureCollection11;
                    d24 = d16;
                    d25 = d15;
                    u0 u0Var1115 = u0Var5;
                    routeLineExpressionProvider4 = routeLineExpressionProvider;
                    u0Var9 = u0Var1115;
                    double d3114 = d12;
                    u0Var10 = u0Var4;
                    featureCollection19 = featureCollection5;
                    obj6 = obj3;
                    d26 = d3114;
                } else {
                    routeFeatureData5 = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) pair.h());
                    if (routeFeatureData5 != null) {
                        z6 = true;
                    } else {
                        z6 = true;
                        if (listLegs.size() > 1) {
                        }
                    }
                    if (z7 == z6) {
                        anonymousClass1.L$0 = mapboxRouteLineApi2;
                        anonymousClass1.L$1 = routeFeatureData4;
                        anonymousClass1.L$2 = pair3;
                        anonymousClass1.L$3 = pair2;
                        anonymousClass1.L$4 = u0Var4;
                        anonymousClass1.L$5 = u0Var;
                        anonymousClass1.L$6 = u0Var5;
                        anonymousClass1.L$7 = featureCollection11;
                        anonymousClass1.L$8 = featureCollection12;
                        anonymousClass1.L$9 = featureCollection5;
                        anonymousClass1.L$10 = featureCollection10;
                        anonymousClass1.L$11 = routeLineExpressionProvider;
                        anonymousClass1.L$12 = mapboxRouteLineApi2;
                        i15 = i12;
                        anonymousClass1.I$0 = i15;
                        pair6 = pair3;
                        routeFeatureData8 = routeFeatureData4;
                        anonymousClass1.D$0 = d16;
                        anonymousClass1.D$1 = d15;
                        d21 = d12;
                        anonymousClass1.D$2 = d21;
                        anonymousClass1.label = 4;
                        objC = u0VarB5.c(anonymousClass1);
                        obj5 = obj3;
                        if (objC == obj5) {
                            return obj5;
                        }
                        d18 = d21;
                        routeLineExpressionProvider3 = routeLineExpressionProvider;
                        u0Var7 = u0Var4;
                        d22 = d15;
                        pair5 = pair6;
                        mapboxRouteLineApi3 = mapboxRouteLineApi2;
                        pair7 = pair2;
                        featureCollection16 = featureCollection10;
                        double d3115 = d16;
                        routeFeatureData9 = routeFeatureData8;
                        featureCollection15 = featureCollection12;
                        u0Var8 = u0Var5;
                        featureCollection14 = featureCollection5;
                        d23 = d3115;
                        mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                        Unit unit7 = Unit.f48771a;
                        routeLineExpressionProvider2 = routeLineExpressionProvider3;
                        mapboxRouteLineApi2 = mapboxRouteLineApi3;
                        obj4 = obj5;
                        i14 = i15;
                        routeFeatureData7 = routeFeatureData9;
                        featureCollection13 = featureCollection16;
                        pair2 = pair7;
                        u0 u0Var1116 = u0Var7;
                        u0Var6 = u0Var8;
                        u0Var4 = u0Var1116;
                        d20 = d23;
                        d19 = d22;
                    } else {
                        routeFeatureData6 = routeFeatureData4;
                        d17 = d12;
                        i13 = i12;
                        pair4 = pair3;
                        obj4 = obj3;
                        if (z7) {
                            throw new NoWhenBranchMatchedException();
                        }
                        kotlinx.coroutines.l.d(mapboxRouteLineApi2.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$buildDrawRoutesState$3$1(mapboxRouteLineApi2, u0VarB5, null), 2, null);
                        routeFeatureData7 = routeFeatureData6;
                        routeLineExpressionProvider2 = routeLineExpressionProvider;
                        i14 = i13;
                        u0Var6 = u0Var5;
                        d18 = d17;
                        featureCollection13 = featureCollection10;
                        featureCollection14 = featureCollection5;
                        d19 = d15;
                        pair5 = pair4;
                        featureCollection15 = featureCollection12;
                        d20 = d16;
                    }
                    RouteFeatureData routeFeatureData114 = routeFeatureData7;
                    mapboxRouteLineApi4 = mapboxRouteLineApi2;
                    pair8 = pair5;
                    d25 = d19;
                    featureCollection18 = featureCollection11;
                    FeatureCollection featureCollection215 = featureCollection14;
                    routeLineExpressionProvider4 = routeLineExpressionProvider2;
                    routeFeatureData10 = routeFeatureData114;
                    double d3116 = d18;
                    obj6 = obj4;
                    u0Var10 = u0Var4;
                    featureCollection17 = featureCollection13;
                    featureCollection19 = featureCollection215;
                    d24 = d20;
                    u0Var9 = u0Var6;
                    featureCollection12 = featureCollection15;
                    d26 = d3116;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData10;
                anonymousClass1.L$2 = pair8;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var;
                anonymousClass1.L$5 = u0Var9;
                anonymousClass1.L$6 = featureCollection18;
                anonymousClass1.L$7 = featureCollection12;
                anonymousClass1.L$8 = featureCollection19;
                anonymousClass1.L$9 = featureCollection17;
                anonymousClass1.L$10 = routeLineExpressionProvider4;
                anonymousClass1.L$11 = null;
                anonymousClass1.L$12 = null;
                anonymousClass1.I$0 = i14;
                anonymousClass1.D$0 = d24;
                d27 = d24;
                d28 = d25;
                anonymousClass1.D$1 = d28;
                pair9 = pair8;
                routeFeatureData11 = routeFeatureData10;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 5;
                objC = u0Var10.c(anonymousClass1);
                obj7 = obj6;
                if (objC == obj7) {
                    return obj7;
                }
                obj8 = obj7;
                u0Var11 = u0Var;
                routeLineExpressionProvider5 = routeLineExpressionProvider4;
                i16 = i14;
                d29 = d27;
                FeatureCollection featureCollection312 = featureCollection18;
                featureCollection20 = featureCollection17;
                routeFeatureData12 = routeFeatureData11;
                d30 = d28;
                featureCollection21 = featureCollection312;
                u0 u0Var1117 = u0Var9;
                featureCollection22 = featureCollection12;
                featureCollection23 = featureCollection19;
                u0Var12 = u0Var1117;
                if (objC != null) {
                    final Expression expression110 = (Expression) objC;
                    routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression110);
                        }
                    };
                } else {
                    routeLineExpressionProvider6 = null;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData12;
                anonymousClass1.L$2 = pair9;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var12;
                anonymousClass1.L$5 = featureCollection21;
                anonymousClass1.L$6 = featureCollection22;
                anonymousClass1.L$7 = featureCollection23;
                anonymousClass1.L$8 = featureCollection20;
                anonymousClass1.L$9 = routeLineExpressionProvider5;
                anonymousClass1.L$10 = routeLineExpressionProvider6;
                anonymousClass1.I$0 = i16;
                anonymousClass1.D$0 = d29;
                routeLineExpressionProvider7 = routeLineExpressionProvider5;
                routeLineExpressionProvider8 = routeLineExpressionProvider6;
                anonymousClass1.D$1 = d30;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 6;
                objC = u0Var11.c(anonymousClass1);
                obj9 = obj8;
                if (objC == obj9) {
                    return obj9;
                }
                featureCollection24 = featureCollection23;
                featureCollection25 = featureCollection22;
                d31 = d29;
                pair10 = pair9;
                routeLineExpressionProvider9 = routeLineExpressionProvider8;
                mapboxRouteLineApi5 = mapboxRouteLineApi4;
                pair11 = pair2;
                featureCollection26 = featureCollection20;
                d32 = d26;
                i17 = i16;
                d33 = d30;
                FeatureCollection featureCollection313 = featureCollection21;
                routeFeatureData13 = routeFeatureData12;
                u0Var13 = u0Var12;
                routeLineExpressionProvider10 = routeLineExpressionProvider7;
                primaryRouteSource = featureCollection313;
                if (objC != null) {
                    final Expression expression111 = (Expression) objC;
                    routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression111);
                        }
                    };
                } else {
                    routeLineExpressionProvider11 = null;
                }
                final RouteLineColorResources routeLineColorResources6 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                obj10 = obj9;
                u0 u0Var1118 = u0Var13;
                final Pair pair112 = pair11;
                final MapboxRouteLineApi mapboxRouteLineApi16 = mapboxRouteLineApi5;
                routeLineExpressionProvider13 = routeLineExpressionProvider11;
                routeLineExpressionProvider14 = routeLineExpressionProvider9;
                final Pair pair113 = pair10;
                final double d412 = d31;
                routeLineExpressionProvider15 = routeLineExpressionProvider10;
                featureCollection27 = featureCollection26;
                final int i216 = i17;
                routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d412, routeLineColorResources6, i216);
                    }
                };
                final int i217 = i17;
                routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d412, routeLineColorResources6, i217);
                    }
                };
                final double d413 = d31;
                routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d413, routeLineColorResources6);
                    }
                };
                routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d413, routeLineColorResources6);
                    }
                };
                routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair113);
                    }
                };
                routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair113);
                    }
                };
                RouteLineExpressionProvider routeLineExpressionProvider49 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                    }
                };
                d34 = d413;
                routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                    }
                };
                routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                    }
                };
                d35 = d33;
                routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair112);
                    }
                };
                routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair112);
                    }
                };
                routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                    }
                };
                routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                    }
                };
                routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                    }
                };
                anonymousClass1.L$0 = mapboxRouteLineApi5;
                anonymousClass1.L$1 = routeFeatureData13;
                anonymousClass1.L$2 = primaryRouteSource;
                mapboxRouteLineApi6 = mapboxRouteLineApi5;
                anonymousClass1.L$3 = featureCollection25;
                anonymousClass1.L$4 = featureCollection24;
                anonymousClass1.L$5 = featureCollection27;
                anonymousClass1.L$6 = routeLineExpressionProvider15;
                anonymousClass1.L$7 = routeLineExpressionProvider14;
                anonymousClass1.L$8 = routeLineExpressionProvider13;
                anonymousClass1.L$9 = routeLineExpressionProvider12;
                anonymousClass1.L$10 = routeLineExpressionProvider16;
                anonymousClass1.L$11 = routeLineExpressionProvider17;
                anonymousClass1.L$12 = routeLineExpressionProvider18;
                anonymousClass1.L$13 = routeLineExpressionProvider19;
                anonymousClass1.L$14 = routeLineExpressionProvider20;
                anonymousClass1.L$15 = routeLineExpressionProvider49;
                anonymousClass1.L$16 = routeLineExpressionProvider21;
                anonymousClass1.L$17 = routeLineExpressionProvider22;
                anonymousClass1.L$18 = routeLineExpressionProvider23;
                anonymousClass1.L$19 = routeLineExpressionProvider24;
                routeLineExpressionProvider28 = routeLineExpressionProvider49;
                anonymousClass1.L$20 = routeLineExpressionProvider25;
                anonymousClass1.L$21 = routeLineExpressionProvider26;
                anonymousClass1.L$22 = routeLineExpressionProvider27;
                i18 = i17;
                anonymousClass1.I$0 = i18;
                anonymousClass1.D$0 = d34;
                anonymousClass1.D$1 = d35;
                anonymousClass1.D$2 = d32;
                anonymousClass1.label = 7;
                objC = u0Var1118.c(anonymousClass1);
                if (objC == obj10) {
                    return obj10;
                }
                routeLineExpressionProvider29 = routeLineExpressionProvider25;
                routeLineExpressionProvider30 = routeLineExpressionProvider27;
                routeLineExpressionProvider31 = routeLineExpressionProvider24;
                alternativeRoute1FeatureCollection = featureCollection25;
                routeLineExpressionProvider32 = routeLineExpressionProvider26;
                mapboxRouteLineApi7 = mapboxRouteLineApi6;
                routeLineExpressionProvider33 = routeLineExpressionProvider15;
                routeLineExpressionProvider34 = routeLineExpressionProvider20;
                routeLineExpressionProvider35 = routeLineExpressionProvider16;
                d36 = d35;
                routeLineExpressionProvider36 = routeLineExpressionProvider22;
                routeLineExpressionProvider37 = routeLineExpressionProvider18;
                featureCollection28 = featureCollection27;
                routeLineExpressionProvider38 = routeLineExpressionProvider19;
                routeLineExpressionProvider39 = routeLineExpressionProvider13;
                routeLineExpressionProvider40 = routeLineExpressionProvider17;
                routeFeatureData14 = routeFeatureData13;
                i19 = i18;
                routeLineExpressionProvider41 = routeLineExpressionProvider21;
                alternativeRoute2FeatureCollection = featureCollection24;
                routeLineExpressionProvider42 = routeLineExpressionProvider12;
                if (objC != null) {
                    final Expression expression112 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression112);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release10 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release10);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release10);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release10);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release10);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release10);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release10);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release11 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release11);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release11);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release11);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release11);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release11);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release11);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData11 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData12 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN6 = kotlin.collections.f.n(routeLineData12, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection6 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection6, "wayPointsFeatureCollection");
                Expected expectedCreateValue6 = ExpectedFactory.createValue(new RouteSetValue(routeLineData11, listN6, wayPointsFeatureCollection6, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue6, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue6;
            case 4:
                double d54 = anonymousClass1.D$2;
                d22 = anonymousClass1.D$1;
                double d55 = anonymousClass1.D$0;
                int i32 = anonymousClass1.I$0;
                MapboxRouteLineApi mapboxRouteLineApi17 = (MapboxRouteLineApi) anonymousClass1.L$12;
                RouteLineExpressionProvider routeLineExpressionProvider50 = (RouteLineExpressionProvider) anonymousClass1.L$11;
                FeatureCollection featureCollection42 = (FeatureCollection) anonymousClass1.L$10;
                FeatureCollection featureCollection43 = (FeatureCollection) anonymousClass1.L$9;
                FeatureCollection featureCollection44 = (FeatureCollection) anonymousClass1.L$8;
                d18 = d54;
                FeatureCollection featureCollection45 = (FeatureCollection) anonymousClass1.L$7;
                u0Var8 = (u0) anonymousClass1.L$6;
                u0 u0Var26 = (u0) anonymousClass1.L$5;
                u0Var7 = (u0) anonymousClass1.L$4;
                pair7 = (Pair) anonymousClass1.L$3;
                pair5 = (Pair) anonymousClass1.L$2;
                routeFeatureData9 = (RouteFeatureData) anonymousClass1.L$1;
                mapboxRouteLineApi3 = (MapboxRouteLineApi) anonymousClass1.L$0;
                ResultKt.b(objC);
                mapboxRouteLineApi2 = mapboxRouteLineApi17;
                featureCollection15 = featureCollection44;
                featureCollection14 = featureCollection43;
                featureCollection11 = featureCollection45;
                u0Var = u0Var26;
                obj5 = objC2;
                routeLineExpressionProvider3 = routeLineExpressionProvider50;
                featureCollection16 = featureCollection42;
                d23 = d55;
                i15 = i32;
                mapboxRouteLineApi2.routeLineExpressionData = (List) objC;
                Unit unit8 = Unit.f48771a;
                routeLineExpressionProvider2 = routeLineExpressionProvider3;
                mapboxRouteLineApi2 = mapboxRouteLineApi3;
                obj4 = obj5;
                i14 = i15;
                routeFeatureData7 = routeFeatureData9;
                featureCollection13 = featureCollection16;
                pair2 = pair7;
                u0 u0Var1119 = u0Var7;
                u0Var6 = u0Var8;
                u0Var4 = u0Var1119;
                d20 = d23;
                d19 = d22;
                RouteFeatureData routeFeatureData115 = routeFeatureData7;
                mapboxRouteLineApi4 = mapboxRouteLineApi2;
                pair8 = pair5;
                d25 = d19;
                featureCollection18 = featureCollection11;
                FeatureCollection featureCollection216 = featureCollection14;
                routeLineExpressionProvider4 = routeLineExpressionProvider2;
                routeFeatureData10 = routeFeatureData115;
                double d3117 = d18;
                obj6 = obj4;
                u0Var10 = u0Var4;
                featureCollection17 = featureCollection13;
                featureCollection19 = featureCollection216;
                d24 = d20;
                u0Var9 = u0Var6;
                featureCollection12 = featureCollection15;
                d26 = d3117;
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData10;
                anonymousClass1.L$2 = pair8;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var;
                anonymousClass1.L$5 = u0Var9;
                anonymousClass1.L$6 = featureCollection18;
                anonymousClass1.L$7 = featureCollection12;
                anonymousClass1.L$8 = featureCollection19;
                anonymousClass1.L$9 = featureCollection17;
                anonymousClass1.L$10 = routeLineExpressionProvider4;
                anonymousClass1.L$11 = null;
                anonymousClass1.L$12 = null;
                anonymousClass1.I$0 = i14;
                anonymousClass1.D$0 = d24;
                d27 = d24;
                d28 = d25;
                anonymousClass1.D$1 = d28;
                pair9 = pair8;
                routeFeatureData11 = routeFeatureData10;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 5;
                objC = u0Var10.c(anonymousClass1);
                obj7 = obj6;
                if (objC == obj7) {
                    return obj7;
                }
                obj8 = obj7;
                u0Var11 = u0Var;
                routeLineExpressionProvider5 = routeLineExpressionProvider4;
                i16 = i14;
                d29 = d27;
                FeatureCollection featureCollection314 = featureCollection18;
                featureCollection20 = featureCollection17;
                routeFeatureData12 = routeFeatureData11;
                d30 = d28;
                featureCollection21 = featureCollection314;
                u0 u0Var11110 = u0Var9;
                featureCollection22 = featureCollection12;
                featureCollection23 = featureCollection19;
                u0Var12 = u0Var11110;
                if (objC != null) {
                    final Expression expression113 = (Expression) objC;
                    routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression113);
                        }
                    };
                } else {
                    routeLineExpressionProvider6 = null;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData12;
                anonymousClass1.L$2 = pair9;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var12;
                anonymousClass1.L$5 = featureCollection21;
                anonymousClass1.L$6 = featureCollection22;
                anonymousClass1.L$7 = featureCollection23;
                anonymousClass1.L$8 = featureCollection20;
                anonymousClass1.L$9 = routeLineExpressionProvider5;
                anonymousClass1.L$10 = routeLineExpressionProvider6;
                anonymousClass1.I$0 = i16;
                anonymousClass1.D$0 = d29;
                routeLineExpressionProvider7 = routeLineExpressionProvider5;
                routeLineExpressionProvider8 = routeLineExpressionProvider6;
                anonymousClass1.D$1 = d30;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 6;
                objC = u0Var11.c(anonymousClass1);
                obj9 = obj8;
                if (objC == obj9) {
                    return obj9;
                }
                featureCollection24 = featureCollection23;
                featureCollection25 = featureCollection22;
                d31 = d29;
                pair10 = pair9;
                routeLineExpressionProvider9 = routeLineExpressionProvider8;
                mapboxRouteLineApi5 = mapboxRouteLineApi4;
                pair11 = pair2;
                featureCollection26 = featureCollection20;
                d32 = d26;
                i17 = i16;
                d33 = d30;
                FeatureCollection featureCollection315 = featureCollection21;
                routeFeatureData13 = routeFeatureData12;
                u0Var13 = u0Var12;
                routeLineExpressionProvider10 = routeLineExpressionProvider7;
                primaryRouteSource = featureCollection315;
                if (objC != null) {
                    final Expression expression114 = (Expression) objC;
                    routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression114);
                        }
                    };
                } else {
                    routeLineExpressionProvider11 = null;
                }
                final RouteLineColorResources routeLineColorResources7 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                obj10 = obj9;
                u0 u0Var11111 = u0Var13;
                final Pair pair114 = pair11;
                final MapboxRouteLineApi mapboxRouteLineApi18 = mapboxRouteLineApi5;
                routeLineExpressionProvider13 = routeLineExpressionProvider11;
                routeLineExpressionProvider14 = routeLineExpressionProvider9;
                final Pair pair115 = pair10;
                final double d414 = d31;
                routeLineExpressionProvider15 = routeLineExpressionProvider10;
                featureCollection27 = featureCollection26;
                final int i218 = i17;
                routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d414, routeLineColorResources7, i218);
                    }
                };
                final int i219 = i17;
                routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d414, routeLineColorResources7, i219);
                    }
                };
                final double d415 = d31;
                routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d415, routeLineColorResources7);
                    }
                };
                routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d415, routeLineColorResources7);
                    }
                };
                routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair115);
                    }
                };
                routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair115);
                    }
                };
                RouteLineExpressionProvider routeLineExpressionProvider410 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                    }
                };
                d34 = d415;
                routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                    }
                };
                routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                    }
                };
                d35 = d33;
                routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair114);
                    }
                };
                routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair114);
                    }
                };
                routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                    }
                };
                routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                    }
                };
                routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                    }
                };
                anonymousClass1.L$0 = mapboxRouteLineApi5;
                anonymousClass1.L$1 = routeFeatureData13;
                anonymousClass1.L$2 = primaryRouteSource;
                mapboxRouteLineApi6 = mapboxRouteLineApi5;
                anonymousClass1.L$3 = featureCollection25;
                anonymousClass1.L$4 = featureCollection24;
                anonymousClass1.L$5 = featureCollection27;
                anonymousClass1.L$6 = routeLineExpressionProvider15;
                anonymousClass1.L$7 = routeLineExpressionProvider14;
                anonymousClass1.L$8 = routeLineExpressionProvider13;
                anonymousClass1.L$9 = routeLineExpressionProvider12;
                anonymousClass1.L$10 = routeLineExpressionProvider16;
                anonymousClass1.L$11 = routeLineExpressionProvider17;
                anonymousClass1.L$12 = routeLineExpressionProvider18;
                anonymousClass1.L$13 = routeLineExpressionProvider19;
                anonymousClass1.L$14 = routeLineExpressionProvider20;
                anonymousClass1.L$15 = routeLineExpressionProvider410;
                anonymousClass1.L$16 = routeLineExpressionProvider21;
                anonymousClass1.L$17 = routeLineExpressionProvider22;
                anonymousClass1.L$18 = routeLineExpressionProvider23;
                anonymousClass1.L$19 = routeLineExpressionProvider24;
                routeLineExpressionProvider28 = routeLineExpressionProvider410;
                anonymousClass1.L$20 = routeLineExpressionProvider25;
                anonymousClass1.L$21 = routeLineExpressionProvider26;
                anonymousClass1.L$22 = routeLineExpressionProvider27;
                i18 = i17;
                anonymousClass1.I$0 = i18;
                anonymousClass1.D$0 = d34;
                anonymousClass1.D$1 = d35;
                anonymousClass1.D$2 = d32;
                anonymousClass1.label = 7;
                objC = u0Var11111.c(anonymousClass1);
                if (objC == obj10) {
                    return obj10;
                }
                routeLineExpressionProvider29 = routeLineExpressionProvider25;
                routeLineExpressionProvider30 = routeLineExpressionProvider27;
                routeLineExpressionProvider31 = routeLineExpressionProvider24;
                alternativeRoute1FeatureCollection = featureCollection25;
                routeLineExpressionProvider32 = routeLineExpressionProvider26;
                mapboxRouteLineApi7 = mapboxRouteLineApi6;
                routeLineExpressionProvider33 = routeLineExpressionProvider15;
                routeLineExpressionProvider34 = routeLineExpressionProvider20;
                routeLineExpressionProvider35 = routeLineExpressionProvider16;
                d36 = d35;
                routeLineExpressionProvider36 = routeLineExpressionProvider22;
                routeLineExpressionProvider37 = routeLineExpressionProvider18;
                featureCollection28 = featureCollection27;
                routeLineExpressionProvider38 = routeLineExpressionProvider19;
                routeLineExpressionProvider39 = routeLineExpressionProvider13;
                routeLineExpressionProvider40 = routeLineExpressionProvider17;
                routeFeatureData14 = routeFeatureData13;
                i19 = i18;
                routeLineExpressionProvider41 = routeLineExpressionProvider21;
                alternativeRoute2FeatureCollection = featureCollection24;
                routeLineExpressionProvider42 = routeLineExpressionProvider12;
                if (objC != null) {
                    final Expression expression115 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression115);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release12 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release12);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release12);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release12);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release12);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release12);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release12);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release13 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release13);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release13);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release13);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release13);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release13);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release13);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData13 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData14 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN7 = kotlin.collections.f.n(routeLineData14, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection7 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection7, "wayPointsFeatureCollection");
                Expected expectedCreateValue7 = ExpectedFactory.createValue(new RouteSetValue(routeLineData13, listN7, wayPointsFeatureCollection7, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue7, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue7;
            case 5:
                double d56 = anonymousClass1.D$2;
                double d57 = anonymousClass1.D$1;
                double d58 = anonymousClass1.D$0;
                int i33 = anonymousClass1.I$0;
                RouteLineExpressionProvider routeLineExpressionProvider51 = (RouteLineExpressionProvider) anonymousClass1.L$10;
                FeatureCollection featureCollection46 = (FeatureCollection) anonymousClass1.L$9;
                FeatureCollection featureCollection47 = (FeatureCollection) anonymousClass1.L$8;
                FeatureCollection featureCollection48 = (FeatureCollection) anonymousClass1.L$7;
                FeatureCollection featureCollection49 = (FeatureCollection) anonymousClass1.L$6;
                u0 u0Var27 = (u0) anonymousClass1.L$5;
                u0 u0Var28 = (u0) anonymousClass1.L$4;
                Pair<Integer, Integer> pair26 = (Pair) anonymousClass1.L$3;
                Pair<Integer, Integer> pair27 = (Pair) anonymousClass1.L$2;
                RouteFeatureData routeFeatureData22 = (RouteFeatureData) anonymousClass1.L$1;
                mapboxRouteLineApi4 = (MapboxRouteLineApi) anonymousClass1.L$0;
                ResultKt.b(objC);
                d30 = d57;
                routeLineExpressionProvider5 = routeLineExpressionProvider51;
                featureCollection20 = featureCollection46;
                featureCollection22 = featureCollection48;
                featureCollection21 = featureCollection49;
                pair9 = pair27;
                u0Var12 = u0Var27;
                i16 = i33;
                d29 = d58;
                pair2 = pair26;
                obj8 = objC2;
                u0Var11 = u0Var28;
                featureCollection23 = featureCollection47;
                routeFeatureData12 = routeFeatureData22;
                d26 = d56;
                if (objC != null) {
                    final Expression expression116 = (Expression) objC;
                    routeLineExpressionProvider6 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2164buildDrawRoutesState$lambda35$lambda34(expression116);
                        }
                    };
                } else {
                    routeLineExpressionProvider6 = null;
                }
                anonymousClass1.L$0 = mapboxRouteLineApi4;
                anonymousClass1.L$1 = routeFeatureData12;
                anonymousClass1.L$2 = pair9;
                anonymousClass1.L$3 = pair2;
                anonymousClass1.L$4 = u0Var12;
                anonymousClass1.L$5 = featureCollection21;
                anonymousClass1.L$6 = featureCollection22;
                anonymousClass1.L$7 = featureCollection23;
                anonymousClass1.L$8 = featureCollection20;
                anonymousClass1.L$9 = routeLineExpressionProvider5;
                anonymousClass1.L$10 = routeLineExpressionProvider6;
                anonymousClass1.I$0 = i16;
                anonymousClass1.D$0 = d29;
                routeLineExpressionProvider7 = routeLineExpressionProvider5;
                routeLineExpressionProvider8 = routeLineExpressionProvider6;
                anonymousClass1.D$1 = d30;
                anonymousClass1.D$2 = d26;
                anonymousClass1.label = 6;
                objC = u0Var11.c(anonymousClass1);
                obj9 = obj8;
                if (objC == obj9) {
                    return obj9;
                }
                featureCollection24 = featureCollection23;
                featureCollection25 = featureCollection22;
                d31 = d29;
                pair10 = pair9;
                routeLineExpressionProvider9 = routeLineExpressionProvider8;
                mapboxRouteLineApi5 = mapboxRouteLineApi4;
                pair11 = pair2;
                featureCollection26 = featureCollection20;
                d32 = d26;
                i17 = i16;
                d33 = d30;
                FeatureCollection featureCollection316 = featureCollection21;
                routeFeatureData13 = routeFeatureData12;
                u0Var13 = u0Var12;
                routeLineExpressionProvider10 = routeLineExpressionProvider7;
                primaryRouteSource = featureCollection316;
                if (objC != null) {
                    final Expression expression117 = (Expression) objC;
                    routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression117);
                        }
                    };
                } else {
                    routeLineExpressionProvider11 = null;
                }
                final RouteLineColorResources routeLineColorResources8 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                obj10 = obj9;
                u0 u0Var11112 = u0Var13;
                final Pair pair116 = pair11;
                final MapboxRouteLineApi mapboxRouteLineApi19 = mapboxRouteLineApi5;
                routeLineExpressionProvider13 = routeLineExpressionProvider11;
                routeLineExpressionProvider14 = routeLineExpressionProvider9;
                final Pair pair117 = pair10;
                final double d416 = d31;
                routeLineExpressionProvider15 = routeLineExpressionProvider10;
                featureCollection27 = featureCollection26;
                final int i2110 = i17;
                routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d416, routeLineColorResources8, i2110);
                    }
                };
                final int i2111 = i17;
                routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d416, routeLineColorResources8, i2111);
                    }
                };
                final double d417 = d31;
                routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d417, routeLineColorResources8);
                    }
                };
                routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d417, routeLineColorResources8);
                    }
                };
                routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair117);
                    }
                };
                routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair117);
                    }
                };
                RouteLineExpressionProvider routeLineExpressionProvider411 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                    }
                };
                d34 = d417;
                routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                    }
                };
                routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                    }
                };
                d35 = d33;
                routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair116);
                    }
                };
                routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair116);
                    }
                };
                routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                    }
                };
                routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                    }
                };
                routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                    }
                };
                anonymousClass1.L$0 = mapboxRouteLineApi5;
                anonymousClass1.L$1 = routeFeatureData13;
                anonymousClass1.L$2 = primaryRouteSource;
                mapboxRouteLineApi6 = mapboxRouteLineApi5;
                anonymousClass1.L$3 = featureCollection25;
                anonymousClass1.L$4 = featureCollection24;
                anonymousClass1.L$5 = featureCollection27;
                anonymousClass1.L$6 = routeLineExpressionProvider15;
                anonymousClass1.L$7 = routeLineExpressionProvider14;
                anonymousClass1.L$8 = routeLineExpressionProvider13;
                anonymousClass1.L$9 = routeLineExpressionProvider12;
                anonymousClass1.L$10 = routeLineExpressionProvider16;
                anonymousClass1.L$11 = routeLineExpressionProvider17;
                anonymousClass1.L$12 = routeLineExpressionProvider18;
                anonymousClass1.L$13 = routeLineExpressionProvider19;
                anonymousClass1.L$14 = routeLineExpressionProvider20;
                anonymousClass1.L$15 = routeLineExpressionProvider411;
                anonymousClass1.L$16 = routeLineExpressionProvider21;
                anonymousClass1.L$17 = routeLineExpressionProvider22;
                anonymousClass1.L$18 = routeLineExpressionProvider23;
                anonymousClass1.L$19 = routeLineExpressionProvider24;
                routeLineExpressionProvider28 = routeLineExpressionProvider411;
                anonymousClass1.L$20 = routeLineExpressionProvider25;
                anonymousClass1.L$21 = routeLineExpressionProvider26;
                anonymousClass1.L$22 = routeLineExpressionProvider27;
                i18 = i17;
                anonymousClass1.I$0 = i18;
                anonymousClass1.D$0 = d34;
                anonymousClass1.D$1 = d35;
                anonymousClass1.D$2 = d32;
                anonymousClass1.label = 7;
                objC = u0Var11112.c(anonymousClass1);
                if (objC == obj10) {
                    return obj10;
                }
                routeLineExpressionProvider29 = routeLineExpressionProvider25;
                routeLineExpressionProvider30 = routeLineExpressionProvider27;
                routeLineExpressionProvider31 = routeLineExpressionProvider24;
                alternativeRoute1FeatureCollection = featureCollection25;
                routeLineExpressionProvider32 = routeLineExpressionProvider26;
                mapboxRouteLineApi7 = mapboxRouteLineApi6;
                routeLineExpressionProvider33 = routeLineExpressionProvider15;
                routeLineExpressionProvider34 = routeLineExpressionProvider20;
                routeLineExpressionProvider35 = routeLineExpressionProvider16;
                d36 = d35;
                routeLineExpressionProvider36 = routeLineExpressionProvider22;
                routeLineExpressionProvider37 = routeLineExpressionProvider18;
                featureCollection28 = featureCollection27;
                routeLineExpressionProvider38 = routeLineExpressionProvider19;
                routeLineExpressionProvider39 = routeLineExpressionProvider13;
                routeLineExpressionProvider40 = routeLineExpressionProvider17;
                routeFeatureData14 = routeFeatureData13;
                i19 = i18;
                routeLineExpressionProvider41 = routeLineExpressionProvider21;
                alternativeRoute2FeatureCollection = featureCollection24;
                routeLineExpressionProvider42 = routeLineExpressionProvider12;
                if (objC != null) {
                    final Expression expression118 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression118);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release14 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release14);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release14);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release14);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release14);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release14);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release14);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release15 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release15);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release15);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release15);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release15);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release15);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release15);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData15 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData16 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN8 = kotlin.collections.f.n(routeLineData16, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection8 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection8, "wayPointsFeatureCollection");
                Expected expectedCreateValue8 = ExpectedFactory.createValue(new RouteSetValue(routeLineData15, listN8, wayPointsFeatureCollection8, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue8, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue8;
            case 6:
                double d59 = anonymousClass1.D$2;
                double d60 = anonymousClass1.D$1;
                double d61 = anonymousClass1.D$0;
                int i34 = anonymousClass1.I$0;
                RouteLineExpressionProvider routeLineExpressionProvider52 = (RouteLineExpressionProvider) anonymousClass1.L$10;
                RouteLineExpressionProvider routeLineExpressionProvider53 = (RouteLineExpressionProvider) anonymousClass1.L$9;
                FeatureCollection featureCollection50 = (FeatureCollection) anonymousClass1.L$8;
                FeatureCollection featureCollection51 = (FeatureCollection) anonymousClass1.L$7;
                FeatureCollection featureCollection52 = (FeatureCollection) anonymousClass1.L$6;
                FeatureCollection featureCollection53 = (FeatureCollection) anonymousClass1.L$5;
                u0 u0Var29 = (u0) anonymousClass1.L$4;
                Pair<Integer, Integer> pair28 = (Pair) anonymousClass1.L$3;
                Pair<Integer, Integer> pair29 = (Pair) anonymousClass1.L$2;
                RouteFeatureData routeFeatureData23 = (RouteFeatureData) anonymousClass1.L$1;
                MapboxRouteLineApi mapboxRouteLineApi20 = (MapboxRouteLineApi) anonymousClass1.L$0;
                ResultKt.b(objC);
                obj9 = objC2;
                u0Var13 = u0Var29;
                routeLineExpressionProvider9 = routeLineExpressionProvider52;
                primaryRouteSource = featureCollection53;
                pair11 = pair28;
                d31 = d61;
                featureCollection26 = featureCollection50;
                mapboxRouteLineApi5 = mapboxRouteLineApi20;
                i17 = i34;
                d32 = d59;
                featureCollection24 = featureCollection51;
                featureCollection25 = featureCollection52;
                d33 = d60;
                routeLineExpressionProvider10 = routeLineExpressionProvider53;
                pair10 = pair29;
                routeFeatureData13 = routeFeatureData23;
                if (objC != null) {
                    final Expression expression119 = (Expression) objC;
                    routeLineExpressionProvider11 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.i
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2165buildDrawRoutesState$lambda37$lambda36(expression119);
                        }
                    };
                } else {
                    routeLineExpressionProvider11 = null;
                }
                final RouteLineColorResources routeLineColorResources9 = mapboxRouteLineApi5.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                obj10 = obj9;
                u0 u0Var11113 = u0Var13;
                final Pair pair118 = pair11;
                final MapboxRouteLineApi mapboxRouteLineApi110 = mapboxRouteLineApi5;
                routeLineExpressionProvider13 = routeLineExpressionProvider11;
                routeLineExpressionProvider14 = routeLineExpressionProvider9;
                final Pair pair119 = pair10;
                final double d418 = d31;
                routeLineExpressionProvider15 = routeLineExpressionProvider10;
                featureCollection27 = featureCollection26;
                final int i2112 = i17;
                routeLineExpressionProvider12 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.j
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2166buildDrawRoutesState$lambda38(this.f45411a, d418, routeLineColorResources9, i2112);
                    }
                };
                final int i2113 = i17;
                routeLineExpressionProvider16 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.k
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2167buildDrawRoutesState$lambda39(this.f45415a, d418, routeLineColorResources9, i2113);
                    }
                };
                final double d419 = d31;
                routeLineExpressionProvider17 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.m
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2168buildDrawRoutesState$lambda40(d419, routeLineColorResources9);
                    }
                };
                routeLineExpressionProvider18 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.n
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2169buildDrawRoutesState$lambda41(d419, routeLineColorResources9);
                    }
                };
                routeLineExpressionProvider19 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.o
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2170buildDrawRoutesState$lambda42(d33, pair119);
                    }
                };
                routeLineExpressionProvider20 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.p
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2171buildDrawRoutesState$lambda43(d33, pair119);
                    }
                };
                RouteLineExpressionProvider routeLineExpressionProvider412 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.q
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2172buildDrawRoutesState$lambda44(d33);
                    }
                };
                d34 = d419;
                routeLineExpressionProvider21 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.w
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2173buildDrawRoutesState$lambda45(d33);
                    }
                };
                routeLineExpressionProvider22 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.z
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2174buildDrawRoutesState$lambda46(d33);
                    }
                };
                d35 = d33;
                routeLineExpressionProvider23 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2175buildDrawRoutesState$lambda47(d32, pair118);
                    }
                };
                routeLineExpressionProvider24 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2176buildDrawRoutesState$lambda48(d32, pair118);
                    }
                };
                routeLineExpressionProvider25 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2177buildDrawRoutesState$lambda49(d32);
                    }
                };
                routeLineExpressionProvider26 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.d0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2178buildDrawRoutesState$lambda50(d32);
                    }
                };
                routeLineExpressionProvider27 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e0
                    @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                    public final Expression generateExpression() {
                        return MapboxRouteLineApi.m2179buildDrawRoutesState$lambda51(d32);
                    }
                };
                anonymousClass1.L$0 = mapboxRouteLineApi5;
                anonymousClass1.L$1 = routeFeatureData13;
                anonymousClass1.L$2 = primaryRouteSource;
                mapboxRouteLineApi6 = mapboxRouteLineApi5;
                anonymousClass1.L$3 = featureCollection25;
                anonymousClass1.L$4 = featureCollection24;
                anonymousClass1.L$5 = featureCollection27;
                anonymousClass1.L$6 = routeLineExpressionProvider15;
                anonymousClass1.L$7 = routeLineExpressionProvider14;
                anonymousClass1.L$8 = routeLineExpressionProvider13;
                anonymousClass1.L$9 = routeLineExpressionProvider12;
                anonymousClass1.L$10 = routeLineExpressionProvider16;
                anonymousClass1.L$11 = routeLineExpressionProvider17;
                anonymousClass1.L$12 = routeLineExpressionProvider18;
                anonymousClass1.L$13 = routeLineExpressionProvider19;
                anonymousClass1.L$14 = routeLineExpressionProvider20;
                anonymousClass1.L$15 = routeLineExpressionProvider412;
                anonymousClass1.L$16 = routeLineExpressionProvider21;
                anonymousClass1.L$17 = routeLineExpressionProvider22;
                anonymousClass1.L$18 = routeLineExpressionProvider23;
                anonymousClass1.L$19 = routeLineExpressionProvider24;
                routeLineExpressionProvider28 = routeLineExpressionProvider412;
                anonymousClass1.L$20 = routeLineExpressionProvider25;
                anonymousClass1.L$21 = routeLineExpressionProvider26;
                anonymousClass1.L$22 = routeLineExpressionProvider27;
                i18 = i17;
                anonymousClass1.I$0 = i18;
                anonymousClass1.D$0 = d34;
                anonymousClass1.D$1 = d35;
                anonymousClass1.D$2 = d32;
                anonymousClass1.label = 7;
                objC = u0Var11113.c(anonymousClass1);
                if (objC == obj10) {
                    return obj10;
                }
                routeLineExpressionProvider29 = routeLineExpressionProvider25;
                routeLineExpressionProvider30 = routeLineExpressionProvider27;
                routeLineExpressionProvider31 = routeLineExpressionProvider24;
                alternativeRoute1FeatureCollection = featureCollection25;
                routeLineExpressionProvider32 = routeLineExpressionProvider26;
                mapboxRouteLineApi7 = mapboxRouteLineApi6;
                routeLineExpressionProvider33 = routeLineExpressionProvider15;
                routeLineExpressionProvider34 = routeLineExpressionProvider20;
                routeLineExpressionProvider35 = routeLineExpressionProvider16;
                d36 = d35;
                routeLineExpressionProvider36 = routeLineExpressionProvider22;
                routeLineExpressionProvider37 = routeLineExpressionProvider18;
                featureCollection28 = featureCollection27;
                routeLineExpressionProvider38 = routeLineExpressionProvider19;
                routeLineExpressionProvider39 = routeLineExpressionProvider13;
                routeLineExpressionProvider40 = routeLineExpressionProvider17;
                routeFeatureData14 = routeFeatureData13;
                i19 = i18;
                routeLineExpressionProvider41 = routeLineExpressionProvider21;
                alternativeRoute2FeatureCollection = featureCollection24;
                routeLineExpressionProvider42 = routeLineExpressionProvider12;
                if (objC != null) {
                    final Expression expression1110 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression1110);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release16 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release16);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release16);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release16);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release16);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release16);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release16);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release17 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release17);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release17);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release17);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release17);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release17);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release17);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData17 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData18 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN9 = kotlin.collections.f.n(routeLineData18, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection9 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection9, "wayPointsFeatureCollection");
                Expected expectedCreateValue9 = ExpectedFactory.createValue(new RouteSetValue(routeLineData17, listN9, wayPointsFeatureCollection9, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue9, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue9;
            case 7:
                double d62 = anonymousClass1.D$2;
                d36 = anonymousClass1.D$1;
                double d63 = anonymousClass1.D$0;
                i19 = anonymousClass1.I$0;
                RouteLineExpressionProvider routeLineExpressionProvider54 = (RouteLineExpressionProvider) anonymousClass1.L$22;
                RouteLineExpressionProvider routeLineExpressionProvider55 = (RouteLineExpressionProvider) anonymousClass1.L$21;
                RouteLineExpressionProvider routeLineExpressionProvider56 = (RouteLineExpressionProvider) anonymousClass1.L$20;
                RouteLineExpressionProvider routeLineExpressionProvider57 = (RouteLineExpressionProvider) anonymousClass1.L$19;
                RouteLineExpressionProvider routeLineExpressionProvider58 = (RouteLineExpressionProvider) anonymousClass1.L$18;
                RouteLineExpressionProvider routeLineExpressionProvider59 = (RouteLineExpressionProvider) anonymousClass1.L$17;
                RouteLineExpressionProvider routeLineExpressionProvider60 = (RouteLineExpressionProvider) anonymousClass1.L$16;
                RouteLineExpressionProvider routeLineExpressionProvider61 = (RouteLineExpressionProvider) anonymousClass1.L$15;
                RouteLineExpressionProvider routeLineExpressionProvider62 = (RouteLineExpressionProvider) anonymousClass1.L$14;
                RouteLineExpressionProvider routeLineExpressionProvider63 = (RouteLineExpressionProvider) anonymousClass1.L$13;
                RouteLineExpressionProvider routeLineExpressionProvider64 = (RouteLineExpressionProvider) anonymousClass1.L$12;
                RouteLineExpressionProvider routeLineExpressionProvider65 = (RouteLineExpressionProvider) anonymousClass1.L$11;
                RouteLineExpressionProvider routeLineExpressionProvider66 = (RouteLineExpressionProvider) anonymousClass1.L$10;
                RouteLineExpressionProvider routeLineExpressionProvider67 = (RouteLineExpressionProvider) anonymousClass1.L$9;
                RouteLineExpressionProvider routeLineExpressionProvider68 = (RouteLineExpressionProvider) anonymousClass1.L$8;
                RouteLineExpressionProvider routeLineExpressionProvider69 = (RouteLineExpressionProvider) anonymousClass1.L$7;
                RouteLineExpressionProvider routeLineExpressionProvider70 = (RouteLineExpressionProvider) anonymousClass1.L$6;
                FeatureCollection featureCollection54 = (FeatureCollection) anonymousClass1.L$5;
                FeatureCollection featureCollection55 = (FeatureCollection) anonymousClass1.L$4;
                FeatureCollection featureCollection56 = (FeatureCollection) anonymousClass1.L$3;
                FeatureCollection featureCollection57 = (FeatureCollection) anonymousClass1.L$2;
                routeFeatureData14 = (RouteFeatureData) anonymousClass1.L$1;
                mapboxRouteLineApi7 = (MapboxRouteLineApi) anonymousClass1.L$0;
                ResultKt.b(objC);
                routeLineExpressionProvider30 = routeLineExpressionProvider54;
                routeLineExpressionProvider32 = routeLineExpressionProvider55;
                routeLineExpressionProvider29 = routeLineExpressionProvider56;
                routeLineExpressionProvider34 = routeLineExpressionProvider62;
                routeLineExpressionProvider42 = routeLineExpressionProvider67;
                routeLineExpressionProvider14 = routeLineExpressionProvider69;
                alternativeRoute1FeatureCollection = featureCollection56;
                primaryRouteSource = featureCollection57;
                routeLineExpressionProvider31 = routeLineExpressionProvider57;
                routeLineExpressionProvider23 = routeLineExpressionProvider58;
                routeLineExpressionProvider41 = routeLineExpressionProvider60;
                routeLineExpressionProvider40 = routeLineExpressionProvider65;
                routeLineExpressionProvider39 = routeLineExpressionProvider68;
                featureCollection28 = featureCollection54;
                routeLineExpressionProvider36 = routeLineExpressionProvider59;
                d34 = d63;
                routeLineExpressionProvider38 = routeLineExpressionProvider63;
                routeLineExpressionProvider35 = routeLineExpressionProvider66;
                d32 = d62;
                routeLineExpressionProvider28 = routeLineExpressionProvider61;
                alternativeRoute2FeatureCollection = featureCollection55;
                routeLineExpressionProvider37 = routeLineExpressionProvider64;
                routeLineExpressionProvider33 = routeLineExpressionProvider70;
                if (objC != null) {
                    final Expression expression1111 = (Expression) objC;
                    routeLineExpressionProvider43 = new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f0
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2180buildDrawRoutesState$lambda53$lambda52(expression1111);
                        }
                    };
                } else {
                    routeLineExpressionProvider43 = null;
                }
                if (routeFeatureData14 == null) {
                    directionsRoute3 = null;
                } else {
                    directionsRoute3 = route5.getDirectionsRoute();
                }
                if (directionsRoute3 != null) {
                    final Expression routeLineExpression$libnavui_maps_release18 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release18);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release18);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release18);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release18);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release18);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release18);
                        }
                    }, null);
                } else {
                    final Expression routeLineExpression$libnavui_maps_release19 = MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(1.0d, 0, 0);
                    routeLineDynamicData = new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.b
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2181buildDrawRoutesState$lambda54(routeLineExpression$libnavui_maps_release19);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.c
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2182buildDrawRoutesState$lambda55(routeLineExpression$libnavui_maps_release19);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.e
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2183buildDrawRoutesState$lambda56(routeLineExpression$libnavui_maps_release19);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.f
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2184buildDrawRoutesState$lambda57(routeLineExpression$libnavui_maps_release19);
                        }
                    }, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.g
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2185buildDrawRoutesState$lambda58(routeLineExpression$libnavui_maps_release19);
                        }
                    }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.h
                        @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
                        public final Expression generateExpression() {
                            return MapboxRouteLineApi.m2186buildDrawRoutesState$lambda59(routeLineExpression$libnavui_maps_release19);
                        }
                    }, null);
                }
                Intrinsics.i(primaryRouteSource, "primaryRouteSource");
                RouteLineData routeLineData19 = new RouteLineData(primaryRouteSource, new RouteLineDynamicData(routeLineExpressionProvider42, routeLineExpressionProvider35, routeLineExpressionProvider33, routeLineExpressionProvider43, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d34)), routeLineExpressionProvider40, routeLineExpressionProvider37, null));
                Intrinsics.i(alternativeRoute1FeatureCollection, "alternativeRoute1FeatureCollection");
                RouteLineData routeLineData110 = new RouteLineData(alternativeRoute1FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider38, routeLineExpressionProvider34, routeLineExpressionProvider14, routeLineExpressionProvider36, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d36)), routeLineExpressionProvider28, routeLineExpressionProvider41, null));
                Intrinsics.i(alternativeRoute2FeatureCollection, "alternativeRoute2FeatureCollection");
                List listN10 = kotlin.collections.f.n(routeLineData110, new RouteLineData(alternativeRoute2FeatureCollection, new RouteLineDynamicData(routeLineExpressionProvider23, routeLineExpressionProvider31, routeLineExpressionProvider39, routeLineExpressionProvider30, RouteLineTrimOffset.m2249boximpl(RouteLineTrimOffset.m2250constructorimpl(d32)), routeLineExpressionProvider29, routeLineExpressionProvider32, null)));
                FeatureCollection wayPointsFeatureCollection10 = featureCollection28;
                Intrinsics.i(wayPointsFeatureCollection10, "wayPointsFeatureCollection");
                Expected expectedCreateValue10 = ExpectedFactory.createValue(new RouteSetValue(routeLineData19, listN10, wayPointsFeatureCollection10, routeLineDynamicData));
                Intrinsics.i(expectedCreateValue10, "createValue(\n           …a\n            )\n        )");
                return expectedCreateValue10;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-32$lambda-31, reason: not valid java name */
    public static final Expression m2163buildDrawRoutesState$lambda32$lambda31(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-35$lambda-34, reason: not valid java name */
    public static final Expression m2164buildDrawRoutesState$lambda35$lambda34(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-37$lambda-36, reason: not valid java name */
    public static final Expression m2165buildDrawRoutesState$lambda37$lambda36(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-38, reason: not valid java name */
    public static final Expression m2166buildDrawRoutesState$lambda38(MapboxRouteLineApi this$0, double d7, RouteLineColorResources colorResources, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(colorResources, "$colorResources");
        return this$0.routeLineOptions.getStyleInactiveRouteLegsIndependently() ? MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, this$0.routeLineExpressionData, colorResources.getRouteLineTraveledColor(), colorResources.getRouteDefaultColor(), colorResources.getInActiveRouteLegsColor(), i7) : MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, colorResources.getRouteLineTraveledColor(), colorResources.getRouteDefaultColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-39, reason: not valid java name */
    public static final Expression m2167buildDrawRoutesState$lambda39(MapboxRouteLineApi this$0, double d7, RouteLineColorResources colorResources, int i7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(colorResources, "$colorResources");
        return this$0.routeLineOptions.getStyleInactiveRouteLegsIndependently() ? MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, this$0.routeLineExpressionData, colorResources.getRouteLineTraveledCasingColor(), colorResources.getRouteCasingColor(), colorResources.getInactiveRouteLegCasingColor(), i7) : MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, colorResources.getRouteLineTraveledCasingColor(), colorResources.getRouteCasingColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-40, reason: not valid java name */
    public static final Expression m2168buildDrawRoutesState$lambda40(double d7, RouteLineColorResources colorResources) {
        Intrinsics.j(colorResources, "$colorResources");
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, colorResources.getRouteLineTraveledColor(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-41, reason: not valid java name */
    public static final Expression m2169buildDrawRoutesState$lambda41(double d7, RouteLineColorResources colorResources) {
        Intrinsics.j(colorResources, "$colorResources");
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, colorResources.getRouteLineTraveledCasingColor(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-42, reason: not valid java name */
    public static final Expression m2170buildDrawRoutesState$lambda42(double d7, Pair alternateRoute1LineColors) {
        Intrinsics.j(alternateRoute1LineColors, "$alternateRoute1LineColors");
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, ((Number) alternateRoute1LineColors.h()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-43, reason: not valid java name */
    public static final Expression m2171buildDrawRoutesState$lambda43(double d7, Pair alternateRoute1LineColors) {
        Intrinsics.j(alternateRoute1LineColors, "$alternateRoute1LineColors");
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, ((Number) alternateRoute1LineColors.i()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-44, reason: not valid java name */
    public static final Expression m2172buildDrawRoutesState$lambda44(double d7) {
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-45, reason: not valid java name */
    public static final Expression m2173buildDrawRoutesState$lambda45(double d7) {
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-46, reason: not valid java name */
    public static final Expression m2174buildDrawRoutesState$lambda46(double d7) {
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-47, reason: not valid java name */
    public static final Expression m2175buildDrawRoutesState$lambda47(double d7, Pair alternateRoute2LineColors) {
        Intrinsics.j(alternateRoute2LineColors, "$alternateRoute2LineColors");
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, ((Number) alternateRoute2LineColors.h()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-48, reason: not valid java name */
    public static final Expression m2176buildDrawRoutesState$lambda48(double d7, Pair alternateRoute2LineColors) {
        Intrinsics.j(alternateRoute2LineColors, "$alternateRoute2LineColors");
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, ((Number) alternateRoute2LineColors.i()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-49, reason: not valid java name */
    public static final Expression m2177buildDrawRoutesState$lambda49(double d7) {
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-50, reason: not valid java name */
    public static final Expression m2178buildDrawRoutesState$lambda50(double d7) {
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-51, reason: not valid java name */
    public static final Expression m2179buildDrawRoutesState$lambda51(double d7) {
        return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(d7, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-53$lambda-52, reason: not valid java name */
    public static final Expression m2180buildDrawRoutesState$lambda53$lambda52(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-54, reason: not valid java name */
    public static final Expression m2181buildDrawRoutesState$lambda54(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-55, reason: not valid java name */
    public static final Expression m2182buildDrawRoutesState$lambda55(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-56, reason: not valid java name */
    public static final Expression m2183buildDrawRoutesState$lambda56(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-57, reason: not valid java name */
    public static final Expression m2184buildDrawRoutesState$lambda57(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-58, reason: not valid java name */
    public static final Expression m2185buildDrawRoutesState$lambda58(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildDrawRoutesState$lambda-59, reason: not valid java name */
    public static final Expression m2186buildDrawRoutesState$lambda59(Expression exp) {
        Intrinsics.j(exp, "$exp");
        return exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: findClosestRoute$lambda-18, reason: not valid java name */
    public static final Expected m2187findClosestRoute$lambda18(Unit it) {
        Intrinsics.j(it, "it");
        return ExpectedFactory.createError(new RouteNotFound("No route found in query area.", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: findClosestRoute$lambda-19, reason: not valid java name */
    public static final Expected m2188findClosestRoute$lambda19(List routesAndFeatures, Integer it) {
        Intrinsics.j(routesAndFeatures, "$routesAndFeatures");
        Intrinsics.j(it, "it");
        return ExpectedFactory.createValue(new ClosestRouteValue(((RouteFeatureData) routesAndFeatures.get(it.intValue())).getRoute()));
    }

    private final LruCache<CacheResultUtils.CacheResultKey3<Integer, List<RouteLineExpressionData>, InactiveRouteColors, List<RouteLineExpressionData>>, List<RouteLineExpressionData>> getAlternativelyStyleSegmentsNotInLegCache() {
        return (LruCache) this.alternativelyStyleSegmentsNotInLegCache.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteLineDynamicDataForMaskingLayers$lambda-10, reason: not valid java name */
    public static final Expression m2189getRouteLineDynamicDataForMaskingLayers$lambda10(Expression mainExp) {
        Intrinsics.j(mainExp, "$mainExp");
        return mainExp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteLineDynamicDataForMaskingLayers$lambda-11, reason: not valid java name */
    public static final Expression m2190getRouteLineDynamicDataForMaskingLayers$lambda11(Expression casingExp) {
        Intrinsics.j(casingExp, "$casingExp");
        return casingExp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteLineDynamicDataForMaskingLayers$lambda-12, reason: not valid java name */
    public static final Expression m2191getRouteLineDynamicDataForMaskingLayers$lambda12(Expression trafficExp) {
        Intrinsics.j(trafficExp, "$trafficExp");
        return trafficExp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteLineDynamicDataForMaskingLayers$lambda-13, reason: not valid java name */
    public static final Expression m2192getRouteLineDynamicDataForMaskingLayers$lambda13(Expression trailExp) {
        Intrinsics.j(trailExp, "$trailExp");
        return trailExp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteLineDynamicDataForMaskingLayers$lambda-14, reason: not valid java name */
    public static final Expression m2193getRouteLineDynamicDataForMaskingLayers$lambda14(Expression trailCasingExp) {
        Intrinsics.j(trailCasingExp, "$trailCasingExp");
        return trailCasingExp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void highlightActiveLeg(RouteProgress routeProgress, RouteLineDynamicData maskingLayerData, MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> consumer) {
        if (routeProgress.getCurrentLegProgress() == null) {
            Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError = ExpectedFactory.createError(new RouteLineError("No route set previous to highlighting the leg", null));
            Intrinsics.i(expectedCreateError, "createError<RouteLineErr…  )\n                    )");
            consumer.accept(expectedCreateError);
        } else {
            RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
            Intrinsics.g(currentLegProgress);
            showRouteWithLegIndexHighlighted(currentLegProgress.getLegIndex(), maskingLayerData, consumer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object preWarmRouteCaches(List<NavigationRoute> list, boolean z6, boolean z7, Continuation<? super Unit> continuation) throws Throwable {
        C08061 c08061;
        MapboxRouteLineApi mapboxRouteLineApi;
        List<ExtractedRouteRestrictionData> listK;
        if (continuation instanceof C08061) {
            c08061 = (C08061) continuation;
            int i7 = c08061.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08061.label = i7 - Integer.MIN_VALUE;
            } else {
                c08061 = new C08061(continuation);
            }
        } else {
            c08061 = new C08061(continuation);
        }
        Object obj = c08061.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08061.label;
        if (i8 == 0) {
            ResultKt.b(obj);
            if (list.isEmpty()) {
                return Unit.f48771a;
            }
            CoroutineContext coroutineContext = this.jobControl.getScope().getCoroutineContext();
            C08072 c08072 = new C08072(z6, list, z7, null);
            c08061.L$0 = this;
            c08061.L$1 = list;
            c08061.label = 1;
            if (kotlinx.coroutines.j.g(coroutineContext, c08072, c08061) == objC) {
                return objC;
            }
            mapboxRouteLineApi = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c08061.L$1;
            mapboxRouteLineApi = (MapboxRouteLineApi) c08061.L$0;
            ResultKt.b(obj);
        }
        if (mapboxRouteLineApi.routeLineOptions.getDisplayRestrictedRoadSections()) {
            MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
            listK = mapboxRouteLineUtils.extractRouteRestrictionData$libnavui_maps_release((NavigationRoute) CollectionsKt___CollectionsKt.g0(list), mapboxRouteLineUtils.getGranularDistancesProvider$libnavui_maps_release());
        } else {
            listK = kotlin.collections.f.k();
        }
        mapboxRouteLineApi.restrictedExpressionData = listK;
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void provideRouteLegUpdate(final RouteLineDynamicData routeLineOverlayDynamicData, final MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> consumer) {
        if (routeLineOverlayDynamicData != null) {
            getRouteDrawData(new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.maps.route.line.api.a
                @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
                public final void accept(Object obj) {
                    MapboxRouteLineApi.m2194provideRouteLegUpdate$lambda9$lambda8(routeLineOverlayDynamicData, consumer, (Expected) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: provideRouteLegUpdate$lambda-9$lambda-8, reason: not valid java name */
    public static final void m2194provideRouteLegUpdate$lambda9$lambda8(RouteLineDynamicData maskingLayerData, MapboxNavigationConsumer consumer, Expected expected) {
        Intrinsics.j(maskingLayerData, "$maskingLayerData");
        Intrinsics.j(consumer, "$consumer");
        Intrinsics.j(expected, "expected");
        RouteSetValue routeSetValue = (RouteSetValue) expected.getValue();
        if (routeSetValue == null) {
            return;
        }
        RouteLineDynamicData dynamicData = routeSetValue.getPrimaryRouteLineData().getDynamicData();
        List<RouteLineData> alternativeRouteLinesData = routeSetValue.getAlternativeRouteLinesData();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(alternativeRouteLinesData, 10));
        Iterator<T> it = alternativeRouteLinesData.iterator();
        while (it.hasNext()) {
            arrayList.add(((RouteLineData) it.next()).getDynamicData());
        }
        RouteLineUpdateValue routeLineUpdateValue = new RouteLineUpdateValue(dynamicData, arrayList, maskingLayerData);
        routeLineUpdateValue.setIgnorePrimaryRouteLineData$libnavui_maps_release(true);
        Expected expectedCreateValue = ExpectedFactory.createValue(routeLineUpdateValue);
        Intrinsics.i(expectedCreateValue, "createValue<RouteLineErr…                        )");
        consumer.accept(expectedCreateValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetCaches() {
        MapboxRouteLineUtils.INSTANCE.trimRouteDataCacheToSize$libnavui_maps_release(0);
        getAlternativelyStyleSegmentsNotInLegCache().evictAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object setNewRouteData(List<NavigationRoute> list, Function0<? extends List<RouteFeatureData>> function0, List<AlternativeRouteMetadata> list2, int i7, Continuation<? super Expected<RouteLineError, RouteSetValue>> continuation) throws Throwable {
        C08091 c08091;
        String str;
        Function0<? extends List<RouteFeatureData>> function1;
        List list3;
        MapboxRouteLineApi mapboxRouteLineApi;
        VanishingRouteLine vanishingRouteLine;
        Object next;
        int i8 = i7;
        if (continuation instanceof C08091) {
            c08091 = (C08091) continuation;
            int i9 = c08091.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c08091.label = i9 - Integer.MIN_VALUE;
            } else {
                c08091 = new C08091(continuation);
            }
        } else {
            c08091 = new C08091(continuation);
        }
        Object objBuildDrawRoutesState = c08091.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i10 = c08091.label;
        if (i10 != 0) {
            if (i10 == 1) {
                i8 = c08091.I$0;
                list3 = (List) c08091.L$2;
                Function0<? extends List<RouteFeatureData>> function2 = (Function0) c08091.L$1;
                mapboxRouteLineApi = (MapboxRouteLineApi) c08091.L$0;
                ResultKt.b(objBuildDrawRoutesState);
                function1 = function2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(objBuildDrawRoutesState);
            }
        }
        ResultKt.b(objBuildDrawRoutesState);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((NavigationRoute) obj).getId())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < list.size()) {
            LoggerProviderKt.logW("Routes provided to MapboxRouteLineApi contain duplicates (based on NavigationRoute#id) - using only distinct instances", LOG_CATEGORY);
        }
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            MapboxRouteLineApi$setNewRouteData$2$1 mapboxRouteLineApi$setNewRouteData$2$1 = new Function1<NavigationRoute, CharSequence>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setNewRouteData$2$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull NavigationRoute it) {
                    Intrinsics.j(it, "it");
                    return it.getId();
                }
            };
            str = LOG_CATEGORY;
            LoggerProviderKt.logD(Intrinsics.s("setNewRouteData: distinct routes ids are: ", CollectionsKt___CollectionsKt.p0(arrayList, SearchAddress.SEPARATOR, null, null, 0, null, mapboxRouteLineApi$setNewRouteData$2$1, 30, null)), str);
        } else {
            str = LOG_CATEGORY;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            AlternativeRouteMetadata alternativeRouteMetadata = (AlternativeRouteMetadata) obj2;
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((NavigationRoute) next).getId(), alternativeRouteMetadata.getNavigationRoute().getId()));
            if (next != null) {
                arrayList2.add(obj2);
            }
        }
        Object objI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        if (objI0 != null) {
            DirectionsRoute directionsRoute = ((NavigationRoute) objI0).getDirectionsRoute();
            NavigationRoute navigationRoute = this.primaryRoute;
            if (!DirectionsRouteEx.isSameRoute(directionsRoute, navigationRoute == null ? null : navigationRoute.getDirectionsRoute()) && (vanishingRouteLine = this.routeLineOptions.getVanishingRouteLine()) != null) {
                vanishingRouteLine.setVanishPointOffset(0.0d);
            }
        }
        this.routes.clear();
        this.routes.addAll(arrayList);
        this.primaryRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0(arrayList);
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD(Intrinsics.s("trimming route data caches to size ", Boxing.d(arrayList.size())), str);
        }
        MapboxRouteLineUtils.INSTANCE.trimRouteDataCacheToSize$libnavui_maps_release(arrayList.size());
        this.activeLegIndex = i8;
        boolean z6 = this.routeLineOptions.getVanishingRouteLine() != null;
        boolean z7 = !arrayList2.isEmpty();
        c08091.L$0 = this;
        function1 = function0;
        c08091.L$1 = function1;
        c08091.L$2 = arrayList2;
        c08091.I$0 = i8;
        c08091.label = 1;
        if (preWarmRouteCaches(arrayList, z6, z7, c08091) == objC) {
            return objC;
        }
        list3 = arrayList2;
        mapboxRouteLineApi = this;
        List<AlternativeRouteMetadata> list4 = list3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(list4, 10)), 16));
        for (AlternativeRouteMetadata alternativeRouteMetadata2 : list4) {
            Pair pairA = TuplesKt.a(alternativeRouteMetadata2.getNavigationRoute().getId(), Boxing.b(MapboxRouteLineUtils.getAlternativeRouteDeviationOffsets$libnavui_maps_release$default(MapboxRouteLineUtils.INSTANCE, alternativeRouteMetadata2, null, 2, null)));
            linkedHashMap.put(pairA.h(), pairA.i());
        }
        mapboxRouteLineApi.alternativesDeviationOffset = linkedHashMap;
        c08091.L$0 = null;
        c08091.L$1 = null;
        c08091.L$2 = null;
        c08091.label = 2;
        objBuildDrawRoutesState = mapboxRouteLineApi.buildDrawRoutesState(function1, i8, c08091);
        return objBuildDrawRoutesState == objC ? objC : objBuildDrawRoutesState;
    }

    public final void cancel() {
        f2.f(this.jobControl.getJob(), null, 1, null);
        f2.f(this.routeProgressUpdatesJobControl.getJob(), null, 1, null);
    }

    public final void clearRouteLine(@NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteLineClearValue>> consumer) {
        Intrinsics.j(consumer, "consumer");
        kotlinx.coroutines.l.d(this.jobControl.getScope(), d1.c(), null, new C08031(consumer, null), 2, null);
    }

    public final void findClosestRoute(@NotNull Point target, @NotNull MapboxMap mapboxMap, float padding, @NotNull MapboxNavigationConsumer<Expected<RouteNotFound, ClosestRouteValue>> resultConsumer) {
        Intrinsics.j(target, "target");
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(resultConsumer, "resultConsumer");
        kotlinx.coroutines.l.d(this.jobControl.getScope(), d1.c(), null, new C08041(mapboxMap, resultConsumer, this, target, padding, null), 2, null);
    }

    /* JADX INFO: renamed from: getActiveLegIndex$libnavui_maps_release, reason: from getter */
    public final int getActiveLegIndex() {
        return this.activeLegIndex;
    }

    @NotNull
    public final Function3<Integer, List<RouteLineExpressionData>, InactiveRouteColors, List<RouteLineExpressionData>> getAlternativelyStyleSegmentsNotInLeg$libnavui_maps_release() {
        return this.alternativelyStyleSegmentsNotInLeg;
    }

    @NotNull
    public final List<NavigationRoute> getNavigationRoutes() {
        return this.routes;
    }

    @Nullable
    /* JADX INFO: renamed from: getPrimaryNavigationRoute, reason: from getter */
    public final NavigationRoute getPrimaryRoute() {
        return this.primaryRoute;
    }

    @Deprecated(message = "use #getPrimaryNavigationRoute instead", replaceWith = @ReplaceWith(expression = "getPrimaryNavigationRoute()?.directionsRoute", imports = {}))
    @Nullable
    public final DirectionsRoute getPrimaryRoute() {
        NavigationRoute navigationRoute = this.primaryRoute;
        if (navigationRoute == null) {
            return null;
        }
        return navigationRoute.getDirectionsRoute();
    }

    public final void getRouteDrawData(@NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(consumer, "consumer");
        kotlinx.coroutines.l.d(this.jobControl.getScope(), d1.c(), null, new C08051(consumer, null), 2, null);
    }

    @NotNull
    public final RouteLineDynamicData getRouteLineDynamicDataForMaskingLayers$libnavui_maps_release(@NotNull List<RouteLineExpressionData> segments, double distance, int legIndex) {
        Intrinsics.j(segments, "segments");
        List<RouteLineExpressionData> list = (List) this.alternativelyStyleSegmentsNotInLeg.invoke(Integer.valueOf(legIndex), segments, new InactiveRouteColors(0));
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        final Expression trafficLineExpression$libnavui_maps_release = mapboxRouteLineUtils.getTrafficLineExpression$libnavui_maps_release(0.0d, 0, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteUnknownCongestionColor(), this.routeLineOptions.getSoftGradientTransition() / distance, this.routeLineOptions.getDisplaySoftGradientForTraffic(), list);
        final Expression routeLineExpression$libnavui_maps_release = mapboxRouteLineUtils.getRouteLineExpression$libnavui_maps_release(0.0d, segments, 0, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteDefaultColor(), 0, legIndex);
        final Expression routeLineExpression$libnavui_maps_release2 = mapboxRouteLineUtils.getRouteLineExpression$libnavui_maps_release(0.0d, segments, 0, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteCasingColor(), 0, legIndex);
        final Expression routeLineExpression$libnavui_maps_release3 = mapboxRouteLineUtils.getRouteLineExpression$libnavui_maps_release(0.0d, segments, 0, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteLineTraveledColor(), 0, legIndex);
        final Expression routeLineExpression$libnavui_maps_release4 = mapboxRouteLineUtils.getRouteLineExpression$libnavui_maps_release(0.0d, segments, 0, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteLineTraveledCasingColor(), 0, legIndex);
        return new RouteLineDynamicData(new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.r
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineApi.m2189getRouteLineDynamicDataForMaskingLayers$lambda10(routeLineExpression$libnavui_maps_release);
            }
        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.s
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineApi.m2190getRouteLineDynamicDataForMaskingLayers$lambda11(routeLineExpression$libnavui_maps_release2);
            }
        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.t
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineApi.m2191getRouteLineDynamicDataForMaskingLayers$lambda12(trafficLineExpression$libnavui_maps_release);
            }
        }, mapboxRouteLineUtils.getRestrictedLineExpressionProducer$libnavui_maps_release(this.restrictedExpressionData, 0.0d, legIndex, this.routeLineOptions.getDisplayRestrictedRoadSections(), this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRestrictedRoadColor(), 0), null, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.u
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineApi.m2192getRouteLineDynamicDataForMaskingLayers$lambda13(routeLineExpression$libnavui_maps_release3);
            }
        }, new RouteLineExpressionProvider() { // from class: com.mapbox.navigation.ui.maps.route.line.api.v
            @Override // com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider
            public final Expression generateExpression() {
                return MapboxRouteLineApi.m2193getRouteLineDynamicDataForMaskingLayers$lambda14(routeLineExpression$libnavui_maps_release4);
            }
        }, 16, null);
    }

    @Deprecated(message = "use #getNavigationRoutes instead", replaceWith = @ReplaceWith(expression = "getNavigationRoutes().toDirectionsRoutes()", imports = {"com.mapbox.navigation.base.route.toDirectionsRoutes"}))
    @NotNull
    public final List<DirectionsRoute> getRoutes() {
        return NavigationRouteEx.toDirectionsRoutes(this.routes);
    }

    public final double getVanishPointOffset() {
        VanishingRouteLine vanishingRouteLine = this.routeLineOptions.getVanishingRouteLine();
        if (vanishingRouteLine == null) {
            return 0.0d;
        }
        return vanishingRouteLine.getVanishPointOffset();
    }

    public final void setNavigationRouteLines(@NotNull List<NavigationRouteLine> newRoutes, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(consumer, "consumer");
        setNavigationRouteLines(newRoutes, kotlin.collections.f.k(), consumer);
    }

    public final void setNavigationRoutes(@NotNull List<NavigationRoute> newRoutes, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(consumer, "consumer");
        setNavigationRoutes(newRoutes, 0, consumer);
    }

    public final void setRoadClasses(@NotNull List<String> roadClasses) {
        Intrinsics.j(roadClasses, "roadClasses");
        kotlinx.coroutines.l.d(this.jobControl.getScope(), d1.c(), null, new C08101(roadClasses, null), 2, null);
    }

    @Deprecated(message = "use #setNavigationRouteLines(List<NavigationRouteLine>) instead", replaceWith = @ReplaceWith(expression = "setNavigationRouteLines(newRoutes.toNavigationRouteLines(), consumer)", imports = {"com.mapbox.navigation.ui.maps.route.line.model.toNavigationRouteLines"}))
    public final void setRoutes(@NotNull List<RouteLine> newRoutes, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(consumer, "consumer");
        setNavigationRouteLines(NavigationRouteLineEx.toNavigationRouteLines(newRoutes), consumer);
    }

    @NotNull
    public final Expected<RouteLineError, RouteLineUpdateValue> setVanishingOffset(final double offset) {
        Function0<Expression> function0;
        VanishingRouteLine vanishingRouteLine = this.routeLineOptions.getVanishingRouteLine();
        if (vanishingRouteLine != null) {
            vanishingRouteLine.setVanishPointOffset(offset);
        }
        if (offset < 0.0d) {
            Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError = ExpectedFactory.createError(new RouteLineError("Offset value should be greater than or equal to 0", null));
            Intrinsics.i(expectedCreateError, "{\n            ExpectedFa…)\n            )\n        }");
            return expectedCreateError;
        }
        final List<RouteLineExpressionData> list = this.routeLineOptions.getStyleInactiveRouteLegsIndependently() ? (List) this.alternativelyStyleSegmentsNotInLeg.invoke(Integer.valueOf(this.activeLegIndex), this.routeLineExpressionData, new InactiveRouteColors(this.routeLineOptions)) : this.routeLineExpressionData;
        Function0<Expression> function1 = new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setVanishingOffset$trafficLineExpressionProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Expression invoke() {
                return MapboxRouteLineUtils.INSTANCE.getTrafficLineExpression$libnavui_maps_release(offset, 0, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteUnknownCongestionColor(), this.routeLineOptions.getSoftGradientTransition(), this.routeLineOptions.getDisplaySoftGradientForTraffic(), list);
            }
        };
        Function0<Expression> function2 = new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setVanishingOffset$routeLineExpressionProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Expression invoke() {
                return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(offset, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteLineTraveledColor(), this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteDefaultColor());
            }
        };
        Function0<Expression> function3 = this.routeLineOptions.getStyleInactiveRouteLegsIndependently() ? new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setVanishingOffset$routeLineCasingExpressionProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Expression invoke() {
                return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(offset, list, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteLineTraveledCasingColor(), this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteCasingColor(), this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getInactiveRouteLegCasingColor(), this.getActiveLegIndex());
            }
        } : new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setVanishingOffset$routeLineCasingExpressionProvider$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Expression invoke() {
                return MapboxRouteLineUtils.INSTANCE.getRouteLineExpression$libnavui_maps_release(offset, this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteLineTraveledCasingColor(), this.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteCasingColor());
            }
        };
        boolean zIsEmpty = this.restrictedExpressionData.isEmpty();
        if (zIsEmpty) {
            function0 = null;
        } else {
            if (zIsEmpty) {
                throw new NoWhenBranchMatchedException();
            }
            function0 = new Function0<Expression>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setVanishingOffset$restrictedLineExpressionProvider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Expression invoke() {
                    RouteLineColorResources routeLineColorResources = this.this$0.routeLineOptions.getResourceProvider().getRouteLineColorResources();
                    Pair pair = this.this$0.routeLineOptions.getStyleInactiveRouteLegsIndependently() ? new Pair(Integer.valueOf(routeLineColorResources.getRestrictedRoadColor()), Integer.valueOf(routeLineColorResources.getInactiveRouteLegRestrictedRoadColor())) : new Pair(Integer.valueOf(routeLineColorResources.getRestrictedRoadColor()), Integer.valueOf(routeLineColorResources.getRestrictedRoadColor()));
                    return MapboxRouteLineUtils.INSTANCE.getRestrictedLineExpression$libnavui_maps_release(offset, this.this$0.getActiveLegIndex(), ((Number) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue(), ((Number) pair.getSecond()).intValue(), this.this$0.restrictedExpressionData);
                }
            };
        }
        MapboxRouteLineApi$setVanishingOffset$alternativesProvider$1 mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1 = new Function0() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$setVanishingOffset$alternativesProvider$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                invoke();
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Void invoke() {
                throw new UnsupportedOperationException("alternative routes do not support dynamic updates yet");
            }
        };
        Expected<RouteLineError, RouteLineUpdateValue> expectedCreateValue = ExpectedFactory.createValue(new RouteLineUpdateValue(new RouteLineDynamicData(new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(function2), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(function3), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(function1), function0 != null ? new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(function0) : null, null, null, null, 112, null), kotlin.collections.f.n(new RouteLineDynamicData(new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), null, null, null, 112, null), new RouteLineDynamicData(new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$setVanishingOffset$alternativesProvider$1), null, null, null, 112, null)), MapboxRouteLineUtils.INSTANCE.getMaskingLayerDynamicData$libnavui_maps_release(this.primaryRoute, offset)));
        Intrinsics.i(expectedCreateValue, "fun setVanishingOffset(\n…        )\n        }\n    }");
        return expectedCreateValue;
    }

    public final void showRouteWithLegIndexHighlighted(int legIndexToHighlight, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> consumer) {
        Intrinsics.j(consumer, "consumer");
        showRouteWithLegIndexHighlighted(legIndexToHighlight, null, consumer);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    @NotNull
    public final Expected<RouteLineError, RouteLineUpdateValue> updateTraveledRouteLine(@NotNull Point point) {
        Double dValueOf;
        VanishingRouteLineExpressions traveledRouteLineExpressions$libnavui_maps_release;
        Object objInvoke;
        Intrinsics.j(point, "point");
        long jNanoTime = System.nanoTime();
        VanishingRouteLine vanishingRouteLine = this.routeLineOptions.getVanishingRouteLine();
        if ((vanishingRouteLine == null ? null : vanishingRouteLine.getVanishingPointState()) == VanishingPointState.DISABLED || jNanoTime - this.lastIndexUpdateTimeNano > 1.5E9d || jNanoTime - this.lastPointUpdateTimeNano < this.routeLineOptions.getVanishingRouteLineUpdateIntervalNano()) {
            Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError = ExpectedFactory.createError(new RouteLineError("Vanishing point state is disabled or the update doesn't fall within the configured interval window.", null));
            Intrinsics.i(expectedCreateError, "createError(\n           …          )\n            )");
            return expectedCreateError;
        }
        if (Intrinsics.e(point, this.lastLocationPoint)) {
            Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError2 = ExpectedFactory.createError(new RouteLineError("Provided point is equal to the last update, skipping recalculation.", null));
            Intrinsics.i(expectedCreateError2, "createError(\n           …          )\n            )");
            return expectedCreateError2;
        }
        this.lastLocationPoint = point;
        NavigationRoute navigationRoute = this.primaryRoute;
        DirectionsRoute directionsRoute = navigationRoute == null ? null : navigationRoute.getDirectionsRoute();
        if (directionsRoute != null) {
            Double dDistance = directionsRoute.distance();
            Intrinsics.i(dDistance, "route.distance()");
            dValueOf = Double.valueOf(30.0d / dDistance.doubleValue());
        } else {
            dValueOf = null;
        }
        double dDoubleValue = dValueOf == null ? 1.0E-11d : dValueOf.doubleValue();
        NavigationRoute navigationRoute2 = this.primaryRoute;
        if (navigationRoute2 == null || (objInvoke = MapboxRouteLineUtils.INSTANCE.getGranularDistancesProvider$libnavui_maps_release().invoke(navigationRoute2)) == null) {
            traveledRouteLineExpressions$libnavui_maps_release = null;
        } else {
            RouteLineGranularDistances routeLineGranularDistances = (RouteLineGranularDistances) objInvoke;
            if (this.routeLineOptions.getStyleInactiveRouteLegsIndependently()) {
                List<RouteLineExpressionData> list = (List) getAlternativelyStyleSegmentsNotInLeg$libnavui_maps_release().invoke(Integer.valueOf(getActiveLegIndex()), this.routeLineExpressionData, new InactiveRouteColors(this.routeLineOptions));
                VanishingRouteLine vanishingRouteLine2 = this.routeLineOptions.getVanishingRouteLine();
                if (vanishingRouteLine2 == null) {
                    traveledRouteLineExpressions$libnavui_maps_release = null;
                } else {
                    traveledRouteLineExpressions$libnavui_maps_release = vanishingRouteLine2.getTraveledRouteLineExpressions$libnavui_maps_release(point, routeLineGranularDistances, list, this.restrictedExpressionData, this.routeLineOptions, getActiveLegIndex(), dDoubleValue, this.routeLineOptions.getDisplaySoftGradientForTraffic());
                }
            } else {
                VanishingRouteLine vanishingRouteLine3 = this.routeLineOptions.getVanishingRouteLine();
                if (vanishingRouteLine3 == null) {
                    traveledRouteLineExpressions$libnavui_maps_release = null;
                } else {
                    traveledRouteLineExpressions$libnavui_maps_release = vanishingRouteLine3.getTraveledRouteLineExpressions$libnavui_maps_release(point, routeLineGranularDistances, this.routeLineOptions);
                }
            }
        }
        this.lastPointUpdateTimeNano = System.nanoTime();
        if (traveledRouteLineExpressions$libnavui_maps_release == null) {
            Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError3 = ExpectedFactory.createError(new RouteLineError("No expression generated for update.", null));
            Intrinsics.i(expectedCreateError3, "{\n                Expect…          )\n            }");
            return expectedCreateError3;
        }
        MapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1 mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1 = new Function0() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                invoke();
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Void invoke() {
                throw new UnsupportedOperationException("alternative routes do not support dynamic updates yet");
            }
        };
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        NavigationRoute navigationRoute3 = this.primaryRoute;
        VanishingRouteLine vanishingRouteLine4 = this.routeLineOptions.getVanishingRouteLine();
        Expected<RouteLineError, RouteLineUpdateValue> expectedCreateValue = ExpectedFactory.createValue(new RouteLineUpdateValue(new RouteLineDynamicData(traveledRouteLineExpressions$libnavui_maps_release.getRouteLineExpression(), traveledRouteLineExpressions$libnavui_maps_release.getRouteLineCasingExpression(), traveledRouteLineExpressions$libnavui_maps_release.getTrafficLineExpression(), traveledRouteLineExpressions$libnavui_maps_release.getRestrictedRoadExpression(), null, traveledRouteLineExpressions$libnavui_maps_release.getTrailExpression(), traveledRouteLineExpressions$libnavui_maps_release.getTrailCasingExpression(), 16, null), kotlin.collections.f.n(new RouteLineDynamicData(new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), null, null, null, 112, null), new RouteLineDynamicData(new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), new MapboxRouteLineApi$sam$com_mapbox_navigation_ui_maps_route_line_model_RouteLineExpressionProvider$0(mapboxRouteLineApi$updateTraveledRouteLine$alternativesProvider$1), null, null, null, 112, null)), mapboxRouteLineUtils.getMaskingLayerDynamicData$libnavui_maps_release(navigationRoute3, vanishingRouteLine4 == null ? 0.0d : vanishingRouteLine4.getVanishPointOffset())));
        Intrinsics.i(expectedCreateValue, "{\n                val al…          )\n            }");
        return expectedCreateValue;
    }

    public final void updateUpcomingRoutePointIndex$libnavui_maps_release(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        VanishingRouteLine vanishingRouteLine = this.routeLineOptions.getVanishingRouteLine();
        if (vanishingRouteLine != null) {
            vanishingRouteLine.setUpcomingRouteGeometrySegmentIndex(Integer.valueOf(routeProgress.getCurrentRouteGeometryIndex() + 1));
        }
        this.lastIndexUpdateTimeNano = System.nanoTime();
    }

    public final void updateVanishingPointState$libnavui_maps_release(@NotNull RouteProgressState routeProgressState) {
        Intrinsics.j(routeProgressState, "routeProgressState");
        VanishingRouteLine vanishingRouteLine = this.routeLineOptions.getVanishingRouteLine();
        if (vanishingRouteLine == null) {
            return;
        }
        vanishingRouteLine.updateVanishingPointState(routeProgressState);
    }

    public final void updateWithRouteProgress(@NotNull final RouteProgress routeProgress, @NotNull final MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> consumer) {
        Intrinsics.j(routeProgress, "routeProgress");
        Intrinsics.j(consumer, "consumer");
        this.routeProgressUpdatesQueue.addJob(new CoalescingBlockingQueue.Item(new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi.updateWithRouteProgress.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2195invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2195invoke() {
                RouteLineDynamicData routeLineDynamicDataForMaskingLayers$libnavui_maps_release;
                NavigationRoute navigationRoute = MapboxRouteLineApi.this.primaryRoute;
                if (navigationRoute == null) {
                    MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> mapboxNavigationConsumer = consumer;
                    Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError = ExpectedFactory.createError(new RouteLineError("You're calling #updateWithRouteProgress without any routes being set.", null));
                    Intrinsics.i(expectedCreateError, "createError(RouteLineError(msg, throwable = null))");
                    mapboxNavigationConsumer.accept(expectedCreateError);
                    LoggerProviderKt.logW("You're calling #updateWithRouteProgress without any routes being set.", MapboxRouteLineApi.LOG_CATEGORY);
                    return;
                }
                if (!Intrinsics.e(navigationRoute.getId(), routeProgress.getNavigationRoute().getId())) {
                    String str = "Provided primary route (#setNavigationRoutes, ID: " + navigationRoute.getId() + ") and navigated route (#updateWithRouteProgress, ID: " + routeProgress.getNavigationRoute().getId() + ") are not the same. Aborting the update.";
                    MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> mapboxNavigationConsumer2 = consumer;
                    Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError2 = ExpectedFactory.createError(new RouteLineError(str, null));
                    Intrinsics.i(expectedCreateError2, "createError(RouteLineError(msg, throwable = null))");
                    mapboxNavigationConsumer2.accept(expectedCreateError2);
                    LoggerProviderKt.logE(str, MapboxRouteLineApi.LOG_CATEGORY);
                    return;
                }
                MapboxRouteLineApi.this.updateUpcomingRoutePointIndex$libnavui_maps_release(routeProgress);
                MapboxRouteLineApi.this.updateVanishingPointState$libnavui_maps_release(routeProgress.getCurrentState());
                RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
                Integer numValueOf = currentLegProgress == null ? null : Integer.valueOf(currentLegProgress.getLegIndex());
                boolean z6 = (numValueOf == null ? -1 : numValueOf.intValue()) != MapboxRouteLineApi.this.getActiveLegIndex();
                if (z6) {
                    routeLineDynamicDataForMaskingLayers$libnavui_maps_release = MapboxRouteLineApi.this.getRouteLineDynamicDataForMaskingLayers$libnavui_maps_release(navigationRoute, routeProgress);
                } else {
                    if (z6) {
                        throw new NoWhenBranchMatchedException();
                    }
                    routeLineDynamicDataForMaskingLayers$libnavui_maps_release = null;
                }
                boolean z7 = (numValueOf == null ? 0 : numValueOf.intValue()) > MapboxRouteLineApi.this.getActiveLegIndex();
                MapboxRouteLineApi.this.activeLegIndex = numValueOf != null ? numValueOf.intValue() : -1;
                if (!MapboxRouteLineApi.this.routeLineOptions.getStyleInactiveRouteLegsIndependently()) {
                    MapboxRouteLineApi.this.provideRouteLegUpdate(routeLineDynamicDataForMaskingLayers$libnavui_maps_release, consumer);
                    return;
                }
                if (MapboxRouteLineApi.this.routeLineOptions.getVanishingRouteLine() == null) {
                    MapboxRouteLineApi.this.highlightActiveLeg(routeProgress, routeLineDynamicDataForMaskingLayers$libnavui_maps_release, consumer);
                    return;
                }
                RouteLegProgress currentLegProgress2 = routeProgress.getCurrentLegProgress();
                MapboxRouteLineApi mapboxRouteLineApi = MapboxRouteLineApi.this;
                if (currentLegProgress2 != null && z7 && mapboxRouteLineApi.getActiveLegIndex() >= 0) {
                    kotlinx.coroutines.l.d(mapboxRouteLineApi.jobControl.getScope(), d1.c(), null, new MapboxRouteLineApi$updateWithRouteProgress$1$1$1(mapboxRouteLineApi, currentLegProgress2, null), 2, null);
                }
                MapboxRouteLineApi.this.provideRouteLegUpdate(routeLineDynamicDataForMaskingLayers$libnavui_maps_release, consumer);
            }
        }, new Function0<Unit>() { // from class: com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi.updateWithRouteProgress.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2196invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2196invoke() {
                MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> mapboxNavigationConsumer = consumer;
                Expected<RouteLineError, RouteLineUpdateValue> expectedCreateError = ExpectedFactory.createError(new RouteLineError("Skipping #updateWithRouteProgress because a newer one is available.", null));
                Intrinsics.i(expectedCreateError, "createError(RouteLineError(msg, throwable = null))");
                mapboxNavigationConsumer.accept(expectedCreateError);
                LoggerProviderKt.logW("Skipping #updateWithRouteProgress because a newer one is available.", MapboxRouteLineApi.LOG_CATEGORY);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object findClosestRoute(Point point, MapboxMap mapboxMap, float f7, List<RouteFeatureData> list, Continuation<? super Expected<RouteNotFound, ClosestRouteValue>> continuation) throws Throwable {
        AnonymousClass2 anonymousClass2;
        Set<String> setE;
        final List list2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i7 = anonymousClass2.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object objHandle = anonymousClass2.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass2.label;
        if (i8 == 0) {
            ResultKt.b(objHandle);
            List listS0 = CollectionsKt___CollectionsKt.S0(list);
            List list3 = listS0;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((RouteFeatureData) it.next()).getFeatureCollection());
            }
            Style style = mapboxMap.getStyle();
            if (style != null) {
                MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
                setE = mapboxRouteLineUtils.getLayerIdsForPrimaryRoute$libnavui_maps_release(style, mapboxRouteLineUtils.getSourceLayerMap());
            } else {
                setE = null;
            }
            if (setE == null) {
                setE = kotlin.collections.x.e();
            }
            MapboxRouteLineUtils mapboxRouteLineUtils2 = MapboxRouteLineUtils.INSTANCE;
            List listS1 = CollectionsKt___CollectionsKt.S0(CollectionsKt___CollectionsKt.K0(CollectionsKt___CollectionsKt.X0(CollectionsKt___CollectionsKt.X0(mapboxRouteLineUtils2.getLayerGroup1SourceLayerIds(), mapboxRouteLineUtils2.getLayerGroup2SourceLayerIds()), mapboxRouteLineUtils2.getLayerGroup3SourceLayerIds()), setE));
            List listS2 = CollectionsKt___CollectionsKt.S0(setE);
            ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap.pixelForCoordinate(point);
            CompositeClosestRouteHandler compositeClosestRouteHandlerCreateHandler = CompositeClosestRouteHandlerProvider.INSTANCE.createHandler(kotlin.collections.f.n(new SinglePointClosestRouteHandler(listS2), new RectClosestRouteHandler(listS2, f7), new SinglePointClosestRouteHandler(listS1), new RectClosestRouteHandler(listS1, f7)));
            anonymousClass2.L$0 = listS0;
            anonymousClass2.label = 1;
            objHandle = compositeClosestRouteHandlerCreateHandler.handle(mapboxMap, screenCoordinatePixelForCoordinate, arrayList, anonymousClass2);
            if (objHandle == objC) {
                return objC;
            }
            list2 = listS0;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) anonymousClass2.L$0;
            ResultKt.b(objHandle);
        }
        Object objFold = ((Expected) objHandle).fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.api.x
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApi.m2187findClosestRoute$lambda18((Unit) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.line.api.y
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteLineApi.m2188findClosestRoute$lambda19(list2, (Integer) obj);
            }
        });
        Intrinsics.i(objFold, "result.fold(\n           …)\n            }\n        )");
        return objFold;
    }

    private final void showRouteWithLegIndexHighlighted(int legIndexToHighlight, RouteLineDynamicData maskingLayerData, MapboxNavigationConsumer<Expected<RouteLineError, RouteLineUpdateValue>> consumer) {
        kotlinx.coroutines.l.d(this.jobControl.getScope(), d1.c(), null, new C08111(consumer, legIndexToHighlight, maskingLayerData, null), 2, null);
    }

    public final void setNavigationRoutes(@NotNull List<NavigationRoute> newRoutes, int activeLegIndex, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(consumer, "consumer");
        setNavigationRoutes(newRoutes, activeLegIndex, kotlin.collections.f.k(), consumer);
    }

    public final void setNavigationRouteLines(@NotNull List<NavigationRouteLine> newRoutes, @NotNull List<AlternativeRouteMetadata> alternativeRoutesMetadata, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(alternativeRoutesMetadata, "alternativeRoutesMetadata");
        Intrinsics.j(consumer, "consumer");
        setNavigationRouteLines(newRoutes, 0, alternativeRoutesMetadata, consumer);
    }

    public final void setNavigationRouteLines(@NotNull List<NavigationRouteLine> newRoutes, int activeLegIndex, @NotNull List<AlternativeRouteMetadata> alternativeRoutesMetadata, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(alternativeRoutesMetadata, "alternativeRoutesMetadata");
        Intrinsics.j(consumer, "consumer");
        f2.f(this.jobControl.getJob(), null, 1, null);
        kotlinx.coroutines.l.d(this.jobControl.getScope(), d1.c(), null, new C08081(newRoutes, alternativeRoutesMetadata, activeLegIndex, consumer, null), 2, null);
    }

    public final void setNavigationRoutes(@NotNull List<NavigationRoute> newRoutes, @NotNull List<AlternativeRouteMetadata> alternativeRoutesMetadata, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(alternativeRoutesMetadata, "alternativeRoutesMetadata");
        Intrinsics.j(consumer, "consumer");
        setNavigationRoutes(newRoutes, 0, alternativeRoutesMetadata, consumer);
    }

    public final void setNavigationRoutes(@NotNull List<NavigationRoute> newRoutes, int activeLegIndex, @NotNull List<AlternativeRouteMetadata> alternativeRoutesMetadata, @NotNull MapboxNavigationConsumer<Expected<RouteLineError, RouteSetValue>> consumer) {
        Intrinsics.j(newRoutes, "newRoutes");
        Intrinsics.j(alternativeRoutesMetadata, "alternativeRoutesMetadata");
        Intrinsics.j(consumer, "consumer");
        List<NavigationRoute> list = newRoutes;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new NavigationRouteLine((NavigationRoute) it.next(), null));
        }
        setNavigationRouteLines(arrayList, activeLegIndex, alternativeRoutesMetadata, consumer);
    }

    @Nullable
    public final RouteLineDynamicData getRouteLineDynamicDataForMaskingLayers$libnavui_maps_release(@Nullable NavigationRoute route, @NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        if (route == null || currentLegProgress == null) {
            return null;
        }
        List<RouteLeg> listLegs = route.getDirectionsRoute().legs();
        int size = listLegs == null ? 0 : listLegs.size();
        int legIndex = currentLegProgress.getLegIndex();
        if (size <= 1 || legIndex >= size) {
            return null;
        }
        List<RouteLineExpressionData> list = this.routeLineExpressionData;
        Double dDistance = route.getDirectionsRoute().distance();
        Intrinsics.i(dDistance, "navRoute.directionsRoute.distance()");
        return getRouteLineDynamicDataForMaskingLayers$libnavui_maps_release(list, dDistance.doubleValue(), legIndex);
    }
}
