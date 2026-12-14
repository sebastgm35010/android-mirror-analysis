package com.mapbox.search.common.concurrent;

import android.os.Handler;
import android.os.Looper;
import com.mapbox.search.common.concurrent.AndroidMainThreadWorkerImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/common/concurrent/AndroidMainThreadWorkerImpl;", "Lcom/mapbox/search/common/concurrent/MainThreadWorker;", "mainHandler", "Landroid/os/Handler;", "(Landroid/os/Handler;)V", "isMainThread", "", "()Z", "mainExecutor", "Ljava/util/concurrent/Executor;", "getMainExecutor", "()Ljava/util/concurrent/Executor;", "cancel", "", "runnable", "Ljava/lang/Runnable;", "post", "postDelayed", "delay", "", "unit", "Ljava/util/concurrent/TimeUnit;", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AndroidMainThreadWorkerImpl implements MainThreadWorker {

    @NotNull
    private final Executor mainExecutor;

    @NotNull
    private final Handler mainHandler;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidMainThreadWorkerImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mainExecutor$lambda-0, reason: not valid java name */
    public static final void m2378mainExecutor$lambda0(AndroidMainThreadWorkerImpl this$0, Runnable runnable) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.i(runnable, "runnable");
        this$0.post(runnable);
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public void cancel(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        this.mainHandler.removeCallbacks(runnable);
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    @NotNull
    public Executor getMainExecutor() {
        return this.mainExecutor;
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public boolean isMainThread() {
        return Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public void post(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        if (isMainThread()) {
            runnable.run();
        } else {
            this.mainHandler.post(runnable);
        }
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public void postDelayed(long delay, @NotNull TimeUnit unit, @NotNull Runnable runnable) {
        Intrinsics.j(unit, "unit");
        Intrinsics.j(runnable, "runnable");
        this.mainHandler.postDelayed(runnable, unit.toMillis(delay));
    }

    public AndroidMainThreadWorkerImpl(@NotNull Handler mainHandler) {
        Intrinsics.j(mainHandler, "mainHandler");
        this.mainHandler = mainHandler;
        this.mainExecutor = new Executor() { // from class: d0.a
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                AndroidMainThreadWorkerImpl.m2378mainExecutor$lambda0(this.f47239b, runnable);
            }
        };
    }

    public /* synthetic */ AndroidMainThreadWorkerImpl(Handler handler, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Handler(Looper.getMainLooper()) : handler);
    }
}
