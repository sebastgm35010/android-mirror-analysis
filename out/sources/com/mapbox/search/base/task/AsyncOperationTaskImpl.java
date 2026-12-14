package com.mapbox.search.base.task;

import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.common.Cancelable;
import com.mapbox.search.common.AsyncOperationTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 '*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002'(B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001aJ\b\u0010 \u001a\u00020\u001cH\u0016J!\u0010!\u001a\u00020\u001c2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0002\b$H\u0016J!\u0010%\u001a\u00020\u001c2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0002\b$H\u0016J\b\u0010&\u001a\u00020\u001cH\u0016R \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR,\u0010\u000b\u001a\u0004\u0018\u00018\u00002\b\u0010\n\u001a\u0004\u0018\u00018\u00008V@VX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\tR \u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR \u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;", "delegate", "(Ljava/lang/Object;)V", "<set-?>", "", "callbackActionExecuted", "getCallbackActionExecuted", "()Z", EasyDriveProp.VALUE, "callbackDelegate", "getCallbackDelegate", "()Ljava/lang/Object;", "setCallbackDelegate", "Ljava/lang/Object;", "cancelableList", "", "Lcom/mapbox/search/base/task/CancelableWrapper;", "hasOnCancelledCallbacks", "getHasOnCancelledCallbacks$annotations", "()V", "getHasOnCancelledCallbacks", "isCancelled", "isDone", "onCancelledCallbacks", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl$OnCancelledCallback;", "addInnerTask", "", "cancelable", "addOnCancelledCallback", "callback", "cancel", "markCancelledAndRunOnCallback", "action", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "markExecutedAndRunOnCallback", "onComplete", "Companion", "OnCancelledCallback", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AsyncOperationTaskImpl<T> implements ExtendedAsyncOperationTask<T> {

    @NotNull
    private static final AsyncOperationTaskImpl<Object> COMPLETED;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private boolean callbackActionExecuted;

    @Nullable
    private T callbackDelegate;

    @NotNull
    private final List<CancelableWrapper> cancelableList;
    private boolean isCancelled;
    private boolean isDone;

    @NotNull
    private final List<OnCancelledCallback> onCancelledCallbacks;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\b0\u0004\"\u0004\b\u0001\u0010\bH\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/mapbox/search/base/task/AsyncOperationTaskImpl$Companion;", "", "()V", "COMPLETED", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "getCOMPLETED", "()Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "completed", ExifInterface.GPS_DIRECTION_TRUE, "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> AsyncOperationTaskImpl<T> completed() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            AsyncOperationTaskImpl<T> asyncOperationTaskImpl = new AsyncOperationTaskImpl<>(defaultConstructorMarker, 1, defaultConstructorMarker);
            asyncOperationTaskImpl.onComplete();
            return asyncOperationTaskImpl;
        }

        @NotNull
        public final AsyncOperationTaskImpl<Object> getCOMPLETED() {
            return AsyncOperationTaskImpl.COMPLETED;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mapbox/search/base/task/AsyncOperationTaskImpl$OnCancelledCallback;", "", "onCancelled", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnCancelledCallback {
        void onCancelled();
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        COMPLETED = companion.completed();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AsyncOperationTaskImpl() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    @VisibleForTesting
    public static /* synthetic */ void getHasOnCancelledCallbacks$annotations() {
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public synchronized void addInnerTask(@NotNull CancelableWrapper cancelable) {
        Intrinsics.j(cancelable, "cancelable");
        if (isDone()) {
            return;
        }
        if (isCancelled()) {
            cancelable.cancel();
        } else {
            this.cancelableList.add(cancelable);
        }
    }

    public final synchronized void addOnCancelledCallback(@NotNull OnCancelledCallback callback) {
        Intrinsics.j(callback, "callback");
        if (isCompleted()) {
            return;
        }
        this.onCancelledCallbacks.add(callback);
    }

    @Override // com.mapbox.search.common.AsyncOperationTask
    public synchronized void cancel() {
        try {
            if (isCompleted()) {
                return;
            }
            Iterator<T> it = this.cancelableList.iterator();
            while (it.hasNext()) {
                ((CancelableWrapper) it.next()).cancel();
            }
            this.cancelableList.clear();
            Iterator<T> it2 = this.onCancelledCallbacks.iterator();
            while (it2.hasNext()) {
                ((OnCancelledCallback) it2.next()).onCancelled();
            }
            this.onCancelledCallbacks.clear();
            this.isCancelled = true;
            setCallbackDelegate(null);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public synchronized boolean getCallbackActionExecuted() {
        return this.callbackActionExecuted;
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    @Nullable
    public synchronized T getCallbackDelegate() {
        return this.callbackDelegate;
    }

    public final synchronized boolean getHasOnCancelledCallbacks() {
        return !this.onCancelledCallbacks.isEmpty();
    }

    @Override // com.mapbox.search.common.AsyncOperationTask
    public synchronized boolean isCancelled() {
        return this.isCancelled;
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public boolean isCompleted() {
        return ExtendedAsyncOperationTask.DefaultImpls.isCompleted(this);
    }

    @Override // com.mapbox.search.common.AsyncOperationTask
    public synchronized boolean isDone() {
        return this.isDone;
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public void markCancelledAndRunOnCallback(@NotNull Executor executor, @NotNull Function1<? super T, Unit> function1) {
        ExtendedAsyncOperationTask.DefaultImpls.markCancelledAndRunOnCallback(this, executor, function1);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public void markExecutedAndRunOnCallback(@NotNull Executor executor, @NotNull Function1<? super T, Unit> function1) {
        ExtendedAsyncOperationTask.DefaultImpls.markExecutedAndRunOnCallback(this, executor, function1);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public synchronized void onComplete() {
        if (isCompleted()) {
            return;
        }
        this.cancelableList.clear();
        this.isDone = true;
        this.onCancelledCallbacks.clear();
        setCallbackDelegate(null);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public void plusAssign(@NotNull Cancelable cancelable) {
        ExtendedAsyncOperationTask.DefaultImpls.plusAssign(this, cancelable);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public void runIfNotCancelled(@NotNull Function1<? super ExtendedAsyncOperationTask<?>, Unit> function1) {
        ExtendedAsyncOperationTask.DefaultImpls.runIfNotCancelled(this, function1);
    }

    public synchronized void setCallbackDelegate(@Nullable T t6) {
        if (isCompleted()) {
            t6 = null;
        }
        this.callbackDelegate = t6;
    }

    public AsyncOperationTaskImpl(@Nullable T t6) {
        this.cancelableList = new ArrayList();
        this.onCancelledCallbacks = new ArrayList();
        setCallbackDelegate(t6);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public synchronized void markCancelledAndRunOnCallback(@NotNull Function1<? super T, Unit> action) {
        Intrinsics.j(action, "action");
        if (isCompleted()) {
            return;
        }
        T callbackDelegate = getCallbackDelegate();
        setCallbackDelegate(null);
        cancel();
        if (callbackDelegate == null) {
            return;
        }
        this.callbackActionExecuted = true;
        action.invoke(callbackDelegate);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public synchronized void markExecutedAndRunOnCallback(@NotNull Function1<? super T, Unit> action) {
        Intrinsics.j(action, "action");
        if (isCompleted()) {
            return;
        }
        this.isDone = true;
        this.onCancelledCallbacks.clear();
        T callbackDelegate = getCallbackDelegate();
        if (callbackDelegate == null) {
            return;
        }
        setCallbackDelegate(null);
        this.callbackActionExecuted = true;
        action.invoke(callbackDelegate);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public void plusAssign(@NotNull CancelableWrapper cancelableWrapper) {
        ExtendedAsyncOperationTask.DefaultImpls.plusAssign(this, cancelableWrapper);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public void plusAssign(@NotNull AsyncOperationTask asyncOperationTask) {
        ExtendedAsyncOperationTask.DefaultImpls.plusAssign(this, asyncOperationTask);
    }

    @Override // com.mapbox.search.base.task.ExtendedAsyncOperationTask
    public void plusAssign(@NotNull Future<?> future) {
        ExtendedAsyncOperationTask.DefaultImpls.plusAssign(this, future);
    }

    public /* synthetic */ AsyncOperationTaskImpl(Object obj, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : obj);
    }
}
