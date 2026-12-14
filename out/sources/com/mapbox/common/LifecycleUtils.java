package com.mapbox.common;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J,\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u0013J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\nH\u0007J,\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/common/LifecycleUtils;", "", "()V", "TAG", "", "threadPool", "Ljava/util/concurrent/ExecutorService;", "getAppLifecycleStateFromActivityManager", "Lcom/mapbox/common/LifecycleState;", "context", "Landroid/content/Context;", "getAppStateLollipopAndHigher", "getAppStatePreLollipop", "getAppStateQAndHigher", "getLifecycleState", "", "looper", "Landroid/os/Looper;", "callback", "Lkotlin/Function1;", "hasServiceRunningInForeground", "", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class LifecycleUtils {

    @NotNull
    public static final LifecycleUtils INSTANCE = new LifecycleUtils();

    @NotNull
    private static final String TAG = "LifecycleUtils";

    @NotNull
    private static ExecutorService threadPool;

    static {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
        Intrinsics.i(executorServiceNewFixedThreadPool, "newFixedThreadPool(1)");
        threadPool = executorServiceNewFixedThreadPool;
    }

    private LifecycleUtils() {
    }

    private final LifecycleState getAppStateLollipopAndHigher(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        if (activityManager == null) {
            return LifecycleState.UNKNOWN;
        }
        LifecycleState lifecycleState = LifecycleState.BACKGROUND;
        Iterator<ActivityManager.AppTask> it = activityManager.getAppTasks().iterator();
        while (it.hasNext()) {
            if (it.next().getTaskInfo().id != -1) {
                lifecycleState = LifecycleState.FOREGROUND;
            }
        }
        return lifecycleState;
    }

    @RequiresApi(api = 21)
    private final LifecycleState getAppStatePreLollipop(Context context) {
        ComponentName componentName;
        String packageName;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        if (activityManager == null) {
            return LifecycleState.UNKNOWN;
        }
        String packageName2 = context.getApplicationContext().getPackageName();
        LifecycleState lifecycleState = LifecycleState.UNKNOWN;
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(32);
        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
            if (runningTaskInfo != null && (componentName = runningTaskInfo.topActivity) != null && (packageName = componentName.getPackageName()) != null && Intrinsics.e(packageName, packageName2)) {
                lifecycleState = LifecycleState.FOREGROUND;
            }
        }
        return (runningTasks.size() >= 32 || lifecycleState != LifecycleState.UNKNOWN) ? lifecycleState : LifecycleState.BACKGROUND;
    }

    @RequiresApi(api = 29)
    private final LifecycleState getAppStateQAndHigher(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        if (activityManager == null) {
            return LifecycleState.UNKNOWN;
        }
        for (ActivityManager.AppTask appTask : activityManager.getAppTasks()) {
            Log.info(Intrinsics.s("Task: ", appTask.getTaskInfo()), TAG);
            if (appTask.getTaskInfo().isRunning) {
                return LifecycleState.FOREGROUND;
            }
        }
        return LifecycleState.BACKGROUND;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getLifecycleState$lambda-14, reason: not valid java name */
    public static final void m1778getLifecycleState$lambda14(Context context, Looper looper, final Function1 callback) {
        Intrinsics.j(context, "$context");
        Intrinsics.j(callback, "$callback");
        LifecycleUtils lifecycleUtils = INSTANCE;
        if (lifecycleUtils.hasServiceRunningInForeground(context)) {
            if ((looper != null ? Boolean.valueOf(new Handler(looper).post(new Runnable() { // from class: com.mapbox.common.k
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleUtils.m1779getLifecycleState$lambda14$lambda11$lambda10(callback);
                }
            })) : null) == null) {
                callback.invoke(LifecycleState.FOREGROUND);
            }
        } else {
            final LifecycleState appLifecycleStateFromActivityManager = lifecycleUtils.getAppLifecycleStateFromActivityManager(context);
            if ((looper != null ? Boolean.valueOf(new Handler(looper).post(new Runnable() { // from class: com.mapbox.common.l
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleUtils.m1780getLifecycleState$lambda14$lambda13$lambda12(callback, appLifecycleStateFromActivityManager);
                }
            })) : null) == null) {
                callback.invoke(appLifecycleStateFromActivityManager);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getLifecycleState$lambda-14$lambda-11$lambda-10, reason: not valid java name */
    public static final void m1779getLifecycleState$lambda14$lambda11$lambda10(Function1 callback) {
        Intrinsics.j(callback, "$callback");
        callback.invoke(LifecycleState.FOREGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getLifecycleState$lambda-14$lambda-13$lambda-12, reason: not valid java name */
    public static final void m1780getLifecycleState$lambda14$lambda13$lambda12(Function1 callback, LifecycleState state) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(state, "$state");
        callback.invoke(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hasServiceRunningInForeground$lambda-9, reason: not valid java name */
    public static final void m1781hasServiceRunningInForeground$lambda9(Context context, Looper looper, final Function1 callback) {
        Intrinsics.j(context, "$context");
        Intrinsics.j(callback, "$callback");
        final boolean zHasServiceRunningInForeground = INSTANCE.hasServiceRunningInForeground(context);
        if ((looper == null ? null : Boolean.valueOf(new Handler(looper).post(new Runnable() { // from class: com.mapbox.common.h
            @Override // java.lang.Runnable
            public final void run() {
                LifecycleUtils.m1782hasServiceRunningInForeground$lambda9$lambda8$lambda7(callback, zHasServiceRunningInForeground);
            }
        }))) == null) {
            callback.invoke(Boolean.valueOf(zHasServiceRunningInForeground));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hasServiceRunningInForeground$lambda-9$lambda-8$lambda-7, reason: not valid java name */
    public static final void m1782hasServiceRunningInForeground$lambda9$lambda8$lambda7(Function1 callback, boolean z6) {
        Intrinsics.j(callback, "$callback");
        callback.invoke(Boolean.valueOf(z6));
    }

    @SuppressLint({"ObsoleteSdkInt"})
    @NotNull
    public final LifecycleState getAppLifecycleStateFromActivityManager(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return Build.VERSION.SDK_INT >= 29 ? getAppStateQAndHigher(context) : getAppStateLollipopAndHigher(context);
    }

    @Deprecated(message = "Use asynchronous method")
    @NotNull
    public final LifecycleState getLifecycleState(@NotNull Context context) {
        Intrinsics.j(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            return hasServiceRunningInForeground(context) ? LifecycleState.FOREGROUND : getAppLifecycleStateFromActivityManager(context);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thD = Result.d(Result.b(ResultKt.a(th)));
            if (thD != null) {
                Log.error(Intrinsics.s("Failed to get application state: ", thD), TAG);
            }
            return LifecycleState.UNKNOWN;
        }
    }

    @Deprecated(message = "Use asynchronous method")
    public final boolean hasServiceRunningInForeground(@NotNull Context context) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        Intrinsics.j(context, "context");
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY);
        String packageName = context.getPackageName();
        if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null) {
            return false;
        }
        List<ActivityManager.RunningServiceInfo> list = runningServices;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (ActivityManager.RunningServiceInfo runningServiceInfo : list) {
            if (runningServiceInfo != null && Intrinsics.e(runningServiceInfo.service.getPackageName(), packageName) && runningServiceInfo.foreground) {
                return true;
            }
        }
        return false;
    }

    public final void hasServiceRunningInForeground(@NotNull final Context context, @Nullable final Looper looper, @NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.j(context, "context");
        Intrinsics.j(callback, "callback");
        threadPool.submit(new Runnable() { // from class: com.mapbox.common.i
            @Override // java.lang.Runnable
            public final void run() {
                LifecycleUtils.m1781hasServiceRunningInForeground$lambda9(context, looper, callback);
            }
        });
    }

    public final void getLifecycleState(@NotNull final Context context, @Nullable final Looper looper, @NotNull final Function1<? super LifecycleState, Unit> callback) {
        Intrinsics.j(context, "context");
        Intrinsics.j(callback, "callback");
        threadPool.submit(new Runnable() { // from class: com.mapbox.common.j
            @Override // java.lang.Runnable
            public final void run() {
                LifecycleUtils.m1778getLifecycleState$lambda14(context, looper, callback);
            }
        });
    }
}
