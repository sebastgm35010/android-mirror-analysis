package com.mapbox.navigation.base.trip.model.roadobject.reststop;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObject;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectProvider;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001Bc\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0013\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/reststop/RestStop;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "id", "", "restStopType", "", "name", "amenities", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/reststop/Amenity;", "guideMapUri", "length", "", f.M, "isUrban", "", "nativeRoadObject", "Lcom/mapbox/navigator/RoadObject;", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Lcom/mapbox/navigator/RoadObject;)V", "getAmenities", "()Ljava/util/List;", "getGuideMapUri", "()Ljava/lang/String;", "getName", "getRestStopType", "()I", "equals", "other", "", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RestStop extends RoadObject {

    @Nullable
    private final List<Amenity> amenities;

    @Nullable
    private final String guideMapUri;

    @Nullable
    private final String name;
    private final int restStopType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestStop(@NotNull String id, @RestStopType.Type int i7, @Nullable String str, @Nullable List<Amenity> list, @Nullable String str2, @Nullable Double d7, @RoadObjectProvider.Type @NotNull String provider, @Nullable Boolean bool, @NotNull com.mapbox.navigator.RoadObject nativeRoadObject) {
        super(id, 3, d7, provider, bool, nativeRoadObject);
        Intrinsics.j(id, "id");
        Intrinsics.j(provider, "provider");
        Intrinsics.j(nativeRoadObject, "nativeRoadObject");
        this.restStopType = i7;
        this.name = str;
        this.amenities = list;
        this.guideMapUri = str2;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RestStop.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.reststop.RestStop");
        }
        RestStop restStop = (RestStop) other;
        return this.restStopType == restStop.restStopType && Intrinsics.e(this.name, restStop.name) && Intrinsics.e(this.amenities, restStop.amenities) && Intrinsics.e(this.guideMapUri, restStop.guideMapUri);
    }

    @Nullable
    public final List<Amenity> getAmenities() {
        return this.amenities;
    }

    @Nullable
    public final String getGuideMapUri() {
        return this.guideMapUri;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getRestStopType() {
        return this.restStopType;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.restStopType) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<Amenity> list = this.amenities;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.guideMapUri;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    @NotNull
    public String toString() {
        return "RestStop(restStopType=" + this.restStopType + ", amenities=" + this.amenities + ", name=" + ((Object) this.name) + ", guideMapUri=" + ((Object) this.guideMapUri) + "), " + super.toString();
    }
}
