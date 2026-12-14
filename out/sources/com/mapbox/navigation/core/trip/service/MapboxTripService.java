package com.mapbox.navigation.core.trip.service;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.mapbox.navigation.base.trip.model.TripNotificationState;
import com.mapbox.navigation.base.trip.notification.TripNotification;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B3\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$B)\b\u0012\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010)B!\b\u0016\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010*J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006,"}, d2 = {"Lcom/mapbox/navigation/core/trip/service/MapboxTripService;", "Lcom/mapbox/navigation/core/trip/service/TripService;", "", "updateNotificationData", "()V", "startService", "stopService", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState;", "tripNotificationState", "updateNotification", "(Lcom/mapbox/navigation/base/trip/model/TripNotificationState;)V", "", "hasServiceStarted", "()Z", "Lcom/mapbox/navigation/base/trip/notification/TripNotification;", "tripNotification", "Lcom/mapbox/navigation/base/trip/notification/TripNotification;", "Lkotlin/Function0;", "initializeLambda", "Lkotlin/jvm/functions/Function0;", "terminateLambda", "Ljava/util/concurrent/atomic/AtomicBoolean;", "serviceStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "", "allowedNotificationTime", "J", "Lkotlinx/coroutines/z1;", "notificationJob", "Lkotlinx/coroutines/z1;", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "threadController", "<init>", "(Lcom/mapbox/navigation/base/trip/notification/TripNotification;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/mapbox/navigation/utils/internal/ThreadController;)V", "Landroid/content/Context;", "applicationContext", "Landroid/content/Intent;", "intent", "(Landroid/content/Context;Lcom/mapbox/navigation/base/trip/notification/TripNotification;Landroid/content/Intent;Lcom/mapbox/navigation/utils/internal/ThreadController;)V", "(Landroid/content/Context;Lcom/mapbox/navigation/base/trip/notification/TripNotification;Lcom/mapbox/navigation/utils/internal/ThreadController;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxTripService implements TripService {

    @NotNull
    private static final String LOG_CATEGORY = "MapboxTripService";

    @Nullable
    private static TripNotification currentTripNotification;
    private long allowedNotificationTime;

    @NotNull
    private final Function0<Unit> initializeLambda;

    @NotNull
    private final JobControl mainJobController;

    @Nullable
    private z1 notificationJob;

    @NotNull
    private final AtomicBoolean serviceStarted;

    @NotNull
    private final Function0<Unit> terminateLambda;

    @NotNull
    private final TripNotification tripNotification;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final CopyOnWriteArraySet<NotificationDataObserver> notificationDataObservers = new CopyOnWriteArraySet<>();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/trip/service/MapboxTripService$Companion;", "", "()V", "LOG_CATEGORY", "", "currentTripNotification", "Lcom/mapbox/navigation/base/trip/notification/TripNotification;", "notificationDataObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/trip/service/NotificationDataObserver;", "registerOneTimeNotificationDataObserver", "", "observer", "registerOneTimeNotificationDataObserver$libnavigation_core_release", "unregisterOneTimeNotificationDataObserver", "unregisterOneTimeNotificationDataObserver$libnavigation_core_release", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void registerOneTimeNotificationDataObserver$libnavigation_core_release(@NotNull NotificationDataObserver observer) {
            Intrinsics.j(observer, "observer");
            TripNotification tripNotification = MapboxTripService.currentTripNotification;
            if (tripNotification == null) {
                MapboxTripService.notificationDataObservers.add(observer);
            } else {
                observer.onNotificationUpdated(new MapboxNotificationData(tripNotification.getNotificationId(), tripNotification.getNotification()));
            }
        }

        public final void unregisterOneTimeNotificationDataObserver$libnavigation_core_release(@NotNull NotificationDataObserver observer) {
            Intrinsics.j(observer, "observer");
            MapboxTripService.notificationDataObservers.remove(observer);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.trip.service.MapboxTripService$updateNotification$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.trip.service.MapboxTripService$updateNotification$1", f = "MapboxTripService.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    static final class C07851 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripNotificationState $tripNotificationState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07851(TripNotificationState tripNotificationState, Continuation<? super C07851> continuation) {
            super(2, continuation);
            this.$tripNotificationState = tripNotificationState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxTripService.this.new C07851(this.$tripNotificationState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                long jElapsedRealtime = MapboxTripService.this.allowedNotificationTime - SystemClock.elapsedRealtime();
                this.label = 1;
                if (x0.a(jElapsedRealtime, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            MapboxTripService.this.tripNotification.updateNotification(this.$tripNotificationState);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07851) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public MapboxTripService(@NotNull TripNotification tripNotification, @NotNull Function0<Unit> initializeLambda, @NotNull Function0<Unit> terminateLambda, @NotNull ThreadController threadController) {
        Intrinsics.j(tripNotification, "tripNotification");
        Intrinsics.j(initializeLambda, "initializeLambda");
        Intrinsics.j(terminateLambda, "terminateLambda");
        Intrinsics.j(threadController, "threadController");
        this.tripNotification = tripNotification;
        this.initializeLambda = initializeLambda;
        this.terminateLambda = terminateLambda;
        this.serviceStarted = new AtomicBoolean(false);
        this.mainJobController = threadController.getMainScopeAndRootJob();
    }

    private final void updateNotificationData() {
        MapboxNotificationData mapboxNotificationData = new MapboxNotificationData(this.tripNotification.getNotificationId(), this.tripNotification.getNotification());
        Iterator<T> it = notificationDataObservers.iterator();
        while (it.hasNext()) {
            ((NotificationDataObserver) it.next()).onNotificationUpdated(mapboxNotificationData);
        }
        notificationDataObservers.clear();
    }

    @Override // com.mapbox.navigation.core.trip.service.TripService
    public boolean hasServiceStarted() {
        return this.serviceStarted.get();
    }

    @Override // com.mapbox.navigation.core.trip.service.TripService
    public void startService() {
        boolean zCompareAndSet = this.serviceStarted.compareAndSet(false, true);
        if (!zCompareAndSet) {
            if (zCompareAndSet) {
                return;
            }
            LoggerProviderKt.logI("service already started", LOG_CATEGORY);
        } else {
            this.tripNotification.onTripSessionStarted();
            this.initializeLambda.invoke();
            currentTripNotification = this.tripNotification;
            updateNotificationData();
            this.allowedNotificationTime = SystemClock.elapsedRealtime() + ((long) 500);
        }
    }

    @Override // com.mapbox.navigation.core.trip.service.TripService
    public void stopService() {
        boolean zCompareAndSet = this.serviceStarted.compareAndSet(true, false);
        if (!zCompareAndSet) {
            if (zCompareAndSet) {
                return;
            }
            LoggerProviderKt.logI("Service is not started yet", LOG_CATEGORY);
        } else {
            currentTripNotification = null;
            z1 z1Var = this.notificationJob;
            if (z1Var != null) {
                z1.a.a(z1Var, null, 1, null);
            }
            this.terminateLambda.invoke();
            this.tripNotification.onTripSessionStopped();
        }
    }

    @Override // com.mapbox.navigation.core.trip.service.TripService
    public void updateNotification(@NotNull TripNotificationState tripNotificationState) {
        Intrinsics.j(tripNotificationState, "tripNotificationState");
        z1 z1Var = this.notificationJob;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        if (SystemClock.elapsedRealtime() >= this.allowedNotificationTime) {
            this.tripNotification.updateNotification(tripNotificationState);
        } else {
            this.notificationJob = l.d(this.mainJobController.getScope(), null, null, new C07851(tripNotificationState, null), 3, null);
        }
    }

    private MapboxTripService(final Context context, TripNotification tripNotification, final Intent intent, ThreadController threadController) {
        this(tripNotification, new Function0<Unit>() { // from class: com.mapbox.navigation.core.trip.service.MapboxTripService.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2046invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2046invoke() {
                try {
                    context.startService(intent);
                } catch (IllegalStateException e7) {
                    if (Build.VERSION.SDK_INT < 26) {
                        throw e7;
                    }
                    context.startForegroundService(intent);
                }
            }
        }, new Function0<Unit>() { // from class: com.mapbox.navigation.core.trip.service.MapboxTripService.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2047invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2047invoke() {
                context.stopService(intent);
            }
        }, threadController);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxTripService(@NotNull Context applicationContext, @NotNull TripNotification tripNotification, @NotNull ThreadController threadController) {
        this(applicationContext, tripNotification, new Intent(applicationContext, (Class<?>) NavigationNotificationService.class), threadController);
        Intrinsics.j(applicationContext, "applicationContext");
        Intrinsics.j(tripNotification, "tripNotification");
        Intrinsics.j(threadController, "threadController");
    }
}
