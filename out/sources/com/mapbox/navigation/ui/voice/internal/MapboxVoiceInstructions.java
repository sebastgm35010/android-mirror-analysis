package com.mapbox.navigation.ui.voice.internal;

import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.directions.session.RoutesExtra;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.trip.session.TripSessionState;
import com.mapbox.navigation.core.trip.session.TripSessionStateObserver;
import com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\bJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n¢\u0006\u0004\b\u000f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructions;", "", "", "resetFlows", "()V", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "registerObservers", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "unregisterObservers", "Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructions$State;", "voiceInstructions", "()Lkotlinx/coroutines/flow/e;", "", "voiceLanguage", "", "reasonsWithoutNewInstructions", "Ljava/util/Set;", "Lkotlinx/coroutines/flow/v;", "Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructionsState;", "voiceInstructionsFlow", "Lkotlinx/coroutines/flow/v;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routesFlow", "", "hasFirstVoiceInstruction", "Z", "Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "voiceInstructionsObserver", "Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "routesObserver", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "tripSessionStateObserver", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "<init>", "State", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxVoiceInstructions {
    private boolean hasFirstVoiceInstruction;

    @NotNull
    private final Set<String> reasonsWithoutNewInstructions = x.h(RoutesExtra.ROUTES_UPDATE_REASON_CLEAN_UP, RoutesExtra.ROUTES_UPDATE_REASON_REFRESH, RoutesExtra.ROUTES_UPDATE_REASON_ALTERNATIVE);

    @NotNull
    private final v voiceInstructionsFlow = k0.a(new MapboxVoiceInstructionsState(true, false, null));

    @NotNull
    private final v routesFlow = k0.a(f.k());

    @NotNull
    private final VoiceInstructionsObserver voiceInstructionsObserver = new VoiceInstructionsObserver() { // from class: com.mapbox.navigation.ui.voice.internal.a
        @Override // com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver
        public final void onNewVoiceInstructions(VoiceInstructions voiceInstructions) {
            MapboxVoiceInstructions.m2298voiceInstructionsObserver$lambda0(this.f45514a, voiceInstructions);
        }
    };

    @NotNull
    private final RoutesObserver routesObserver = new RoutesObserver() { // from class: com.mapbox.navigation.ui.voice.internal.b
        @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
        public final void onRoutesChanged(RoutesUpdatedResult routesUpdatedResult) {
            MapboxVoiceInstructions.m2296routesObserver$lambda1(this.f45515a, routesUpdatedResult);
        }
    };

    @NotNull
    private final TripSessionStateObserver tripSessionStateObserver = new TripSessionStateObserver() { // from class: com.mapbox.navigation.ui.voice.internal.c
        @Override // com.mapbox.navigation.core.trip.session.TripSessionStateObserver
        public final void onSessionStateChanged(TripSessionState tripSessionState) {
            MapboxVoiceInstructions.m2297tripSessionStateObserver$lambda2(this.f45516a, tripSessionState);
        }
    };

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructions$State;", "", "isFirst", "", "()Z", "isPlayable", "voiceInstructions", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "getVoiceInstructions", "()Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface State {
        @Nullable
        VoiceInstructions getVoiceInstructions();

        /* JADX INFO: renamed from: isFirst */
        boolean getIsFirst();

        /* JADX INFO: renamed from: isPlayable */
        boolean getIsPlayable();
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions$voiceLanguage$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions$voiceLanguage$1", f = "MapboxVoiceInstructions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends NavigationRoute>, Continuation<? super String>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            DirectionsRoute directionsRoute;
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0((List) this.L$0);
            if (navigationRoute == null || (directionsRoute = navigationRoute.getDirectionsRoute()) == null) {
                return null;
            }
            return directionsRoute.voiceLanguage();
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull List<NavigationRoute> list, @Nullable Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(list, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private final void resetFlows() {
        this.voiceInstructionsFlow.setValue(new MapboxVoiceInstructionsState(true, false, null));
        this.hasFirstVoiceInstruction = false;
        this.routesFlow.setValue(f.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: routesObserver$lambda-1, reason: not valid java name */
    public static final void m2296routesObserver$lambda1(MapboxVoiceInstructions this$0, RoutesUpdatedResult it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        if (!this$0.reasonsWithoutNewInstructions.contains(it.getReason())) {
            this$0.hasFirstVoiceInstruction = false;
        }
        this$0.routesFlow.setValue(it.getNavigationRoutes());
        if (it.getNavigationRoutes().isEmpty()) {
            this$0.voiceInstructionsFlow.setValue(new MapboxVoiceInstructionsState(false, false, null, 7, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tripSessionStateObserver$lambda-2, reason: not valid java name */
    public static final void m2297tripSessionStateObserver$lambda2(MapboxVoiceInstructions this$0, TripSessionState it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        if (it == TripSessionState.STOPPED) {
            this$0.voiceInstructionsFlow.setValue(new MapboxVoiceInstructionsState(false, false, null, 7, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: voiceInstructionsObserver$lambda-0, reason: not valid java name */
    public static final void m2298voiceInstructionsObserver$lambda0(MapboxVoiceInstructions this$0, VoiceInstructions it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.voiceInstructionsFlow.setValue(new MapboxVoiceInstructionsState(true, !this$0.hasFirstVoiceInstruction, it));
        this$0.hasFirstVoiceInstruction = true;
    }

    public final void registerObservers(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        mapboxNavigation.registerVoiceInstructionsObserver(this.voiceInstructionsObserver);
        mapboxNavigation.registerRoutesObserver(this.routesObserver);
        mapboxNavigation.registerTripSessionStateObserver(this.tripSessionStateObserver);
    }

    public final void unregisterObservers(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        mapboxNavigation.unregisterVoiceInstructionsObserver(this.voiceInstructionsObserver);
        mapboxNavigation.unregisterRoutesObserver(this.routesObserver);
        mapboxNavigation.unregisterTripSessionStateObserver(this.tripSessionStateObserver);
        resetFlows();
    }

    @NotNull
    public final e voiceInstructions() {
        return this.voiceInstructionsFlow;
    }

    @NotNull
    public final e voiceLanguage() {
        return g.x(this.routesFlow, new AnonymousClass1(null));
    }
}
