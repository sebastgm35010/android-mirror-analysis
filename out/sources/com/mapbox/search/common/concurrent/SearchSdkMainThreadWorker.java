package com.mapbox.search.common.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J \u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0019\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/mapbox/search/common/concurrent/SearchSdkMainThreadWorker;", "Lcom/mapbox/search/common/concurrent/MainThreadWorker;", "()V", "delegate", "getDelegate", "()Lcom/mapbox/search/common/concurrent/MainThreadWorker;", "setDelegate", "(Lcom/mapbox/search/common/concurrent/MainThreadWorker;)V", "isMainThread", "", "()Z", "mainExecutor", "Ljava/util/concurrent/Executor;", "getMainExecutor", "()Ljava/util/concurrent/Executor;", "cancel", "", "runnable", "Ljava/lang/Runnable;", "post", "postDelayed", "delay", "", "unit", "Ljava/util/concurrent/TimeUnit;", "resetDelegate", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchSdkMainThreadWorker implements MainThreadWorker {

    @NotNull
    public static final SearchSdkMainThreadWorker INSTANCE = new SearchSdkMainThreadWorker();

    @NotNull
    private static MainThreadWorker delegate = new AndroidMainThreadWorkerImpl(null, 1, null);

    private SearchSdkMainThreadWorker() {
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public void cancel(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        delegate.cancel(runnable);
    }

    @NotNull
    public final MainThreadWorker getDelegate() {
        return delegate;
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    @NotNull
    public Executor getMainExecutor() {
        return delegate.getMainExecutor();
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public boolean isMainThread() {
        return delegate.isMainThread();
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public void post(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        delegate.post(runnable);
    }

    @Override // com.mapbox.search.common.concurrent.MainThreadWorker
    public void postDelayed(long delay, @NotNull TimeUnit unit, @NotNull Runnable runnable) {
        Intrinsics.j(unit, "unit");
        Intrinsics.j(runnable, "runnable");
        delegate.postDelayed(delay, unit, runnable);
    }

    public final void resetDelegate() {
        delegate = new AndroidMainThreadWorkerImpl(null, 1, null);
    }

    public final void setDelegate(@NotNull MainThreadWorker mainThreadWorker) {
        Intrinsics.j(mainThreadWorker, "<set-?>");
        delegate = mainThreadWorker;
    }
}
