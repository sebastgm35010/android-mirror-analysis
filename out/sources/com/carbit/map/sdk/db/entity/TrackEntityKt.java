package com.carbit.map.sdk.db.entity;

import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.enums.LayerColorTypeKt;
import com.mapbox.geojson.Feature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0001\u001a\u0012\u0010\t\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"getTrackColor", "Lcom/carbit/map/sdk/enums/LayerColorType;", "Lcom/mapbox/geojson/Feature;", "setFollowed", "", "isFollowed", "", "setTrackColor", "colorType", "setTrackName", "name", "", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class TrackEntityKt {
    @NotNull
    public static final LayerColorType getTrackColor(@NotNull Feature feature) {
        Intrinsics.j(feature, "<this>");
        String stringProperty = feature.getStringProperty("color");
        Intrinsics.i(stringProperty, "this.getStringProperty(\"color\")");
        return LayerColorTypeKt.parseColorType(stringProperty);
    }

    public static final void setFollowed(@NotNull Feature feature, boolean z6) {
        Intrinsics.j(feature, "<this>");
        if (z6) {
            feature.addNumberProperty("isFollowed", 1);
        } else {
            feature.removeProperty("isFollowed");
        }
    }

    public static final void setTrackColor(@NotNull Feature feature, @NotNull LayerColorType colorType) {
        Intrinsics.j(feature, "<this>");
        Intrinsics.j(colorType, "colorType");
        feature.addStringProperty("color", colorType.getValue());
        feature.addStringProperty("colorStroke", LayerColorTypeKt.strokeValue(colorType));
    }

    public static final void setTrackName(@NotNull Feature feature, @NotNull String name) {
        Intrinsics.j(feature, "<this>");
        Intrinsics.j(name, "name");
        feature.addStringProperty("name", name);
    }
}
