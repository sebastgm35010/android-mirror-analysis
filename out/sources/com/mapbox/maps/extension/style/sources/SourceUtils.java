package com.mapbox.maps.extension.style.sources;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.maps.extension.style.sources.generated.ImageSource;
import com.mapbox.maps.extension.style.sources.generated.RasterDemSource;
import com.mapbox.maps.extension.style.sources.generated.RasterSource;
import com.mapbox.maps.extension.style.sources.generated.VectorSource;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a(\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\b¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"addSource", "", "Lcom/mapbox/maps/extension/style/StyleInterface;", "source", "Lcom/mapbox/maps/extension/style/StyleContract$StyleSourceExtension;", "getSource", "Lcom/mapbox/maps/extension/style/sources/Source;", "Lcom/mapbox/maps/StyleManagerInterface;", "sourceId", "", "getSourceAs", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/mapbox/maps/StyleManagerInterface;Ljava/lang/String;)Lcom/mapbox/maps/extension/style/sources/Source;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "SourceUtils")
public final class SourceUtils {
    public static final void addSource(@NotNull StyleInterface styleInterface, @NotNull StyleContract.StyleSourceExtension source) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(source, "source");
        source.bindTo(styleInterface);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static final Source getSource(@NotNull StyleManagerInterface styleManagerInterface, @NotNull String sourceId) {
        Object objUnwrapToAny;
        Intrinsics.j(styleManagerInterface, "<this>");
        Intrinsics.j(sourceId, "sourceId");
        StylePropertyValue styleSourceProperty = styleManagerInterface.getStyleSourceProperty(sourceId, "type");
        Intrinsics.i(styleSourceProperty, "this.getStyleSourceProperty(sourceId, \"type\")");
        try {
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException unused) {
            objUnwrapToAny = null;
        }
        String str = (String) objUnwrapToAny;
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -938121859:
                if (str.equals("raster")) {
                    RasterSource rasterSourceBuild = new RasterSource.Builder(sourceId).build();
                    rasterSourceBuild.setDelegate$extension_style_publicRelease((StyleInterface) styleManagerInterface);
                    return rasterSourceBuild;
                }
                break;
            case -820387517:
                if (str.equals("vector")) {
                    VectorSource vectorSourceBuild = new VectorSource.Builder(sourceId).build();
                    vectorSourceBuild.setDelegate$extension_style_publicRelease((StyleInterface) styleManagerInterface);
                    return vectorSourceBuild;
                }
                break;
            case -79074375:
                if (str.equals("geojson")) {
                    GeoJsonSource geoJsonSourceBuild = new GeoJsonSource.Builder(sourceId).build();
                    geoJsonSourceBuild.setDelegate$extension_style_publicRelease((StyleInterface) styleManagerInterface);
                    return geoJsonSourceBuild;
                }
                break;
            case 100313435:
                if (str.equals("image")) {
                    ImageSource imageSourceBuild = new ImageSource.Builder(sourceId).build();
                    imageSourceBuild.setDelegate$extension_style_publicRelease((StyleInterface) styleManagerInterface);
                    return imageSourceBuild;
                }
                break;
            case 1272076220:
                if (str.equals("raster-dem")) {
                    RasterDemSource rasterDemSourceBuild = new RasterDemSource.Builder(sourceId).build();
                    rasterDemSourceBuild.setDelegate$extension_style_publicRelease((StyleInterface) styleManagerInterface);
                    return rasterDemSourceBuild;
                }
                break;
        }
        MapboxLogger.logE("StyleSourcePlugin", "Source type: " + str + " unknown.");
        return null;
    }

    public static final /* synthetic */ <T extends Source> T getSourceAs(StyleManagerInterface styleManagerInterface, String sourceId) {
        Intrinsics.j(styleManagerInterface, "<this>");
        Intrinsics.j(sourceId, "sourceId");
        T t6 = (T) getSource(styleManagerInterface, sourceId);
        Intrinsics.p(3, ExifInterface.GPS_DIRECTION_TRUE);
        if (t6 instanceof Source) {
            return t6;
        }
        MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + sourceId + " is not requested type in getSourceAs.");
        return null;
    }
}
