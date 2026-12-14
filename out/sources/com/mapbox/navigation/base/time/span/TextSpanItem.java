package com.mapbox.navigation.base.time.span;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/base/time/span/TextSpanItem;", "Lcom/mapbox/navigation/base/time/span/SpanItem;", TtmlNode.TAG_SPAN, "", "spanText", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getSpan", "()Ljava/lang/Object;", "getSpanText", "()Ljava/lang/String;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TextSpanItem implements SpanItem {

    @NotNull
    private final Object span;

    @NotNull
    private final String spanText;

    public TextSpanItem(@NotNull Object span, @NotNull String spanText) {
        Intrinsics.j(span, "span");
        Intrinsics.j(spanText, "spanText");
        this.span = span;
        this.spanText = spanText;
    }

    @Override // com.mapbox.navigation.base.time.span.SpanItem
    @NotNull
    public Object getSpan() {
        return this.span;
    }

    @NotNull
    public final String getSpanText() {
        return this.spanText;
    }
}
