package com.mapbox.navigation.ui.speedlimit.model;

import com.mapbox.navigation.base.speed.model.SpeedLimitSign;
import com.mapbox.navigation.base.speed.model.SpeedLimitUnit;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "This data object is being deprecated.", replaceWith = @ReplaceWith(expression = "SpeedInfoValue", imports = {"SpeedInfoValue"}))
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/UpdateSpeedLimitValue;", "", "speedKPH", "", "speedUnit", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;", "signFormat", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "speedLimitFormatter", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "", "(ILcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;)V", "getSignFormat", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "getSpeedKPH", "()I", "getSpeedLimitFormatter", "()Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "getSpeedUnit", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UpdateSpeedLimitValue {

    @NotNull
    private final SpeedLimitSign signFormat;
    private final int speedKPH;

    @NotNull
    private final ValueFormatter<UpdateSpeedLimitValue, String> speedLimitFormatter;

    @NotNull
    private final SpeedLimitUnit speedUnit;

    /* JADX WARN: Multi-variable type inference failed */
    public UpdateSpeedLimitValue(int i7, @NotNull SpeedLimitUnit speedUnit, @NotNull SpeedLimitSign signFormat, @NotNull ValueFormatter<? super UpdateSpeedLimitValue, String> speedLimitFormatter) {
        Intrinsics.j(speedUnit, "speedUnit");
        Intrinsics.j(signFormat, "signFormat");
        Intrinsics.j(speedLimitFormatter, "speedLimitFormatter");
        this.speedKPH = i7;
        this.speedUnit = speedUnit;
        this.signFormat = signFormat;
        this.speedLimitFormatter = speedLimitFormatter;
    }

    @NotNull
    public final SpeedLimitSign getSignFormat() {
        return this.signFormat;
    }

    public final int getSpeedKPH() {
        return this.speedKPH;
    }

    @NotNull
    public final ValueFormatter<UpdateSpeedLimitValue, String> getSpeedLimitFormatter() {
        return this.speedLimitFormatter;
    }

    @NotNull
    public final SpeedLimitUnit getSpeedUnit() {
        return this.speedUnit;
    }
}
