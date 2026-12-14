package com.mapbox.search.base;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.search.common.CompletionCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\u00020\u00052\n\u0010\t\u001a\u00060\nj\u0002`\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/mapbox/search/base/StubCompletionCallback;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/search/common/CompletionCallback;", "()V", "onComplete", "", "result", "(Ljava/lang/Object;)V", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class StubCompletionCallback<T> implements CompletionCallback<T> {
    @Override // com.mapbox.search.common.CompletionCallback
    public void onComplete(T result) {
    }

    @Override // com.mapbox.search.common.CompletionCallback
    public void onError(@NotNull Exception e7) {
        Intrinsics.j(e7, "e");
    }
}
