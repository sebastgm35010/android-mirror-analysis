package com.mapbox.search.common;

import com.google.android.gms.actions.SearchIntents;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J*\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/search/common/HighlightsCalculatorImpl;", "Lcom/mapbox/search/common/HighlightsCalculator;", "()V", "highlightsEngine", "Lcom/mapbox/search/common/HighlightsEngine;", "(Lcom/mapbox/search/common/HighlightsEngine;)V", "highlights", "", "Lkotlin/Pair;", "", "name", "", SearchIntents.EXTRA_QUERY, "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HighlightsCalculatorImpl implements HighlightsCalculator {

    @NotNull
    private final HighlightsEngine highlightsEngine;

    public HighlightsCalculatorImpl(@NotNull HighlightsEngine highlightsEngine) {
        Intrinsics.j(highlightsEngine, "highlightsEngine");
        this.highlightsEngine = highlightsEngine;
    }

    @Override // com.mapbox.search.common.HighlightsCalculator
    @NotNull
    public List<Pair<Integer, Integer>> highlights(@NotNull final String name, @NotNull String query) {
        Intrinsics.j(name, "name");
        Intrinsics.j(query, "query");
        final List<Integer> highlights = this.highlightsEngine.getHighlights(name, query);
        return highlights.size() % 2 == 0 ? SequencesKt___SequencesKt.H(SequencesKt___SequencesKt.o(SequencesKt___SequencesKt.z(CollectionsKt___CollectionsKt.W(d.s(f.l(highlights), 2)), new Function1<Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: com.mapbox.search.common.HighlightsCalculatorImpl.highlights.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            @NotNull
            public final Pair<Integer, Integer> invoke(int i7) {
                return TuplesKt.a(highlights.get(i7), highlights.get(i7 + 1));
            }
        }), new Function1<Pair<? extends Integer, ? extends Integer>, Boolean>() { // from class: com.mapbox.search.common.HighlightsCalculatorImpl.highlights.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull Pair<Integer, Integer> dstr$start$end) {
                Intrinsics.j(dstr$start$end, "$dstr$start$end");
                int iIntValue = ((Number) dstr$start$end.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue();
                int iIntValue2 = ((Number) dstr$start$end.getSecond()).intValue();
                return Boolean.valueOf(iIntValue < iIntValue2 && iIntValue >= 0 && iIntValue <= name.length() && iIntValue2 >= 0 && iIntValue2 <= name.length());
            }
        })) : f.k();
    }

    public HighlightsCalculatorImpl() {
        this(new DefaultHighlightsEngine());
    }
}
