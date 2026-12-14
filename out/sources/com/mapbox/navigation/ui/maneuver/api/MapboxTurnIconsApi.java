package com.mapbox.navigation.ui.maneuver.api;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.base.internal.maneuver.ManeuverTurnIcon;
import com.mapbox.navigation.base.internal.maneuver.TurnIconHelper;
import com.mapbox.navigation.ui.maneuver.model.TurnIconError;
import com.mapbox.navigation.ui.maneuver.model.TurnIconResources;
import com.mapbox.turf.TurfConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J5\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010\u0012J?\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0004¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/api/MapboxTurnIconsApi;", "", "turnIconResources", "Lcom/mapbox/navigation/ui/maneuver/model/TurnIconResources;", "(Lcom/mapbox/navigation/ui/maneuver/model/TurnIconResources;)V", "turnIconHelper", "Lcom/mapbox/navigation/base/internal/maneuver/TurnIconHelper;", "getTurnIconResources", "()Lcom/mapbox/navigation/ui/maneuver/model/TurnIconResources;", "setTurnIconResources", "generateError", "Lcom/mapbox/navigation/ui/maneuver/model/TurnIconError;", "type", "", TurfConstants.UNIT_DEGREES, "", "modifier", "drivingSide", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;)Lcom/mapbox/navigation/ui/maneuver/model/TurnIconError;", "generateTurnIcon", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/base/internal/maneuver/ManeuverTurnIcon;", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;)Lcom/mapbox/bindgen/Expected;", "updateResources", "", "resources", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxTurnIconsApi {

    @NotNull
    private TurnIconHelper turnIconHelper;

    @NotNull
    private TurnIconResources turnIconResources;

    public MapboxTurnIconsApi(@NotNull TurnIconResources turnIconResources) {
        Intrinsics.j(turnIconResources, "turnIconResources");
        this.turnIconResources = turnIconResources;
        this.turnIconHelper = new TurnIconHelper(this.turnIconResources);
    }

    private final TurnIconError generateError(String type, Float degrees, String modifier, String drivingSide) {
        return new TurnIconError("Unrecognized turn " + ((Object) type) + ", degrees " + degrees + ", modifier " + ((Object) modifier) + ", drivingSide: " + ((Object) drivingSide), type, degrees, modifier, drivingSide);
    }

    @NotNull
    public final Expected<TurnIconError, ManeuverTurnIcon> generateTurnIcon(@Nullable String type, @Nullable Float degrees, @Nullable String modifier, @Nullable String drivingSide) {
        ManeuverTurnIcon maneuverTurnIconRetrieveTurnIcon = this.turnIconHelper.retrieveTurnIcon(type, degrees, modifier, drivingSide);
        Expected<TurnIconError, ManeuverTurnIcon> expectedCreateValue = maneuverTurnIconRetrieveTurnIcon != null ? ExpectedFactory.createValue(maneuverTurnIconRetrieveTurnIcon) : null;
        if (expectedCreateValue != null) {
            return expectedCreateValue;
        }
        Expected<TurnIconError, ManeuverTurnIcon> expectedCreateError = ExpectedFactory.createError(generateError(type, degrees, modifier, drivingSide));
        Intrinsics.i(expectedCreateError, "createError(generateErro…, modifier, drivingSide))");
        return expectedCreateError;
    }

    @NotNull
    public final TurnIconResources getTurnIconResources() {
        return this.turnIconResources;
    }

    public final void setTurnIconResources(@NotNull TurnIconResources turnIconResources) {
        Intrinsics.j(turnIconResources, "<set-?>");
        this.turnIconResources = turnIconResources;
    }

    public final void updateResources(@NotNull TurnIconResources resources) {
        Intrinsics.j(resources, "resources");
        this.turnIconHelper = new TurnIconHelper(resources);
    }
}
