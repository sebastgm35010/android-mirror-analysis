package com.mapbox.navigation.base.route;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.JsonElement;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dBA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/base/route/LegWaypoint;", "", EasyDriveProp.LOC, "Lcom/mapbox/geojson/Point;", "name", "", "target", "type", TtmlNode.TAG_METADATA, "", "Lcom/google/gson/JsonElement;", "(Lcom/mapbox/geojson/Point;Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/lang/String;Ljava/util/Map;)V", "getLocation", "()Lcom/mapbox/geojson/Point;", "getMetadata$annotations", "()V", "getMetadata", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "getTarget", "getType", "equals", "", "other", "hashCode", "", "toString", "Companion", "Type", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LegWaypoint {

    @NotNull
    public static final String EV_CHARGING_ADDED = "EV_CHARGING_ADDED";

    @NotNull
    public static final String EV_CHARGING_USER_PROVIDED = "EV_CHARGING_USER_PROVIDED";

    @NotNull
    public static final String REGULAR = "REGULAR";

    @NotNull
    private final Point location;

    @Nullable
    private final Map<String, JsonElement> metadata;

    @NotNull
    private final String name;

    @Nullable
    private final Point target;

    @NotNull
    private final String type;

    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/base/route/LegWaypoint$Type;", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.PROPERTY, AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FUNCTION, AnnotationTarget.TYPE})
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface Type {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LegWaypoint(@NotNull Point location, @NotNull String name, @Nullable Point point, @Type @NotNull String type, @Nullable Map<String, ? extends JsonElement> map) {
        Intrinsics.j(location, "location");
        Intrinsics.j(name, "name");
        Intrinsics.j(type, "type");
        this.location = location;
        this.name = name;
        this.target = point;
        this.type = type;
        this.metadata = map;
    }

    @ExperimentalMapboxNavigationAPI
    public static /* synthetic */ void getMetadata$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LegWaypoint.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.route.LegWaypoint");
        }
        LegWaypoint legWaypoint = (LegWaypoint) other;
        return Intrinsics.e(this.location, legWaypoint.location) && Intrinsics.e(this.name, legWaypoint.name) && Intrinsics.e(this.target, legWaypoint.target) && Intrinsics.e(this.type, legWaypoint.type) && Intrinsics.e(this.metadata, legWaypoint.metadata);
    }

    @NotNull
    public final Point getLocation() {
        return this.location;
    }

    @Nullable
    public final Map<String, JsonElement> getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Point getTarget() {
        return this.target;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.location.hashCode() * 31) + this.name.hashCode()) * 31;
        Point point = this.target;
        int iHashCode2 = (((iHashCode + (point != null ? point.hashCode() : 0)) * 31) + this.type.hashCode()) * 31;
        Map<String, JsonElement> map = this.metadata;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LegWaypoint(location=" + this.location + ", name='" + this.name + "', target=" + this.target + ", type='" + this.type + "', metadata=" + this.metadata + ')';
    }
}
