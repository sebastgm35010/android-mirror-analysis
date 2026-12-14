package com.mapbox.navigation.core.internal.extensions;

import android.location.Location;
import androidx.annotation.UiThread;
import c1.r;
import c1.t;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.arrival.ArrivalObserver;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesSetStartedParams;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.directions.session.SetNavigationRoutesStartedObserver;
import com.mapbox.navigation.core.history.MapboxHistoryRecorder;
import com.mapbox.navigation.core.internal.HistoryRecordingStateChangeObserver;
import com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesObserver;
import com.mapbox.navigation.core.routealternatives.RouteAlternativesError;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.core.trip.session.LocationObserver;
import com.mapbox.navigation.core.trip.session.NavigationSessionState;
import com.mapbox.navigation.core.trip.session.NavigationSessionStateObserver;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import com.mapbox.navigation.core.trip.session.TripSessionState;
import com.mapbox.navigation.core.trip.session.TripSessionStateObserver;
import com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\r\u001a\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\n*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\r\u001a\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\r\u001a\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\n*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\r\u001a\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\n*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\r\u001a\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\n*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\r\u001a\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\n*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\r\u001a\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\n*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\r\u001a)\u0010!\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e0\n*\u00020\u0000¢\u0006\u0004\b!\u0010\r\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\n*\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010\r¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/core/MapboxNavigation;", "Lcom/mapbox/navigation/core/internal/HistoryRecordingStateChangeObserver;", "observer", "", "registerHistoryRecordingStateChangeObserver", "(Lcom/mapbox/navigation/core/MapboxNavigation;Lcom/mapbox/navigation/core/internal/HistoryRecordingStateChangeObserver;)V", "unregisterHistoryRecordingStateChangeObserver", "Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", "retrieveCopilotHistoryRecorder", "(Lcom/mapbox/navigation/core/MapboxNavigation;)Lcom/mapbox/navigation/core/history/MapboxHistoryRecorder;", "Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "flowTripSessionState", "(Lcom/mapbox/navigation/core/MapboxNavigation;)Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "flowRoutesUpdated", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "flowRouteProgress", "Landroid/location/Location;", "flowNewRawLocation", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "flowLocationMatcherResult", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "flowVoiceInstructions", "flowOnFinalDestinationArrival", "flowOnWaypointArrival", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "flowOnNextRouteLegStart", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "flowNavigationSessionState", "Lkotlin/Pair;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "flowRouteAlternativeObserver", "Lcom/mapbox/navigation/core/directions/session/RoutesSetStartedParams;", "flowSetNavigationRoutesStarted", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1})
@JvmName(name = "MapboxNavigationExtensions")
public final class MapboxNavigationExtensions {

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowLocationMatcherResult$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowLocationMatcherResult$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowLocationMatcherResult;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MapboxNavigation mapboxNavigation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_flowLocationMatcherResult = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_flowLocationMatcherResult, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowLocationMatcherResult$1$observer$1, com.mapbox.navigation.core.trip.session.LocationObserver] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final ?? r6 = new LocationObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowLocationMatcherResult$1$observer$1
                    @Override // com.mapbox.navigation.core.trip.session.LocationObserver
                    public void onNewLocationMatcherResult(@NotNull LocationMatcherResult locationMatcherResult) {
                        Intrinsics.j(locationMatcherResult, "locationMatcherResult");
                        tVar.m(locationMatcherResult);
                    }

                    @Override // com.mapbox.navigation.core.trip.session.LocationObserver
                    public void onNewRawLocation(@NotNull Location rawLocation) {
                        Intrinsics.j(rawLocation, "rawLocation");
                    }
                };
                this.$this_flowLocationMatcherResult.registerLocationObserver(r6);
                final MapboxNavigation mapboxNavigation = this.$this_flowLocationMatcherResult;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowLocationMatcherResult.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1997invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1997invoke() {
                        mapboxNavigation.unregisterLocationObserver(r6);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowNavigationSessionState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowNavigationSessionState$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    static final class C07601 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowNavigationSessionState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07601(MapboxNavigation mapboxNavigation, Continuation<? super C07601> continuation) {
            super(2, continuation);
            this.$this_flowNavigationSessionState = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07601 c07601 = new C07601(this.$this_flowNavigationSessionState, continuation);
            c07601.L$0 = obj;
            return c07601;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07601) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final NavigationSessionStateObserver navigationSessionStateObserver = new NavigationSessionStateObserver() { // from class: com.mapbox.navigation.core.internal.extensions.a
                    @Override // com.mapbox.navigation.core.trip.session.NavigationSessionStateObserver
                    public final void onNavigationSessionStateChanged(NavigationSessionState navigationSessionState) {
                        tVar.m(navigationSessionState);
                    }
                };
                this.$this_flowNavigationSessionState.registerNavigationSessionStateObserver(navigationSessionStateObserver);
                final MapboxNavigation mapboxNavigation = this.$this_flowNavigationSessionState;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowNavigationSessionState.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1999invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1999invoke() {
                        mapboxNavigation.unregisterNavigationSessionStateObserver(navigationSessionStateObserver);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowNewRawLocation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Landroid/location/Location;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowNewRawLocation$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    static final class C07611 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowNewRawLocation;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07611(MapboxNavigation mapboxNavigation, Continuation<? super C07611> continuation) {
            super(2, continuation);
            this.$this_flowNewRawLocation = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07611 c07611 = new C07611(this.$this_flowNewRawLocation, continuation);
            c07611.L$0 = obj;
            return c07611;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07611) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowNewRawLocation$1$observer$1, com.mapbox.navigation.core.trip.session.LocationObserver] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final ?? r6 = new LocationObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowNewRawLocation$1$observer$1
                    @Override // com.mapbox.navigation.core.trip.session.LocationObserver
                    public void onNewLocationMatcherResult(@NotNull LocationMatcherResult locationMatcherResult) {
                        Intrinsics.j(locationMatcherResult, "locationMatcherResult");
                    }

                    @Override // com.mapbox.navigation.core.trip.session.LocationObserver
                    public void onNewRawLocation(@NotNull Location rawLocation) {
                        Intrinsics.j(rawLocation, "rawLocation");
                        tVar.m(rawLocation);
                    }
                };
                this.$this_flowNewRawLocation.registerLocationObserver(r6);
                final MapboxNavigation mapboxNavigation = this.$this_flowNewRawLocation;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowNewRawLocation.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2000invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2000invoke() {
                        mapboxNavigation.unregisterLocationObserver(r6);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnFinalDestinationArrival$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnFinalDestinationArrival$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class C07621 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowOnFinalDestinationArrival;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07621(MapboxNavigation mapboxNavigation, Continuation<? super C07621> continuation) {
            super(2, continuation);
            this.$this_flowOnFinalDestinationArrival = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07621 c07621 = new C07621(this.$this_flowOnFinalDestinationArrival, continuation);
            c07621.L$0 = obj;
            return c07621;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07621) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.mapbox.navigation.core.arrival.ArrivalObserver, com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnFinalDestinationArrival$1$observer$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final ?? r6 = new ArrivalObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnFinalDestinationArrival$1$observer$1
                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onFinalDestinationArrival(@NotNull RouteProgress routeProgress) {
                        Intrinsics.j(routeProgress, "routeProgress");
                        tVar.m(routeProgress);
                    }

                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress) {
                        Intrinsics.j(routeLegProgress, "routeLegProgress");
                    }

                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onWaypointArrival(@NotNull RouteProgress routeProgress) {
                        Intrinsics.j(routeProgress, "routeProgress");
                    }
                };
                this.$this_flowOnFinalDestinationArrival.registerArrivalObserver(r6);
                final MapboxNavigation mapboxNavigation = this.$this_flowOnFinalDestinationArrival;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowOnFinalDestinationArrival.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2001invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2001invoke() {
                        mapboxNavigation.unregisterArrivalObserver(r6);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnNextRouteLegStart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnNextRouteLegStart$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    static final class C07631 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowOnNextRouteLegStart;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07631(MapboxNavigation mapboxNavigation, Continuation<? super C07631> continuation) {
            super(2, continuation);
            this.$this_flowOnNextRouteLegStart = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07631 c07631 = new C07631(this.$this_flowOnNextRouteLegStart, continuation);
            c07631.L$0 = obj;
            return c07631;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07631) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.mapbox.navigation.core.arrival.ArrivalObserver, com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnNextRouteLegStart$1$observer$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final ?? r6 = new ArrivalObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnNextRouteLegStart$1$observer$1
                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onFinalDestinationArrival(@NotNull RouteProgress routeProgress) {
                        Intrinsics.j(routeProgress, "routeProgress");
                    }

                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress) {
                        Intrinsics.j(routeLegProgress, "routeLegProgress");
                        tVar.m(routeLegProgress);
                    }

                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onWaypointArrival(@NotNull RouteProgress routeProgress) {
                        Intrinsics.j(routeProgress, "routeProgress");
                    }
                };
                this.$this_flowOnNextRouteLegStart.registerArrivalObserver(r6);
                final MapboxNavigation mapboxNavigation = this.$this_flowOnNextRouteLegStart;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowOnNextRouteLegStart.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2002invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2002invoke() {
                        mapboxNavigation.unregisterArrivalObserver(r6);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnWaypointArrival$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnWaypointArrival$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    static final class C07641 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowOnWaypointArrival;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07641(MapboxNavigation mapboxNavigation, Continuation<? super C07641> continuation) {
            super(2, continuation);
            this.$this_flowOnWaypointArrival = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07641 c07641 = new C07641(this.$this_flowOnWaypointArrival, continuation);
            c07641.L$0 = obj;
            return c07641;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07641) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.mapbox.navigation.core.arrival.ArrivalObserver, com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnWaypointArrival$1$observer$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final ?? r6 = new ArrivalObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowOnWaypointArrival$1$observer$1
                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onFinalDestinationArrival(@NotNull RouteProgress routeProgress) {
                        Intrinsics.j(routeProgress, "routeProgress");
                    }

                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress) {
                        Intrinsics.j(routeLegProgress, "routeLegProgress");
                    }

                    @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
                    public void onWaypointArrival(@NotNull RouteProgress routeProgress) {
                        Intrinsics.j(routeProgress, "routeProgress");
                        tVar.m(routeProgress);
                    }
                };
                this.$this_flowOnWaypointArrival.registerArrivalObserver(r6);
                final MapboxNavigation mapboxNavigation = this.$this_flowOnWaypointArrival;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowOnWaypointArrival.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2003invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2003invoke() {
                        mapboxNavigation.unregisterArrivalObserver(r6);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRouteAlternativeObserver$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00010\u0000H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lc1/t;", "Lkotlin/Pair;", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRouteAlternativeObserver$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
    static final class C07651 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowRouteAlternativeObserver;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07651(MapboxNavigation mapboxNavigation, Continuation<? super C07651> continuation) {
            super(2, continuation);
            this.$this_flowRouteAlternativeObserver = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07651 c07651 = new C07651(this.$this_flowRouteAlternativeObserver, continuation);
            c07651.L$0 = obj;
            return c07651;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07651) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRouteAlternativeObserver$1$alternativesObserver$1, com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesObserver] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final ?? r6 = new NavigationRouteAlternativesObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRouteAlternativeObserver$1$alternativesObserver$1
                    @Override // com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesObserver
                    public void onRouteAlternatives(@NotNull RouteProgress routeProgress, @NotNull List<NavigationRoute> alternatives, @NotNull RouterOrigin routerOrigin) {
                        Intrinsics.j(routeProgress, "routeProgress");
                        Intrinsics.j(alternatives, "alternatives");
                        Intrinsics.j(routerOrigin, "routerOrigin");
                        tVar.m(new Pair(routeProgress, alternatives));
                    }

                    @Override // com.mapbox.navigation.core.routealternatives.NavigationRouteAlternativesObserver
                    public void onRouteAlternativesError(@NotNull RouteAlternativesError error) {
                        Intrinsics.j(error, "error");
                    }
                };
                this.$this_flowRouteAlternativeObserver.registerRouteAlternativesObserver((NavigationRouteAlternativesObserver) r6);
                final MapboxNavigation mapboxNavigation = this.$this_flowRouteAlternativeObserver;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowRouteAlternativeObserver.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2004invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2004invoke() {
                        mapboxNavigation.unregisterRouteAlternativesObserver(r6);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRouteProgress$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRouteProgress$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    static final class C07661 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowRouteProgress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07661(MapboxNavigation mapboxNavigation, Continuation<? super C07661> continuation) {
            super(2, continuation);
            this.$this_flowRouteProgress = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07661 c07661 = new C07661(this.$this_flowRouteProgress, continuation);
            c07661.L$0 = obj;
            return c07661;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07661) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final RouteProgressObserver routeProgressObserver = new RouteProgressObserver() { // from class: com.mapbox.navigation.core.internal.extensions.b
                    @Override // com.mapbox.navigation.core.trip.session.RouteProgressObserver
                    public final void onRouteProgressChanged(RouteProgress routeProgress) {
                        tVar.m(routeProgress);
                    }
                };
                this.$this_flowRouteProgress.registerRouteProgressObserver(routeProgressObserver);
                final MapboxNavigation mapboxNavigation = this.$this_flowRouteProgress;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowRouteProgress.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2006invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2006invoke() {
                        mapboxNavigation.unregisterRouteProgressObserver(routeProgressObserver);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRoutesUpdated$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowRoutesUpdated$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    static final class C07671 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowRoutesUpdated;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07671(MapboxNavigation mapboxNavigation, Continuation<? super C07671> continuation) {
            super(2, continuation);
            this.$this_flowRoutesUpdated = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07671 c07671 = new C07671(this.$this_flowRoutesUpdated, continuation);
            c07671.L$0 = obj;
            return c07671;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07671) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final RoutesObserver routesObserver = new RoutesObserver() { // from class: com.mapbox.navigation.core.internal.extensions.c
                    @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
                    public final void onRoutesChanged(RoutesUpdatedResult routesUpdatedResult) {
                        tVar.m(routesUpdatedResult);
                    }
                };
                this.$this_flowRoutesUpdated.registerRoutesObserver(routesObserver);
                final MapboxNavigation mapboxNavigation = this.$this_flowRoutesUpdated;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowRoutesUpdated.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2008invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2008invoke() {
                        mapboxNavigation.unregisterRoutesObserver(routesObserver);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowSetNavigationRoutesStarted$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/core/directions/session/RoutesSetStartedParams;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowSetNavigationRoutesStarted$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    static final class C07681 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowSetNavigationRoutesStarted;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07681(MapboxNavigation mapboxNavigation, Continuation<? super C07681> continuation) {
            super(2, continuation);
            this.$this_flowSetNavigationRoutesStarted = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07681 c07681 = new C07681(this.$this_flowSetNavigationRoutesStarted, continuation);
            c07681.L$0 = obj;
            return c07681;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07681) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final SetNavigationRoutesStartedObserver setNavigationRoutesStartedObserver = new SetNavigationRoutesStartedObserver() { // from class: com.mapbox.navigation.core.internal.extensions.d
                    @Override // com.mapbox.navigation.core.directions.session.SetNavigationRoutesStartedObserver
                    public final void onRoutesSetStarted(RoutesSetStartedParams routesSetStartedParams) {
                        tVar.m(routesSetStartedParams);
                    }
                };
                this.$this_flowSetNavigationRoutesStarted.registerOnRoutesSetStartedObserver$libnavigation_core_release(setNavigationRoutesStartedObserver);
                final MapboxNavigation mapboxNavigation = this.$this_flowSetNavigationRoutesStarted;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowSetNavigationRoutesStarted.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2010invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2010invoke() {
                        mapboxNavigation.unregisterOnRoutesSetStartedObserver$libnavigation_core_release(setNavigationRoutesStartedObserver);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowTripSessionState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowTripSessionState$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class C07691 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowTripSessionState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07691(MapboxNavigation mapboxNavigation, Continuation<? super C07691> continuation) {
            super(2, continuation);
            this.$this_flowTripSessionState = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07691 c07691 = new C07691(this.$this_flowTripSessionState, continuation);
            c07691.L$0 = obj;
            return c07691;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07691) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final TripSessionStateObserver tripSessionStateObserver = new TripSessionStateObserver() { // from class: com.mapbox.navigation.core.internal.extensions.e
                    @Override // com.mapbox.navigation.core.trip.session.TripSessionStateObserver
                    public final void onSessionStateChanged(TripSessionState tripSessionState) {
                        tVar.m(tripSessionState);
                    }
                };
                this.$this_flowTripSessionState.registerTripSessionStateObserver(tripSessionStateObserver);
                final MapboxNavigation mapboxNavigation = this.$this_flowTripSessionState;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowTripSessionState.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2012invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2012invoke() {
                        mapboxNavigation.unregisterTripSessionStateObserver(tripSessionStateObserver);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowVoiceInstructions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc1/t;", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "", "<anonymous>", "(Lc1/t;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions$flowVoiceInstructions$1", f = "MapboxNavigationExtensions.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class C07701 extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $this_flowVoiceInstructions;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07701(MapboxNavigation mapboxNavigation, Continuation<? super C07701> continuation) {
            super(2, continuation);
            this.$this_flowVoiceInstructions = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07701 c07701 = new C07701(this.$this_flowVoiceInstructions, continuation);
            c07701.L$0 = obj;
            return c07701;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull t tVar, @Nullable Continuation<? super Unit> continuation) {
            return ((C07701) create(tVar, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                final t tVar = (t) this.L$0;
                final VoiceInstructionsObserver voiceInstructionsObserver = new VoiceInstructionsObserver() { // from class: com.mapbox.navigation.core.internal.extensions.f
                    @Override // com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver
                    public final void onNewVoiceInstructions(VoiceInstructions voiceInstructions) {
                        tVar.m(voiceInstructions);
                    }
                };
                this.$this_flowVoiceInstructions.registerVoiceInstructionsObserver(voiceInstructionsObserver);
                final MapboxNavigation mapboxNavigation = this.$this_flowVoiceInstructions;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions.flowVoiceInstructions.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2014invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2014invoke() {
                        mapboxNavigation.unregisterVoiceInstructionsObserver(voiceInstructionsObserver);
                    }
                };
                this.label = 1;
                if (r.a(tVar, function0, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowLocationMatcherResult(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new AnonymousClass1(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowNavigationSessionState(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07601(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowNewRawLocation(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07611(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowOnFinalDestinationArrival(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07621(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowOnNextRouteLegStart(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07631(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowOnWaypointArrival(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07641(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowRouteAlternativeObserver(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07651(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowRouteProgress(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07661(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowRoutesUpdated(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07671(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowSetNavigationRoutesStarted(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07681(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowTripSessionState(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.d(new C07691(mapboxNavigation, null));
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e flowVoiceInstructions(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return g.g(new C07701(mapboxNavigation, null));
    }

    @UiThread
    public static final void registerHistoryRecordingStateChangeObserver(@NotNull MapboxNavigation mapboxNavigation, @NotNull HistoryRecordingStateChangeObserver observer) {
        Intrinsics.j(mapboxNavigation, "<this>");
        Intrinsics.j(observer, "observer");
        mapboxNavigation.getHistoryRecordingStateHandler().registerStateChangeObserver(observer);
    }

    @NotNull
    public static final MapboxHistoryRecorder retrieveCopilotHistoryRecorder(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "<this>");
        return mapboxNavigation.getCopilotHistoryRecorder();
    }

    @UiThread
    public static final void unregisterHistoryRecordingStateChangeObserver(@NotNull MapboxNavigation mapboxNavigation, @NotNull HistoryRecordingStateChangeObserver observer) {
        Intrinsics.j(mapboxNavigation, "<this>");
        Intrinsics.j(observer, "observer");
        mapboxNavigation.getHistoryRecordingStateHandler().unregisterStateChangeObserver(observer);
    }
}
