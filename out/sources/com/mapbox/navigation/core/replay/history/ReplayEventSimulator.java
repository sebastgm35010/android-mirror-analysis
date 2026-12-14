package com.mapbox.navigation.core.replay.history;

import android.os.SystemClock;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 92\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b7\u00108J-\u0010\u0007\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\nJ\u0015\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\nJ\r\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010\nJ\u001b\u0010!\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u0011J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00100\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006:"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayEventSimulator;", "", "Lkotlin/Function1;", "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "", "replayEventsCallback", "simulateEvents", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetSimulatorClock", "()V", "", "timeSeconds", "movePivot", "(D)Ljava/util/List;", "", "isDonePlayingEvents", "()Z", "()D", "Lkotlinx/coroutines/z1;", "launchSimulator", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/z1;", "stopSimulator", "", "indexOfEvent", "seekTo", "(I)V", "scale", "playbackSpeed", "(D)V", "stopAndClearEvents", "clearPlayedEvents", com.umeng.analytics.pro.f.ax, "pushEvents", "(Ljava/util/List;)V", "isPlaying", "eventTimestamp", "eventRealtimeOffset", "(D)D", "Lcom/mapbox/navigation/core/replay/history/ReplayEvents;", "replayEvents", "Lcom/mapbox/navigation/core/replay/history/ReplayEvents;", "Lcom/mapbox/navigation/utils/internal/JobControl;", "jobControl", "Lcom/mapbox/navigation/utils/internal/JobControl;", "historyTimeOffset", "D", "simulatorTimeOffset", "simulatorTimeScale", "currentJob", "Lkotlinx/coroutines/z1;", "pivotIndex", "I", "clearingPlayedEvents", "Z", "<init>", "(Lcom/mapbox/navigation/core/replay/history/ReplayEvents;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class ReplayEventSimulator {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final long IS_DONE_PLAYING_EVENTS_DELAY_MILLIS = 1000;

    @Deprecated
    private static final int MILLIS_PER_SECOND = 1000;

    @Deprecated
    private static final double NANOS_PER_SECOND = 1.0E-9d;

    @Deprecated
    private static final long REPLAY_UPDATE_SPEED_MILLIS = 100;
    private boolean clearingPlayedEvents;

    @Nullable
    private z1 currentJob;
    private double historyTimeOffset;

    @NotNull
    private final JobControl jobControl;
    private int pivotIndex;

    @NotNull
    private final ReplayEvents replayEvents;
    private double simulatorTimeOffset;
    private double simulatorTimeScale;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayEventSimulator$Companion;", "", "()V", "IS_DONE_PLAYING_EVENTS_DELAY_MILLIS", "", "MILLIS_PER_SECOND", "", "NANOS_PER_SECOND", "", "REPLAY_UPDATE_SPEED_MILLIS", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.replay.history.ReplayEventSimulator$launchSimulator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.replay.history.ReplayEventSimulator$launchSimulator$1", f = "ReplayEventSimulator.kt", i = {0, 1}, l = {39, 41}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<List<? extends ReplayEventBase>, Unit> $replayEventsCallback;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super List<? extends ReplayEventBase>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$replayEventsCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ReplayEventSimulator.this.new AnonymousClass1(this.$replayEventsCallback, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            n0 n0Var;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                n0Var = (n0) this.L$0;
            } else {
                if (i7 != 1 && i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n0Var = (n0) this.L$0;
                ResultKt.b(obj);
            }
            while (o0.g(n0Var)) {
                if (ReplayEventSimulator.this.isDonePlayingEvents()) {
                    this.L$0 = n0Var;
                    this.label = 1;
                    if (x0.a(1000L, this) == objC) {
                        return objC;
                    }
                } else {
                    ReplayEventSimulator replayEventSimulator = ReplayEventSimulator.this;
                    Function1<List<? extends ReplayEventBase>, Unit> function1 = this.$replayEventsCallback;
                    this.L$0 = n0Var;
                    this.label = 2;
                    if (replayEventSimulator.simulateEvents(function1, this) == objC) {
                        return objC;
                    }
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

    public ReplayEventSimulator(@NotNull ReplayEvents replayEvents) {
        Intrinsics.j(replayEvents, "replayEvents");
        this.replayEvents = replayEvents;
        this.jobControl = InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
        this.simulatorTimeScale = 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDonePlayingEvents() {
        return this.pivotIndex >= this.replayEvents.getEvents().size();
    }

    private final List<ReplayEventBase> movePivot(double timeSeconds) {
        double d7 = timeSeconds - this.simulatorTimeOffset;
        if (!(d7 >= 0.0d)) {
            throw new IllegalStateException("Simulator can only move forward in time".toString());
        }
        ArrayList arrayList = new ArrayList();
        int i7 = this.pivotIndex;
        int size = this.replayEvents.getEvents().size();
        if (i7 < size) {
            do {
                i7++;
                ReplayEventBase replayEventBase = this.replayEvents.getEvents().get(this.pivotIndex);
                if (replayEventBase.getEventTimestamp() - this.historyTimeOffset > d7) {
                    break;
                }
                arrayList.add(replayEventBase);
                this.pivotIndex++;
            } while (i7 < size);
        }
        if (this.clearingPlayedEvents) {
            List listS0 = CollectionsKt___CollectionsKt.S0(this.replayEvents.getEvents());
            List listSubList = listS0.subList(this.pivotIndex, listS0.size());
            this.replayEvents.getEvents().clear();
            this.replayEvents.getEvents().addAll(listSubList);
            this.pivotIndex = 0;
            this.clearingPlayedEvents = false;
        }
        return arrayList;
    }

    private final void resetSimulatorClock() {
        double eventTimestamp;
        this.simulatorTimeOffset = timeSeconds();
        if (isDonePlayingEvents()) {
            ReplayEventBase replayEventBase = (ReplayEventBase) CollectionsKt___CollectionsKt.t0(this.replayEvents.getEvents());
            eventTimestamp = replayEventBase == null ? 0.0d : replayEventBase.getEventTimestamp();
        } else {
            eventTimestamp = this.replayEvents.getEvents().get(this.pivotIndex).getEventTimestamp();
        }
        this.historyTimeOffset = eventTimestamp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object simulateEvents(Function1<? super List<? extends ReplayEventBase>, Unit> function1, Continuation<? super Unit> continuation) {
        double dTimeSeconds = timeSeconds();
        List<ReplayEventBase> listMovePivot = movePivot(dTimeSeconds);
        if (!listMovePivot.isEmpty()) {
            function1.invoke(listMovePivot);
        }
        Object objA = x0.a(Math.max(0L, REPLAY_UPDATE_SPEED_MILLIS - kotlin.math.c.d((timeSeconds() - dTimeSeconds) * ((double) 1000))), continuation);
        return objA == kotlin.coroutines.intrinsics.a.c() ? objA : Unit.f48771a;
    }

    private final double timeSeconds() {
        return SystemClock.elapsedRealtimeNanos() * NANOS_PER_SECOND * this.simulatorTimeScale;
    }

    public final void clearPlayedEvents() {
        this.clearingPlayedEvents = true;
    }

    public final double eventRealtimeOffset(double eventTimestamp) {
        return (REPLAY_UPDATE_SPEED_MILLIS + (eventTimestamp - this.historyTimeOffset)) - (timeSeconds() - this.simulatorTimeOffset);
    }

    public final boolean isPlaying() {
        z1 z1Var = this.currentJob;
        return (z1Var == null || !z1Var.isActive() || isDonePlayingEvents()) ? false : true;
    }

    @NotNull
    public final z1 launchSimulator(@NotNull Function1<? super List<? extends ReplayEventBase>, Unit> replayEventsCallback) {
        Intrinsics.j(replayEventsCallback, "replayEventsCallback");
        resetSimulatorClock();
        z1 z1VarD = l.d(this.jobControl.getScope(), null, null, new AnonymousClass1(replayEventsCallback, null), 3, null);
        this.currentJob = z1VarD;
        return z1VarD;
    }

    public final void playbackSpeed(double scale) {
        this.simulatorTimeScale = scale;
        resetSimulatorClock();
    }

    public final void pushEvents(@NotNull List<? extends ReplayEventBase> events) {
        Intrinsics.j(events, "events");
        this.replayEvents.getEvents().addAll(events);
        resetSimulatorClock();
    }

    public final void seekTo(int indexOfEvent) {
        if (!(!this.clearingPlayedEvents)) {
            throw new IllegalStateException("Do not seekTo while calling clearPlayedEvents".toString());
        }
        this.historyTimeOffset = this.replayEvents.getEvents().get(indexOfEvent).getEventTimestamp();
        this.pivotIndex = indexOfEvent;
        resetSimulatorClock();
    }

    public final void stopAndClearEvents() {
        f2.f(this.jobControl.getJob(), null, 1, null);
        this.pivotIndex = 0;
        this.replayEvents.getEvents().clear();
        this.clearingPlayedEvents = false;
        resetSimulatorClock();
    }

    public final void stopSimulator() {
        f2.f(this.jobControl.getJob(), null, 1, null);
    }
}
