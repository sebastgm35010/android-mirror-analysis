package com.mapbox.navigation.ui.speedlimit.model;

import android.content.Context;
import com.mapbox.navigation.base.speed.model.SpeedLimitSign;
import com.mapbox.navigation.base.speed.model.SpeedLimitUnit;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import com.mapbox.navigation.ui.speedlimit.R;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.c;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "This formatter is incapable of formatting user's current speed.", replaceWith = @ReplaceWith(expression = "PostedAndCurrentSpeedFormatter", imports = {"PostedAndCurrentSpeedFormatter"}))
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/SpeedLimitFormatter;", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "Lcom/mapbox/navigation/ui/speedlimit/model/UpdateSpeedLimitValue;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "format", "update", "getSpeedLimit", HttpConstants.SIGN, "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "unit", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitUnit;", "speedLimitKmph", "", "Companion", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedLimitFormatter implements ValueFormatter<UpdateSpeedLimitValue, String> {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final double KILO_MILES_FACTOR = 0.621371d;
    private final Context appContext;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/SpeedLimitFormatter$Companion;", "", "()V", "KILO_MILES_FACTOR", "", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SpeedLimitFormatter(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.appContext = context.getApplicationContext();
    }

    private final String getSpeedLimit(SpeedLimitSign sign, SpeedLimitUnit unit, int speedLimitKmph) {
        String string;
        if (sign != SpeedLimitSign.MUTCD) {
            if (unit == SpeedLimitUnit.KILOMETRES_PER_HOUR) {
                return String.valueOf(speedLimitKmph);
            }
            double dB = c.b((((double) speedLimitKmph) * KILO_MILES_FACTOR) / ((double) 5)) * 5;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dB)}, 1));
            Intrinsics.i(str, "java.lang.String.format(format, *args)");
            return str;
        }
        if (unit == SpeedLimitUnit.KILOMETRES_PER_HOUR) {
            string = this.appContext.getString(R.string.max_speed, Integer.valueOf(speedLimitKmph));
        } else {
            double dB2 = c.b((((double) speedLimitKmph) * KILO_MILES_FACTOR) / ((double) 5)) * 5;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.f49125a;
            String str2 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(dB2)}, 1));
            Intrinsics.i(str2, "java.lang.String.format(format, *args)");
            string = this.appContext.getString(R.string.max_speed, Integer.valueOf(Integer.parseInt(str2)));
        }
        Intrinsics.i(string, "{\n            if (unit =…)\n            }\n        }");
        return string;
    }

    @Override // com.mapbox.navigation.ui.base.formatter.ValueFormatter
    @NotNull
    public String format(@NotNull UpdateSpeedLimitValue update) {
        Intrinsics.j(update, "update");
        return getSpeedLimit(update.getSignFormat(), update.getSpeedUnit(), update.getSpeedKPH());
    }
}
