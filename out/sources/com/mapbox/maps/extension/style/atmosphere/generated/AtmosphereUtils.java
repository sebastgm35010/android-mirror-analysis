package com.mapbox.maps.extension.style.atmosphere.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\u0012\u0010\u0005\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"getAtmosphere", "Lcom/mapbox/maps/extension/style/atmosphere/generated/Atmosphere;", "Lcom/mapbox/maps/extension/style/StyleInterface;", "removeAtmosphere", "", "setAtmosphere", "atmosphere", "Lcom/mapbox/maps/extension/style/StyleContract$StyleAtmosphereExtension;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "AtmosphereUtils")
public final class AtmosphereUtils {
    @NotNull
    public static final Atmosphere getAtmosphere(@NotNull StyleInterface styleInterface) {
        Intrinsics.j(styleInterface, "<this>");
        Atmosphere atmosphere = new Atmosphere();
        atmosphere.setDelegate$extension_style_publicRelease(styleInterface);
        return atmosphere;
    }

    public static final void removeAtmosphere(@NotNull StyleInterface styleInterface) {
        Intrinsics.j(styleInterface, "<this>");
        styleInterface.setStyleAtmosphere(Value.nullValue());
    }

    public static final void setAtmosphere(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleAtmosphereExtension atmosphere) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(atmosphere, "atmosphere");
        atmosphere.bindTo(styleInterface);
    }
}
