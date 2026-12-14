package com.carbit.map.sdk.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"parseIconTypeByName", "Lcom/carbit/map/sdk/enums/LayerIconType;", "name", "", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LayerIconTypeKt {
    @NotNull
    public static final LayerIconType parseIconTypeByName(@NotNull String name) {
        Intrinsics.j(name, "name");
        LayerIconType[] layerIconTypeArrValues = LayerIconType.values();
        int length = layerIconTypeArrValues.length;
        int i7 = 0;
        while (i7 < length) {
            LayerIconType layerIconType = layerIconTypeArrValues[i7];
            i7++;
            if (Intrinsics.e(layerIconType.name(), name)) {
                return layerIconType;
            }
        }
        return LayerIconType.GENERAL;
    }
}
