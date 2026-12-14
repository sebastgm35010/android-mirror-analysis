package com.mapbox.navigation.base.trip.model.roadobject.restrictedarea;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObject;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectProvider;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/restrictedarea/RestrictedArea;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "id", "", "length", "", f.M, "isUrban", "", "nativeRoadObject", "Lcom/mapbox/navigator/RoadObject;", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Lcom/mapbox/navigator/RoadObject;)V", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RestrictedArea extends RoadObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestrictedArea(@NotNull String id, @Nullable Double d7, @RoadObjectProvider.Type @NotNull String provider, @Nullable Boolean bool, @NotNull com.mapbox.navigator.RoadObject nativeRoadObject) {
        super(id, 4, d7, provider, bool, nativeRoadObject);
        Intrinsics.j(id, "id");
        Intrinsics.j(provider, "provider");
        Intrinsics.j(nativeRoadObject, "nativeRoadObject");
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.RoadObject
    @NotNull
    public String toString() {
        return Intrinsics.s("RestrictedArea() ", super.toString());
    }
}
