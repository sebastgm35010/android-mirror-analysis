package com.mapbox.navigation.ui.maps.route.arrow.model;

import com.mapbox.geojson.Feature;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B5\b\u0000\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/model/UpdateManeuverArrowValue;", "", "layerVisibilityModifications", "", "Lkotlin/Pair;", "", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "arrowShaftFeature", "Lcom/mapbox/geojson/Feature;", "arrowHeadFeature", "(Ljava/util/List;Lcom/mapbox/geojson/Feature;Lcom/mapbox/geojson/Feature;)V", "getArrowHeadFeature", "()Lcom/mapbox/geojson/Feature;", "getArrowShaftFeature", "getLayerVisibilityModifications", "()Ljava/util/List;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UpdateManeuverArrowValue {

    @Nullable
    private final Feature arrowHeadFeature;

    @Nullable
    private final Feature arrowShaftFeature;

    @NotNull
    private final List<Pair<String, Visibility>> layerVisibilityModifications;

    /* JADX WARN: Multi-variable type inference failed */
    public UpdateManeuverArrowValue(@NotNull List<? extends Pair<String, ? extends Visibility>> layerVisibilityModifications, @Nullable Feature feature, @Nullable Feature feature2) {
        Intrinsics.j(layerVisibilityModifications, "layerVisibilityModifications");
        this.layerVisibilityModifications = layerVisibilityModifications;
        this.arrowShaftFeature = feature;
        this.arrowHeadFeature = feature2;
    }

    @Nullable
    public final Feature getArrowHeadFeature() {
        return this.arrowHeadFeature;
    }

    @Nullable
    public final Feature getArrowShaftFeature() {
        return this.arrowShaftFeature;
    }

    @NotNull
    public final List<Pair<String, Visibility>> getLayerVisibilityModifications() {
        return this.layerVisibilityModifications;
    }
}
