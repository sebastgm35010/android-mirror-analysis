package com.mapbox.search.utils;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.utils.CompoundCompletionCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u000fJ\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00112\n\u0010\u0018\u001a\u00060\u0019j\u0002`\u001aH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mapbox/search/utils/CompoundCompletionCallback;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/search/common/CompletionCallback;", "numberOfTasks", "", "callbackExecutor", "Ljava/util/concurrent/Executor;", "resultingCallback", "(ILjava/util/concurrent/Executor;Lcom/mapbox/search/common/CompletionCallback;)V", "completions", "", "compoundTask", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "", "tasks", "Lcom/mapbox/search/common/AsyncOperationTask;", "addInnerTask", "", "task", "getCompoundTask", "onComplete", "result", "(Ljava/lang/Object;)V", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CompoundCompletionCallback<T> implements CompletionCallback<T> {

    @NotNull
    private final Executor callbackExecutor;

    @NotNull
    private final List<T> completions;

    @NotNull
    private final AsyncOperationTaskImpl<Object> compoundTask;
    private final int numberOfTasks;

    @NotNull
    private final CompletionCallback<T> resultingCallback;

    @NotNull
    private final List<AsyncOperationTask> tasks;

    public CompoundCompletionCallback(int i7, @NotNull Executor callbackExecutor, @NotNull CompletionCallback<T> resultingCallback) {
        Intrinsics.j(callbackExecutor, "callbackExecutor");
        Intrinsics.j(resultingCallback, "resultingCallback");
        this.numberOfTasks = i7;
        this.callbackExecutor = callbackExecutor;
        this.resultingCallback = resultingCallback;
        this.completions = new ArrayList();
        this.tasks = new ArrayList();
        this.compoundTask = new AsyncOperationTaskImpl<>(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onComplete$lambda-0, reason: not valid java name */
    public static final void m2441onComplete$lambda0(CompoundCompletionCallback this$0, Object obj) {
        Intrinsics.j(this$0, "this$0");
        this$0.compoundTask.onComplete();
        this$0.resultingCallback.onComplete(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onError$lambda-2, reason: not valid java name */
    public static final void m2442onError$lambda2(CompoundCompletionCallback this$0, Exception e7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(e7, "$e");
        this$0.compoundTask.onComplete();
        this$0.resultingCallback.onError(e7);
    }

    public final void addInnerTask(@NotNull AsyncOperationTask task) {
        Intrinsics.j(task, "task");
        this.compoundTask.plusAssign(task);
        this.tasks.add(task);
    }

    @NotNull
    public final AsyncOperationTask getCompoundTask() {
        return this.compoundTask;
    }

    @Override // com.mapbox.search.common.CompletionCallback
    public void onComplete(final T result) {
        if (this.compoundTask.isCompleted()) {
            return;
        }
        this.completions.add(result);
        if (this.completions.size() == this.numberOfTasks) {
            this.callbackExecutor.execute(new Runnable() { // from class: f0.b
                @Override // java.lang.Runnable
                public final void run() {
                    CompoundCompletionCallback.m2441onComplete$lambda0(this.f47434b, result);
                }
            });
        }
    }

    @Override // com.mapbox.search.common.CompletionCallback
    public void onError(@NotNull final Exception e7) {
        Intrinsics.j(e7, "e");
        if (this.compoundTask.isCompleted()) {
            return;
        }
        Iterator<T> it = this.tasks.iterator();
        while (it.hasNext()) {
            ((AsyncOperationTask) it.next()).cancel();
        }
        this.callbackExecutor.execute(new Runnable() { // from class: f0.a
            @Override // java.lang.Runnable
            public final void run() {
                CompoundCompletionCallback.m2442onError$lambda2(this.f47432b, e7);
            }
        });
    }
}
