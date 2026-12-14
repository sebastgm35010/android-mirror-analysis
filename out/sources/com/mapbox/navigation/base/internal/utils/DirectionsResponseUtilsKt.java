package com.mapbox.navigation.base.internal.utils;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.internal.SDKRouteParser;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.navigator.RouteInterface;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.comparisons.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aU\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lkotlinx/coroutines/j0;", "dispatcher", "Lcom/mapbox/bindgen/DataRef;", "responseJson", "", "requestUrl", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "routerOrigin", "", "responseTimeElapsedSeconds", "Lcom/mapbox/navigation/base/internal/utils/ParseArguments;", "parsingArguments", "Lcom/mapbox/bindgen/Expected;", "", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "parseDirectionsResponse", "(Lkotlinx/coroutines/j0;Lcom/mapbox/bindgen/DataRef;Ljava/lang/String;Lcom/mapbox/navigation/base/route/RouterOrigin;JLcom/mapbox/navigation/base/internal/utils/ParseArguments;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigator/RouteInterface;", MapExtensionsKt.ROUTES_SOURCE, "parseArgs", "parseRouteInterfaces", "(Ljava/util/List;JLcom/mapbox/navigation/base/internal/utils/ParseArguments;)Lcom/mapbox/bindgen/Expected;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1})
public final class DirectionsResponseUtilsKt {

    /* JADX INFO: renamed from: com.mapbox.navigation.base.internal.utils.DirectionsResponseUtilsKt$parseDirectionsResponse$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.base.internal.utils.DirectionsResponseUtilsKt", f = "DirectionsResponseUtils.kt", i = {}, l = {23}, m = "parseDirectionsResponse", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return DirectionsResponseUtilsKt.parseDirectionsResponse(null, null, null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.base.internal.utils.DirectionsResponseUtilsKt$parseDirectionsResponse$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a*\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0003*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00040\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/bindgen/Expected;", "", "kotlin.jvm.PlatformType", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/bindgen/Expected;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.base.internal.utils.DirectionsResponseUtilsKt$parseDirectionsResponse$2", f = "DirectionsResponseUtils.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Expected<Throwable, List<? extends NavigationRoute>>>, Object> {
        final /* synthetic */ ParseArguments $parsingArguments;
        final /* synthetic */ String $requestUrl;
        final /* synthetic */ DataRef $responseJson;
        final /* synthetic */ long $responseTimeElapsedSeconds;
        final /* synthetic */ RouterOrigin $routerOrigin;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DataRef dataRef, String str, RouterOrigin routerOrigin, long j7, ParseArguments parseArguments, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$responseJson = dataRef;
            this.$requestUrl = str;
            this.$routerOrigin = routerOrigin;
            this.$responseTimeElapsedSeconds = j7;
            this.$parsingArguments = parseArguments;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$responseJson, this.$requestUrl, this.$routerOrigin, this.$responseTimeElapsedSeconds, this.$parsingArguments, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    NavigationRoute.Companion companion = NavigationRoute.INSTANCE;
                    DataRef dataRef = this.$responseJson;
                    String str = this.$requestUrl;
                    RouterOrigin routerOrigin = this.$routerOrigin;
                    Long lE = Boxing.e(this.$responseTimeElapsedSeconds);
                    boolean optimiseDirectionsResponseStructure = this.$parsingArguments.getOptimiseDirectionsResponseStructure();
                    this.label = 1;
                    obj = companion.createAsync$libnavigation_base_release(dataRef, str, routerOrigin, lE, (16 & 16) != 0 ? SDKRouteParser.INSTANCE.getDefault() : null, (16 & 32) != 0 ? false : optimiseDirectionsResponseStructure, this);
                    if (obj == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                List list = (List) obj;
                return list.isEmpty() ? ExpectedFactory.createError(new IllegalStateException("no routes returned, collection is empty")) : ExpectedFactory.createValue(list);
            } catch (Throwable th) {
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                    LoggerProviderKt.logE(Intrinsics.s("Route parsing failed: ", th.getMessage()), (String) null);
                }
                return ExpectedFactory.createError(th);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Expected<Throwable, List<NavigationRoute>>> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public static final Object parseDirectionsResponse(@NotNull j0 j0Var, @NotNull DataRef dataRef, @NotNull String str, @NotNull RouterOrigin routerOrigin, long j7, @NotNull ParseArguments parseArguments, @NotNull Continuation<? super Expected<Throwable, List<NavigationRoute>>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objG = anonymousClass1.result;
        Object objC = a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objG);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(dataRef, str, routerOrigin, j7, parseArguments, null);
            anonymousClass1.label = 1;
            objG = j.g(j0Var, anonymousClass2, anonymousClass1);
            if (objG == objC) {
                return objC;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(objG);
        }
        Intrinsics.i(objG, "responseJson: DataRef,\n …Error(ex)\n        }\n    }");
        return objG;
    }

    @NotNull
    public static final Expected<Throwable, List<NavigationRoute>> parseRouteInterfaces(@NotNull final List<? extends RouteInterface> routes, long j7, @NotNull ParseArguments parseArgs) {
        Intrinsics.j(routes, "routes");
        Intrinsics.j(parseArgs, "parseArgs");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : routes) {
                String responseUuid = ((RouteInterface) obj).getResponseUuid();
                Object arrayList = linkedHashMap.get(responseUuid);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(responseUuid, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                List list = (List) ((Map.Entry) it.next()).getValue();
                DataRef responseJsonRef = ((RouteInterface) CollectionsKt___CollectionsKt.g0(list)).getResponseJsonRef();
                Intrinsics.i(responseJsonRef, "routes.first().responseJsonRef");
                DirectionsResponse directionsResponse = NavigationRouteEx.toDirectionsResponse(responseJsonRef);
                List list2 = list;
                ArrayList arrayList3 = new ArrayList(g.v(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(com.mapbox.navigation.base.internal.route.NavigationRouteEx.toNavigationRoute((RouteInterface) it2.next(), j7, directionsResponse, parseArgs.getOptimiseDirectionsResponseStructure()));
                }
                arrayList2.add(arrayList3);
            }
            Expected<Throwable, List<NavigationRoute>> expectedCreateValue = ExpectedFactory.createValue(CollectionsKt___CollectionsKt.J0(g.x(arrayList2), new Comparator() { // from class: com.mapbox.navigation.base.internal.utils.DirectionsResponseUtilsKt$parseRouteInterfaces$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t6, T t7) {
                    return b.d(Integer.valueOf(routes.indexOf(((NavigationRoute) t6).getNativeRoute())), Integer.valueOf(routes.indexOf(((NavigationRoute) t7).getNativeRoute())));
                }
            }));
            Intrinsics.i(expectedCreateValue, "{\n        routes.groupBy…y.createValue(it) }\n    }");
            return expectedCreateValue;
        } catch (Throwable th) {
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                LoggerProviderKt.logE(Intrinsics.s("Alternative route parsing failed: ", th.getMessage()), (String) null);
            }
            Expected<Throwable, List<NavigationRoute>> expectedCreateError = ExpectedFactory.createError(th);
            Intrinsics.i(expectedCreateError, "{\n        logE { \"Altern…ory.createError(ex)\n    }");
            return expectedCreateError;
        }
    }
}
