package com.mapbox.search.base.task;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/task/CancelableWrapperImpl;", "Lcom/mapbox/search/base/task/CancelableWrapper;", "cancellation", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "cancel", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CancelableWrapperImpl implements CancelableWrapper {

    @NotNull
    private final Function0<Unit> cancellation;

    public CancelableWrapperImpl(@NotNull Function0<Unit> cancellation) {
        Intrinsics.j(cancellation, "cancellation");
        this.cancellation = cancellation;
    }

    @Override // com.mapbox.search.base.task.CancelableWrapper
    public void cancel() {
        this.cancellation.invoke();
    }
}
