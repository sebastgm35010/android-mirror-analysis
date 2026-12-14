package com.mapbox.navigation.ui.speedlimit.api;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.base.speed.model.SpeedLimit;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import com.mapbox.navigation.ui.speedlimit.SpeedLimitAction;
import com.mapbox.navigation.ui.speedlimit.SpeedLimitProcessor;
import com.mapbox.navigation.ui.speedlimit.SpeedLimitResult;
import com.mapbox.navigation.ui.speedlimit.model.UpdateSpeedLimitError;
import com.mapbox.navigation.ui.speedlimit.model.UpdateSpeedLimitValue;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "This API is incapable of formatting and returning user's current speed.", replaceWith = @ReplaceWith(expression = "MapboxSpeedInfoApi", imports = {"MapboxSpeedInfoApi"}))
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006B#\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/api/MapboxSpeedLimitApi;", "", "formatter", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "Lcom/mapbox/navigation/ui/speedlimit/model/UpdateSpeedLimitValue;", "", "(Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;)V", "processor", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitProcessor;", "(Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitProcessor;)V", "getFormatter", "()Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "setFormatter", "updateSpeedLimit", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/speedlimit/model/UpdateSpeedLimitError;", "speedLimit", "Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSpeedLimitApi {

    @NotNull
    private ValueFormatter<? super UpdateSpeedLimitValue, String> formatter;

    @NotNull
    private final SpeedLimitProcessor processor;

    public MapboxSpeedLimitApi(@NotNull ValueFormatter<? super UpdateSpeedLimitValue, String> formatter, @NotNull SpeedLimitProcessor processor) {
        Intrinsics.j(formatter, "formatter");
        Intrinsics.j(processor, "processor");
        this.formatter = formatter;
        this.processor = processor;
    }

    @NotNull
    public final ValueFormatter<UpdateSpeedLimitValue, String> getFormatter() {
        return this.formatter;
    }

    public final void setFormatter(@NotNull ValueFormatter<? super UpdateSpeedLimitValue, String> valueFormatter) {
        Intrinsics.j(valueFormatter, "<set-?>");
        this.formatter = valueFormatter;
    }

    @NotNull
    public final Expected<UpdateSpeedLimitError, UpdateSpeedLimitValue> updateSpeedLimit(@Nullable SpeedLimit speedLimit) {
        Expected<UpdateSpeedLimitError, UpdateSpeedLimitValue> expectedCreateValue;
        if (speedLimit != null) {
            SpeedLimitResult.SpeedLimitCalculation speedLimitCalculation = (SpeedLimitResult.SpeedLimitCalculation) this.processor.process(new SpeedLimitAction.CalculateSpeedLimitUpdate(speedLimit));
            expectedCreateValue = ExpectedFactory.createValue(new UpdateSpeedLimitValue(speedLimitCalculation.getSpeedKPH(), speedLimitCalculation.getSpeedUnit(), speedLimitCalculation.getSignFormat(), getFormatter()));
        } else {
            expectedCreateValue = null;
        }
        if (expectedCreateValue != null) {
            return expectedCreateValue;
        }
        Expected<UpdateSpeedLimitError, UpdateSpeedLimitValue> expectedCreateError = ExpectedFactory.createError(new UpdateSpeedLimitError("Speed Limit data not available", null));
        Intrinsics.i(expectedCreateError, "createError(\n           …ailable\", null)\n        )");
        return expectedCreateError;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxSpeedLimitApi(@NotNull ValueFormatter<? super UpdateSpeedLimitValue, String> formatter) {
        this(formatter, new SpeedLimitProcessor());
        Intrinsics.j(formatter, "formatter");
    }
}
