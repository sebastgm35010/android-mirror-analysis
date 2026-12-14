package com.mapbox.navigation.base.time;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/time/TimeFormattingChain;", "", "()V", "setup", "Lcom/mapbox/navigation/base/time/TimeFormatResolver;", "isDeviceTwentyFourHourFormat", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TimeFormattingChain {
    @NotNull
    public final TimeFormatResolver setup(boolean isDeviceTwentyFourHourFormat) {
        return new TwelveHoursTimeFormat(new TwentyFourHoursTimeFormat(new NoneSpecifiedTimeFormat(isDeviceTwentyFourHourFormat)));
    }
}
