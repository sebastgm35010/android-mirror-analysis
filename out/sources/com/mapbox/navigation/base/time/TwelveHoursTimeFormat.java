package com.mapbox.navigation.base.time;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/base/time/TwelveHoursTimeFormat;", "Lcom/mapbox/navigation/base/time/TimeFormatResolver;", "chain", "(Lcom/mapbox/navigation/base/time/TimeFormatResolver;)V", "obtainTimeFormatted", "", "type", "", "time", "Ljava/util/Calendar;", "Companion", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TwelveHoursTimeFormat implements TimeFormatResolver {

    @NotNull
    public static final String TWELVE_HOURS_FORMAT = "%tl:%tM %tp";
    private static final int TWELVE_HOURS_TYPE = 0;

    @NotNull
    private final TimeFormatResolver chain;

    public TwelveHoursTimeFormat(@NotNull TimeFormatResolver chain) {
        Intrinsics.j(chain, "chain");
        this.chain = chain;
    }

    @Override // com.mapbox.navigation.base.time.TimeFormatResolver
    @NotNull
    public String obtainTimeFormatted(int type, @NotNull Calendar time) {
        Intrinsics.j(time, "time");
        if (type != 0) {
            return this.chain.obtainTimeFormatted(type, time);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
        String str = String.format(Locale.getDefault(), TWELVE_HOURS_FORMAT, Arrays.copyOf(new Object[]{time, time, time}, 3));
        Intrinsics.i(str, "java.lang.String.format(locale, format, *args)");
        return str;
    }
}
