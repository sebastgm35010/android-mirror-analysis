package com.mapbox.search.base.task;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.common.Cancelable;
import com.mapbox.search.common.AsyncOperationTask;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J!\u0010\u000f\u001a\u00020\f2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H&J)\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H\u0016J!\u0010\u0015\u001a\u00020\f2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H&J)\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H\u0016J\b\u0010\u0016\u001a\u00020\fH&J\u0011\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0018H\u0096\u0002J\u0011\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u000eH\u0096\u0002J\u0011\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0002H\u0096\u0002J\u0015\u0010\u0017\u001a\u00020\f2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0096\u0002J%\u0010\u001d\u001a\u00020\f2\u001b\u0010\u001e\u001a\u0017\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/search/common/AsyncOperationTask;", "callbackActionExecuted", "", "getCallbackActionExecuted", "()Z", "callbackDelegate", "getCallbackDelegate", "()Ljava/lang/Object;", "isCompleted", "addInnerTask", "", "cancelable", "Lcom/mapbox/search/base/task/CancelableWrapper;", "markCancelledAndRunOnCallback", "action", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "executor", "Ljava/util/concurrent/Executor;", "markExecutedAndRunOnCallback", "onComplete", "plusAssign", "Lcom/mapbox/common/Cancelable;", "cancelableWrapper", "task", "future", "Ljava/util/concurrent/Future;", "runIfNotCancelled", V6FeatureType.BLOCK, "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ExtendedAsyncOperationTask<T> extends AsyncOperationTask {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static <T> boolean isCompleted(@NotNull ExtendedAsyncOperationTask<T> extendedAsyncOperationTask) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            return extendedAsyncOperationTask.isCancelled() || extendedAsyncOperationTask.isDone();
        }

        public static <T> void markCancelledAndRunOnCallback(@NotNull final ExtendedAsyncOperationTask<T> extendedAsyncOperationTask, @NotNull Executor executor, @NotNull final Function1<? super T, Unit> action) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            Intrinsics.j(executor, "executor");
            Intrinsics.j(action, "action");
            executor.execute(new Runnable() { // from class: com.mapbox.search.base.task.b
                @Override // java.lang.Runnable
                public final void run() {
                    ExtendedAsyncOperationTask.DefaultImpls.m2373markCancelledAndRunOnCallback$lambda1(extendedAsyncOperationTask, action);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: markCancelledAndRunOnCallback$lambda-1, reason: not valid java name */
        public static final void m2373markCancelledAndRunOnCallback$lambda1(ExtendedAsyncOperationTask this$0, Function1 action) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(action, "$action");
            this$0.markCancelledAndRunOnCallback(action);
        }

        public static <T> void markExecutedAndRunOnCallback(@NotNull final ExtendedAsyncOperationTask<T> extendedAsyncOperationTask, @NotNull Executor executor, @NotNull final Function1<? super T, Unit> action) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            Intrinsics.j(executor, "executor");
            Intrinsics.j(action, "action");
            executor.execute(new Runnable() { // from class: com.mapbox.search.base.task.a
                @Override // java.lang.Runnable
                public final void run() {
                    ExtendedAsyncOperationTask.DefaultImpls.m2374markExecutedAndRunOnCallback$lambda0(extendedAsyncOperationTask, action);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: markExecutedAndRunOnCallback$lambda-0, reason: not valid java name */
        public static final void m2374markExecutedAndRunOnCallback$lambda0(ExtendedAsyncOperationTask this$0, Function1 action) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(action, "$action");
            this$0.markExecutedAndRunOnCallback(action);
        }

        public static <T> void plusAssign(@NotNull ExtendedAsyncOperationTask<T> extendedAsyncOperationTask, @NotNull CancelableWrapper cancelableWrapper) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            Intrinsics.j(cancelableWrapper, "cancelableWrapper");
            extendedAsyncOperationTask.addInnerTask(cancelableWrapper);
        }

        public static <T> void runIfNotCancelled(@NotNull ExtendedAsyncOperationTask<T> extendedAsyncOperationTask, @NotNull Function1<? super ExtendedAsyncOperationTask<?>, Unit> block) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            Intrinsics.j(block, "block");
            if (extendedAsyncOperationTask.isCancelled()) {
                return;
            }
            block.invoke(extendedAsyncOperationTask);
        }

        public static <T> void plusAssign(@NotNull ExtendedAsyncOperationTask<T> extendedAsyncOperationTask, @NotNull AsyncOperationTask task) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            Intrinsics.j(task, "task");
            extendedAsyncOperationTask.addInnerTask(CancelableWrapper.INSTANCE.fromTask(task));
        }

        public static <T> void plusAssign(@NotNull ExtendedAsyncOperationTask<T> extendedAsyncOperationTask, @NotNull Cancelable cancelable) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            Intrinsics.j(cancelable, "cancelable");
            extendedAsyncOperationTask.addInnerTask(CancelableWrapper.INSTANCE.fromMapboxCommonCancellable(cancelable));
        }

        public static <T> void plusAssign(@NotNull ExtendedAsyncOperationTask<T> extendedAsyncOperationTask, @NotNull Future<?> future) {
            Intrinsics.j(extendedAsyncOperationTask, "this");
            Intrinsics.j(future, "future");
            extendedAsyncOperationTask.addInnerTask(CancelableWrapper.INSTANCE.fromFuture(future));
        }
    }

    void addInnerTask(@NotNull CancelableWrapper cancelable);

    boolean getCallbackActionExecuted();

    @Nullable
    T getCallbackDelegate();

    boolean isCompleted();

    void markCancelledAndRunOnCallback(@NotNull Executor executor, @NotNull Function1<? super T, Unit> action);

    void markCancelledAndRunOnCallback(@NotNull Function1<? super T, Unit> action);

    void markExecutedAndRunOnCallback(@NotNull Executor executor, @NotNull Function1<? super T, Unit> action);

    void markExecutedAndRunOnCallback(@NotNull Function1<? super T, Unit> action);

    void onComplete();

    void plusAssign(@NotNull Cancelable cancelable);

    void plusAssign(@NotNull CancelableWrapper cancelableWrapper);

    void plusAssign(@NotNull AsyncOperationTask task);

    void plusAssign(@NotNull Future<?> future);

    void runIfNotCancelled(@NotNull Function1<? super ExtendedAsyncOperationTask<?>, Unit> block);
}
