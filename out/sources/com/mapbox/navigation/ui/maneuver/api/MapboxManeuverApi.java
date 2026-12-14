package com.mapbox.navigation.ui.maneuver.api;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.base.formatter.DistanceFormatter;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.ui.maneuver.ManeuverAction;
import com.mapbox.navigation.ui.maneuver.ManeuverProcessor;
import com.mapbox.navigation.ui.maneuver.ManeuverResult;
import com.mapbox.navigation.ui.maneuver.ManeuverState;
import com.mapbox.navigation.ui.maneuver.model.Component;
import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.ManeuverError;
import com.mapbox.navigation.ui.maneuver.model.ManeuverOptions;
import com.mapbox.navigation.ui.maneuver.model.RoadShield;
import com.mapbox.navigation.ui.maneuver.model.RoadShieldComponentNode;
import com.mapbox.navigation.ui.maneuver.model.RoadShieldError;
import com.mapbox.navigation.ui.shield.api.MapboxRouteShieldApi;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.internal.model.ShieldSpriteToDownload;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import com.mapbox.navigation.ui.shield.model.RouteShieldCallback;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB'\b\u0000\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0016J3\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0002\u0010 J3\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00182\u0006\u0010\u001c\u001a\u00020!2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0002\u0010\"J \u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00182\u0006\u0010#\u001a\u00020$JA\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b-J:\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010.\u001a\u00020/J\u001e\u0010%\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010+\u001a\u00020,H\u0007J\u001c\u0010%\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0002J<\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001a*\b\u0012\u0004\u0012\u0002060\u001a2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0002R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/api/MapboxManeuverApi;", "", "formatter", "Lcom/mapbox/navigation/base/formatter/DistanceFormatter;", "maneuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions;", "routeShieldApi", "Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;", "(Lcom/mapbox/navigation/base/formatter/DistanceFormatter;Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions;Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;)V", "distanceFormatter", "processor", "Lcom/mapbox/navigation/ui/maneuver/ManeuverProcessor;", "(Lcom/mapbox/navigation/base/formatter/DistanceFormatter;Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions;Lcom/mapbox/navigation/ui/maneuver/ManeuverProcessor;Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;)V", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainJobController", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController$delegate", "Lkotlin/Lazy;", "maneuverState", "Lcom/mapbox/navigation/ui/maneuver/ManeuverState;", "cancel", "", "getManeuvers", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverError;", "", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "routeLegIndex", "", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;Ljava/lang/Integer;)Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Ljava/lang/Integer;)Lcom/mapbox/bindgen/Expected;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "getRoadShields", "userId", "", "styleId", "accessToken", "maneuvers", "callback", "Lcom/mapbox/navigation/ui/maneuver/api/RoadShieldCallback;", "getRoadShields$libnavui_maneuver_release", "shieldCallback", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldCallback;", "getShield", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", "routeShieldResult", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "findShieldsToDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "Lcom/mapbox/navigation/ui/maneuver/model/Component;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxManeuverApi {

    @NotNull
    private final DistanceFormatter distanceFormatter;

    /* JADX INFO: renamed from: mainJobController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobController;

    @NotNull
    private final ManeuverOptions maneuverOptions;

    @NotNull
    private final ManeuverState maneuverState;

    @NotNull
    private final ManeuverProcessor processor;

    @NotNull
    private final MapboxRouteShieldApi routeShieldApi;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi$getRoadShields$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi$getRoadShields$1", f = "MapboxManeuverApi.kt", i = {0, 0, 1, 1, 2}, l = {279, 289, 300}, m = "invokeSuspend", n = {"shields", "maneuver", "shields", "maneuver", "shields"}, s = {"L$0", "L$6", "L$0", "L$6", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $accessToken;
        final /* synthetic */ List<Maneuver> $maneuvers;
        final /* synthetic */ RouteShieldCallback $shieldCallback;
        final /* synthetic */ String $styleId;
        final /* synthetic */ String $userId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ MapboxManeuverApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<Maneuver> list, RouteShieldCallback routeShieldCallback, MapboxManeuverApi mapboxManeuverApi, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$maneuvers = list;
            this.$shieldCallback = routeShieldCallback;
            this.this$0 = mapboxManeuverApi;
            this.$accessToken = str;
            this.$userId = str2;
            this.$styleId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$maneuvers, this.$shieldCallback, this.this$0, this.$accessToken, this.$userId, this.$styleId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:17:0x00cf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:22:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:24:0x010b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x0117 A[PHI: r2 r6 r7 r8 r9 r10 r11
  0x0117: PHI (r2v2 com.mapbox.navigation.ui.maneuver.model.Maneuver) = (r2v7 com.mapbox.navigation.ui.maneuver.model.Maneuver), (r2v8 com.mapbox.navigation.ui.maneuver.model.Maneuver) binds: [B:25:0x010c, B:20:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x0117: PHI (r6v3 java.util.Iterator) = (r6v4 java.util.Iterator), (r6v5 java.util.Iterator) binds: [B:25:0x010c, B:20:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x0117: PHI (r7v1 java.lang.String) = (r7v2 java.lang.String), (r7v3 java.lang.String) binds: [B:25:0x010c, B:20:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x0117: PHI (r8v1 java.lang.String) = (r8v2 java.lang.String), (r8v3 java.lang.String) binds: [B:25:0x010c, B:20:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x0117: PHI (r9v1 java.lang.String) = (r9v2 java.lang.String), (r9v3 java.lang.String) binds: [B:25:0x010c, B:20:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x0117: PHI (r10v1 com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi) = 
  (r10v2 com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi)
  (r10v3 com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi)
 binds: [B:25:0x010c, B:20:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x0117: PHI (r11v0 java.util.List<? extends com.mapbox.bindgen.Expected<com.mapbox.navigation.ui.shield.model.RouteShieldError, com.mapbox.navigation.ui.shield.model.RouteShieldResult>>) = 
  (r11v1 java.util.List<? extends com.mapbox.bindgen.Expected<com.mapbox.navigation.ui.shield.model.RouteShieldError, com.mapbox.navigation.ui.shield.model.RouteShieldResult>>)
  (r11v2 java.util.List<? extends com.mapbox.bindgen.Expected<com.mapbox.navigation.ui.shield.model.RouteShieldError, com.mapbox.navigation.ui.shield.model.RouteShieldResult>>)
 binds: [B:25:0x010c, B:20:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:29:0x0126  */
        /* JADX WARN: Code duplicated, block: B:31:0x0149 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x011b -> B:28:0x011d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0147 -> B:32:0x014a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 346
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi$getRoadShields$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi$getRoadShields$2", f = "MapboxManeuverApi.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {334, 361, 392}, m = "invokeSuspend", n = {"shieldMap", "errorMap", "maneuver", "shieldMap", "errorMap", "maneuver", "secondary", "shieldMap", "errorMap", "sub"}, s = {"L$0", "L$1", "L$7", "L$0", "L$1", "L$7", "L$8", "L$0", "L$1", "L$7"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $accessToken;
        final /* synthetic */ RoadShieldCallback $callback;
        final /* synthetic */ List<Maneuver> $maneuvers;
        final /* synthetic */ String $styleId;
        final /* synthetic */ String $userId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        final /* synthetic */ MapboxManeuverApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<Maneuver> list, RoadShieldCallback roadShieldCallback, MapboxManeuverApi mapboxManeuverApi, String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$maneuvers = list;
            this.$callback = roadShieldCallback;
            this.this$0 = mapboxManeuverApi;
            this.$accessToken = str;
            this.$userId = str2;
            this.$styleId = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-14$lambda-13$lambda-12$lambda-11$lambda-10, reason: not valid java name */
        public static final Unit m2080invokeSuspend$lambda14$lambda13$lambda12$lambda11$lambda10(List list, MapboxManeuverApi mapboxManeuverApi, RouteShieldResult routeShieldResult) {
            Intrinsics.i(routeShieldResult, "routeShieldResult");
            list.add(mapboxManeuverApi.getShield(routeShieldResult));
            return Unit.f48771a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-14$lambda-13$lambda-12$lambda-11$lambda-9, reason: not valid java name */
        public static final Unit m2081invokeSuspend$lambda14$lambda13$lambda12$lambda11$lambda9(List list, RouteShieldError routeShieldError) {
            list.add(new RoadShieldError(routeShieldError.getUrl(), routeShieldError.getErrorMessage()));
            return Unit.f48771a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-14$lambda-3$lambda-2$lambda-0, reason: not valid java name */
        public static final Unit m2082invokeSuspend$lambda14$lambda3$lambda2$lambda0(List list, RouteShieldError routeShieldError) {
            list.add(new RoadShieldError(routeShieldError.getUrl(), routeShieldError.getErrorMessage()));
            return Unit.f48771a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-14$lambda-3$lambda-2$lambda-1, reason: not valid java name */
        public static final Unit m2083invokeSuspend$lambda14$lambda3$lambda2$lambda1(List list, MapboxManeuverApi mapboxManeuverApi, RouteShieldResult routeShieldResult) {
            Intrinsics.i(routeShieldResult, "routeShieldResult");
            list.add(mapboxManeuverApi.getShield(routeShieldResult));
            return Unit.f48771a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-14$lambda-8$lambda-7$lambda-6$lambda-4, reason: not valid java name */
        public static final Unit m2084invokeSuspend$lambda14$lambda8$lambda7$lambda6$lambda4(List list, RouteShieldError routeShieldError) {
            list.add(new RoadShieldError(routeShieldError.getUrl(), routeShieldError.getErrorMessage()));
            return Unit.f48771a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-14$lambda-8$lambda-7$lambda-6$lambda-5, reason: not valid java name */
        public static final Unit m2085invokeSuspend$lambda14$lambda8$lambda7$lambda6$lambda5(List list, MapboxManeuverApi mapboxManeuverApi, RouteShieldResult routeShieldResult) {
            Intrinsics.i(routeShieldResult, "routeShieldResult");
            list.add(mapboxManeuverApi.getShield(routeShieldResult));
            return Unit.f48771a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$maneuvers, this.$callback, this.this$0, this.$accessToken, this.$userId, this.$styleId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:17:0x00f5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:22:0x011d A[LOOP:1: B:20:0x0117->B:22:0x011d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:25:0x0149  */
        /* JADX WARN: Code duplicated, block: B:28:0x015a  */
        /* JADX WARN: Code duplicated, block: B:29:0x015d  */
        /* JADX WARN: Code duplicated, block: B:31:0x0184 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x0185  */
        /* JADX WARN: Code duplicated, block: B:36:0x019f A[LOOP:2: B:34:0x0199->B:36:0x019f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:39:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:43:0x01d6  */
        /* JADX WARN: Code duplicated, block: B:44:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:46:0x020d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x020e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x01d6 -> B:56:0x0267). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x020e -> B:48:0x0215). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 737
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxManeuverApi(@NotNull DistanceFormatter formatter) {
        this(formatter, null, null, 6, null);
        Intrinsics.j(formatter, "formatter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RouteShieldToDownload> findShieldsToDownload(List<Component> list, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        for (Component component : list) {
            RouteShieldToDownload mapboxDesign = null;
            if (component.getNode() instanceof RoadShieldComponentNode) {
                String shieldUrl = ((RoadShieldComponentNode) component.getNode()).getShieldUrl();
                RouteShieldToDownload.MapboxLegacy mapboxLegacy = shieldUrl != null ? new RouteShieldToDownload.MapboxLegacy(shieldUrl) : null;
                MapboxShield mapboxShield = ((RoadShieldComponentNode) component.getNode()).getMapboxShield();
                if (str2 != null && str3 != null && mapboxShield != null && str != null) {
                    mapboxDesign = new RouteShieldToDownload.MapboxDesign(new ShieldSpriteToDownload(str2, str3), str, mapboxShield, mapboxLegacy);
                }
                if (mapboxDesign == null) {
                    mapboxDesign = mapboxLegacy;
                }
            }
            if (mapboxDesign != null) {
                arrayList.add(mapboxDesign);
            }
        }
        return arrayList;
    }

    static /* synthetic */ List findShieldsToDownload$default(MapboxManeuverApi mapboxManeuverApi, List list, String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        if ((i7 & 4) != 0) {
            str3 = null;
        }
        return mapboxManeuverApi.findShieldsToDownload(list, str, str2, str3);
    }

    private final JobControl getMainJobController() {
        return (JobControl) this.mainJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public static /* synthetic */ Expected getManeuvers$default(MapboxManeuverApi mapboxManeuverApi, DirectionsRoute directionsRoute, Integer num, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            num = null;
        }
        return mapboxManeuverApi.getManeuvers(directionsRoute, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RoadShield getShield(RouteShieldResult routeShieldResult) {
        return routeShieldResult.getShield() instanceof RouteShield.MapboxLegacyShield ? new RoadShield(routeShieldResult.getShield().getUrl(), routeShieldResult.getShield().getByteArray()) : new RoadShield(routeShieldResult.getShield().getUrl(), routeShieldResult.getShield().getByteArray());
    }

    public final void cancel() {
        this.routeShieldApi.cancel();
    }

    @Deprecated(message = "use #getManeuvers(NavigationRoute) instead", replaceWith = @ReplaceWith(expression = "getManeuvers(route.toNavigationRoute())", imports = {"com.mapbox.navigation.base.route.toNavigationRoute"}))
    @JvmOverloads
    @NotNull
    public final Expected<ManeuverError, List<Maneuver>> getManeuvers(@NotNull DirectionsRoute route) {
        Intrinsics.j(route, "route");
        return getManeuvers$default(this, route, (Integer) null, 2, (Object) null);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "The API is incapable of delivering Mapbox designed route shields. In cases where an instruction contains multiple shields, the API may only render 1 shield instead of multiple for that maneuver.", replaceWith = @ReplaceWith(expression = "getRoadShields(maneuvers, shieldCallback)", imports = {"com.mapbox.navigation.ui.maneuver.api"}))
    public final void getRoadShields(@NotNull List<Maneuver> maneuvers, @NotNull RoadShieldCallback callback) {
        Intrinsics.j(maneuvers, "maneuvers");
        Intrinsics.j(callback, "callback");
        getRoadShields$libnavui_maneuver_release(null, null, null, maneuvers, callback);
    }

    public final void getRoadShields$libnavui_maneuver_release(@Nullable String userId, @Nullable String styleId, @Nullable String accessToken, @NotNull List<Maneuver> maneuvers, @NotNull RoadShieldCallback callback) {
        Intrinsics.j(maneuvers, "maneuvers");
        Intrinsics.j(callback, "callback");
        l.d(getMainJobController().getScope(), null, null, new AnonymousClass2(maneuvers, callback, this, accessToken, userId, styleId, null), 3, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxManeuverApi(@NotNull DistanceFormatter formatter, @NotNull ManeuverOptions maneuverOptions) {
        this(formatter, maneuverOptions, null, 4, null);
        Intrinsics.j(formatter, "formatter");
        Intrinsics.j(maneuverOptions, "maneuverOptions");
    }

    public static /* synthetic */ Expected getManeuvers$default(MapboxManeuverApi mapboxManeuverApi, NavigationRoute navigationRoute, Integer num, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            num = null;
        }
        return mapboxManeuverApi.getManeuvers(navigationRoute, num);
    }

    @JvmOverloads
    @NotNull
    public final Expected<ManeuverError, List<Maneuver>> getManeuvers(@NotNull NavigationRoute route) {
        Intrinsics.j(route, "route");
        return getManeuvers$default(this, route, (Integer) null, 2, (Object) null);
    }

    public final void getRoadShields(@NotNull List<Maneuver> maneuvers, @NotNull RouteShieldCallback shieldCallback) {
        Intrinsics.j(maneuvers, "maneuvers");
        Intrinsics.j(shieldCallback, "shieldCallback");
        getRoadShields(null, null, null, maneuvers, shieldCallback);
    }

    public MapboxManeuverApi(@NotNull DistanceFormatter distanceFormatter, @NotNull ManeuverOptions maneuverOptions, @NotNull ManeuverProcessor processor, @NotNull MapboxRouteShieldApi routeShieldApi) {
        Intrinsics.j(distanceFormatter, "distanceFormatter");
        Intrinsics.j(maneuverOptions, "maneuverOptions");
        Intrinsics.j(processor, "processor");
        Intrinsics.j(routeShieldApi, "routeShieldApi");
        this.distanceFormatter = distanceFormatter;
        this.maneuverOptions = maneuverOptions;
        this.processor = processor;
        this.routeShieldApi = routeShieldApi;
        this.mainJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi$mainJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
            }
        });
        this.maneuverState = new ManeuverState(null, null, null, 7, null);
    }

    @Deprecated(message = "use #getManeuvers(NavigationRoute) instead", replaceWith = @ReplaceWith(expression = "getManeuvers(route.toNavigationRoute())", imports = {"com.mapbox.navigation.base.route.toNavigationRoute"}))
    @JvmOverloads
    @NotNull
    public final Expected<ManeuverError, List<Maneuver>> getManeuvers(@NotNull DirectionsRoute route, @Nullable Integer routeLegIndex) {
        Intrinsics.j(route, "route");
        return getManeuvers(NavigationRouteEx.toNavigationRoute(route), routeLegIndex);
    }

    public final void getRoadShields(@Nullable String userId, @Nullable String styleId, @Nullable String accessToken, @NotNull List<Maneuver> maneuvers, @NotNull RouteShieldCallback shieldCallback) {
        Intrinsics.j(maneuvers, "maneuvers");
        Intrinsics.j(shieldCallback, "shieldCallback");
        l.d(getMainJobController().getScope(), null, null, new AnonymousClass1(maneuvers, shieldCallback, this, accessToken, userId, styleId, null), 3, null);
    }

    @JvmOverloads
    @NotNull
    public final Expected<ManeuverError, List<Maneuver>> getManeuvers(@NotNull NavigationRoute route, @Nullable Integer routeLegIndex) {
        Intrinsics.j(route, "route");
        ManeuverAction.GetManeuverListWithRoute getManeuverListWithRoute = new ManeuverAction.GetManeuverListWithRoute(route.getDirectionsRoute(), routeLegIndex, this.maneuverState, this.maneuverOptions, this.distanceFormatter);
        ManeuverResult maneuverResultProcess = this.processor.process(getManeuverListWithRoute);
        if (maneuverResultProcess instanceof ManeuverResult.GetManeuverList.Success) {
            Expected<ManeuverError, List<Maneuver>> expectedCreateValue = ExpectedFactory.createValue(((ManeuverResult.GetManeuverList.Success) maneuverResultProcess).getManeuvers());
            Intrinsics.i(expectedCreateValue, "{\n                val al…lManeuvers)\n            }");
            return expectedCreateValue;
        }
        if (maneuverResultProcess instanceof ManeuverResult.GetManeuverList.Failure) {
            Expected<ManeuverError, List<Maneuver>> expectedCreateError = ExpectedFactory.createError(new ManeuverError(((ManeuverResult.GetManeuverList.Failure) maneuverResultProcess).getError(), null, 2, null));
            Intrinsics.i(expectedCreateError, "{\n                Expect…ult.error))\n            }");
            return expectedCreateError;
        }
        throw new IllegalArgumentException("Inappropriate " + maneuverResultProcess + " emitted for " + getManeuverListWithRoute + '.');
    }

    public /* synthetic */ MapboxManeuverApi(DistanceFormatter distanceFormatter, ManeuverOptions maneuverOptions, MapboxRouteShieldApi mapboxRouteShieldApi, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(distanceFormatter, (i7 & 2) != 0 ? new ManeuverOptions.Builder().build() : maneuverOptions, (i7 & 4) != 0 ? new MapboxRouteShieldApi() : mapboxRouteShieldApi);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxManeuverApi(@NotNull DistanceFormatter formatter, @NotNull ManeuverOptions maneuverOptions, @NotNull MapboxRouteShieldApi routeShieldApi) {
        this(formatter, maneuverOptions, ManeuverProcessor.INSTANCE, routeShieldApi);
        Intrinsics.j(formatter, "formatter");
        Intrinsics.j(maneuverOptions, "maneuverOptions");
        Intrinsics.j(routeShieldApi, "routeShieldApi");
    }

    @NotNull
    public final Expected<ManeuverError, List<Maneuver>> getManeuvers(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        ManeuverAction.GetManeuverList getManeuverList = new ManeuverAction.GetManeuverList(routeProgress, this.maneuverState, this.maneuverOptions, this.distanceFormatter);
        ManeuverResult maneuverResultProcess = this.processor.process(getManeuverList);
        if (maneuverResultProcess instanceof ManeuverResult.GetManeuverListWithProgress.Success) {
            Expected<ManeuverError, List<Maneuver>> expectedCreateValue = ExpectedFactory.createValue(((ManeuverResult.GetManeuverListWithProgress.Success) maneuverResultProcess).getManeuvers());
            Intrinsics.i(expectedCreateValue, "{\n                val al…lManeuvers)\n            }");
            return expectedCreateValue;
        }
        if (maneuverResultProcess instanceof ManeuverResult.GetManeuverListWithProgress.Failure) {
            Expected<ManeuverError, List<Maneuver>> expectedCreateError = ExpectedFactory.createError(new ManeuverError(((ManeuverResult.GetManeuverListWithProgress.Failure) maneuverResultProcess).getError(), null, 2, null));
            Intrinsics.i(expectedCreateError, "{\n                Expect…ult.error))\n            }");
            return expectedCreateError;
        }
        throw new IllegalArgumentException("Inappropriate " + maneuverResultProcess + " emitted for " + getManeuverList + '.');
    }
}
