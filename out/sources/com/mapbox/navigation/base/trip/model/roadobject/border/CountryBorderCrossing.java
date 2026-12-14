package com.mapbox.navigation.base.trip.model.roadobject.border;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObject;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectProvider;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B=\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0013\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/border/CountryBorderCrossing;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "id", "", "countryBorderCrossingInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/border/CountryBorderCrossingInfo;", "length", "", f.M, "isUrban", "", "nativeRoadObject", "Lcom/mapbox/navigator/RoadObject;", "(Ljava/lang/String;Lcom/mapbox/navigation/base/trip/model/roadobject/border/CountryBorderCrossingInfo;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Lcom/mapbox/navigator/RoadObject;)V", "getCountryBorderCrossingInfo", "()Lcom/mapbox/navigation/base/trip/model/roadobject/border/CountryBorderCrossingInfo;", "equals", "other", "", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CountryBorderCrossing extends RoadObject {

    @NotNull
    private final CountryBorderCrossingInfo countryBorderCrossingInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountryBorderCrossing(@NotNull String id, @NotNull CountryBorderCrossingInfo countryBorderCrossingInfo, @Nullable Double d7, @RoadObjectProvider.Type @NotNull String provider, @Nullable Boolean bool, @NotNull com.mapbox.navigator.RoadObject nativeRoadObject) {
        super(id, 1, d7, provider, bool, nativeRoadObject);
        Intrinsics.j(id, "id");
        Intrinsics.j(countryBorderCrossingInfo, "countryBorderCrossingInfo");
        Intrinsics.j(provider, "provider");
        Intrinsics.j(nativeRoadObject, "nativeRoadObject");
        this.countryBorderCrossingInfo = countryBorderCrossingInfo;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(CountryBorderCrossing.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.countryBorderCrossingInfo, ((CountryBorderCrossing) other).countryBorderCrossingInfo);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.border.CountryBorderCrossing");
    }

    @NotNull
    public final CountryBorderCrossingInfo getCountryBorderCrossingInfo() {
        return this.countryBorderCrossingInfo;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    public int hashCode() {
        return (super.hashCode() * 31) + this.countryBorderCrossingInfo.hashCode();
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    @NotNull
    public String toString() {
        return "CountryBorderCrossing(countryBorderCrossingInfo=" + this.countryBorderCrossingInfo + "), " + super.toString();
    }
}
