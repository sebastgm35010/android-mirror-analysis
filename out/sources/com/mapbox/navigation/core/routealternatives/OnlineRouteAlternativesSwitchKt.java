package com.mapbox.navigation.core.routealternatives;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.api.client.http.HttpStatusCodes;
import com.mapbox.api.directions.v5.MapboxDirections;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.internal.accounts.UrlSkuTokenProvider;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.routeoptions.RouteOptionsUpdater;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.umeng.analytics.pro.f;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.q;
import net.easyconn.carman.common.stats.EasyDriveProp;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Callback;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0098\u0001\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00002\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a{\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00002\u0006\u0010\u0018\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00002\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a;\u0010&\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)*D\b\u0000\u0010*\"\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lkotlinx/coroutines/flow/e;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routesUpdatedEvents", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "matchingResults", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "routeProgressUpdates", "Lcom/mapbox/navigation/core/directions/session/RoutesSetStartedParams;", "setNavigaitonRoutesStartedEvents", "Lkotlin/Function2;", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "Lkotlin/coroutines/Continuation;", "Lcom/mapbox/navigation/core/routealternatives/DirectionsRequestResult;", "", "routeRequestMechanism", "", "minimumRetryInterval", "Lkotlinx/coroutines/j0;", "navigationRouteSerializationDispatcher", "", "avoidManeuverSeconds", "requestOnlineRoutes", "(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/e;Lkotlin/jvm/functions/Function2;JLkotlinx/coroutines/j0;I)Lkotlinx/coroutines/flow/e;", "primaryRoute", "routeProgress", "requestOnlineRouteWithRetryOrNull", "(Lkotlinx/coroutines/flow/e;Lcom/mapbox/navigation/base/route/NavigationRoute;Lkotlinx/coroutines/flow/e;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/j0;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", f.B, "updateRouteOptionsOrNull", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigation/base/trip/model/RouteProgress;Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;)Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeOptions", "", "accessToken", "Lcom/mapbox/navigation/base/internal/accounts/UrlSkuTokenProvider;", "urlSkuTokenProvider", "connectTimeoutMilliseconds", "readTimeoutMilliseconds", "requestRoutes", "(Lcom/mapbox/api/directions/v5/models/RouteOptions;Ljava/lang/String;Lcom/mapbox/navigation/base/internal/accounts/UrlSkuTokenProvider;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LOG_CATEGORY", "Ljava/lang/String;", "RouteRequestMechanism", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1})
public final class OnlineRouteAlternativesSwitchKt {

    @NotNull
    private static final String LOG_CATEGORY = "OnlineRouteAlternativesSwitch";

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2", f = "OnlineRouteAlternativesSwitch.kt", i = {0, 0, 1, 1, 1, 2, 2, 3, 3, 3, 4, 5, 5, 6, 6, 7, 7}, l = {PsExtractor.PRIVATE_STREAM_1, 190, HttpStatusCodes.STATUS_CODE_NO_CONTENT, 209, 217, 239, PsExtractor.VIDEO_STREAM_MASK, 244}, m = "invokeSuspend", n = {"$this$coroutineScope", "retryLimiter", "$this$coroutineScope", "retryLimiter", "latestMatchingResult", "$this$coroutineScope", "retryLimiter", "$this$coroutineScope", "retryLimiter", "newRouteOptions", "retryLimiter", "$this$coroutineScope", "retryLimiter", "$this$coroutineScope", "retryLimiter", "$this$coroutineScope", "retryLimiter"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super List<? extends NavigationRoute>>, Object> {
        final /* synthetic */ int $avoidManeuverSeconds;
        final /* synthetic */ e $matchingResults;
        final /* synthetic */ long $minimumRetryInterval;
        final /* synthetic */ j0 $navigationRouteSerializationDispatcher;
        final /* synthetic */ NavigationRoute $primaryRoute;
        final /* synthetic */ e $routeProgress;
        final /* synthetic */ Function2<RouteOptions, Continuation<? super DirectionsRequestResult>, Object> $routeRequestMechanism;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(e eVar, e eVar2, NavigationRoute navigationRoute, int i7, Function2<? super RouteOptions, ? super Continuation<? super DirectionsRequestResult>, ? extends Object> function2, j0 j0Var, long j7, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$matchingResults = eVar;
            this.$routeProgress = eVar2;
            this.$primaryRoute = navigationRoute;
            this.$avoidManeuverSeconds = i7;
            this.$routeRequestMechanism = function2;
            this.$navigationRouteSerializationDispatcher = j0Var;
            this.$minimumRetryInterval = j7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$matchingResults, this.$routeProgress, this.$primaryRoute, this.$avoidManeuverSeconds, this.$routeRequestMechanism, this.$navigationRouteSerializationDispatcher, this.$minimumRetryInterval, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:38:0x00ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:46:0x00d7 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:50:0x00ee A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x00ff A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x010b A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x011f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x0120  */
        /* JADX WARN: Code duplicated, block: B:60:0x0127 A[Catch: CancellationException -> 0x0055, all -> 0x013c, TRY_ENTER, TryCatch #3 {CancellationException -> 0x0055, blocks: (B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:105:0x0050, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0138 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:68:0x0142 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x0158 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x0159  */
        /* JADX WARN: Code duplicated, block: B:75:0x0160 A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x0164 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x0170 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x0179 A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x017d A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x0189 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:89:0x01be A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:90:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:93:0x01ce A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:94:0x01cf A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x01db A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:44:0x00c9, B:46:0x00d7, B:47:0x00e4, B:52:0x00ff, B:54:0x010b, B:55:0x0110, B:66:0x013e, B:68:0x0142, B:75:0x0160, B:77:0x0164, B:79:0x0170, B:82:0x0179, B:84:0x017d, B:86:0x0189, B:87:0x01a9, B:94:0x01cf, B:96:0x01db, B:97:0x01e0, B:50:0x00ee, B:65:0x013c, B:27:0x0073, B:60:0x0127, B:63:0x0139, B:19:0x0050), top: B:104:0x000a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x01f0 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v11, types: [com.mapbox.api.directions.v5.models.RouteOptions] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.z1] */
        /* JADX WARN: Type inference failed for: r1v22, types: [com.mapbox.api.directions.v5.models.RouteOptions] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v37 */
        /* JADX WARN: Type inference failed for: r1v38, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v41 */
        /* JADX WARN: Type inference failed for: r1v50 */
        /* JADX WARN: Type inference failed for: r1v51 */
        /* JADX WARN: Type inference failed for: r1v52 */
        /* JADX WARN: Type inference failed for: r1v53 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x01f1 -> B:25:0x0064). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0120 -> B:59:0x0122). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x01cc -> B:25:0x0064). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 528
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<NavigationRoute>> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRoutes$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "it"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRoutes$2", f = "OnlineRouteAlternativesSwitch.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    static final class C07742 extends SuspendLambda implements Function2<List<? extends NavigationRoute>, Continuation<? super List<? extends NavigationRoute>>, Object> {
        final /* synthetic */ int $avoidManeuverSeconds;
        final /* synthetic */ e $matchingResults;
        final /* synthetic */ long $minimumRetryInterval;
        final /* synthetic */ j0 $navigationRouteSerializationDispatcher;
        final /* synthetic */ e $routeProgressUpdates;
        final /* synthetic */ Function2<RouteOptions, Continuation<? super DirectionsRequestResult>, Object> $routeRequestMechanism;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C07742(e eVar, e eVar2, Function2<? super RouteOptions, ? super Continuation<? super DirectionsRequestResult>, ? extends Object> function2, j0 j0Var, long j7, int i7, Continuation<? super C07742> continuation) {
            super(2, continuation);
            this.$matchingResults = eVar;
            this.$routeProgressUpdates = eVar2;
            this.$routeRequestMechanism = function2;
            this.$navigationRouteSerializationDispatcher = j0Var;
            this.$minimumRetryInterval = j7;
            this.$avoidManeuverSeconds = i7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07742 c07742 = new C07742(this.$matchingResults, this.$routeProgressUpdates, this.$routeRequestMechanism, this.$navigationRouteSerializationDispatcher, this.$minimumRetryInterval, this.$avoidManeuverSeconds, continuation);
            c07742.L$0 = obj;
            return c07742;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                List list = (List) this.L$0;
                if (list.isEmpty()) {
                    return null;
                }
                NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.g0(list);
                if (!Intrinsics.e(navigationRoute.getOrigin(), RouterOrigin.Onboard.INSTANCE)) {
                    return null;
                }
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                    LoggerProviderKt.logI("Current route is offline, requesting online routes", OnlineRouteAlternativesSwitchKt.LOG_CATEGORY);
                }
                e eVar = this.$matchingResults;
                e eVar2 = this.$routeProgressUpdates;
                Function2<RouteOptions, Continuation<? super DirectionsRequestResult>, Object> function2 = this.$routeRequestMechanism;
                j0 j0Var = this.$navigationRouteSerializationDispatcher;
                long j7 = this.$minimumRetryInterval;
                int i8 = this.$avoidManeuverSeconds;
                this.label = 1;
                obj = OnlineRouteAlternativesSwitchKt.requestOnlineRouteWithRetryOrNull(eVar, navigationRoute, eVar2, function2, j0Var, j7, i8, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return (List) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull List<NavigationRoute> list, @Nullable Continuation<? super List<NavigationRoute>> continuation) {
            return ((C07742) create(list, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object requestOnlineRouteWithRetryOrNull(e eVar, NavigationRoute navigationRoute, e eVar2, Function2<? super RouteOptions, ? super Continuation<? super DirectionsRequestResult>, ? extends Object> function2, j0 j0Var, long j7, int i7, Continuation<? super List<NavigationRoute>> continuation) {
        return o0.e(new AnonymousClass2(eVar, eVar2, navigationRoute, i7, function2, j0Var, j7, null), continuation);
    }

    @NotNull
    public static final e requestOnlineRoutes(@NotNull e routesUpdatedEvents, @NotNull e matchingResults, @NotNull e routeProgressUpdates, @NotNull final e setNavigaitonRoutesStartedEvents, @NotNull Function2<? super RouteOptions, ? super Continuation<? super DirectionsRequestResult>, ? extends Object> routeRequestMechanism, long j7, @NotNull j0 navigationRouteSerializationDispatcher, int i7) {
        Intrinsics.j(routesUpdatedEvents, "routesUpdatedEvents");
        Intrinsics.j(matchingResults, "matchingResults");
        Intrinsics.j(routeProgressUpdates, "routeProgressUpdates");
        Intrinsics.j(setNavigaitonRoutesStartedEvents, "setNavigaitonRoutesStartedEvents");
        Intrinsics.j(routeRequestMechanism, "routeRequestMechanism");
        Intrinsics.j(navigationRouteSerializationDispatcher, "navigationRouteSerializationDispatcher");
        return g.q(g.x(g.z(new e() { // from class: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRoutes$$inlined$map$1

            /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRoutes$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRoutes$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRoutes$$inlined$map$1$2", f = "OnlineRouteAlternativesSwitch.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(kotlinx.coroutines.flow.f fVar) {
                    this.$this_unsafeFlow$inlined = fVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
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
                    Object obj2 = anonymousClass1.result;
                    Object objC = kotlin.coroutines.intrinsics.a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        kotlinx.coroutines.flow.f fVar = this.$this_unsafeFlow$inlined;
                        List listK = kotlin.collections.f.k();
                        anonymousClass1.label = 1;
                        if (fVar.emit(listK, anonymousClass1) == objC) {
                            return objC;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.f48771a;
                }
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
                Object objCollect = setNavigaitonRoutesStartedEvents.collect(new AnonymousClass2(fVar), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
            }
        }, routesUpdatedEvents), new C07742(matchingResults, routeProgressUpdates, routeRequestMechanism, navigationRouteSerializationDispatcher, j7, i7, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object requestRoutes(RouteOptions routeOptions, String str, final UrlSkuTokenProvider urlSkuTokenProvider, final int i7, final int i8, Continuation<? super DirectionsRequestResult> continuation) {
        final MapboxDirections mapboxDirectionsBuild = MapboxDirections.builder().routeOptions(routeOptions).accessToken(str).interceptor(new Interceptor() { // from class: com.mapbox.navigation.core.routealternatives.a
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return OnlineRouteAlternativesSwitchKt.m2032requestRoutes$lambda2(urlSkuTokenProvider, i7, i8, chain);
            }
        }).build();
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
            LoggerProviderKt.logI(Intrinsics.s("Requesting online route: ", routeOptions.toUrl("***")), LOG_CATEGORY);
        }
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxDirectionsBuild.enqueueCall(new Callback<DirectionsResponse>() { // from class: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestRoutes$3$1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<DirectionsResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                    LoggerProviderKt.logE(Intrinsics.s("Error requesting routes: ", t6), "OnlineRouteAlternativesSwitch");
                }
                qVar.resumeWith(Result.b(DirectionsRequestResult.ErrorResponse.RetryableError.INSTANCE));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<DirectionsResponse> call, @NotNull retrofit2.Response<DirectionsResponse> response) {
                Object retryableErrorWithDelay;
                Object successfulResponse;
                int iCode;
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                DirectionsResponse directionsResponseBody = response.body();
                if (directionsResponseBody == null || 200 > (iCode = response.code()) || iCode > 299) {
                    if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                        LoggerProviderKt.logE("Error receiving routes " + response.code() + ": " + ((Object) response.message()), "OnlineRouteAlternativesSwitch");
                    }
                    int iCode2 = response.code();
                    if (400 > iCode2 || iCode2 > 499) {
                        retryableErrorWithDelay = (500 > iCode2 || iCode2 > 599) ? DirectionsRequestResult.ErrorResponse.RetryableError.INSTANCE : new DirectionsRequestResult.ErrorResponse.RetryableErrorWithDelay(60000L);
                    } else {
                        retryableErrorWithDelay = DirectionsRequestResult.ErrorResponse.NotRetryableError.INSTANCE;
                    }
                    successfulResponse = retryableErrorWithDelay;
                } else {
                    successfulResponse = new DirectionsRequestResult.SuccessfulResponse(directionsResponseBody);
                }
                qVar.resumeWith(Result.b(successfulResponse));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestRoutes$3$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxDirectionsBuild.cancelCall();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestRoutes$lambda-2, reason: not valid java name */
    public static final Response m2032requestRoutes$lambda2(UrlSkuTokenProvider urlSkuTokenProvider, int i7, int i8, Interceptor.Chain it) {
        Intrinsics.j(urlSkuTokenProvider, "$urlSkuTokenProvider");
        Intrinsics.j(it, "it");
        Request requestBuild = it.request().newBuilder().url(urlSkuTokenProvider.obtainUrlWithSkuToken(it.request().url().url())).build();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return it.withConnectTimeout(i7, timeUnit).withReadTimeout(i8, timeUnit).proceed(requestBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RouteOptions updateRouteOptionsOrNull(NavigationRoute navigationRoute, RouteProgress routeProgress, LocationMatcherResult locationMatcherResult) throws Exception {
        RouteOptionsUpdater.RouteOptionsResult routeOptionsResultUpdate = new RouteOptionsUpdater().update(navigationRoute.getRouteOptions(), routeProgress, locationMatcherResult);
        if (routeOptionsResultUpdate instanceof RouteOptionsUpdater.RouteOptionsResult.Error) {
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                LoggerProviderKt.logE(Intrinsics.s("Can't update route options: ", ((RouteOptionsUpdater.RouteOptionsResult.Error) routeOptionsResultUpdate).getError()), LOG_CATEGORY);
            }
            return null;
        }
        if (routeOptionsResultUpdate instanceof RouteOptionsUpdater.RouteOptionsResult.Success) {
            return ((RouteOptionsUpdater.RouteOptionsResult.Success) routeOptionsResultUpdate).getRouteOptions();
        }
        throw new NoWhenBranchMatchedException();
    }
}
