package com.mapbox.navigation.ui.tripprogress.model;

import android.text.SpannableString;
import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.core.formatter.MapboxDistanceFormatter;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/DistanceRemainingFormatter;", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "", "Landroid/text/SpannableString;", "distanceFormatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "(Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;)V", "formatter", "Lcom/mapbox/navigation/core/formatter/MapboxDistanceFormatter;", "format", "update", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DistanceRemainingFormatter implements ValueFormatter<Double, SpannableString> {

    @NotNull
    private final DistanceFormatterOptions distanceFormatterOptions;

    @NotNull
    private final MapboxDistanceFormatter formatter;

    public DistanceRemainingFormatter(@NotNull DistanceFormatterOptions distanceFormatterOptions) {
        Intrinsics.j(distanceFormatterOptions, "distanceFormatterOptions");
        this.distanceFormatterOptions = distanceFormatterOptions;
        this.formatter = new MapboxDistanceFormatter(distanceFormatterOptions);
    }

    @Override // com.mapbox.navigation.ui.base.formatter.ValueFormatter
    public /* bridge */ /* synthetic */ SpannableString format(Double d7) {
        return format(d7.doubleValue());
    }

    @NotNull
    public SpannableString format(double update) {
        return this.formatter.formatDistance(update);
    }
}
