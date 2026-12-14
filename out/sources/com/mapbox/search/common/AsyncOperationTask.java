package com.mapbox.search.common;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/mapbox/search/common/AsyncOperationTask;", "", "isCancelled", "", "()Z", "isDone", "cancel", "", "Companion", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AsyncOperationTask {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/search/common/AsyncOperationTask$Companion;", "", "()V", "COMPLETED", "Lcom/mapbox/search/common/AsyncOperationTask;", "getCompleted$annotations", "getCompleted", "()Lcom/mapbox/search/common/AsyncOperationTask;", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final AsyncOperationTask COMPLETED = new AsyncOperationTask() { // from class: com.mapbox.search.common.AsyncOperationTask$Companion$COMPLETED$1
            @Override // com.mapbox.search.common.AsyncOperationTask
            public void cancel() {
            }

            @Override // com.mapbox.search.common.AsyncOperationTask
            public boolean isCancelled() {
                return false;
            }

            @Override // com.mapbox.search.common.AsyncOperationTask
            public boolean isDone() {
                return true;
            }
        };

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getCompleted$annotations() {
        }

        @JvmName(name = "getCompleted")
        @NotNull
        public final AsyncOperationTask getCompleted() {
            return COMPLETED;
        }
    }

    @JvmName(name = "getCompleted")
    @NotNull
    static AsyncOperationTask getCompleted() {
        return INSTANCE.getCompleted();
    }

    void cancel();

    boolean isCancelled();

    boolean isDone();
}
