package com.mapbox.navigation.core.trip.session.eh;

import com.mapbox.navigation.base.trip.model.eh.EHorizonPosition;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.ElectronicHorizonObserver;
import com.mapbox.navigator.ElectronicHorizonPosition;
import com.mapbox.navigator.RoadObjectDistance;
import com.mapbox.navigator.RoadObjectEnterExitInfo;
import com.mapbox.navigator.RoadObjectPassInfo;
import com.mapbox.navigator.RoadObjectsStoreObserver;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0002\u0010\u0015\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0017\u001a\u00020\u00182'\u0010\u0019\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001a¢\u0006\u0002\b\u001dH\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000eH\u0016J\b\u0010!\u001a\u00020\u0018H\u0002J\b\u0010\"\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u0018H\u0002J\b\u0010$\u001a\u00020\u0018H\u0016J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000eH\u0016R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManagerImpl;", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManager;", "navigator", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "(Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;Lcom/mapbox/navigation/utils/internal/ThreadController;)V", "currentDistances", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "currentPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonPosition;", "eHorizonObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;", "electronicHorizonObserver", "com/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1;", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "roadObjectsStoreObserver", "com/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1;", "notifyAllObservers", "", "action", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)V", "registerObserver", "observer", "removeNavigatorObservers", "reset", "setNavigatorObservers", "unregisterAllObservers", "unregisterObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonSubscriptionManagerImpl implements EHorizonSubscriptionManager {

    @Nullable
    private List<? extends RoadObjectDistanceInfo> currentDistances;

    @Nullable
    private EHorizonPosition currentPosition;

    @NotNull
    private final CopyOnWriteArraySet<EHorizonObserver> eHorizonObservers;

    @NotNull
    private final EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1 electronicHorizonObserver;

    @NotNull
    private final JobControl mainJobController;

    @NotNull
    private final MapboxNativeNavigator navigator;

    @NotNull
    private final EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1 roadObjectsStoreObserver;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$notifyAllObservers$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$notifyAllObservers$1", f = "EHorizonSubscriptionManagerImpl.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<EHorizonObserver, Continuation<? super Unit>, Object> $action;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function2<? super EHorizonObserver, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EHorizonSubscriptionManagerImpl.this.new AnonymousClass1(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Function2<EHorizonObserver, Continuation<? super Unit>, Object> function2;
            Iterator it;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                CopyOnWriteArraySet copyOnWriteArraySet = EHorizonSubscriptionManagerImpl.this.eHorizonObservers;
                function2 = this.$action;
                it = copyOnWriteArraySet.iterator();
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$1;
                function2 = (Function2) this.L$0;
                ResultKt.b(obj);
            }
            while (it.hasNext()) {
                EHorizonObserver it2 = (EHorizonObserver) it.next();
                Intrinsics.i(it2, "it");
                this.L$0 = function2;
                this.L$1 = it;
                this.label = 1;
                if (function2.invoke(it2, this) == objC) {
                    return objC;
                }
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1] */
    public EHorizonSubscriptionManagerImpl(@NotNull MapboxNativeNavigator navigator, @NotNull ThreadController threadController) {
        Intrinsics.j(navigator, "navigator");
        Intrinsics.j(threadController, "threadController");
        this.navigator = navigator;
        this.mainJobController = threadController.getMainScopeAndRootJob();
        this.eHorizonObservers = new CopyOnWriteArraySet<>();
        this.electronicHorizonObserver = new ElectronicHorizonObserver() { // from class: com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1
            @Override // com.mapbox.navigator.ElectronicHorizonObserver
            public void onPositionUpdated(@NotNull ElectronicHorizonPosition position, @NotNull List<RoadObjectDistance> distances) {
                Intrinsics.j(position, "position");
                Intrinsics.j(distances, "distances");
                l.d(this.this$0.mainJobController.getScope(), null, null, new EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onPositionUpdated$1(position, distances, this.this$0, null), 3, null);
            }

            @Override // com.mapbox.navigator.ElectronicHorizonObserver
            public void onRoadObjectEnter(@NotNull RoadObjectEnterExitInfo roadObjectInfo) {
                Intrinsics.j(roadObjectInfo, "roadObjectInfo");
                this.this$0.notifyAllObservers(new EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectEnter$1(roadObjectInfo, null));
            }

            @Override // com.mapbox.navigator.ElectronicHorizonObserver
            public void onRoadObjectExit(@NotNull RoadObjectEnterExitInfo roadObjectInfo) {
                Intrinsics.j(roadObjectInfo, "roadObjectInfo");
                this.this$0.notifyAllObservers(new EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectExit$1(roadObjectInfo, null));
            }

            @Override // com.mapbox.navigator.ElectronicHorizonObserver
            public void onRoadObjectPassed(@NotNull RoadObjectPassInfo info) {
                Intrinsics.j(info, "info");
                this.this$0.notifyAllObservers(new EHorizonSubscriptionManagerImpl$electronicHorizonObserver$1$onRoadObjectPassed$1(info, null));
            }
        };
        this.roadObjectsStoreObserver = new RoadObjectsStoreObserver() { // from class: com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1
            @Override // com.mapbox.navigator.RoadObjectsStoreObserver
            public void onRoadObjectAdded(@NotNull String roadObjectId) {
                Intrinsics.j(roadObjectId, "roadObjectId");
                this.this$0.notifyAllObservers(new EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1$onRoadObjectAdded$1(roadObjectId, null));
            }

            @Override // com.mapbox.navigator.RoadObjectsStoreObserver
            public void onRoadObjectRemoved(@NotNull String roadObjectId) {
                Intrinsics.j(roadObjectId, "roadObjectId");
                this.this$0.notifyAllObservers(new EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1$onRoadObjectRemoved$1(roadObjectId, null));
            }

            @Override // com.mapbox.navigator.RoadObjectsStoreObserver
            public void onRoadObjectUpdated(@NotNull String roadObjectId) {
                Intrinsics.j(roadObjectId, "roadObjectId");
                this.this$0.notifyAllObservers(new EHorizonSubscriptionManagerImpl$roadObjectsStoreObserver$1$onRoadObjectUpdated$1(roadObjectId, null));
            }
        };
        navigator.setNativeNavigatorRecreationObserver(new NativeNavigatorRecreationObserver() { // from class: com.mapbox.navigation.core.trip.session.eh.a
            @Override // com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver
            public final void onNativeNavigatorRecreated() {
                EHorizonSubscriptionManagerImpl.m2056_init_$lambda0(this.f45248a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m2056_init_$lambda0(EHorizonSubscriptionManagerImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        if (!this$0.eHorizonObservers.isEmpty()) {
            this$0.setNavigatorObservers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyAllObservers(Function2<? super EHorizonObserver, ? super Continuation<? super Unit>, ? extends Object> action) {
        l.d(this.mainJobController.getScope(), null, null, new AnonymousClass1(action, null), 3, null);
    }

    private final void removeNavigatorObservers() {
        MapboxNativeNavigator mapboxNativeNavigator = this.navigator;
        mapboxNativeNavigator.setElectronicHorizonObserver(null);
        mapboxNativeNavigator.removeRoadObjectsStoreObserver(this.roadObjectsStoreObserver);
    }

    private final void setNavigatorObservers() {
        MapboxNativeNavigator mapboxNativeNavigator = this.navigator;
        mapboxNativeNavigator.setElectronicHorizonObserver(this.electronicHorizonObserver);
        mapboxNativeNavigator.addRoadObjectsStoreObserver(this.roadObjectsStoreObserver);
    }

    @Override // com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManager
    public void registerObserver(@NotNull EHorizonObserver observer) {
        Intrinsics.j(observer, "observer");
        if (this.eHorizonObservers.isEmpty()) {
            setNavigatorObservers();
        }
        this.eHorizonObservers.add(observer);
        EHorizonPosition eHorizonPosition = this.currentPosition;
        List<? extends RoadObjectDistanceInfo> list = this.currentDistances;
        if (eHorizonPosition == null || list == null) {
            return;
        }
        observer.onPositionUpdated(eHorizonPosition, list);
    }

    @Override // com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManager
    public void reset() {
        this.currentDistances = null;
        this.currentPosition = null;
    }

    @Override // com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManager
    public void unregisterAllObservers() {
        this.eHorizonObservers.clear();
        removeNavigatorObservers();
    }

    @Override // com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManager
    public void unregisterObserver(@NotNull EHorizonObserver observer) {
        Intrinsics.j(observer, "observer");
        this.eHorizonObservers.remove(observer);
        if (this.eHorizonObservers.isEmpty()) {
            removeNavigatorObservers();
        }
    }
}
