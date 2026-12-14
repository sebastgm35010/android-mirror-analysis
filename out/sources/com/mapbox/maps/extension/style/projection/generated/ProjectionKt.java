package com.mapbox.maps.extension.style.projection.generated;

import com.mapbox.maps.extension.style.layers.properties.generated.ProjectionName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"projection", "Lcom/mapbox/maps/extension/style/projection/generated/Projection;", "name", "Lcom/mapbox/maps/extension/style/layers/properties/generated/ProjectionName;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ProjectionKt {
    @NotNull
    public static final Projection projection(@NotNull ProjectionName name) {
        Intrinsics.j(name, "name");
        return new Projection(name);
    }
}
