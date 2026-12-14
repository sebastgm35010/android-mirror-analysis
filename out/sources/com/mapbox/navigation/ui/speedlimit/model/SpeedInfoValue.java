package com.mapbox.navigation.ui.speedlimit.model;

import com.mapbox.navigation.base.speed.model.SpeedLimitSign;
import com.mapbox.navigation.base.speed.model.SpeedUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/model/SpeedInfoValue;", "", "postedSpeed", "", "currentSpeed", "postedSpeedUnit", "Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "speedSignConvention", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "(Ljava/lang/Integer;ILcom/mapbox/navigation/base/speed/model/SpeedUnit;Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;)V", "getCurrentSpeed", "()I", "getPostedSpeed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPostedSpeedUnit", "()Lcom/mapbox/navigation/base/speed/model/SpeedUnit;", "getSpeedSignConvention", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SpeedInfoValue {
    private final int currentSpeed;

    @Nullable
    private final Integer postedSpeed;

    @NotNull
    private final SpeedUnit postedSpeedUnit;

    @Nullable
    private final SpeedLimitSign speedSignConvention;

    public SpeedInfoValue(@Nullable Integer num, int i7, @NotNull SpeedUnit postedSpeedUnit, @Nullable SpeedLimitSign speedLimitSign) {
        Intrinsics.j(postedSpeedUnit, "postedSpeedUnit");
        this.postedSpeed = num;
        this.currentSpeed = i7;
        this.postedSpeedUnit = postedSpeedUnit;
        this.speedSignConvention = speedLimitSign;
    }

    public final int getCurrentSpeed() {
        return this.currentSpeed;
    }

    @Nullable
    public final Integer getPostedSpeed() {
        return this.postedSpeed;
    }

    @NotNull
    public final SpeedUnit getPostedSpeedUnit() {
        return this.postedSpeedUnit;
    }

    @Nullable
    public final SpeedLimitSign getSpeedSignConvention() {
        return this.speedSignConvention;
    }
}
