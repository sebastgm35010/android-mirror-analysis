package com.mapbox.maps.extension.style.sources.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"vectorSource", "Lcom/mapbox/maps/extension/style/sources/generated/VectorSource;", "id", "", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/sources/generated/VectorSource$Builder;", "", "Lkotlin/ExtensionFunctionType;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class VectorSourceKt {
    @NotNull
    public static final VectorSource vectorSource(@NotNull String id, @NotNull Function1<? super VectorSource.Builder, Unit> block) {
        Intrinsics.j(id, "id");
        Intrinsics.j(block, "block");
        VectorSource.Builder builder = new VectorSource.Builder(id);
        block.invoke(builder);
        return builder.build();
    }
}
