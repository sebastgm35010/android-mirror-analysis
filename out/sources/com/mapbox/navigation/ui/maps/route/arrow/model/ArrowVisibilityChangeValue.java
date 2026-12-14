package com.mapbox.navigation.ui.maps.route.arrow.model;

import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0002\u0010\u0007R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/model/ArrowVisibilityChangeValue;", "", "layerVisibilityModifications", "", "Lkotlin/Pair;", "", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "(Ljava/util/List;)V", "getLayerVisibilityModifications", "()Ljava/util/List;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ArrowVisibilityChangeValue {

    @NotNull
    private final List<Pair<String, Visibility>> layerVisibilityModifications;

    /* JADX WARN: Multi-variable type inference failed */
    public ArrowVisibilityChangeValue(@NotNull List<? extends Pair<String, ? extends Visibility>> layerVisibilityModifications) {
        Intrinsics.j(layerVisibilityModifications, "layerVisibilityModifications");
        this.layerVisibilityModifications = layerVisibilityModifications;
    }

    @NotNull
    public final List<Pair<String, Visibility>> getLayerVisibilityModifications() {
        return this.layerVisibilityModifications;
    }
}
