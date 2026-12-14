package com.mapbox.navigation.core.formatter;

import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import com.mapbox.navigation.base.formatter.DistanceFormatter;
import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J!\u0010\u000b\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0002\b\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/formatter/MapboxDistanceFormatter;", "Lcom/mapbox/navigation/base/formatter/DistanceFormatter;", "options", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "(Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;)V", "getOptions", "()Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "formatDistance", "Landroid/text/SpannableString;", "distance", "", "getSpannableDistanceString", "distanceAndSuffix", "Lkotlin/Pair;", "", "getSpannableDistanceString$libnavigation_core_release", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxDistanceFormatter implements DistanceFormatter {

    @NotNull
    private final DistanceFormatterOptions options;

    public MapboxDistanceFormatter(@NotNull DistanceFormatterOptions options) {
        Intrinsics.j(options, "options");
        this.options = options;
    }

    @Override // com.mapbox.navigation.base.formatter.DistanceFormatter
    @NotNull
    public SpannableString formatDistance(double distance) {
        FormattedDistanceData distance2 = MapboxDistanceUtil.INSTANCE.formatDistance(distance, this.options.getRoundingIncrement(), this.options.getUnitType(), this.options.getApplicationContext(), this.options.getLocale());
        return getSpannableDistanceString$libnavigation_core_release(new Pair<>(distance2.getDistanceAsString(), distance2.getDistanceSuffix()));
    }

    @NotNull
    public final DistanceFormatterOptions getOptions() {
        return this.options;
    }

    @NotNull
    public final SpannableString getSpannableDistanceString$libnavigation_core_release(@NotNull Pair<String, String> distanceAndSuffix) {
        Intrinsics.j(distanceAndSuffix, "distanceAndSuffix");
        SpannableString spannableString = new SpannableString(((String) distanceAndSuffix.h()) + ' ' + ((String) distanceAndSuffix.i()));
        spannableString.setSpan(new StyleSpan(1), 0, ((String) distanceAndSuffix.h()).length(), 33);
        spannableString.setSpan(new RelativeSizeSpan(0.75f), ((String) distanceAndSuffix.h()).length() + 1, spannableString.length(), 33);
        return spannableString;
    }
}
