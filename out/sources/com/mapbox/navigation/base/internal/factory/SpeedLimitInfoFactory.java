package com.mapbox.navigation.base.internal.factory;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.navigation.base.speed.model.SpeedLimitInfo;
import com.mapbox.navigation.base.speed.model.SpeedLimitSign;
import com.mapbox.navigation.base.speed.model.SpeedUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/SpeedLimitInfoFactory;", "", "()V", "createSpeedLimitInfo", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitInfo;", DirectionsCriteria.ANNOTATION_SPEED, "", "unit", "Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", HttpConstants.SIGN, "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "(Ljava/lang/Integer;Lcom/mapbox/navigation/base/speed/model/SpeedUnit;Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;)Lcom/mapbox/navigation/base/speed/model/SpeedLimitInfo;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedLimitInfoFactory {

    @NotNull
    public static final SpeedLimitInfoFactory INSTANCE = new SpeedLimitInfoFactory();

    private SpeedLimitInfoFactory() {
    }

    @NotNull
    public final SpeedLimitInfo createSpeedLimitInfo(@Nullable Integer speed, @NotNull SpeedUnit unit, @NotNull SpeedLimitSign sign) {
        Intrinsics.j(unit, "unit");
        Intrinsics.j(sign, "sign");
        return new SpeedLimitInfo(speed, unit, sign);
    }
}
