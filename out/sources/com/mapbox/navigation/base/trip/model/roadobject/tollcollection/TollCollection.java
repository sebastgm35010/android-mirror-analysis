package com.mapbox.navigation.base.trip.model.roadobject.tollcollection;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObject;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectProvider;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001BI\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/tollcollection/TollCollection;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "id", "", "tollCollectionType", "", "name", "length", "", f.M, "isUrban", "", "nativeRoadObject", "Lcom/mapbox/navigator/RoadObject;", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Lcom/mapbox/navigator/RoadObject;)V", "getName", "()Ljava/lang/String;", "getTollCollectionType", "()I", "equals", "other", "", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TollCollection extends RoadObject {

    @Nullable
    private final String name;
    private final int tollCollectionType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TollCollection(@NotNull String id, @TollCollectionType.Type int i7, @Nullable String str, @Nullable Double d7, @RoadObjectProvider.Type @NotNull String provider, @Nullable Boolean bool, @NotNull com.mapbox.navigator.RoadObject nativeRoadObject) {
        super(id, 2, d7, provider, bool, nativeRoadObject);
        Intrinsics.j(id, "id");
        Intrinsics.j(provider, "provider");
        Intrinsics.j(nativeRoadObject, "nativeRoadObject");
        this.tollCollectionType = i7;
        this.name = str;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(TollCollection.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.tollcollection.TollCollection");
        }
        TollCollection tollCollection = (TollCollection) other;
        return this.tollCollectionType == tollCollection.tollCollectionType && Intrinsics.e(this.name, tollCollection.name);
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getTollCollectionType() {
        return this.tollCollectionType;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.tollCollectionType) * 31;
        String str = this.name;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    @NotNull
    public String toString() {
        return "TollCollection(tollCollectionType=" + this.tollCollectionType + ",name=" + ((Object) this.name) + "), " + super.toString();
    }
}
