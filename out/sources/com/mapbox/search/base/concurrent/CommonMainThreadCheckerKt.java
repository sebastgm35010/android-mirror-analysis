package com.mapbox.search.base.concurrent;

import com.mapbox.search.common.concurrent.SearchSdkMainThreadWorker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0003\u001a\u00020\u0004\"\u0011\u0010\u0000\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0002¨\u0006\u0005"}, d2 = {"isOnMainLooper", "", "()Z", "checkMainThread", "", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CommonMainThreadCheckerKt {
    public static final void checkMainThread() {
        if (!isOnMainLooper()) {
            throw new IllegalStateException(Intrinsics.s("Expected main thread but was: ", Thread.currentThread().getName()).toString());
        }
    }

    public static final boolean isOnMainLooper() {
        return SearchSdkMainThreadWorker.INSTANCE.isMainThread();
    }
}
