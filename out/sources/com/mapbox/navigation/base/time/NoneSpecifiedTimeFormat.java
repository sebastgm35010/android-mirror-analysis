package com.mapbox.navigation.base.time;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/base/time/NoneSpecifiedTimeFormat;", "Lcom/mapbox/navigation/base/time/TimeFormatResolver;", "isDeviceTwentyFourHourFormat", "", "(Z)V", "obtainTimeFormatted", "", "type", "", "time", "Ljava/util/Calendar;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NoneSpecifiedTimeFormat implements TimeFormatResolver {
    private final boolean isDeviceTwentyFourHourFormat;

    public NoneSpecifiedTimeFormat(boolean z6) {
        this.isDeviceTwentyFourHourFormat = z6;
    }

    @Override // com.mapbox.navigation.base.time.TimeFormatResolver
    @NotNull
    public String obtainTimeFormatted(int type, @NotNull Calendar time) {
        Intrinsics.j(time, "time");
        if (this.isDeviceTwentyFourHourFormat) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(Locale.getDefault(), TwentyFourHoursTimeFormat.TWENTY_FOUR_HOURS_FORMAT, Arrays.copyOf(new Object[]{time, time}, 2));
            Intrinsics.i(str, "java.lang.String.format(locale, format, *args)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.f49125a;
        String str2 = String.format(Locale.getDefault(), TwelveHoursTimeFormat.TWELVE_HOURS_FORMAT, Arrays.copyOf(new Object[]{time, time, time}, 3));
        Intrinsics.i(str2, "java.lang.String.format(locale, format, *args)");
        return str2;
    }
}
