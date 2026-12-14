package com.mapbox.navigation.ui.utils.internal;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.caverock.androidsvg.RenderOptions;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGExternalFileResolver;
import com.caverock.androidsvg.SVGParseException;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.io.ByteArrayInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004J$\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004J.\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J,\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/SvgUtil;", "", "()V", "LOG_CATEGORY", "", "renderAsBitmapWith", "Landroid/graphics/Bitmap;", "stream", "Ljava/io/ByteArrayInputStream;", "desiredWidth", "", "desiredHeight", "cssStyles", "renderAsBitmapWithHeight", "renderAsBitmapWithWidth", "resolver", "Lcom/caverock/androidsvg/SVGExternalFileResolver;", "renderBitmap", "svg", "Lcom/caverock/androidsvg/SVG;", "width", "height", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SvgUtil {

    @NotNull
    public static final SvgUtil INSTANCE = new SvgUtil();

    @NotNull
    private static final String LOG_CATEGORY = "SvgUtil";

    private SvgUtil() {
    }

    public static /* synthetic */ Bitmap renderAsBitmapWith$default(SvgUtil svgUtil, ByteArrayInputStream byteArrayInputStream, int i7, int i8, String str, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            str = null;
        }
        return svgUtil.renderAsBitmapWith(byteArrayInputStream, i7, i8, str);
    }

    public static /* synthetic */ Bitmap renderAsBitmapWithHeight$default(SvgUtil svgUtil, ByteArrayInputStream byteArrayInputStream, int i7, String str, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            str = null;
        }
        return svgUtil.renderAsBitmapWithHeight(byteArrayInputStream, i7, str);
    }

    public static /* synthetic */ Bitmap renderAsBitmapWithWidth$default(SvgUtil svgUtil, ByteArrayInputStream byteArrayInputStream, int i7, String str, SVGExternalFileResolver sVGExternalFileResolver, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            str = null;
        }
        if ((i8 & 8) != 0) {
            sVGExternalFileResolver = null;
        }
        return svgUtil.renderAsBitmapWithWidth(byteArrayInputStream, i7, str, sVGExternalFileResolver);
    }

    private final Bitmap renderBitmap(SVG svg, int width, int height, String cssStyles) {
        Unit unit;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (cssStyles == null) {
            unit = null;
        } else {
            RenderOptions renderOptionsCreate = RenderOptions.create();
            renderOptionsCreate.css(cssStyles);
            svg.renderToCanvas(canvas, renderOptionsCreate);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            svg.renderToCanvas(canvas);
        }
        return bitmapCreateBitmap;
    }

    static /* synthetic */ Bitmap renderBitmap$default(SvgUtil svgUtil, SVG svg, int i7, int i8, String str, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            str = null;
        }
        return svgUtil.renderBitmap(svg, i7, i8, str);
    }

    @Nullable
    public final Bitmap renderAsBitmapWith(@NotNull ByteArrayInputStream stream, int desiredWidth, int desiredHeight, @Nullable String cssStyles) {
        Intrinsics.j(stream, "stream");
        try {
            SVG svg = SVG.getFromInputStream(stream);
            svg.setDocumentWidth("100%");
            svg.setDocumentHeight("100%");
            if (svg.getDocumentViewBox() == null) {
                return null;
            }
            Intrinsics.i(svg, "svg");
            return renderBitmap(svg, desiredWidth, desiredHeight, cssStyles);
        } catch (SVGParseException e7) {
            LoggerProviderKt.logE(String.valueOf(e7.getMessage()), LOG_CATEGORY);
            return null;
        } catch (IllegalArgumentException e8) {
            LoggerProviderKt.logE(String.valueOf(e8.getMessage()), LOG_CATEGORY);
            return null;
        }
    }

    @Nullable
    public final Bitmap renderAsBitmapWithHeight(@NotNull ByteArrayInputStream stream, int desiredHeight, @Nullable String cssStyles) {
        Intrinsics.j(stream, "stream");
        try {
            SVG svg = SVG.getFromInputStream(stream);
            svg.setDocumentWidth("100%");
            svg.setDocumentHeight("100%");
            if (svg.getDocumentViewBox() == null) {
                return null;
            }
            float f7 = svg.getDocumentViewBox().bottom / svg.getDocumentViewBox().right;
            Intrinsics.i(svg, "svg");
            return renderBitmap(svg, (int) (desiredHeight / f7), desiredHeight, cssStyles);
        } catch (SVGParseException e7) {
            LoggerProviderKt.logE(String.valueOf(e7.getMessage()), LOG_CATEGORY);
            return null;
        } catch (IllegalArgumentException e8) {
            LoggerProviderKt.logE(String.valueOf(e8.getMessage()), LOG_CATEGORY);
            return null;
        }
    }

    @NotNull
    public final Bitmap renderAsBitmapWithWidth(@NotNull ByteArrayInputStream stream, int desiredWidth, @Nullable String cssStyles, @Nullable SVGExternalFileResolver resolver) throws Exception {
        Intrinsics.j(stream, "stream");
        if (resolver != null) {
            SVG.registerExternalFileResolver(resolver);
        }
        SVG svg = SVG.getFromInputStream(stream);
        svg.setDocumentWidth("100%");
        svg.setDocumentHeight("100%");
        if (svg.getDocumentViewBox() == null) {
            throw new Exception("SVG's viewBox is null");
        }
        float f7 = svg.getDocumentViewBox().bottom / svg.getDocumentViewBox().right;
        Intrinsics.i(svg, "svg");
        return renderBitmap(svg, desiredWidth, (int) (desiredWidth * f7), cssStyles);
    }
}
