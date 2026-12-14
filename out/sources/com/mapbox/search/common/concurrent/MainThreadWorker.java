package com.mapbox.search.common.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\"\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mapbox/search/common/concurrent/MainThreadWorker;", "", "isMainThread", "", "()Z", "mainExecutor", "Ljava/util/concurrent/Executor;", "getMainExecutor", "()Ljava/util/concurrent/Executor;", "cancel", "", "runnable", "Ljava/lang/Runnable;", "post", "postDelayed", "delay", "", "unit", "Ljava/util/concurrent/TimeUnit;", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MainThreadWorker {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void postDelayed$default(MainThreadWorker mainThreadWorker, long j7, TimeUnit timeUnit, Runnable runnable, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postDelayed");
            }
            if ((i7 & 2) != 0) {
                timeUnit = TimeUnit.MILLISECONDS;
            }
            mainThreadWorker.postDelayed(j7, timeUnit, runnable);
        }
    }

    void cancel(@NotNull Runnable runnable);

    @NotNull
    Executor getMainExecutor();

    boolean isMainThread();

    void post(@NotNull Runnable runnable);

    void postDelayed(long delay, @NotNull TimeUnit unit, @NotNull Runnable runnable);
}
