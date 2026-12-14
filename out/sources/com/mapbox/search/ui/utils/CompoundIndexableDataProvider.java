package com.mapbox.search.ui.utils;

import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.record.IndexableDataProvider;
import com.mapbox.search.record.IndexableRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u000fB!\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\bJ,\u0010\t\u001a\u00020\n2$\u0010\u000b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000e0\r0\fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/search/ui/utils/CompoundIndexableDataProvider;", "T1", "Lcom/mapbox/search/record/IndexableRecord;", "T2", "", "provider1", "Lcom/mapbox/search/record/IndexableDataProvider;", "provider2", "(Lcom/mapbox/search/record/IndexableDataProvider;Lcom/mapbox/search/record/IndexableDataProvider;)V", "getAll", "Lcom/mapbox/search/common/AsyncOperationTask;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "Lkotlin/Pair;", "", "CompoundAsyncOperationTask", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CompoundIndexableDataProvider<T1 extends IndexableRecord, T2 extends IndexableRecord> {

    @NotNull
    private final IndexableDataProvider<T1> provider1;

    @NotNull
    private final IndexableDataProvider<T2> provider2;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007R\u001b\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/ui/utils/CompoundIndexableDataProvider$CompoundAsyncOperationTask;", "Lcom/mapbox/search/common/AsyncOperationTask;", "tasks", "", "([Lcom/mapbox/search/common/AsyncOperationTask;)V", "isCancelled", "", "()Z", "isDone", "getTasks", "()[Lcom/mapbox/search/common/AsyncOperationTask;", "[Lcom/mapbox/search/common/AsyncOperationTask;", "cancel", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class CompoundAsyncOperationTask implements AsyncOperationTask {

        @NotNull
        private final AsyncOperationTask[] tasks;

        public CompoundAsyncOperationTask(@NotNull AsyncOperationTask... tasks) {
            Intrinsics.j(tasks, "tasks");
            this.tasks = tasks;
        }

        @Override // com.mapbox.search.common.AsyncOperationTask
        public void cancel() {
            for (AsyncOperationTask asyncOperationTask : this.tasks) {
                asyncOperationTask.cancel();
            }
        }

        @NotNull
        public final AsyncOperationTask[] getTasks() {
            return this.tasks;
        }

        @Override // com.mapbox.search.common.AsyncOperationTask
        public boolean isCancelled() {
            for (AsyncOperationTask asyncOperationTask : this.tasks) {
                if (asyncOperationTask.isCancelled()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.mapbox.search.common.AsyncOperationTask
        public boolean isDone() {
            for (AsyncOperationTask asyncOperationTask : this.tasks) {
                if (!asyncOperationTask.isDone()) {
                    return false;
                }
            }
            return true;
        }
    }

    public CompoundIndexableDataProvider(@NotNull IndexableDataProvider<T1> provider1, @NotNull IndexableDataProvider<T2> provider2) {
        Intrinsics.j(provider1, "provider1");
        Intrinsics.j(provider2, "provider2");
        this.provider1 = provider1;
        this.provider2 = provider2;
    }

    @NotNull
    public final AsyncOperationTask getAll(@NotNull final CompletionCallback<Pair<List<T1>, List<T2>>> callback) {
        Intrinsics.j(callback, "callback");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        return new CompoundAsyncOperationTask(this.provider1.getAll(new CompletionCallback<List<? extends T1>>() { // from class: com.mapbox.search.ui.utils.CompoundIndexableDataProvider$getAll$task1$1
            @Override // com.mapbox.search.common.CompletionCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                if (booleanRef.f49112b) {
                    return;
                }
                callback.onError(e7);
                booleanRef.f49112b = true;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.mapbox.search.common.CompletionCallback
            public void onComplete(@NotNull List<? extends T1> result) {
                Intrinsics.j(result, "result");
                objectRef.f49119b = result;
                List list = (List) objectRef2.f49119b;
                if (booleanRef.f49112b || list == null) {
                    return;
                }
                callback.onComplete((Pair<List<T1>, List<T2>>) TuplesKt.a(result, list));
                booleanRef.f49112b = true;
            }
        }), this.provider2.getAll(new CompletionCallback<List<? extends T2>>() { // from class: com.mapbox.search.ui.utils.CompoundIndexableDataProvider$getAll$task2$1
            @Override // com.mapbox.search.common.CompletionCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                if (booleanRef.f49112b) {
                    return;
                }
                callback.onError(e7);
                booleanRef.f49112b = true;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.mapbox.search.common.CompletionCallback
            public void onComplete(@NotNull List<? extends T2> result) {
                Intrinsics.j(result, "result");
                objectRef2.f49119b = result;
                List list = (List) objectRef.f49119b;
                if (booleanRef.f49112b || list == null) {
                    return;
                }
                callback.onComplete((Pair<List<T1>, List<T2>>) TuplesKt.a(list, result));
                booleanRef.f49112b = true;
            }
        }));
    }
}
