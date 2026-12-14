package com.mapbox.maps;

import android.content.Context;
import android.content.res.TypedArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/mapbox/maps/ResourcesAttributeParser;", "", "()V", "parseResourcesOptions", "Lcom/mapbox/maps/ResourceOptions;", "context", "Landroid/content/Context;", "typedArray", "Landroid/content/res/TypedArray;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResourcesAttributeParser {

    @NotNull
    public static final ResourcesAttributeParser INSTANCE = new ResourcesAttributeParser();

    private ResourcesAttributeParser() {
    }

    @NotNull
    public final ResourceOptions parseResourcesOptions(@NotNull Context context, @NotNull TypedArray typedArray) {
        Intrinsics.j(context, "context");
        Intrinsics.j(typedArray, "typedArray");
        ResourceOptions.Builder builder = ResourceOptionsManager.INSTANCE.getDefault(context, typedArray.getString(R.styleable.mapbox_MapView_mapbox_resourcesAccessToken)).getResourceOptions().toBuilder();
        if (typedArray.hasValue(R.styleable.mapbox_MapView_mapbox_resourcesBaseUrl)) {
            builder.baseURL(typedArray.getString(R.styleable.mapbox_MapView_mapbox_resourcesBaseUrl));
        }
        ResourceOptions resourceOptionsBuild = builder.build();
        Intrinsics.i(resourceOptionsBuild, "builder.build()");
        return resourceOptionsBuild;
    }
}
