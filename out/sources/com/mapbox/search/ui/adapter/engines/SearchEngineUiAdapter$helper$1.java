package com.mapbox.search.ui.adapter.engines;

import com.mapbox.search.record.HistoryRecord;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
/* synthetic */ class SearchEngineUiAdapter$helper$1 extends FunctionReferenceImpl implements Function2<Integer, HistoryRecord, Unit> {
    SearchEngineUiAdapter$helper$1(Object obj) {
        super(2, obj, SearchEngineUiAdapter.class, "onHistoryRecordRemoved", "onHistoryRecordRemoved(ILcom/mapbox/search/record/HistoryRecord;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), (HistoryRecord) obj2);
        return Unit.f48771a;
    }

    public final void invoke(int i7, @NotNull HistoryRecord p6) {
        Intrinsics.j(p6, "p1");
        ((SearchEngineUiAdapter) this.receiver).onHistoryRecordRemoved(i7, p6);
    }
}
