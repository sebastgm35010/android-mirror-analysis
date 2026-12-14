package com.mapbox.search.base.record;

import com.mapbox.search.common.AsyncOperationTask;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ=\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\nH&ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/base/record/IndexableRecordResolver;", "", "resolve", "Lcom/mapbox/search/common/AsyncOperationTask;", "dataProviderName", "", "userRecordId", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "", "Companion", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IndexableRecordResolver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/record/IndexableRecordResolver$Companion;", "", "()V", "EMPTY", "Lcom/mapbox/search/base/record/IndexableRecordResolver;", "getEMPTY", "()Lcom/mapbox/search/base/record/IndexableRecordResolver;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final IndexableRecordResolver EMPTY = new IndexableRecordResolver$Companion$EMPTY$1();

        private Companion() {
        }

        @NotNull
        public final IndexableRecordResolver getEMPTY() {
            return EMPTY;
        }
    }

    @NotNull
    AsyncOperationTask resolve(@NotNull String dataProviderName, @NotNull String userRecordId, @NotNull Executor executor, @NotNull Function1<? super Result<BaseIndexableRecord>, Unit> callback);
}
