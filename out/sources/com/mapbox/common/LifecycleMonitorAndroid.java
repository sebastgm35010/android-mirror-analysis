package com.mapbox.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.core.routerefresh.RouteRefreshExtra;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0002\b\u000b\u0018\u0000 *2\u00020\u0001:\u0002*+B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0017H\u0016J\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020!H\u0002J\u001a\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u001c\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020!2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0011H\u0016J\u0006\u0010%\u001a\u00020\u0019J\u0006\u0010&\u001a\u00020\u0019J\u0010\u0010'\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0011H\u0016J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020!H\u0002J\u001c\u0010)\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0010j\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0010j\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0010j\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/mapbox/common/LifecycleMonitorAndroid;", "Lcom/mapbox/common/LifecycleMonitorInterface;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "lifecycleService", "Lcom/mapbox/common/LifecycleService;", "lifecycleServiceCallback", "com/mapbox/common/LifecycleMonitorAndroid$lifecycleServiceCallback$1", "Lcom/mapbox/common/LifecycleMonitorAndroid$lifecycleServiceCallback$1;", "lifecycleServiceConnection", "com/mapbox/common/LifecycleMonitorAndroid$lifecycleServiceConnection$1", "Lcom/mapbox/common/LifecycleMonitorAndroid$lifecycleServiceConnection$1;", "monitorState", "Lcom/mapbox/common/LifecycleMonitorAndroid$MonitorState;", "observers", "Ljava/util/HashMap;", "Lcom/mapbox/common/LifecycleObserver;", "Landroid/os/Handler;", "Lkotlin/collections/HashMap;", "pendingLifecycleStateCallbacks", "Lcom/mapbox/common/GetLifecycleStateCallback;", "pendingMonitoringStateCallbacks", "Lcom/mapbox/common/GetLifecycleMonitoringStateCallback;", "getLifecycleState", "", "callback", "getMonitoringState", "notifyObservers", "state", "Lcom/mapbox/common/LifecycleMonitoringState;", "error", "", "Lcom/mapbox/common/LifecycleState;", "notifyPendingCallbacks", "registerObserver", "observer", TtmlNode.START, "stop", "unregisterObserver", "updateLifecycleState", "updateMonitorState", "Companion", "MonitorState", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LifecycleMonitorAndroid implements LifecycleMonitorInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "LifecycleMonitor";

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static volatile LifecycleMonitorAndroid instance;

    @NotNull
    private final Context context;

    @Nullable
    private LifecycleService lifecycleService;

    @NotNull
    private final LifecycleMonitorAndroid$lifecycleServiceCallback$1 lifecycleServiceCallback;

    @NotNull
    private final LifecycleMonitorAndroid$lifecycleServiceConnection$1 lifecycleServiceConnection;

    @NotNull
    private MonitorState monitorState;

    @NotNull
    private HashMap<LifecycleObserver, Handler> observers;

    @NotNull
    private HashMap<GetLifecycleStateCallback, Handler> pendingLifecycleStateCallbacks;

    @NotNull
    private HashMap<GetLifecycleMonitoringStateCallback, Handler> pendingMonitoringStateCallbacks;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/common/LifecycleMonitorAndroid$Companion;", "", "()V", "TAG", "", "instance", "Lcom/mapbox/common/LifecycleMonitorAndroid;", "getInstance", "Lcom/mapbox/common/LifecycleMonitorInterface;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LifecycleMonitorInterface getInstance() {
            LifecycleMonitorAndroid lifecycleMonitorAndroid = LifecycleMonitorAndroid.instance;
            if (lifecycleMonitorAndroid == null) {
                synchronized (this) {
                    Context context = MapboxSDKCommon.INSTANCE.getContext();
                    LifecycleMonitorAndroid lifecycleMonitorAndroid2 = LifecycleMonitorAndroid.instance;
                    if (lifecycleMonitorAndroid2 == null) {
                        lifecycleMonitorAndroid2 = new LifecycleMonitorAndroid(context, null);
                        LifecycleMonitorAndroid.instance = lifecycleMonitorAndroid2;
                    }
                    lifecycleMonitorAndroid = lifecycleMonitorAndroid2;
                }
            }
            return lifecycleMonitorAndroid;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/common/LifecycleMonitorAndroid$MonitorState;", "", "(Ljava/lang/String;I)V", "STARTING", RouteRefreshExtra.REFRESH_STATE_STARTED, "STOPPING", "STOPPED", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    enum MonitorState {
        STARTING,
        STARTED,
        STOPPING,
        STOPPED
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MonitorState.values().length];
            iArr[MonitorState.STOPPING.ordinal()] = 1;
            iArr[MonitorState.STOPPED.ordinal()] = 2;
            iArr[MonitorState.STARTING.ordinal()] = 3;
            iArr[MonitorState.STARTED.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ LifecycleMonitorAndroid(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @JvmStatic
    @NotNull
    public static final LifecycleMonitorInterface getInstance() {
        return INSTANCE.getInstance();
    }

    private final synchronized void notifyObservers(final LifecycleMonitoringState state, final String error) {
        for (final Map.Entry<LifecycleObserver, Handler> entry : this.observers.entrySet()) {
            Handler value = entry.getValue();
            if ((value == null ? null : Boolean.valueOf(value.post(new Runnable() { // from class: com.mapbox.common.d
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleMonitorAndroid.m1772notifyObservers$lambda4$lambda2$lambda1(entry, state, error);
                }
            }))) == null) {
                entry.getKey().onMonitoringStateChanged(state, error);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyObservers$lambda-4$lambda-2$lambda-1, reason: not valid java name */
    public static final void m1772notifyObservers$lambda4$lambda2$lambda1(Map.Entry observer, LifecycleMonitoringState state, String str) {
        Intrinsics.j(observer, "$observer");
        Intrinsics.j(state, "$state");
        ((LifecycleObserver) observer.getKey()).onMonitoringStateChanged(state, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyObservers$lambda-8$lambda-6$lambda-5, reason: not valid java name */
    public static final void m1773notifyObservers$lambda8$lambda6$lambda5(Map.Entry observer, LifecycleState state) {
        Intrinsics.j(observer, "$observer");
        Intrinsics.j(state, "$state");
        ((LifecycleObserver) observer.getKey()).onLifecycleStateChanged(state);
    }

    private final synchronized void notifyPendingCallbacks(LifecycleMonitoringState state, String error) {
        final Expected<String, LifecycleMonitoringState> expectedCreateError;
        if (error == null) {
            expectedCreateError = null;
        } else {
            try {
                expectedCreateError = ExpectedFactory.createError(error);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (expectedCreateError == null) {
            expectedCreateError = ExpectedFactory.createValue(state);
            Intrinsics.i(expectedCreateError, "run {\n            Expect…ateValue(state)\n        }");
        }
        for (final Map.Entry<GetLifecycleMonitoringStateCallback, Handler> entry : this.pendingMonitoringStateCallbacks.entrySet()) {
            Handler value = entry.getValue();
            if ((value == null ? null : Boolean.valueOf(value.post(new Runnable() { // from class: com.mapbox.common.b
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleMonitorAndroid.m1774notifyPendingCallbacks$lambda14$lambda12$lambda11(entry, expectedCreateError);
                }
            }))) == null) {
                entry.getKey().run(expectedCreateError);
            }
        }
        this.pendingMonitoringStateCallbacks.clear();
    }

    static /* synthetic */ void notifyPendingCallbacks$default(LifecycleMonitorAndroid lifecycleMonitorAndroid, LifecycleState lifecycleState, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        lifecycleMonitorAndroid.notifyPendingCallbacks(lifecycleState, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyPendingCallbacks$lambda-14$lambda-12$lambda-11, reason: not valid java name */
    public static final void m1774notifyPendingCallbacks$lambda14$lambda12$lambda11(Map.Entry callback, Expected result) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(result, "$result");
        ((GetLifecycleMonitoringStateCallback) callback.getKey()).run(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyPendingCallbacks$lambda-20$lambda-18$lambda-17, reason: not valid java name */
    public static final void m1775notifyPendingCallbacks$lambda20$lambda18$lambda17(Map.Entry callback, Expected result) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(result, "$result");
        ((GetLifecycleStateCallback) callback.getKey()).run(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void updateLifecycleState(LifecycleState state) {
        notifyPendingCallbacks$default(this, state, null, 2, null);
        notifyObservers(state);
    }

    private final synchronized void updateMonitorState(MonitorState state, String error) {
        try {
            this.monitorState = state;
            if (error != null) {
                notifyPendingCallbacks(LifecycleState.UNKNOWN, error);
            }
            int i7 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i7 == 2) {
                LifecycleMonitoringState lifecycleMonitoringState = LifecycleMonitoringState.STOPPED;
                notifyPendingCallbacks(lifecycleMonitoringState, error);
                notifyObservers(lifecycleMonitoringState, error);
            } else if (i7 == 4) {
                LifecycleMonitoringState lifecycleMonitoringState2 = LifecycleMonitoringState.STARTED;
                notifyPendingCallbacks(lifecycleMonitoringState2, error);
                notifyObservers(lifecycleMonitoringState2, error);
                if (this.observers.isEmpty() && this.pendingLifecycleStateCallbacks.isEmpty()) {
                    stop();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    static /* synthetic */ void updateMonitorState$default(LifecycleMonitorAndroid lifecycleMonitorAndroid, MonitorState monitorState, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        lifecycleMonitorAndroid.updateMonitorState(monitorState, str);
    }

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void getLifecycleState(@NotNull final GetLifecycleStateCallback callback) {
        LifecycleService lifecycleService;
        try {
            Intrinsics.j(callback, "callback");
            int i7 = WhenMappings.$EnumSwitchMapping$0[this.monitorState.ordinal()];
            if (i7 == 1 || i7 == 2 || i7 == 3) {
                HashMap<GetLifecycleStateCallback, Handler> map = this.pendingLifecycleStateCallbacks;
                Looper looperMyLooper = Looper.myLooper();
                map.put(callback, looperMyLooper == null ? null : new Handler(looperMyLooper));
                if (this.monitorState != MonitorState.STARTING) {
                    start();
                }
            } else if (i7 == 4 && (lifecycleService = this.lifecycleService) != null) {
                lifecycleService.getLifecycleState(Looper.myLooper(), new Function1<LifecycleState, Unit>() { // from class: com.mapbox.common.LifecycleMonitorAndroid.getLifecycleState.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((LifecycleState) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull LifecycleState state) {
                        Intrinsics.j(state, "state");
                        callback.run(ExpectedFactory.createValue(state));
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:12:0x001d, B:15:0x0029, B:16:0x0033, B:20:0x0043, B:19:0x003d), top: B:25:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x003d A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:12:0x001d, B:15:0x0029, B:16:0x0033, B:20:0x0043, B:19:0x003d), top: B:25:0x0001 }] */
    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void getMonitoringState(@NotNull GetLifecycleMonitoringStateCallback callback) {
        Looper looperMyLooper;
        Handler handler;
        try {
            Intrinsics.j(callback, "callback");
            int i7 = WhenMappings.$EnumSwitchMapping$0[this.monitorState.ordinal()];
            if (i7 == 1) {
                HashMap<GetLifecycleMonitoringStateCallback, Handler> map = this.pendingMonitoringStateCallbacks;
                looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    handler = null;
                } else {
                    handler = new Handler(looperMyLooper);
                }
                map.put(callback, handler);
            } else if (i7 == 2) {
                callback.run(ExpectedFactory.createValue(LifecycleMonitoringState.STOPPED));
            } else if (i7 == 3) {
                HashMap<GetLifecycleMonitoringStateCallback, Handler> map2 = this.pendingMonitoringStateCallbacks;
                looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    handler = null;
                } else {
                    handler = new Handler(looperMyLooper);
                }
                map2.put(callback, handler);
            } else if (i7 == 4) {
                callback.run(ExpectedFactory.createValue(LifecycleMonitoringState.STARTED));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void registerObserver(@NotNull LifecycleObserver observer) {
        Intrinsics.j(observer, "observer");
        HashMap<LifecycleObserver, Handler> map = this.observers;
        Looper looperMyLooper = Looper.myLooper();
        map.put(observer, looperMyLooper == null ? null : new Handler(looperMyLooper));
        if (this.monitorState != MonitorState.STARTED) {
            start();
        }
    }

    public final synchronized void start() {
        MonitorState monitorState = this.monitorState;
        MonitorState monitorState2 = MonitorState.STARTING;
        if (monitorState != monitorState2 && monitorState != MonitorState.STARTED) {
            updateMonitorState$default(this, monitorState2, null, 2, null);
            if (this.context.bindService(new Intent(this.context, (Class<?>) LifecycleService.class), this.lifecycleServiceConnection, 1)) {
                return;
            }
            Log.error("Failed to bind lifecycle service", TAG);
            updateMonitorState(MonitorState.STOPPED, "Cannot start service");
        }
    }

    public final synchronized void stop() {
        MonitorState monitorState = this.monitorState;
        MonitorState monitorState2 = MonitorState.STOPPING;
        if (monitorState != monitorState2 && monitorState != MonitorState.STOPPED) {
            updateMonitorState$default(this, monitorState2, null, 2, null);
            LifecycleService lifecycleService = this.lifecycleService;
            if (lifecycleService != null) {
                this.context.unbindService(this.lifecycleServiceConnection);
                lifecycleService.stopSelf();
            }
            this.lifecycleServiceConnection.onServiceDisconnected(null);
        }
    }

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public synchronized void unregisterObserver(@NotNull LifecycleObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
        if (this.observers.isEmpty()) {
            stop();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.mapbox.common.LifecycleMonitorAndroid$lifecycleServiceCallback$1] */
    private LifecycleMonitorAndroid(Context context) {
        this.context = context;
        this.monitorState = MonitorState.STOPPED;
        this.observers = new HashMap<>();
        this.pendingLifecycleStateCallbacks = new HashMap<>();
        this.pendingMonitoringStateCallbacks = new HashMap<>();
        this.lifecycleServiceCallback = new LifecycleService.Callback() { // from class: com.mapbox.common.LifecycleMonitorAndroid$lifecycleServiceCallback$1
            @Override // com.mapbox.common.LifecycleService.Callback
            public void onLifecycleStateChanged(@NotNull LifecycleState state) {
                Intrinsics.j(state, "state");
                this.this$0.updateLifecycleState(state);
            }
        };
        this.lifecycleServiceConnection = new LifecycleMonitorAndroid$lifecycleServiceConnection$1(this);
    }

    private final synchronized void notifyObservers(final LifecycleState state) {
        for (final Map.Entry<LifecycleObserver, Handler> entry : this.observers.entrySet()) {
            Handler value = entry.getValue();
            if ((value == null ? null : Boolean.valueOf(value.post(new Runnable() { // from class: com.mapbox.common.c
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleMonitorAndroid.m1773notifyObservers$lambda8$lambda6$lambda5(entry, state);
                }
            }))) == null) {
                entry.getKey().onLifecycleStateChanged(state);
            }
        }
    }

    private final synchronized void notifyPendingCallbacks(LifecycleState state, String error) {
        final Expected<String, LifecycleState> expectedCreateError;
        if (error == null) {
            expectedCreateError = null;
        } else {
            try {
                expectedCreateError = ExpectedFactory.createError(error);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (expectedCreateError == null) {
            expectedCreateError = ExpectedFactory.createValue(state);
            Intrinsics.i(expectedCreateError, "run {\n            Expect…ateValue(state)\n        }");
        }
        for (final Map.Entry<GetLifecycleStateCallback, Handler> entry : this.pendingLifecycleStateCallbacks.entrySet()) {
            Handler value = entry.getValue();
            if ((value == null ? null : Boolean.valueOf(value.post(new Runnable() { // from class: com.mapbox.common.a
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleMonitorAndroid.m1775notifyPendingCallbacks$lambda20$lambda18$lambda17(entry, expectedCreateError);
                }
            }))) == null) {
                entry.getKey().run(expectedCreateError);
            }
        }
        this.pendingLifecycleStateCallbacks.clear();
    }
}
