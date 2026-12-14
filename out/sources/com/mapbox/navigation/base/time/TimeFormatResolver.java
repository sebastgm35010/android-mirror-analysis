package com.mapbox.navigation.base.time;

import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/base/time/TimeFormatResolver;", "", "obtainTimeFormatted", "", "type", "", "time", "Ljava/util/Calendar;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface TimeFormatResolver {
    @NotNull
    String obtainTimeFormatted(int type, @NotNull Calendar time);
}
