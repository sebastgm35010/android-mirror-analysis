package com.mapbox.navigation.ui.maps.guidance.signboard.api;

import android.graphics.Bitmap;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.maps.guidance.signboard.model.MapboxSignboardOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/SvgToBitmapParser;", "", "parse", "Lcom/mapbox/bindgen/Expected;", "", "Landroid/graphics/Bitmap;", "svg", "", "options", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SvgToBitmapParser {
    @NotNull
    Expected<String, Bitmap> parse(@NotNull byte[] svg, @NotNull MapboxSignboardOptions options);
}
