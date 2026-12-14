package com.carbit.map.sdk.enums;

import android.graphics.Color;
import androidx.core.view.ViewCompat;
import com.blankj.utilcode.util.ColorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0003*\u00020\u0001¨\u0006\u0007"}, d2 = {"parseColorType", "Lcom/carbit/map/sdk/enums/LayerColorType;", EasyDriveProp.VALUE, "", "parseColorTypeByName", "name", "strokeValue", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LayerColorTypeKt {
    @NotNull
    public static final LayerColorType parseColorType(@NotNull String value) {
        Intrinsics.j(value, "value");
        LayerColorType[] layerColorTypeArrValues = LayerColorType.values();
        int length = layerColorTypeArrValues.length;
        int i7 = 0;
        while (i7 < length) {
            LayerColorType layerColorType = layerColorTypeArrValues[i7];
            i7++;
            if (Intrinsics.e(layerColorType.getValue(), value)) {
                return layerColorType;
            }
        }
        return LayerColorType.BLUE;
    }

    @NotNull
    public static final LayerColorType parseColorTypeByName(@NotNull String name) {
        Intrinsics.j(name, "name");
        LayerColorType[] layerColorTypeArrValues = LayerColorType.values();
        int length = layerColorTypeArrValues.length;
        int i7 = 0;
        while (i7 < length) {
            LayerColorType layerColorType = layerColorTypeArrValues[i7];
            i7++;
            if (Intrinsics.e(layerColorType.name(), name)) {
                return layerColorType;
            }
        }
        return LayerColorType.BLUE;
    }

    @NotNull
    public static final String strokeValue(@NotNull LayerColorType layerColorType) {
        Intrinsics.j(layerColorType, "<this>");
        String strInt2RgbString = ColorUtils.int2RgbString(androidx.core.graphics.ColorUtils.blendARGB(Color.parseColor(layerColorType.getValue()), ViewCompat.MEASURED_STATE_MASK, 0.2f));
        Intrinsics.i(strInt2RgbString, "int2RgbString(\n        C…     0.2f\n        )\n    )");
        return strInt2RgbString;
    }
}
