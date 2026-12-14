package com.mapbox.maps.extension.style.terrain.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\u0012\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"getTerrain", "Lcom/mapbox/maps/extension/style/terrain/generated/Terrain;", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sourceId", "", "removeTerrain", "", "setTerrain", "terrain", "Lcom/mapbox/maps/extension/style/StyleContract$StyleTerrainExtension;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "TerrainUtils")
public final class TerrainUtils {
    @NotNull
    public static final Terrain getTerrain(@NotNull StyleInterface styleInterface, @NotNull String sourceId) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(sourceId, "sourceId");
        Terrain terrain = new Terrain(sourceId);
        terrain.setDelegate$extension_style_publicRelease(styleInterface);
        return terrain;
    }

    public static final void removeTerrain(@NotNull StyleInterface styleInterface) {
        Intrinsics.j(styleInterface, "<this>");
        styleInterface.setStyleTerrain(Value.nullValue());
    }

    public static final void setTerrain(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleTerrainExtension terrain) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(terrain, "terrain");
        terrain.bindTo(styleInterface);
    }
}
