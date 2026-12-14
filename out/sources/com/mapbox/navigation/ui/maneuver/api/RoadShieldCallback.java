package com.mapbox.navigation.ui.maneuver.api;

import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.RoadShield;
import com.mapbox.navigation.ui.maneuver.model.RoadShieldError;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "The interface is only capable of delivering one shield for a maneuver even if it contains multiple", replaceWith = @ReplaceWith(expression = "RoadShieldsCallback", imports = {}))
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\bH'¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/api/RoadShieldCallback;", "", "onRoadShields", "", "maneuvers", "", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "shields", "", "", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", EasyDriveProp.ERRORS, "Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldError;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RoadShieldCallback {
    @Deprecated(message = "The method is only capable of delivering one shield for a maneuver even if it contains multiple", replaceWith = @ReplaceWith(expression = "onRoadShields(maneuvers, shields, errors)", imports = {}))
    void onRoadShields(@NotNull List<Maneuver> maneuvers, @NotNull Map<String, RoadShield> shields, @NotNull Map<String, RoadShieldError> errors);
}
