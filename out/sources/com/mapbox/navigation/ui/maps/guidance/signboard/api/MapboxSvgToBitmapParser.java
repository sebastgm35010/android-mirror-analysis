package com.mapbox.navigation.ui.maps.guidance.signboard.api;

import android.graphics.Bitmap;
import com.caverock.androidsvg.SVGExternalFileResolver;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.ui.maps.guidance.signboard.model.MapboxSignboardOptions;
import com.mapbox.navigation.ui.utils.internal.SvgUtil;
import java.io.ByteArrayInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/MapboxSvgToBitmapParser;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/SvgToBitmapParser;", "externalFileResolver", "Lcom/caverock/androidsvg/SVGExternalFileResolver;", "(Lcom/caverock/androidsvg/SVGExternalFileResolver;)V", "parse", "Lcom/mapbox/bindgen/Expected;", "", "Landroid/graphics/Bitmap;", "svg", "", "options", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSvgToBitmapParser implements SvgToBitmapParser {

    @NotNull
    private final SVGExternalFileResolver externalFileResolver;

    public MapboxSvgToBitmapParser(@NotNull SVGExternalFileResolver externalFileResolver) {
        Intrinsics.j(externalFileResolver, "externalFileResolver");
        this.externalFileResolver = externalFileResolver;
    }

    @Override // com.mapbox.navigation.ui.maps.guidance.signboard.api.SvgToBitmapParser
    @NotNull
    public Expected<String, Bitmap> parse(@NotNull byte[] svg, @NotNull MapboxSignboardOptions options) {
        Intrinsics.j(svg, "svg");
        Intrinsics.j(options, "options");
        try {
            Expected<String, Bitmap> expectedCreateValue = ExpectedFactory.createValue(SvgUtil.INSTANCE.renderAsBitmapWithWidth(new ByteArrayInputStream(svg), options.getDesiredSignboardWidth(), options.getCssStyles(), this.externalFileResolver));
            Intrinsics.i(expectedCreateValue, "{\n            val stream…)\n            )\n        }");
            return expectedCreateValue;
        } catch (Exception e7) {
            String message = e7.getMessage();
            if (message == null) {
                message = "";
            }
            Expected<String, Bitmap> expectedCreateError = ExpectedFactory.createError(message);
            Intrinsics.i(expectedCreateError, "{\n            ExpectedFa….message ?: \"\")\n        }");
            return expectedCreateError;
        }
    }
}
