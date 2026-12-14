package com.mapbox.navigation.core.replay.history;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.TripSessionResetCallback;
import com.mapbox.navigation.core.history.MapboxHistoryReader;
import com.mapbox.navigation.core.history.MapboxHistoryReaderProvider;
import com.mapbox.navigation.core.history.model.HistoryEvent;
import com.mapbox.navigation.core.history.model.UpdateLocationHistoryEvent;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\bD\u0010\u001aJ\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006Jd\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u000423\b\u0004\u0010\u000f\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tH\u0082\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010)J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00182\u0006\u0010/\u001a\u00020,¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020,068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006F"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayHistorySession;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "Lkotlinx/coroutines/flow/e;", "observeStateFlow", "(Lcom/mapbox/navigation/core/MapboxNavigation;)Lkotlinx/coroutines/flow/e;", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", EasyDriveProp.VALUE, "Lkotlin/coroutines/Continuation;", "", "transform", "mapDistinct", "(Lkotlinx/coroutines/flow/e;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/e;", "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", com.umeng.analytics.pro.f.ax, "", "isLastEventPlayed", "(Ljava/util/List;)Z", "", "pushMorePoints", "()V", "Lcom/mapbox/navigation/core/history/model/HistoryEvent;", "historyEvent", "toReplayEvent", "(Lcom/mapbox/navigation/core/history/model/HistoryEvent;)Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "Lcom/mapbox/navigation/core/replay/history/ReplaySetNavigationRoute;", "replaySetRoute", "setRoute", "(Lcom/mapbox/navigation/core/replay/history/ReplaySetNavigationRoute;)V", "Lcom/mapbox/navigation/core/history/MapboxHistoryReader;", "", "count", "takeLocations", "(Lcom/mapbox/navigation/core/history/MapboxHistoryReader;I)Ljava/util/List;", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "onDetached", "Lkotlinx/coroutines/flow/i0;", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;", "getOptions", "()Lkotlinx/coroutines/flow/i0;", "options", "setOptions", "(Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;)V", "", "absolutePath", "setHistoryFile", "(Ljava/lang/String;)V", "Lkotlinx/coroutines/flow/v;", "optionsFlow", "Lkotlinx/coroutines/flow/v;", "mapboxHistoryReader", "Lcom/mapbox/navigation/core/history/MapboxHistoryReader;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "lastHistoryEvent", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "Lkotlinx/coroutines/n0;", "coroutineScope", "Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventsObserver;", "replayEventsObserver", "Lcom/mapbox/navigation/core/replay/history/ReplayEventsObserver;", "<init>", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
@ExperimentalPreviewMapboxNavigationAPI
public final class ReplayHistorySession implements MapboxNavigationObserver {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final int TAKE_EVENT_COUNT = 10;

    @Nullable
    private n0 coroutineScope;

    @Nullable
    private ReplayEventBase lastHistoryEvent;

    @Nullable
    private MapboxHistoryReader mapboxHistoryReader;

    @Nullable
    private MapboxNavigation mapboxNavigation;

    @NotNull
    private final v optionsFlow = k0.a(new ReplayHistorySessionOptions.Builder().build());

