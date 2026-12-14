package com.mapbox.navigation.base.time.span;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0012\u0010\u0007\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\t0\bH\u0000¨\u0006\n"}, d2 = {"appendSupport", "", "Landroid/text/SpannableStringBuilder;", TtmlNode.TAG_SPAN, "", "spanText", "", "combineSpan", "", "Lcom/mapbox/navigation/base/time/span/SpanItem;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SpanExKt {
    private static final void appendSupport(SpannableStringBuilder spannableStringBuilder, Object obj, String str) {
        spannableStringBuilder.append(str, obj, 33);
    }

    @NotNull
    public static final SpannableStringBuilder combineSpan(@NotNull List<? extends SpanItem> list) {
        Intrinsics.j(list, "<this>");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (SpanItem spanItem : list) {
            if (spanItem instanceof TextSpanItem) {
                appendSupport(spannableStringBuilder, spanItem.getSpan(), ((TextSpanItem) spanItem).getSpanText());
            }
        }
        return spannableStringBuilder;
    }
}
