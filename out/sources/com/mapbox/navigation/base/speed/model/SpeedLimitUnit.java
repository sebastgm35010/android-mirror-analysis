package com.mapbox.navigation.base.speed.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "SpeedLimitUnit is incapable of specifying current speed unit.", replaceWith = @ReplaceWith(expression = "SpeedUnit", imports = {"SpeedUnit"}))
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;", "", "(Ljava/lang/String;I)V", "KILOMETRES_PER_HOUR", "MILES_PER_HOUR", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum SpeedLimitUnit {
    KILOMETRES_PER_HOUR,
    MILES_PER_HOUR
}
