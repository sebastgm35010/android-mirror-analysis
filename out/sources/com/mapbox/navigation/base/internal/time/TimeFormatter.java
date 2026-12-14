package com.mapbox.navigation.base.internal.time;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import com.mapbox.navigation.base.R;
import com.mapbox.navigation.base.TimeFormat;
import com.mapbox.navigation.base.time.TimeFormattingChain;
import com.mapbox.navigation.base.time.span.SpanExKt;
import com.mapbox.navigation.base.time.span.SpanItem;
import com.mapbox.navigation.base.time.span.TextSpanItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J&\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J&\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J6\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\"\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\"\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010!H\u0007J\u001c\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0#2\u0006\u0010$\u001a\u00020\nH\u0002J\u0016\u0010%\u001a\u00020\b*\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/base/internal/time/TimeFormatter;", "", "()V", "TIME_STRING_FORMAT", "", "formatDays", "", "resources", "Landroid/content/res/Resources;", "days", "", "textSpanItems", "", "Lcom/mapbox/navigation/base/time/span/SpanItem;", "formatHours", "hours", "formatMinutes", "minutes", "formatNoData", "formatTime", "time", "Ljava/util/Calendar;", "routeDuration", "", "type", "", "isDeviceTwentyFourHourFormat", "", "formatTimeRemaining", "Landroid/text/SpannableStringBuilder;", "context", "Landroid/content/Context;", "locale", "Ljava/util/Locale;", "getHoursAndMinutes", "Lkotlin/Pair;", "seconds", "resourcesWithLocale", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TimeFormatter {

    @NotNull
    public static final TimeFormatter INSTANCE = new TimeFormatter();

    @NotNull
    private static final String TIME_STRING_FORMAT = " %s ";

    private TimeFormatter() {
    }

    private final void formatDays(Resources resources, long days, List<SpanItem> textSpanItems) {
        if (days != 0) {
            String quantityString = resources.getQuantityString(R.plurals.mapbox_number_of_days, (int) days);
            Intrinsics.i(quantityString, "resources.getQuantityStr…er_of_days, days.toInt())");
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(TIME_STRING_FORMAT, Arrays.copyOf(new Object[]{quantityString}, 1));
            Intrinsics.i(str, "java.lang.String.format(format, *args)");
            textSpanItems.add(new TextSpanItem(new StyleSpan(1), String.valueOf(days)));
            textSpanItems.add(new TextSpanItem(new RelativeSizeSpan(1.0f), str));
        }
    }

    private final void formatHours(Resources resources, long hours, List<SpanItem> textSpanItems) {
        if (hours != 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(TIME_STRING_FORMAT, Arrays.copyOf(new Object[]{resources.getString(R.string.mapbox_unit_hr)}, 1));
            Intrinsics.i(str, "java.lang.String.format(format, *args)");
            textSpanItems.add(new TextSpanItem(new StyleSpan(1), String.valueOf(hours)));
            textSpanItems.add(new TextSpanItem(new RelativeSizeSpan(1.0f), str));
        }
    }

    private final void formatMinutes(Resources resources, long minutes, List<SpanItem> textSpanItems) {
        if (minutes != 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(TIME_STRING_FORMAT, Arrays.copyOf(new Object[]{resources.getString(R.string.mapbox_unit_min)}, 1));
            Intrinsics.i(str, "java.lang.String.format(format, *args)");
            textSpanItems.add(new TextSpanItem(new StyleSpan(1), String.valueOf(minutes)));
            textSpanItems.add(new TextSpanItem(new RelativeSizeSpan(1.0f), str));
        }
    }

    private final void formatNoData(Resources resources, long days, long hours, long minutes, List<SpanItem> textSpanItems) {
        if (days == 0 && hours == 0 && minutes == 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(TIME_STRING_FORMAT, Arrays.copyOf(new Object[]{resources.getString(R.string.mapbox_unit_min)}, 1));
            Intrinsics.i(str, "java.lang.String.format(format, *args)");
            textSpanItems.add(new TextSpanItem(new RelativeSizeSpan(1.0f), "< "));
            textSpanItems.add(new TextSpanItem(new StyleSpan(1), "1"));
            textSpanItems.add(new TextSpanItem(new RelativeSizeSpan(1.0f), str));
        }
    }

    @JvmStatic
    @NotNull
    public static final String formatTime(@NotNull Calendar time, double routeDuration, @TimeFormat.Type int type, boolean isDeviceTwentyFourHourFormat) {
        Intrinsics.j(time, "time");
        time.add(13, (int) routeDuration);
        return formatTime(time, type, isDeviceTwentyFourHourFormat);
    }

    @JvmStatic
    @NotNull
    public static final SpannableStringBuilder formatTimeRemaining(@NotNull Context context, double routeDuration, @Nullable Locale locale) {
        Intrinsics.j(context, "context");
        long j7 = (long) routeDuration;
        if (j7 < 0) {
            j7 = 0;
        }
        long days = TimeUnit.SECONDS.toDays(j7);
        long seconds = j7 - TimeUnit.DAYS.toSeconds(days);
        TimeFormatter timeFormatter = INSTANCE;
        Pair<Long, Long> hoursAndMinutes = timeFormatter.getHoursAndMinutes(seconds);
        long jLongValue = ((Number) hoursAndMinutes.h()).longValue();
        long jLongValue2 = ((Number) hoursAndMinutes.i()).longValue();
        ArrayList arrayList = new ArrayList();
        Resources resourcesResourcesWithLocale = timeFormatter.resourcesWithLocale(context, locale);
        timeFormatter.formatDays(resourcesResourcesWithLocale, days, arrayList);
        timeFormatter.formatHours(resourcesResourcesWithLocale, jLongValue, arrayList);
        timeFormatter.formatMinutes(resourcesResourcesWithLocale, jLongValue2, arrayList);
        timeFormatter.formatNoData(resourcesResourcesWithLocale, days, jLongValue, jLongValue2, arrayList);
        return SpanExKt.combineSpan(arrayList);
    }

    private final Pair<Long, Long> getHoursAndMinutes(long seconds) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long hours = timeUnit.toHours(seconds);
        long minutes = timeUnit.toMinutes((seconds - TimeUnit.HOURS.toSeconds(hours)) + (TimeUnit.MINUTES.toSeconds(1L) / ((long) 2)));
        return minutes == 60 ? new Pair<>(Long.valueOf(hours + 1), 0L) : new Pair<>(Long.valueOf(hours), Long.valueOf(minutes));
    }

    private final Resources resourcesWithLocale(Context context, Locale locale) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        Resources resources = context.createConfigurationContext(configuration).getResources();
        Intrinsics.i(resources, "this.createConfigurationContext(config).resources");
        return resources;
    }

    @JvmStatic
    @NotNull
    public static final String formatTime(@NotNull Calendar time, @TimeFormat.Type int type, boolean isDeviceTwentyFourHourFormat) {
        Intrinsics.j(time, "time");
        return new TimeFormattingChain().setup(isDeviceTwentyFourHourFormat).obtainTimeFormatted(type, time);
    }
}
