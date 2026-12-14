package com.mapbox.search.base.task;

import com.mapbox.common.Cancelable;
import com.mapbox.search.common.AsyncOperationTask;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/mapbox/search/base/task/CancelableWrapper;", "", "cancel", "", "Companion", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface CancelableWrapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/mapbox/search/base/task/CancelableWrapper$Companion;", "", "()V", "fromFuture", "Lcom/mapbox/search/base/task/CancelableWrapper;", "future", "Ljava/util/concurrent/Future;", "fromMapboxCommonCancellable", "cancelable", "Lcom/mapbox/common/Cancelable;", "fromTask", "task", "Lcom/mapbox/search/common/AsyncOperationTask;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final CancelableWrapper fromFuture(@NotNull final Future<?> future) {
            Intrinsics.j(future, "future");
            return new CancelableWrapperImpl(new Function0<Unit>() { // from class: com.mapbox.search.base.task.CancelableWrapper$Companion$fromFuture$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2370invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2370invoke() {
                    future.cancel(true);
                }
            });
        }

        @NotNull
        public final CancelableWrapper fromMapboxCommonCancellable(@NotNull final Cancelable cancelable) {
            Intrinsics.j(cancelable, "cancelable");
            return new CancelableWrapperImpl(new Function0<Unit>() { // from class: com.mapbox.search.base.task.CancelableWrapper$Companion$fromMapboxCommonCancellable$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2371invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2371invoke() {
                    cancelable.cancel();
                }
            });
        }

        @NotNull
        public final CancelableWrapper fromTask(@NotNull final AsyncOperationTask task) {
            Intrinsics.j(task, "task");
            return new CancelableWrapperImpl(new Function0<Unit>() { // from class: com.mapbox.search.base.task.CancelableWrapper$Companion$fromTask$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2372invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2372invoke() {
                    task.cancel();
                }
            });
        }
    }

    void cancel();
}
