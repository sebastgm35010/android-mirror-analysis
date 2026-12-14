package com.mapbox.maps.extension.style.sources;

import com.mapbox.maps.Image;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.sources.generated.ImageSource;
import com.mapbox.maps.extension.style.utils.ExpectedUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"updateImage", "", "Lcom/mapbox/maps/extension/style/sources/generated/ImageSource;", "image", "Lcom/mapbox/maps/Image;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ImageSourceExtKt {
    public static final void updateImage(@NotNull ImageSource imageSource, @NotNull Image image) {
        Intrinsics.j(imageSource, "<this>");
        Intrinsics.j(image, "image");
        StyleInterface delegate = imageSource.getDelegate();
        ExpectedUtilsKt.check(delegate == null ? null : delegate.updateStyleImageSourceImage(imageSource.getSourceId(), image));
    }
}
