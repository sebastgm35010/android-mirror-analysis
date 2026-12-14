package com.mapbox.navigation.core.routealternatives;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.internal.utils.AlternativesInfo;
import com.mapbox.navigation.base.internal.utils.AlternativesParsingResult;
import com.mapbox.navigation.base.internal.utils.RouteParsingManager;
import com.mapbox.navigation.base.internal.utils.RouteResponseInfo;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.RouteRefreshOptions;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.trip.session.TripSession;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigation.utils.internal.Time;
import com.mapbox.navigator.RefreshAlternativesCallback;
import com.mapbox.navigator.RouteAlternative;
import com.mapbox.navigator.RouteAlternativesControllerInterface;
import com.mapbox.navigator.RouteAlternativesOptions;
import com.mapbox.navigator.RouteInterface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ë\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\b\u0007*\u0001V\b\u0000\u0018\u0000 [2\u00020\u0001:\u0001[B/\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\bY\u0010ZJv\u0010\u0013\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2.\u0010\u0011\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u001c¢\u0006\u0004\b\u0019\u0010\u001dJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u001c¢\u0006\u0004\b\u001b\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u00020\u000b2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J)\u0010.\u001a\u00020\u000b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001c0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR0\u0010Q\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0Oj\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c`P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020*0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\\"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesController;", "Lcom/mapbox/navigation/core/routealternatives/AlternativeMetadataProvider;", "Lcom/mapbox/navigator/RouteInterface;", "onlinePrimaryRoute", "", "Lcom/mapbox/navigator/RouteAlternative;", "nativeAlternatives", "", "immediateAlternativesRefresh", "Lkotlin/Function1;", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "", "notActualParsingCallback", "Lkotlin/Function3;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "Lkotlin/coroutines/Continuation;", "", V6FeatureType.BLOCK, "Lkotlinx/coroutines/z1;", "processRouteAlternatives", "(Lcom/mapbox/navigator/RouteInterface;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/z1;", "getOrigin", "(Ljava/util/List;)Lcom/mapbox/navigation/base/route/RouterOrigin;", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesObserver;", "routeAlternativesObserver", "register", "(Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesObserver;)V", "unregister", "Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesObserver;", "(Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesObserver;)V", "Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesRequestCallback;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "triggerAlternativeRequest", "(Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesRequestCallback;)V", "unregisterAll", "()V", "", "", "data", "onEVDataUpdated", "(Ljava/util/Map;)V", "navigationRoute", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "getMetadataFor", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", MapExtensionsKt.ROUTES_SOURCE, "processAlternativesMetadata", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/mapbox/navigation/base/route/RouteAlternativesOptions;", "options", "Lcom/mapbox/navigation/base/route/RouteAlternativesOptions;", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "navigator", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "tripSession", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "routeParsingManager", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "lastUpdateOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobControl$delegate", "Lkotlin/Lazy;", "getMainJobControl", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobControl", "observerProcessingJob", "Lkotlinx/coroutines/z1;", "Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "nativeRouteAlternativesController", "Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "Ljava/util/concurrent/CopyOnWriteArraySet;", "observers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "legacyObserversMap", "Ljava/util/HashMap;", "", "metadataMap", "Ljava/util/Map;", "com/mapbox/navigation/core/routealternatives/RouteAlternativesController$nativeObserver$1", "nativeObserver", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesController$nativeObserver$1;", "<init>", "(Lcom/mapbox/navigation/base/route/RouteAlternativesOptions;Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;Lcom/mapbox/navigation/core/trip/session/TripSession;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class RouteAlternativesController implements AlternativeMetadataProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "RouteAlternativesController";

    @NotNull
    private RouterOrigin lastUpdateOrigin;

    @NotNull
    private final HashMap<RouteAlternativesObserver, NavigationRouteAlternativesObserver> legacyObserversMap;

    /* JADX INFO: renamed from: mainJobControl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobControl;

    @NotNull
    private final Map<String, AlternativeRouteMetadata> metadataMap;

    @NotNull
    private final RouteAlternativesController$nativeObserver$1 nativeObserver;

    @NotNull
    private final RouteAlternativesControllerInterface nativeRouteAlternativesController;

    @NotNull
    private final MapboxNativeNavigator navigator;

    @Nullable
    private z1 observerProcessingJob;

    @NotNull
    private final CopyOnWriteArraySet<NavigationRouteAlternativesObserver> observers;

    @NotNull
    private final RouteRefreshOptions options;

    @NotNull
    private final RouteParsingManager routeParsingManager;

    @NotNull
    private final ThreadController threadController;

    @NotNull
    private final TripSession tripSession;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesController$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.RouteAlternativesController$processRouteAlternatives$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.RouteAlternativesController$processRouteAlternatives$1", f = "RouteAlternativesController.kt", i = {1}, l = {249, 287}, m = "invokeSuspend", n = {"origin"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function3<List<NavigationRoute>, RouterOrigin, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ boolean $immediateAlternativesRefresh;
        final /* synthetic */ List<RouteAlternative> $nativeAlternatives;
        final /* synthetic */ Function1<RouterOrigin, Unit> $notActualParsingCallback;
        final /* synthetic */ RouteInterface $onlinePrimaryRoute;
        Object L$0;
        int label;
        final /* synthetic */ RouteAlternativesController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(RouteInterface routeInterface, List<? extends RouteAlternative> list, boolean z6, RouteAlternativesController routeAlternativesController, Function1<? super RouterOrigin, Unit> function1, Function3<? super List<NavigationRoute>, ? super RouterOrigin, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onlinePrimaryRoute = routeInterface;
            this.$nativeAlternatives = list;
            this.$immediateAlternativesRefresh = z6;
            this.this$0 = routeAlternativesController;
            this.$notActualParsingCallback = function1;
            this.$block = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$onlinePrimaryRoute, this.$nativeAlternatives, this.$immediateAlternativesRefresh, this.this$0, this.$notActualParsingCallback, this.$block, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:54:0x016a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x016b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            RouterOrigin origin;
            Function3<List<NavigationRoute>, RouterOrigin, Continuation<? super Unit>, Object> function3;
            RouterOrigin routerOrigin;
            Expected expectedCreateError;
            RouteInterface route;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            List<NavigationRoute> listK = null;
            if (i7 != 0) {
                if (i7 == 1) {
                    ResultKt.b(obj);
                } else {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    routerOrigin = (RouterOrigin) this.L$0;
                    ResultKt.b(obj);
                }
                this.this$0.lastUpdateOrigin = routerOrigin;
                return Unit.f48771a;
            }
            ResultKt.b(obj);
            long jSeconds = Time.SystemClockImpl.INSTANCE.seconds();
            RouteInterface routeInterface = this.$onlinePrimaryRoute;
            List listE = routeInterface == null ? null : e.e(routeInterface);
            if (listE == null) {
                listE = f.k();
            }
            List list = listE;
            List<RouteAlternative> list2 = this.$nativeAlternatives;
            ArrayList arrayList = new ArrayList(g.v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                RouteInterface route2 = ((RouteAlternative) it.next()).getRoute();
                Intrinsics.i(route2, "it.route");
                arrayList.add(route2);
            }
            List listA0 = CollectionsKt___CollectionsKt.A0(list, arrayList);
            if (!listA0.isEmpty()) {
                RouteResponseInfo.Companion companion = RouteResponseInfo.INSTANCE;
                List list3 = listA0;
                ArrayList arrayList2 = new ArrayList(g.v(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    ByteBuffer buffer = ((RouteInterface) it2.next()).getResponseJsonRef().getBuffer();
                    Intrinsics.i(buffer, "it.responseJsonRef.buffer");
                    arrayList2.add(buffer);
                }
                AlternativesInfo alternativesInfo = new AlternativesInfo(companion.fromResponses(arrayList2), this.$immediateAlternativesRefresh);
                RouteParsingManager routeParsingManager = this.this$0.routeParsingManager;
                RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1 routeAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1 = new RouteAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1(listA0, jSeconds, null);
                this.label = 1;
                obj = routeParsingManager.parseAlternatives(alternativesInfo, routeAlternativesController$processRouteAlternatives$1$alternatives$alternativesParsingResult$1, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                listK = f.k();
            }
            this.this$0.processAlternativesMetadata(listK, this.$nativeAlternatives);
            origin = this.this$0.getOrigin(this.$nativeAlternatives);
            function3 = this.$block;
            this.L$0 = origin;
            this.label = 2;
            if (function3.invoke(listK, origin, this) == objC) {
                return objC;
            }
            routerOrigin = origin;
            this.this$0.lastUpdateOrigin = routerOrigin;
            return Unit.f48771a;
            AlternativesParsingResult alternativesParsingResult = (AlternativesParsingResult) obj;
            if (Intrinsics.e(alternativesParsingResult, AlternativesParsingResult.NotActual.INSTANCE)) {
                this.$notActualParsingCallback.invoke(this.this$0.getOrigin(this.$nativeAlternatives));
                expectedCreateError = ExpectedFactory.createError(new Throwable("cancelled because another parsing is already in progress"));
                Intrinsics.i(expectedCreateError, "{\n                    no…      )\n                }");
            } else {
                if (!(alternativesParsingResult instanceof AlternativesParsingResult.Parsed)) {
                    throw new NoWhenBranchMatchedException();
                }
                expectedCreateError = (Expected) ((AlternativesParsingResult.Parsed) alternativesParsingResult).getValue();
            }
            if (expectedCreateError.isValue()) {
                listK = (List) expectedCreateError.getValue();
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("\n                        |unable to parse alternatives;\n                        |failure for response with uuid: \n                        |");
                RouteAlternative routeAlternative = (RouteAlternative) CollectionsKt___CollectionsKt.i0(this.$nativeAlternatives);
                sb.append((Object) ((routeAlternative == null || (route = routeAlternative.getRoute()) == null) ? null : route.getResponseUuid()));
                sb.append("\n                    ");
                LoggerProviderKt.logE(kotlin.text.f.h(sb.toString(), null, 1, null), RouteAlternativesController.LOG_CATEGORY);
            }
            if (listK == null) {
                return Unit.f48771a;
            }
            this.this$0.processAlternativesMetadata(listK, this.$nativeAlternatives);
            origin = this.this$0.getOrigin(this.$nativeAlternatives);
            function3 = this.$block;
            this.L$0 = origin;
            this.label = 2;
            if (function3.invoke(listK, origin, this) == objC) {
                return objC;
            }
            routerOrigin = origin;
            this.this$0.lastUpdateOrigin = routerOrigin;
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [com.mapbox.navigation.core.routealternatives.RouteAlternativesController$nativeObserver$1] */
    public RouteAlternativesController(@NotNull RouteRefreshOptions options, @NotNull MapboxNativeNavigator navigator, @NotNull TripSession tripSession, @NotNull ThreadController threadController, @NotNull RouteParsingManager routeParsingManager) {
        Intrinsics.j(options, "options");
        Intrinsics.j(navigator, "navigator");
        Intrinsics.j(tripSession, "tripSession");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(routeParsingManager, "routeParsingManager");
        this.options = options;
        this.navigator = navigator;
        this.tripSession = tripSession;
        this.threadController = threadController;
        this.routeParsingManager = routeParsingManager;
        this.lastUpdateOrigin = RouterOrigin.Onboard.INSTANCE;
        this.mainJobControl = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.core.routealternatives.RouteAlternativesController$mainJobControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return this.this$0.threadController.getMainScopeAndRootJob();
            }
        });
        RouteAlternativesControllerInterface routeAlternativesController = navigator.getRouteAlternativesController();
        routeAlternativesController.setRouteAlternativesOptions(new RouteAlternativesOptions(TimeUnit.MILLISECONDS.toSeconds(options.getIntervalMillis()), options.getAvoidManeuverSeconds()));
        routeAlternativesController.enableOnEmptyAlternativesRequest(true);
        Unit unit = Unit.f48771a;
        this.nativeRouteAlternativesController = routeAlternativesController;
        this.observers = new CopyOnWriteArraySet<>();
        this.legacyObserversMap = new HashMap<>();
        this.metadataMap = new LinkedHashMap();
        this.nativeObserver = new com.mapbox.navigator.RouteAlternativesObserver() { // from class: com.mapbox.navigation.core.routealternatives.RouteAlternativesController$nativeObserver$1
            @Override // com.mapbox.navigator.RouteAlternativesObserver
            public void onError(@NotNull String message) {
                Intrinsics.j(message, "message");
                Iterator it = this.this$0.observers.iterator();
                while (it.hasNext()) {
                    ((NavigationRouteAlternativesObserver) it.next()).onRouteAlternativesError(new RouteAlternativesError(message, null, null, 6, null));
                }
            }

            @Override // com.mapbox.navigator.RouteAlternativesObserver
            public void onOnlinePrimaryRouteAvailable(@NotNull RouteInterface onlinePrimaryRoute) {
                Intrinsics.j(onlinePrimaryRoute, "onlinePrimaryRoute");
            }

            @Override // com.mapbox.navigator.RouteAlternativesObserver
            public void onRouteAlternativesChanged(@NotNull List<? extends RouteAlternative> routeAlternatives, @NotNull List<? extends RouteAlternative> removed) {
                Intrinsics.j(routeAlternatives, "routeAlternatives");
                Intrinsics.j(removed, "removed");
            }

            @Override // com.mapbox.navigator.RouteAlternativesObserver
            public void onRouteAlternativesUpdated(@Nullable RouteInterface onlinePrimaryRoute, @NotNull List<RouteAlternative> routeAlternatives, @NotNull List<RouteAlternative> removedAlternatives) {
                Intrinsics.j(routeAlternatives, "routeAlternatives");
                Intrinsics.j(removedAlternatives, "removedAlternatives");
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                    List<RouteAlternative> list = routeAlternatives;
                    ArrayList arrayList = new ArrayList(g.v(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((RouteAlternative) it.next()).getRoute().getRouteId());
                    }
                    LoggerProviderKt.logI(Intrinsics.s("native alternatives available: ", arrayList), "RouteAlternativesController");
                }
                z1 z1Var = this.this$0.observerProcessingJob;
                if (z1Var != null) {
                    z1.a.a(z1Var, null, 1, null);
                }
                RouteAlternativesController routeAlternativesController2 = this.this$0;
                routeAlternativesController2.observerProcessingJob = routeAlternativesController2.processRouteAlternatives(onlinePrimaryRoute, routeAlternatives, false, new Function1<RouterOrigin, Unit>() { // from class: com.mapbox.navigation.core.routealternatives.RouteAlternativesController$nativeObserver$1$onRouteAlternativesUpdated$2
                    public final void invoke(@NotNull RouterOrigin it2) {
                        Intrinsics.j(it2, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((RouterOrigin) obj);
                        return Unit.f48771a;
                    }
                }, new RouteAlternativesController$nativeObserver$1$onRouteAlternativesUpdated$3(routeAlternativesController2, this, null));
            }
        };
    }

    private final JobControl getMainJobControl() {
        return (JobControl) this.mainJobControl.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RouterOrigin getOrigin(List<? extends RouteAlternative> nativeAlternatives) {
        RouterOrigin routerOriginMapToSdkRouteOrigin;
        Object next;
        RouteInterface route;
        com.mapbox.navigator.RouterOrigin routerOrigin;
        Iterator<T> it = nativeAlternatives.iterator();
        do {
            routerOriginMapToSdkRouteOrigin = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((RouteAlternative) next).getIsNew());
        RouteAlternative routeAlternative = (RouteAlternative) next;
        if (routeAlternative != null && (route = routeAlternative.getRoute()) != null && (routerOrigin = route.getRouterOrigin()) != null) {
            routerOriginMapToSdkRouteOrigin = RouterExKt.mapToSdkRouteOrigin(routerOrigin);
        }
        return routerOriginMapToSdkRouteOrigin == null ? this.lastUpdateOrigin : routerOriginMapToSdkRouteOrigin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z1 processRouteAlternatives(RouteInterface onlinePrimaryRoute, List<? extends RouteAlternative> nativeAlternatives, boolean immediateAlternativesRefresh, Function1<? super RouterOrigin, Unit> notActualParsingCallback, Function3<? super List<NavigationRoute>, ? super RouterOrigin, ? super Continuation<? super Unit>, ? extends Object> block) {
        return l.d(getMainJobControl().getScope(), null, null, new AnonymousClass1(onlinePrimaryRoute, nativeAlternatives, immediateAlternativesRefresh, this, notActualParsingCallback, block, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: triggerAlternativeRequest$lambda-4, reason: not valid java name */
    public static final void m2033triggerAlternativeRequest$lambda4(final RouteAlternativesController this$0, final NavigationRouteAlternativesRequestCallback navigationRouteAlternativesRequestCallback, Expected expected) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(expected, "expected");
        final RouteProgress routeProgress = this$0.tripSession.getRouteProgress();
        if (routeProgress != null) {
            expected.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.core.routealternatives.c
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return RouteAlternativesController.m2034triggerAlternativeRequest$lambda4$lambda2(navigationRouteAlternativesRequestCallback, (String) obj);
                }
            }, new Expected.Transformer() { // from class: com.mapbox.navigation.core.routealternatives.d
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return RouteAlternativesController.m2035triggerAlternativeRequest$lambda4$lambda3(this.f45234a, navigationRouteAlternativesRequestCallback, routeProgress, (List) obj);
                }
            });
        } else {
            if (navigationRouteAlternativesRequestCallback == null) {
                return;
            }
            navigationRouteAlternativesRequestCallback.onRouteAlternativesRequestError(new RouteAlternativesError("Route progress not available, ignoring alternatives update.\nContinuous alternatives are only available in active guidance.", null, null, 6, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: triggerAlternativeRequest$lambda-4$lambda-2, reason: not valid java name */
    public static final Unit m2034triggerAlternativeRequest$lambda4$lambda2(NavigationRouteAlternativesRequestCallback navigationRouteAlternativesRequestCallback, String error) {
        Intrinsics.j(error, "error");
        if (navigationRouteAlternativesRequestCallback != null) {
            navigationRouteAlternativesRequestCallback.onRouteAlternativesRequestError(new RouteAlternativesError(error, null, null, 6, null));
        }
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: triggerAlternativeRequest$lambda-4$lambda-3, reason: not valid java name */
    public static final Unit m2035triggerAlternativeRequest$lambda4$lambda3(RouteAlternativesController this$0, final NavigationRouteAlternativesRequestCallback navigationRouteAlternativesRequestCallback, final RouteProgress routeProgress, List value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routeProgress, "$routeProgress");
        Intrinsics.j(value, "value");
        this$0.processRouteAlternatives(null, value, true, new Function1<RouterOrigin, Unit>() { // from class: com.mapbox.navigation.core.routealternatives.RouteAlternativesController$triggerAlternativeRequest$1$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RouterOrigin) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull RouterOrigin it) {
                Intrinsics.j(it, "it");
                NavigationRouteAlternativesRequestCallback navigationRouteAlternativesRequestCallback2 = navigationRouteAlternativesRequestCallback;
                if (navigationRouteAlternativesRequestCallback2 == null) {
                    return;
                }
                navigationRouteAlternativesRequestCallback2.onRouteAlternativeRequestFinished(routeProgress, f.k(), it);
            }
        }, new RouteAlternativesController$triggerAlternativeRequest$1$2$2(navigationRouteAlternativesRequestCallback, routeProgress, null));
        return Unit.f48771a;
    }

    @Override // com.mapbox.navigation.core.routealternatives.AlternativeMetadataProvider
    @Nullable
    public AlternativeRouteMetadata getMetadataFor(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "navigationRoute");
        return this.metadataMap.get(navigationRoute.getId());
    }

    public final void onEVDataUpdated(@NotNull Map<String, String> data) {
        Intrinsics.j(data, "data");
        this.navigator.getRouteAlternativesController().onEvDataUpdated(new HashMap<>(data));
    }

    public final void processAlternativesMetadata(@NotNull List<NavigationRoute> routes, @NotNull List<? extends RouteAlternative> nativeAlternatives) {
        Object next;
        Intrinsics.j(routes, "routes");
        Intrinsics.j(nativeAlternatives, "nativeAlternatives");
        this.metadataMap.clear();
        for (RouteAlternative routeAlternative : nativeAlternatives) {
            Iterator<T> it = routes.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(routeAlternative.getRoute().getRouteId(), ((NavigationRoute) next).getId()));
            NavigationRoute navigationRoute = (NavigationRoute) next;
            if (navigationRoute != null) {
                Map<String, AlternativeRouteMetadata> map = this.metadataMap;
                String routeId = routeAlternative.getRoute().getRouteId();
                Intrinsics.i(routeId, "nativeAlternative.route.routeId");
                map.put(routeId, RouteAlternativesControllerKt.mapToMetadata(routeAlternative, navigationRoute));
            }
        }
    }

    public final void register(@NotNull final RouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        NavigationRouteAlternativesObserver navigationRouteAlternativesObserver = new NavigationRouteAlternativesObserver() { // from class: com.mapbox.navigation.core.routealternatives.RouteAlternativesController$register$observer$1
            @Override // com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesObserver
            public void onRouteAlternatives(@NotNull RouteProgress routeProgress, @NotNull List<NavigationRoute> alternatives, @NotNull RouterOrigin routerOrigin) {
                Intrinsics.j(routeProgress, "routeProgress");
                Intrinsics.j(alternatives, "alternatives");
                Intrinsics.j(routerOrigin, "routerOrigin");
                routeAlternativesObserver.onRouteAlternatives(routeProgress, NavigationRouteEx.toDirectionsRoutes(alternatives), routerOrigin);
            }

            @Override // com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesObserver
            public void onRouteAlternativesError(@NotNull RouteAlternativesError error) {
                Intrinsics.j(error, "error");
                LoggerProviderKt.logE(Intrinsics.s("Error: ", error.getMessage()), "RouteAlternativesController");
            }
        };
        this.legacyObserversMap.put(routeAlternativesObserver, navigationRouteAlternativesObserver);
        register(navigationRouteAlternativesObserver);
    }

    public final void triggerAlternativeRequest(@Nullable final NavigationRouteAlternativesRequestCallback listener) {
        this.nativeRouteAlternativesController.refreshImmediately(new RefreshAlternativesCallback() { // from class: com.mapbox.navigation.core.routealternatives.b
            @Override // com.mapbox.navigator.RefreshAlternativesCallback
            public final void run(Expected expected) {
                RouteAlternativesController.m2033triggerAlternativeRequest$lambda4(this.f45231a, listener, expected);
            }
        });
    }

    public final void unregister(@NotNull RouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        NavigationRouteAlternativesObserver navigationRouteAlternativesObserverRemove = this.legacyObserversMap.remove(routeAlternativesObserver);
        if (navigationRouteAlternativesObserverRemove != null) {
            unregister(navigationRouteAlternativesObserverRemove);
        }
    }

    public final void unregisterAll() {
        this.nativeRouteAlternativesController.removeAllObservers();
        this.observers.clear();
        this.legacyObserversMap.clear();
        z1 z1Var = this.observerProcessingJob;
        if (z1Var == null) {
            return;
        }
        z1.a.a(z1Var, null, 1, null);
    }

    public final void unregister(@NotNull NavigationRouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        this.observers.remove(routeAlternativesObserver);
        if (this.observers.isEmpty()) {
            this.nativeRouteAlternativesController.removeObserver(this.nativeObserver);
        }
    }

    public final void register(@NotNull NavigationRouteAlternativesObserver routeAlternativesObserver) {
        Intrinsics.j(routeAlternativesObserver, "routeAlternativesObserver");
        boolean zIsEmpty = this.observers.isEmpty();
        this.observers.add(routeAlternativesObserver);
        if (zIsEmpty) {
            this.nativeRouteAlternativesController.addObserver(this.nativeObserver);
        }
    }
}
