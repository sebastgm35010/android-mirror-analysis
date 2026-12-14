package com.mapbox.common;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.common.view.BaseCoverLayout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0004'()*B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\r\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u0018J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0013H\u0002J\u0010\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010$\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0012H\u0002J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\tH\u0002J\f\u0010&\u001a\u00020\t*\u00020\u0013H\u0002R\u0012\u0010\u0003\u001a\u00060\u0004R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR6\u0010\u000f\u001a*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0004\u0012\u00020\u00130\u0010j\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/mapbox/common/LifecycleService;", "Landroid/app/Service;", "()V", "binder", "Lcom/mapbox/common/LifecycleService$Binder;", "callback", "com/mapbox/common/LifecycleService$callback$1", "Lcom/mapbox/common/LifecycleService$callback$1;", "currentLifecycleState", "Lcom/mapbox/common/LifecycleState;", "lifecycleCallback", "Lcom/mapbox/common/LifecycleService$Callback;", "lifecycleState", "getLifecycleState", "()Lcom/mapbox/common/LifecycleState;", "registeredActivities", "Ljava/util/HashMap;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "Lcom/mapbox/common/LifecycleService$ActivityState;", "Lkotlin/collections/HashMap;", "", "looper", "Landroid/os/Looper;", "Lkotlin/Function1;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE, "onDestroy", "registerActivityWithState", EasyDriveProp.ACTIVITY, "state", "setCallback", "observer", "unregisterActivity", "updateLifecycleState", "toLifecycleState", "ActivityState", "Binder", "Callback", "Companion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class LifecycleService extends Service {

    @NotNull
    public static final String TAG = "LifecycleService";

    @Nullable
    private Callback lifecycleCallback;

    @NotNull
    private final HashMap<WeakReference<Activity>, ActivityState> registeredActivities = new HashMap<>();

    @NotNull
    private final Binder binder = new Binder(this);

    @NotNull
    private LifecycleState currentLifecycleState = LifecycleState.UNKNOWN;

    @NotNull
    private final LifecycleService$callback$1 callback = new Application.ActivityLifecycleCallbacks() { // from class: com.mapbox.common.LifecycleService$callback$1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public synchronized void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
            Intrinsics.j(activity, "activity");
            this.this$0.registerActivityWithState(activity, LifecycleService.ActivityState.Created);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public synchronized void onActivityDestroyed(@NotNull Activity activity) {
            Intrinsics.j(activity, "activity");
            this.this$0.unregisterActivity(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public synchronized void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.j(activity, "activity");
            this.this$0.registerActivityWithState(activity, LifecycleService.ActivityState.Paused);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public synchronized void onActivityResumed(@NotNull Activity activity) {
            Intrinsics.j(activity, "activity");
            this.this$0.registerActivityWithState(activity, LifecycleService.ActivityState.Resumed);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public synchronized void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(outState, "outState");
            this.this$0.registerActivityWithState(activity, LifecycleService.ActivityState.SaveInstanceState);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public synchronized void onActivityStarted(@NotNull Activity activity) {
            Intrinsics.j(activity, "activity");
            this.this$0.registerActivityWithState(activity, LifecycleService.ActivityState.Started);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public synchronized void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.j(activity, "activity");
            this.this$0.registerActivityWithState(activity, LifecycleService.ActivityState.Stopped);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/common/LifecycleService$ActivityState;", "", "(Ljava/lang/String;I)V", "Unknown", "Created", "Started", "Resumed", "Paused", "Stopped", "SaveInstanceState", "Destroyed", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    enum ActivityState {
        Unknown,
        Created,
        Started,
        Resumed,
        Paused,
        Stopped,
        SaveInstanceState,
        Destroyed
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/common/LifecycleService$Binder;", "Landroid/os/Binder;", "(Lcom/mapbox/common/LifecycleService;)V", "getService", "Lcom/mapbox/common/LifecycleService;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class Binder extends android.os.Binder {
        final /* synthetic */ LifecycleService this$0;

        public Binder(LifecycleService this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @NotNull
        /* JADX INFO: renamed from: getService, reason: from getter */
        public final LifecycleService getThis$0() {
            return this.this$0;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/common/LifecycleService$Callback;", "", "onLifecycleStateChanged", "", "state", "Lcom/mapbox/common/LifecycleState;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface Callback {
        void onLifecycleStateChanged(@NotNull LifecycleState state);
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActivityState.values().length];
            iArr[ActivityState.Unknown.ordinal()] = 1;
            iArr[ActivityState.Created.ordinal()] = 2;
            iArr[ActivityState.Started.ordinal()] = 3;
            iArr[ActivityState.Resumed.ordinal()] = 4;
            iArr[ActivityState.Paused.ordinal()] = 5;
            iArr[ActivityState.Stopped.ordinal()] = 6;
            iArr[ActivityState.SaveInstanceState.ordinal()] = 7;
            iArr[ActivityState.Destroyed.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getLifecycleState$lambda-10$lambda-9$lambda-8, reason: not valid java name */
    public static final void m1776getLifecycleState$lambda10$lambda9$lambda8(Function1 callback) {
        Intrinsics.j(callback, "$callback");
        callback.invoke(LifecycleState.UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getLifecycleState$lambda-7$lambda-6$lambda-5, reason: not valid java name */
    public static final void m1777getLifecycleState$lambda7$lambda6$lambda5(Function1 callback) {
        Intrinsics.j(callback, "$callback");
        callback.invoke(LifecycleState.FOREGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void registerActivityWithState(Activity activity, ActivityState state) {
        try {
            HashMap<WeakReference<Activity>, ActivityState> map = this.registeredActivities;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<WeakReference<Activity>, ActivityState> entry : map.entrySet()) {
                if (Intrinsics.e(entry.getKey().get(), activity)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                this.registeredActivities.put(new WeakReference<>(activity), state);
            } else {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    this.registeredActivities.put((WeakReference<Activity>) ((Map.Entry) it.next()).getKey(), state);
                }
            }
            getLifecycleState(null, new Function1<LifecycleState, Unit>() { // from class: com.mapbox.common.LifecycleService.registerActivityWithState.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((LifecycleState) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull LifecycleState state2) {
                    Intrinsics.j(state2, "state");
                    LifecycleService.this.updateLifecycleState(state2);
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LifecycleState toLifecycleState(ActivityState activityState) {
        switch (WhenMappings.$EnumSwitchMapping$0[activityState.ordinal()]) {
            case 1:
                return LifecycleState.UNKNOWN;
            case 2:
                return LifecycleState.MOVING_FOREGROUND;
            case 3:
                return LifecycleState.MOVING_FOREGROUND;
            case 4:
                return LifecycleState.FOREGROUND;
            case 5:
                return LifecycleState.INACTIVE;
            case 6:
                return LifecycleState.MOVING_BACKGROUND;
            case 7:
                return LifecycleState.BACKGROUND;
            case 8:
                return LifecycleState.BACKGROUND;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void unregisterActivity(Activity activity) {
        try {
            HashMap<WeakReference<Activity>, ActivityState> map = this.registeredActivities;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<WeakReference<Activity>, ActivityState> entry : map.entrySet()) {
                WeakReference<Activity> key = entry.getKey();
                if (key.get() == null || Intrinsics.e(key.get(), activity)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                this.registeredActivities.remove(((Map.Entry) it.next()).getKey());
            }
            getLifecycleState(null, new Function1<LifecycleState, Unit>() { // from class: com.mapbox.common.LifecycleService.unregisterActivity.3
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
                    LifecycleService.this.updateLifecycleState(state);
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void updateLifecycleState(LifecycleState state) {
        if (this.currentLifecycleState == state) {
            return;
        }
        this.currentLifecycleState = state;
        Callback callback = this.lifecycleCallback;
        if (callback != null) {
            callback.onLifecycleStateChanged(state);
        }
    }

    @Deprecated(message = "Use asynchronous methods to get lifecycle state")
    @NotNull
    public final LifecycleState getLifecycleState() throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        getLifecycleState(null, new Function1<LifecycleState, Unit>() { // from class: com.mapbox.common.LifecycleService$lifecycleState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LifecycleState) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull LifecycleState it) {
                Intrinsics.j(it, "it");
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        return this.currentLifecycleState;
    }

    @Override // android.app.Service
    @NotNull
    public IBinder onBind(@Nullable Intent intent) {
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        LifecycleUtils.INSTANCE.getLifecycleState(this, null, new Function1<LifecycleState, Unit>() { // from class: com.mapbox.common.LifecycleService.onCreate.1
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
                LifecycleService.this.currentLifecycleState = state;
            }
        });
        Application application = getApplication();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this.callback);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.currentLifecycleState = LifecycleState.UNKNOWN;
        this.registeredActivities.clear();
        Application application = getApplication();
        if (application == null) {
            return;
        }
        application.unregisterActivityLifecycleCallbacks(this.callback);
    }

    public final synchronized void setCallback(@Nullable final Callback observer) {
        this.lifecycleCallback = observer;
        getLifecycleState(null, new Function1<LifecycleState, Unit>() { // from class: com.mapbox.common.LifecycleService.setCallback.1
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
                Callback callback = observer;
                if (callback == null) {
                    return;
                }
                callback.onLifecycleStateChanged(state);
            }
        });
    }

    public final void getLifecycleState(@Nullable Looper looper, @NotNull final Function1<? super LifecycleState, Unit> callback) {
        Object objB;
        Intrinsics.j(callback, "callback");
        try {
            Result.Companion companion = Result.INSTANCE;
            Collection<ActivityState> collectionValues = this.registeredActivities.values();
            Intrinsics.i(collectionValues, "registeredActivities.values");
            Collection<ActivityState> collection = collectionValues;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collection, 10));
            for (ActivityState it : collection) {
                Intrinsics.i(it, "it");
                arrayList.add(toLifecycleState(it));
            }
            LifecycleState lifecycleState = LifecycleState.FOREGROUND;
            if (arrayList.contains(lifecycleState)) {
                updateLifecycleState(lifecycleState);
                if ((looper == null ? null : Boolean.valueOf(new Handler(looper).post(new Runnable() { // from class: com.mapbox.common.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        LifecycleService.m1777getLifecycleState$lambda7$lambda6$lambda5(callback);
                    }
                }))) == null) {
                    callback.invoke(lifecycleState);
                    return;
                }
                return;
            }
            Context appContext = getApplicationContext();
            if (arrayList.isEmpty()) {
                LifecycleUtils lifecycleUtils = LifecycleUtils.INSTANCE;
                Intrinsics.i(appContext, "appContext");
                lifecycleUtils.getLifecycleState(appContext, looper, new Function1<LifecycleState, Unit>() { // from class: com.mapbox.common.LifecycleService$getLifecycleState$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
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
                        this.$this_runCatching.updateLifecycleState(state);
                        callback.invoke(state);
                    }
                });
                return;
            }
            LifecycleUtils lifecycleUtils2 = LifecycleUtils.INSTANCE;
            Intrinsics.i(appContext, "appContext");
            lifecycleUtils2.hasServiceRunningInForeground(appContext, looper, new Function1<Boolean, Unit>() { // from class: com.mapbox.common.LifecycleService$getLifecycleState$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Boolean) obj).booleanValue());
                    return Unit.f48771a;
                }

                public final void invoke(boolean z6) {
                    if (z6) {
                        LifecycleService lifecycleService = this.$this_runCatching;
                        LifecycleState lifecycleState2 = LifecycleState.FOREGROUND;
                        lifecycleService.updateLifecycleState(lifecycleState2);
                        callback.invoke(lifecycleState2);
                        return;
                    }
                    Collection collectionValues2 = this.$this_runCatching.registeredActivities.values();
                    Intrinsics.i(collectionValues2, "registeredActivities.values");
                    Collection<LifecycleService.ActivityState> collection2 = collectionValues2;
                    LifecycleService lifecycleService2 = this.$this_runCatching;
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(collection2, 10));
                    for (LifecycleService.ActivityState it2 : collection2) {
                        Intrinsics.i(it2, "it");
                        arrayList2.add(lifecycleService2.toLifecycleState(it2));
                    }
                    LifecycleState[] lifecycleStateArr = {LifecycleState.FOREGROUND, LifecycleState.MOVING_FOREGROUND, LifecycleState.INACTIVE, LifecycleState.MOVING_BACKGROUND};
                    int i7 = 0;
                    while (i7 < 4) {
                        LifecycleState lifecycleState3 = lifecycleStateArr[i7];
                        i7++;
                        if (arrayList2.contains(lifecycleState3)) {
                            this.$this_runCatching.updateLifecycleState(lifecycleState3);
                            callback.invoke(lifecycleState3);
                            return;
                        }
                    }
                    LifecycleService lifecycleService3 = this.$this_runCatching;
                    LifecycleState lifecycleState4 = LifecycleState.BACKGROUND;
                    lifecycleService3.updateLifecycleState(lifecycleState4);
                    callback.invoke(lifecycleState4);
                }
            });
            objB = Result.b(Unit.f48771a);
            Throwable thD = Result.d(objB);
            if (thD != null) {
                Log.error(Intrinsics.s("Failed to get application state: ", thD), TAG);
                if ((looper != null ? Boolean.valueOf(new Handler(looper).post(new Runnable() { // from class: com.mapbox.common.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        LifecycleService.m1776getLifecycleState$lambda10$lambda9$lambda8(callback);
                    }
                })) : null) == null) {
                    callback.invoke(LifecycleState.UNKNOWN);
                }
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th));
        }
    }
}
