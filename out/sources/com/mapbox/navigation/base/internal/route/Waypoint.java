package com.mapbox.navigation.base.internal.route;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.JsonElement;
import com.mapbox.geojson.Point;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0003!\"#B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\b\u0010 \u001a\u00020\u0005H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/Waypoint;", "", EasyDriveProp.LOC, "Lcom/mapbox/geojson/Point;", "name", "", "target", "internalType", "Lcom/mapbox/navigation/base/internal/route/Waypoint$InternalType;", TtmlNode.TAG_METADATA, "", "Lcom/google/gson/JsonElement;", "(Lcom/mapbox/geojson/Point;Ljava/lang/String;Lcom/mapbox/geojson/Point;Lcom/mapbox/navigation/base/internal/route/Waypoint$InternalType;Ljava/util/Map;)V", "getInternalType$libnavigation_base_release", "()Lcom/mapbox/navigation/base/internal/route/Waypoint$InternalType;", "getLocation", "()Lcom/mapbox/geojson/Point;", "getMetadata", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "getTarget", "type", "", "getType$annotations", "()V", "getType", "()I", "equals", "", "other", "hashCode", "toString", "Companion", "InternalType", "Type", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Waypoint {
    public static final int EV_CHARGING_SERVER = 3;
    public static final int EV_CHARGING_USER = 4;
    public static final int REGULAR = 1;
    public static final int SILENT = 2;

    @NotNull
    private final InternalType internalType;

    @NotNull
    private final Point location;

    @Nullable
    private final Map<String, JsonElement> metadata;

    @NotNull
    private final String name;

    @Nullable
    private final Point target;
    private final int type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/Waypoint$InternalType;", "", "(Ljava/lang/String;I)V", "Regular", "Silent", "EvChargingServer", "EvChargingUser", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum InternalType {
        Regular,
        Silent,
        EvChargingServer,
        EvChargingUser
    }

    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/base/internal/route/Waypoint$Type;", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.PROPERTY, AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FUNCTION, AnnotationTarget.TYPE})
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface Type {
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InternalType.values().length];
            iArr[InternalType.Regular.ordinal()] = 1;
            iArr[InternalType.Silent.ordinal()] = 2;
            iArr[InternalType.EvChargingServer.ordinal()] = 3;
            iArr[InternalType.EvChargingUser.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Waypoint(@NotNull Point location, @NotNull String name, @Nullable Point point, @NotNull InternalType internalType, @Nullable Map<String, ? extends JsonElement> map) {
        Intrinsics.j(location, "location");
        Intrinsics.j(name, "name");
        Intrinsics.j(internalType, "internalType");
        this.location = location;
        this.name = name;
        this.target = point;
        this.internalType = internalType;
        this.metadata = map;
        int i7 = WhenMappings.$EnumSwitchMapping$0[internalType.ordinal()];
        int i8 = 1;
        if (i7 != 1) {
            i8 = 2;
            if (i7 != 2) {
                i8 = 3;
                if (i7 != 3) {
                    i8 = 4;
                    if (i7 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        this.type = i8;
    }

    @Type
    public static /* synthetic */ void getType$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Waypoint.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.internal.route.Waypoint");
        }
        Waypoint waypoint = (Waypoint) other;
        return Intrinsics.e(this.location, waypoint.location) && this.type == waypoint.type && Intrinsics.e(this.name, waypoint.name) && Intrinsics.e(this.target, waypoint.target) && Intrinsics.e(this.metadata, waypoint.metadata);
    }

    @NotNull
    /* JADX INFO: renamed from: getInternalType$libnavigation_base_release, reason: from getter */
    public final InternalType getInternalType() {
        return this.internalType;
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

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((this.location.hashCode() * 31) + this.type) * 31) + this.name.hashCode()) * 31;
        Point point = this.target;
        int iHashCode2 = (iHashCode + (point != null ? point.hashCode() : 0)) * 31;
        Map<String, JsonElement> map = this.metadata;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Waypoint(location=" + this.location + ", type=" + this.type + ", name='" + this.name + "', target=" + this.target + ", metadata=" + this.metadata + ')';
    }
}
