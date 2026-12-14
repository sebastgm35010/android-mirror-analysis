package com.mapbox.maps.viewannotation;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.ViewAnnotationOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"viewAnnotationOptions", "Lcom/mapbox/maps/ViewAnnotationOptions;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/ViewAnnotationOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "sdk_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewAnnotationOptionsKtxKt {
    @NotNull
    public static final ViewAnnotationOptions viewAnnotationOptions(@NotNull Function1<? super ViewAnnotationOptions.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        ViewAnnotationOptions.Builder builder = new ViewAnnotationOptions.Builder();
        block.invoke(builder);
        ViewAnnotationOptions viewAnnotationOptions = builder.build();
        Intrinsics.i(viewAnnotationOptions, "viewAnnotationOptions");
        return viewAnnotationOptions;
    }
}
