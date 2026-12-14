package com.mapbox.maps.extension.style.terrain.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001b\b\u0002\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\bH\u0007¨\u0006\t"}, d2 = {"terrain", "Lcom/mapbox/maps/extension/style/terrain/generated/Terrain;", "sourceId", "", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/terrain/generated/TerrainDslReceiver;", "", "Lkotlin/ExtensionFunctionType;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class TerrainKt {
    @JvmOverloads
    @NotNull
    public static final Terrain terrain(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        return terrain$default(sourceId, null, 2, null);
    }

    public static /* synthetic */ Terrain terrain$default(String str, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        return terrain(str, function1);
    }

    @JvmOverloads
    @NotNull
    public static final Terrain terrain(@NotNull String sourceId, @Nullable Function1<? super TerrainDslReceiver, Unit> function1) {
        Intrinsics.j(sourceId, "sourceId");
        if (function1 == null) {
            return new Terrain(sourceId);
        }
        Terrain terrain = new Terrain(sourceId);
        function1.invoke(terrain);
        return terrain;
    }
}
