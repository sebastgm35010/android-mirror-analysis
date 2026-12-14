package com.mapbox.navigation.base.internal.route;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.JsonElement;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.route.LegWaypoint;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0018\u00010\f¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/LegWaypointFactory;", "", "()V", "createLegWaypoint", "Lcom/mapbox/navigation/base/route/LegWaypoint;", EasyDriveProp.LOC, "Lcom/mapbox/geojson/Point;", "name", "", "target", "type", TtmlNode.TAG_METADATA, "", "Lcom/google/gson/JsonElement;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LegWaypointFactory {

    @NotNull
    public static final LegWaypointFactory INSTANCE = new LegWaypointFactory();

    private LegWaypointFactory() {
    }

    @NotNull
    public final LegWaypoint createLegWaypoint(@NotNull Point location, @NotNull String name, @Nullable Point target, @LegWaypoint.Type @NotNull String type, @Nullable Map<String, ? extends JsonElement> metadata) {
        Intrinsics.j(location, "location");
        Intrinsics.j(name, "name");
        Intrinsics.j(type, "type");
        return new LegWaypoint(location, name, target, type, metadata);
    }
}
