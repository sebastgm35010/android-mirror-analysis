package com.mapbox.navigation.base.trip.model.roadobject;

import com.mapbox.navigation.base.trip.model.eh.EHorizonMapperKt;
import com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation;
import com.mapbox.navigator.MatchedRoadObjectLocation;
import com.umeng.analytics.pro.f;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B;\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\t\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000f¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "", "id", "", "objectType", "", "length", "", f.M, "isUrban", "", "nativeRoadObject", "Lcom/mapbox/navigator/RoadObject;", "(Ljava/lang/String;ILjava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Lcom/mapbox/navigator/RoadObject;)V", "getId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLength", "()Ljava/lang/Double;", "Ljava/lang/Double;", EasyDriveProp.LOC, "Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "getLocation", "()Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "location$delegate", "Lkotlin/Lazy;", "getNativeRoadObject$libnavigation_base_release", "()Lcom/mapbox/navigator/RoadObject;", "getObjectType", "()I", "getProvider", "equals", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RoadObject {

    @NotNull
    private final String id;

    @Nullable
    private final Boolean isUrban;

    @Nullable
    private final Double length;

    /* JADX INFO: renamed from: location$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy location;

    @NotNull
    private final com.mapbox.navigator.RoadObject nativeRoadObject;
    private final int objectType;

    @NotNull
    private final String provider;

    public RoadObject(@NotNull String id, int i7, @Nullable Double d7, @NotNull String provider, @Nullable Boolean bool, @NotNull com.mapbox.navigator.RoadObject nativeRoadObject) {
        Intrinsics.j(id, "id");
        Intrinsics.j(provider, "provider");
        Intrinsics.j(nativeRoadObject, "nativeRoadObject");
        this.id = id;
        this.objectType = i7;
        this.length = d7;
        this.provider = provider;
        this.isUrban = bool;
        this.nativeRoadObject = nativeRoadObject;
        this.location = LazyKt__LazyJVMKt.b(new Function0<RoadObjectLocation>() { // from class: com.mapbox.navigation.base.trip.model.roadobject.RoadObject$location$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final RoadObjectLocation invoke() {
                MatchedRoadObjectLocation location = this.this$0.getNativeRoadObject().getLocation();
                Intrinsics.i(location, "nativeRoadObject.location");
                return EHorizonMapperKt.mapToRoadObjectLocation(location);
            }
        });
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(getClass(), other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.RoadObject");
        }
        RoadObject roadObject = (RoadObject) other;
        return Intrinsics.e(this.id, roadObject.id) && this.objectType == roadObject.objectType && Intrinsics.c(this.length, roadObject.length) && Intrinsics.e(getLocation(), roadObject.getLocation()) && Intrinsics.e(this.provider, roadObject.provider) && Intrinsics.e(this.nativeRoadObject, roadObject.nativeRoadObject) && Intrinsics.e(this.isUrban, roadObject.isUrban);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Double getLength() {
        return this.length;
    }

    @NotNull
    public final RoadObjectLocation getLocation() {
        return (RoadObjectLocation) this.location.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    /* JADX INFO: renamed from: getNativeRoadObject$libnavigation_base_release, reason: from getter */
    public final com.mapbox.navigator.RoadObject getNativeRoadObject() {
        return this.nativeRoadObject;
    }

    public final int getObjectType() {
        return this.objectType;
    }

    @NotNull
    public final String getProvider() {
        return this.provider;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.objectType) * 31;
        Double d7 = this.length;
        int iHashCode2 = (((((((iHashCode + (d7 != null ? d7.hashCode() : 0)) * 31) + getLocation().hashCode()) * 31) + this.provider.hashCode()) * 31) + this.nativeRoadObject.hashCode()) * 31;
        Boolean bool = this.isUrban;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: isUrban, reason: from getter */
    public final Boolean getIsUrban() {
        return this.isUrban;
    }

    @NotNull
    public String toString() {
        return "RoadObject(id='" + this.id + "', objectType=" + this.objectType + ", length=" + this.length + ", location=" + getLocation() + ", provider=" + this.provider + ", isUrban=" + this.isUrban + ')';
    }
}
