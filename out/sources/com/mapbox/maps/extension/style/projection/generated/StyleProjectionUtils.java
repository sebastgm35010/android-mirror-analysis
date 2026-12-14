package com.mapbox.maps.extension.style.projection.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.StylePropertyValueKind;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.layers.properties.generated.ProjectionName;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0001¨\u0006\u0006"}, d2 = {"getProjection", "Lcom/mapbox/maps/extension/style/projection/generated/Projection;", "Lcom/mapbox/maps/extension/style/StyleInterface;", "setProjection", "", "projection", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "StyleProjectionUtils")
public final class StyleProjectionUtils {
    @NotNull
    public static final Projection getProjection(@NotNull StyleInterface styleInterface) {
        ProjectionName projectionNameValueOf;
        Intrinsics.j(styleInterface, "<this>");
        StylePropertyValue styleProjectionProperty = styleInterface.getStyleProjectionProperty("name");
        if (styleProjectionProperty.getKind() == StylePropertyValueKind.UNDEFINED) {
            projectionNameValueOf = ProjectionName.MERCATOR;
        } else {
            Value value = styleProjectionProperty.getValue();
            Intrinsics.i(value, "value");
            String str = (String) TypeUtilsKt.unwrapToAny(value);
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.i(upperCase, "(this as java.lang.Strin….toUpperCase(Locale.ROOT)");
            projectionNameValueOf = ProjectionName.valueOf(upperCase);
        }
        Projection projection = new Projection(projectionNameValueOf);
        projection.setDelegate$extension_style_publicRelease(styleInterface);
        return projection;
    }

    public static final void setProjection(@NotNull StyleInterface styleInterface, @NotNull Projection projection) {
        Intrinsics.j(styleInterface, "<this>");
        Intrinsics.j(projection, "projection");
        projection.bindTo(styleInterface);
    }
}
