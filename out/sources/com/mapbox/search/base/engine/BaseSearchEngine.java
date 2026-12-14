package com.mapbox.search.base.engine;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.base.task.ExtendedAsyncOperationTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J;\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u0002H\u00052\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\t\u0012\u0004\u0012\u00020\n0\bH\u0004¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mapbox/search/base/engine/BaseSearchEngine;", "", "()V", "makeRequest", "Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;", ExifInterface.GPS_DIRECTION_TRUE, "callback", "searchCall", "Lkotlin/Function1;", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseSearchEngine {
    @NotNull
    protected final <T> ExtendedAsyncOperationTask<T> makeRequest(T callback, @NotNull Function1<? super AsyncOperationTaskImpl<T>, Unit> searchCall) {
        Intrinsics.j(searchCall, "searchCall");
        AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(null, 1, null);
        asyncOperationTaskImpl.setCallbackDelegate(callback);
        searchCall.invoke(asyncOperationTaskImpl);
        return asyncOperationTaskImpl;
    }
}
