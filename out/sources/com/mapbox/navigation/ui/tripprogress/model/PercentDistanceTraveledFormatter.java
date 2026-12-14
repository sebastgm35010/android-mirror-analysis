package com.mapbox.navigation.ui.tripprogress.model;

import android.text.SpannableString;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/PercentDistanceTraveledFormatter;", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "", "Landroid/text/SpannableString;", "()V", "format", "update", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PercentDistanceTraveledFormatter implements ValueFormatter<Double, SpannableString> {
    @Override // com.mapbox.navigation.ui.base.formatter.ValueFormatter
    public /* bridge */ /* synthetic */ SpannableString format(Double d7) {
        return format(d7.doubleValue());
    }

    @NotNull
    public SpannableString format(double update) {
        return new SpannableString(String.valueOf((int) update));
    }
}