    @NotNull
    private final ReplayEventsObserver replayEventsObserver = new ReplayEventsObserver() { // from class: com.mapbox.navigation.core.replay.history.d
        @Override // com.mapbox.navigation.core.replay.history.ReplayEventsObserver
        public final void replayEvents(List list) {
            ReplayHistorySession.m2021replayEventsObserver$lambda0(this.f45216a, list);
        }
    };

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayHistorySession$Companion;", "", "()V", "TAKE_EVENT_COUNT", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.replay.history.ReplayHistorySession$observeStateFlow$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "historyFile", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.replay.history.ReplayHistorySession$observeStateFlow$2", f = "ReplayHistorySession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ReplayHistorySession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MapboxNavigation mapboxNavigation, ReplayHistorySession replayHistorySession, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
            this.this$0 = replayHistorySession;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-1, reason: not valid java name */
        public static final void m2022invokeSuspend$lambda1(MapboxNavigation mapboxNavigation, ReplayHistorySession replayHistorySession) {
            mapboxNavigation.getMapboxReplayer().play();
            replayHistorySession.pushMorePoints();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$mapboxNavigation, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            String str = (String) this.L$0;
            this.$mapboxNavigation.getMapboxReplayer().clearEvents();
            MapboxNavigation.setNavigationRoutes$default(this.$mapboxNavigation, kotlin.collections.f.k(), 0, null, 6, null);
            this.this$0.mapboxHistoryReader = str == null ? null : MapboxHistoryReaderProvider.INSTANCE.create(str);
            final MapboxNavigation mapboxNavigation = this.$mapboxNavigation;
            final ReplayHistorySession replayHistorySession = this.this$0;
            mapboxNavigation.resetTripSession(new TripSessionResetCallback() { // from class: com.mapbox.navigation.core.replay.history.e
                @Override // com.mapbox.navigation.core.TripSessionResetCallback
                public final void onTripSessionReset() {
                    ReplayHistorySession.AnonymousClass2.m2022invokeSuspend$lambda1(mapboxNavigation, replayHistorySession);
                }
            });
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@Nullable String str, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(str, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private final boolean isLastEventPlayed(List<? extends ReplayEventBase> events) {
        ReplayEventBase replayEventBase = (ReplayEventBase) CollectionsKt___CollectionsKt.t0(events);
        if (replayEventBase == null) {
            return false;
        }
        ReplayEventBase replayEventBase2 = this.lastHistoryEvent;
        return replayEventBase.getEventTimestamp() >= (replayEventBase2 == null ? 0.0d : replayEventBase2.getEventTimestamp());
    }

    private final <T, R> kotlinx.coroutines.flow.e mapDistinct(kotlinx.coroutines.flow.e eVar, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return g.l(new ReplayHistorySession$mapDistinct$$inlined$map$1(eVar, function2));
    }

    private final kotlinx.coroutines.flow.e observeStateFlow(MapboxNavigation mapboxNavigation) {
        final v vVar = this.optionsFlow;
        return g.A(g.l(new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.core.replay.history.ReplayHistorySession$observeStateFlow$$inlined$mapDistinct$1

            /* JADX INFO: renamed from: com.mapbox.navigation.core.replay.history.ReplayHistorySession$observeStateFlow$$inlined$mapDistinct$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "com/mapbox/navigation/core/replay/history/ReplayHistorySession$mapDistinct$$inlined$map$1$2"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.core.replay.history.ReplayHistorySession$observeStateFlow$$inlined$mapDistinct$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.core.replay.history.ReplayHistorySession$observeStateFlow$$inlined$mapDistinct$1$2", f = "ReplayHistorySession.kt", i = {}, l = {136, 137}, m = "emit", n = {}, s = {})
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
                    kotlinx.coroutines.flow.f fVar;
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
                    if (i8 != 0) {
                        if (i8 == 1) {
                            fVar = (kotlinx.coroutines.flow.f) anonymousClass1.L$0;
                            ResultKt.b(obj2);
                        } else {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.b(obj2);
                        }
                        return Unit.f48771a;
                    }
                    ResultKt.b(obj2);
                    kotlinx.coroutines.flow.f fVar2 = this.$this_unsafeFlow$inlined;
                    anonymousClass1.L$0 = fVar2;
                    anonymousClass1.label = 1;
                    String filePath = ((ReplayHistorySessionOptions) obj).getFilePath();
                    if (filePath == objC) {
                        return objC;
                    }
                    obj2 = filePath;
                    fVar = fVar2;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 2;
                    if (fVar.emit(obj2, anonymousClass1) == objC) {
                        return objC;
                    }
                    return Unit.f48771a;
                }
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
                Object objCollect = vVar.collect(new AnonymousClass2(fVar), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
            }
        }), new AnonymousClass2(mapboxNavigation, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushMorePoints() {
        MapboxNavigation mapboxNavigation = this.mapboxNavigation;
        if (mapboxNavigation == null) {
            return;
        }
        MapboxHistoryReader mapboxHistoryReader = this.mapboxHistoryReader;
        ArrayList arrayList = null;
        if (mapboxHistoryReader != null) {
            List<HistoryEvent> listTakeLocations = takeLocations(mapboxHistoryReader, 10);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listTakeLocations.iterator();
            while (it.hasNext()) {
                ReplayEventBase replayEvent = toReplayEvent((HistoryEvent) it.next());
                if (replayEvent != null) {
                    arrayList2.add(replayEvent);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        if (arrayList == null) {
            return;
        }
        this.lastHistoryEvent = (ReplayEventBase) CollectionsKt___CollectionsKt.t0(arrayList);
        mapboxNavigation.getMapboxReplayer().clearPlayedEvents();
        mapboxNavigation.getMapboxReplayer().pushEvents(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: replayEventsObserver$lambda-0, reason: not valid java name */
    public static final void m2021replayEventsObserver$lambda0(ReplayHistorySession this$0, List events) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(events, "events");
        if (((ReplayHistorySessionOptions) this$0.optionsFlow.getValue()).getEnableSetRoute()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : events) {
                if (obj instanceof ReplaySetNavigationRoute) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this$0.setRoute((ReplaySetNavigationRoute) it.next());
            }
        }
        if (this$0.isLastEventPlayed(events)) {
            this$0.pushMorePoints();
        }
    }

    private final void setRoute(ReplaySetNavigationRoute replaySetRoute) {
        MapboxNavigation mapboxNavigation;
        NavigationRoute route = replaySetRoute.getRoute();
        if (route == null || (mapboxNavigation = this.mapboxNavigation) == null) {
            return;
        }
        MapboxNavigation.setNavigationRoutes$default(mapboxNavigation, kotlin.collections.e.e(route), 0, null, 6, null);
    }

    private final List<HistoryEvent> takeLocations(MapboxHistoryReader mapboxHistoryReader, int i7) {
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (i8 < i7 && mapboxHistoryReader.getHasNext()) {
            HistoryEvent next = mapboxHistoryReader.next();
            if (next instanceof UpdateLocationHistoryEvent) {
                i8++;
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private final ReplayEventBase toReplayEvent(HistoryEvent historyEvent) {
        return ((ReplayHistorySessionOptions) this.optionsFlow.getValue()).getReplayHistoryMapper().mapToReplayEvent(historyEvent);
    }

    @NotNull
    public final i0 getOptions() {
        return g.a(this.optionsFlow);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        n0 n0VarA = o0.a(x2.b(null, 1, null).plus(d1.c().p()));
        this.coroutineScope = n0VarA;
        this.mapboxNavigation = mapboxNavigation;
        this.lastHistoryEvent = null;
        MapboxNavigation.startReplayTripSession$default(mapboxNavigation, false, 1, null);
        mapboxNavigation.getMapboxReplayer().stop();
        mapboxNavigation.getMapboxReplayer().registerObserver(this.replayEventsObserver);
        g.w(observeStateFlow(mapboxNavigation), n0VarA);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        n0 n0Var = this.coroutineScope;
        if (n0Var != null) {
            o0.d(n0Var, null, 1, null);
        }
        this.coroutineScope = null;
        this.mapboxNavigation = null;
        mapboxNavigation.getMapboxReplayer().unregisterObserver(this.replayEventsObserver);
        mapboxNavigation.getMapboxReplayer().stop();
        mapboxNavigation.getMapboxReplayer().clearEvents();
    }

    public final void setHistoryFile(@NotNull String absolutePath) {
        Object value;
        Intrinsics.j(absolutePath, "absolutePath");
        v vVar = this.optionsFlow;
        do {
            value = vVar.getValue();
        } while (!vVar.a(value, ((ReplayHistorySessionOptions) value).toBuilder().filePath(absolutePath).build()));
    }

    public final void setOptions(@NotNull ReplayHistorySessionOptions options) {
        Intrinsics.j(options, "options");
        this.optionsFlow.setValue(options);
    }
}
