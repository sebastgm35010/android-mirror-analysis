package com.mapbox.search.utils.bitmap;

import android.graphics.Bitmap;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"encodeBase64", "", "Landroid/graphics/Bitmap;", "encodeOptions", "Lcom/mapbox/search/utils/bitmap/BitmapEncodeOptions;", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BitmapsKt {
    public static final /* synthetic */ String encodeBase64(Bitmap bitmap, BitmapEncodeOptions encodeOptions) {
        Pair pairA;
        Intrinsics.j(bitmap, "<this>");
        Intrinsics.j(encodeOptions, "encodeOptions");
        if (bitmap.getWidth() <= bitmap.getHeight()) {
            int iMin = Math.min(bitmap.getWidth(), encodeOptions.getMinSideSize());
            pairA = TuplesKt.a(Integer.valueOf(iMin), Integer.valueOf(c.c((iMin / bitmap.getWidth()) * bitmap.getHeight())));
        } else {
            int iMin2 = Math.min(bitmap.getHeight(), encodeOptions.getMinSideSize());
            pairA = TuplesKt.a(Integer.valueOf(c.c((iMin2 / bitmap.getHeight()) * bitmap.getWidth())), Integer.valueOf(iMin2));
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, ((Number) pairA.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue(), ((Number) pairA.getSecond()).intValue(), true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, encodeOptions.getCompressQuality(), byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        return strEncodeToString == null ? "" : strEncodeToString;
    }
}
