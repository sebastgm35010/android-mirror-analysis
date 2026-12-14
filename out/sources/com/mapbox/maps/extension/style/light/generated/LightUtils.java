package com.mapbox.maps.extension.style.light.generated;

import com.blankj.utilcode.util.ToastUtils;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"getLight", "Lcom/mapbox/maps/extension/style/light/generated/Light;", "Lcom/mapbox/maps/extension/style/StyleInterface;", "setLight", "", ToastUtils.MODE.LIGHT, "Lcom/mapbox/maps/extension/style/StyleContract$StyleLightExtension;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "LightUtils")
public final class LightUtils {
    @NotNull
    public static final Light getLight(@NotNull StyleInterface styleInterface) {
        Intrinsics.j(styleInterface, "<this>");
        Light light = new Light();
        light.setDelegate$extension_style_publicRelease(styleInterface);
        return light;
    }

    public static final void setLight(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleLightExtension light) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(light, "light");
        light.bindTo(styleInterface);
    }
}
