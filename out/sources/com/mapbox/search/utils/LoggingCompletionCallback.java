package com.mapbox.search.utils;

import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.common.CompletionCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u00020\u00022\n\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/search/utils/LoggingCompletionCallback;", "Lcom/mapbox/search/common/CompletionCallback;", "", "operationName", "", "(Ljava/lang/String;)V", "onComplete", "result", "(Lkotlin/Unit;)V", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LoggingCompletionCallback implements CompletionCallback<Unit> {

    @NotNull
    private final String operationName;

    public LoggingCompletionCallback(@NotNull String operationName) {
        Intrinsics.j(operationName, "operationName");
        this.operationName = operationName;
    }

    @Override // com.mapbox.search.common.CompletionCallback
    public void onError(@NotNull Exception e7) {
        Intrinsics.j(e7, "e");
        LogKt.logd$default(this.operationName + " error: " + ((Object) e7.getMessage()), null, 2, null);
    }

    @Override // com.mapbox.search.common.CompletionCallback
    public void onComplete(@NotNull Unit result) {
        Intrinsics.j(result, "result");
        LogKt.logd$default(Intrinsics.s(this.operationName, " completed"), null, 2, null);
    }
}
